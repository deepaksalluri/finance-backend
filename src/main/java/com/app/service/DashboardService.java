
package com.app.service;

import org.springframework.stereotype.Service;
import java.util.*;
import com.app.model.Record;


@Service
public class DashboardService {

 private final RecordService recordService;

 public DashboardService(RecordService recordService) {
  this.recordService = recordService;
 }

 public Map<String, Object> summary() {
  List<Record> records = recordService.getAll();

  double income = 0, expense = 0;
  Map<String, Double> categoryTotals = new HashMap<>();

  for(Record r : records){

   if("CREDIT".equalsIgnoreCase(r.getType())) {
    income += r.getAmount();
   } else if("DEBIT".equalsIgnoreCase(r.getType())) {
    expense += r.getAmount();
   }

   String category = r.getCategory().toLowerCase();

   categoryTotals.put(
           category,
           categoryTotals.getOrDefault(category, 0.0) + r.getAmount()
   );
  }

  Map<String, Object> res = new HashMap<>();
  res.put("income", income);
  res.put("expense", expense);
  res.put("balance", income - expense); //
  res.put("categoryTotals", categoryTotals);

  return res;
 }
}
