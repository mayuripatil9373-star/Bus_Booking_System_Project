package com.example.service;


import java.util.List;

import com.example.model.RequestDTO;
import com.example.model.ResponseDTO;

public interface ScheduleService {
    ResponseDTO createSchedule(RequestDTO requestDTO);
    List<ResponseDTO> getAllSchedules();
    void deleteScheduleById(int scheduleId);
    boolean validateSchedule(int scheduleId);
    ResponseDTO updateSchedule(int scheduleId, RequestDTO requestDTO);
}

