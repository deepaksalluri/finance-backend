package com.app.service;

import org.springframework.stereotype.Service;
import java.util.List;
import java.time.LocalDate;

import com.app.model.Record;
import com.app.model.Role;
import com.app.repository.RecordRepository;

@Service
public class RecordService {

 private final RecordRepository repo;

 public RecordService(RecordRepository repo){
  this.repo = repo;
 }

 public Record create(Record record, Role role){

  if(role == Role.VIEWER){
   throw new RuntimeException("Viewer cannot create");
  }


  if(record.getDate() == null){
   record.setDate(LocalDate.now().toString());
  }


  if(record.getType() != null){
   record.setType(record.getType().toUpperCase());
  }

  return repo.save(record);
 }
 public Record update(Long id, Record updated){

  Record existing = repo.findById(id)
          .orElseThrow(() -> new RuntimeException("Record not found"));

  existing.setAmount(updated.getAmount());
  existing.setCategory(updated.getCategory());
  existing.setType(updated.getType());
  existing.setDescription(updated.getDescription());

  return repo.save(existing);
 }

 public List<Record> getAll(){
  return repo.findAll();
 }

 public List<Record> filterByCategory(String category){
  return repo.findByCategory(category);
 }
 public List<Record> filterByType(String type){
  return repo.findByType(type);
 }

 public void delete(Long id, Role role){
  if(role != Role.ADMIN){
   throw new RuntimeException("Only ADMIN can delete");
  }
  repo.deleteById(id);
 }
}