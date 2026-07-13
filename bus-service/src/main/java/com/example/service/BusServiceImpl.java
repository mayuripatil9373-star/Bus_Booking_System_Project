package com.example.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.example.exception.BusNotFoundException;
import com.example.model.Bus;
import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import com.example.repository.BusRepository;

@Service
public class BusServiceImpl implements BusService {

	@Autowired
	private BusRepository busRepository;

	@Autowired
	private RestTemplate restTemplate;

	@Override
	public ResponseDTO createBus(RequestDTO request) {
		String driverValidationUrl = "http://localhost:8093/drivers/" + request.getDriverId();
		String staffValidationUrl = "http://localhost:8092/staff/" + request.getStaffId();

		Boolean isDriverValid = restTemplate.getForObject(driverValidationUrl, Boolean.class);
		Boolean isStaffValid = restTemplate.getForObject(staffValidationUrl, Boolean.class);

		if (!isDriverValid || !isStaffValid) {
			throw new RuntimeException("Driver or Staff not found");
		}

		Bus bus = new Bus();
		bus.setDriverId(request.getDriverId());
		bus.setStaffId(request.getStaffId());
		bus.setPlateNo(request.getPlateNo());
		bus.setCapacity(request.getCapacity());

		Bus savedBus = busRepository.save(bus);

		return mapToResponse(savedBus);
	}

	private ResponseDTO mapToResponse(Bus bus) {
		ResponseDTO response = new ResponseDTO();
		response.setBusId(bus.getBusId());
		response.setDriverId(bus.getDriverId());
		response.setStaffId(bus.getStaffId());
		response.setPlateNo(bus.getPlateNo());
		response.setCapacity(bus.getCapacity());
		return response;
	}

	@Override
	public List<ResponseDTO> getAllBuses() {
		return busRepository.findAll().stream().map(this::mapToResponse).collect(Collectors.toList());
	}

	@Override
	public void deleteBusById(int busId) {
		if (!busRepository.existsById(busId)) {
			throw new RuntimeException("Bus with ID " + busId + " not found.");
		}
		busRepository.deleteById(busId);
	}

	@Override
	public boolean validateBus(int busId) {
		return busRepository.existsById(busId);
	}

	@Override
	public ResponseDTO updateBus(int busId, RequestDTO request) {
		if (!busRepository.existsById(busId)) {
			throw new BusNotFoundException("Bus with ID " + busId + " not found.");
		}

		Bus existingBus = busRepository.findById(busId)
				.orElseThrow(() -> new BusNotFoundException("Bus not found with ID: " + busId));

		existingBus.setPlateNo(request.getPlateNo());
		existingBus.setCapacity(request.getCapacity());
		existingBus.setDriverId(request.getDriverId());
		existingBus.setStaffId(request.getStaffId());

		Bus updatedBus = busRepository.save(existingBus);

		return mapToResponse(updatedBus);
	}

}
