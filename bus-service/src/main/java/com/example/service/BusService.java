package com.example.service;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;
import java.util.List;

public interface BusService {

    ResponseDTO createBus(RequestDTO request);

    List<ResponseDTO> getAllBuses();

    void deleteBusById(int busId);

	boolean validateBus(int busId);
	
	ResponseDTO updateBus(int busId, RequestDTO request);
}
