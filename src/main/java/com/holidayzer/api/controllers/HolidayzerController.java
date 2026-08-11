package com.holidayzer.api.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import com.holidayzer.api.models.Holiday;
import com.holidayzer.api.services.HolidayzerService;

@RestController
public class HolidayzerController {
  private final HolidayzerService holidayzerService;

  HolidayzerController(HolidayzerService holidayzerService) {
    this.holidayzerService = holidayzerService;
  }

  @GetMapping("/holidays")
  public List<Holiday> getAll() {
    return this.holidayzerService.getAll();
  }

  @GetMapping("/holidays/{date}")
  public String isHoliday(@PathVariable String date) {
    return this.holidayzerService.isHoliday(date);
  }

}
