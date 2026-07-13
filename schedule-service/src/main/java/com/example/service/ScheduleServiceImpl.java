package com.example.service;

import com.example.exception.BusNotFoundException;
import com.example.exception.ScheduleNotFoundException;
import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import com.example.model.Schedule;
import com.example.repository.ScheduleRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ScheduleServiceImpl implements ScheduleService {

    @Autowired
    private ScheduleRepository scheduleRepository;

    @Autowired
    private RestTemplate restTemplate;

    @Override
    public ResponseDTO createSchedule(RequestDTO requestDTO) {
        String busValidationUrl = "http://localhost:8095/buses/" + requestDTO.getBusId();
        Boolean isBusValid = restTemplate.getForObject(busValidationUrl, Boolean.class);

        if (!isBusValid) {
            throw new BusNotFoundException("Bus with ID " + requestDTO.getBusId() + " not found.");
        }

        Schedule schedule = new Schedule();
        schedule.setBusId(requestDTO.getBusId());
        schedule.setSource(requestDTO.getSource());
        schedule.setDestination(requestDTO.getDestination());
        schedule.setDepartureTime(requestDTO.getDepartureTime());
        schedule.setArrivalTime(requestDTO.getArrivalTime());
        schedule.setStatus(requestDTO.getStatus());

        Schedule savedSchedule = scheduleRepository.save(schedule);

        return mapToResponse(savedSchedule);
    }

    @Override
    public List<ResponseDTO> getAllSchedules() {
        return scheduleRepository.findAll().stream()
                .map(this::mapToResponse)
                .collect(Collectors.toList());
    }

    @Override
    public void deleteScheduleById(int scheduleId) {
        if (!scheduleRepository.existsById(scheduleId)) {
            throw new ScheduleNotFoundException("Schedule with ID " + scheduleId + " not found.");
        }
        scheduleRepository.deleteById(scheduleId);
    }

    @Override
    public boolean validateSchedule(int scheduleId) {
        return scheduleRepository.existsById(scheduleId);
    }

    private ResponseDTO mapToResponse(Schedule schedule) {
        ResponseDTO response = new ResponseDTO();
        response.setScheduleId(schedule.getScheduleId());
        response.setBusId(schedule.getBusId());
        response.setSource(schedule.getSource());
        response.setDestination(schedule.getDestination());
        response.setDepartureTime(schedule.getDepartureTime());
        response.setArrivalTime(schedule.getArrivalTime());
        response.setStatus(schedule.getStatus());
        return response;
    }
    
    @Override
    public ResponseDTO updateSchedule(int scheduleId, RequestDTO requestDTO) {
         Schedule existingSchedule = scheduleRepository.findById(scheduleId)
                .orElseThrow(() -> new ScheduleNotFoundException("Schedule not found with ID: " + scheduleId));
         
        existingSchedule.setBusId(requestDTO.getBusId());
        existingSchedule.setSource(requestDTO.getSource());
        existingSchedule.setDestination(requestDTO.getDestination());
        existingSchedule.setDepartureTime(requestDTO.getDepartureTime());
        existingSchedule.setArrivalTime(requestDTO.getArrivalTime());
        existingSchedule.setStatus(requestDTO.getStatus());

         Schedule updatedSchedule = scheduleRepository.save(existingSchedule);

         return mapToResponse(updatedSchedule);
    }

    
}
