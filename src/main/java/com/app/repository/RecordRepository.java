
package com.app.repository;
import org.springframework.data.jpa.repository.JpaRepository;
import com.app.model.Record;
import java.util.List;

public interface RecordRepository extends JpaRepository<Record, Long> {
 List<Record> findByCategory(String category);
 List<Record> findByType(String type);
}
