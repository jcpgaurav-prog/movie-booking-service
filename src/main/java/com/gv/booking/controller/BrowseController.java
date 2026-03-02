package com.gv.booking.controller;

import java.time.LocalDate;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.gv.booking.dto.BrowseResponse;
import com.gv.booking.service.BrowseService;

@RestController
@RequestMapping("/api/v1/browse")
public class BrowseController {

  private final BrowseService browseService;

  public BrowseController(BrowseService browseService) {
    this.browseService = browseService;
  }

  @GetMapping("/shows")
  public ResponseEntity<BrowseResponse> browse(
      @RequestParam String city, @RequestParam String movieName, @RequestParam String date) {
    return ResponseEntity.ok(browseService.browse(city, movieName, LocalDate.parse(date)));
  }
}
