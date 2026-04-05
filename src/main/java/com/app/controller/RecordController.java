package com.app.controller;

import org.springframework.web.bind.annotation.*;
import java.util.List;

import com.app.model.Record;
import com.app.model.Role;
import com.app.service.RecordService;
import com.app.security.JwtUtil;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/records")
public class RecordController {

 private final RecordService service;

 public RecordController(RecordService service){
  this.service = service;
 }
 @PutMapping("/{id}")
 public Record update(@PathVariable Long id, @RequestBody Record r){
  return service.update(id, r);
 }

 @PostMapping
 public Record create(@RequestBody Record r, @RequestHeader("Authorization") String token){

  String role = JwtUtil.extractRole(token.replace("Bearer ", ""));
  return service.create(r, Role.valueOf(role));
 }
 @GetMapping
 public List<Record> getAll(){
  return service.getAll();
 }

 @GetMapping("/category/{category}")
 public List<Record> byCategory(@PathVariable String category){
  return service.filterByCategory(category);
 }
 @GetMapping("/type/{type}")
 public List<Record> byType(@PathVariable String type){
  return service.filterByType(type);
 }

 @DeleteMapping("/{id}")
 public String delete(@PathVariable Long id,
                      @RequestHeader("Authorization") String token){

  String cleanToken = token.replace("Bearer ", "");

  String role = JwtUtil.extractRole(cleanToken);

  System.out.println("ROLE FROM TOKEN = " + role);

  service.delete(id, Role.valueOf(role));

  return "Deleted";
 }
}