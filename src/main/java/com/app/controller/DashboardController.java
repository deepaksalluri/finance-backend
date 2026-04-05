
package com.app.controller;

import org.springframework.web.bind.annotation.*;
import java.util.Map;
import com.app.service.DashboardService;

@RestController
@RequestMapping("/dashboard")
public class DashboardController {

 private final DashboardService service;

 public DashboardController(DashboardService service){
  this.service = service;
 }

 @GetMapping("/summary")
 public Map<String,Object> summary(){
  return service.summary();
 }
}
