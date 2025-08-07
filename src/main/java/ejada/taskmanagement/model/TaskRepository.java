package ejada.taskmanagement.model;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {
    List<Task> findByTitleContaining(String title);

    @Query("""
            SELECT t FROM Task t
            WHERE t.status = :status AND t.priority = :priority AND t.dueDate = :dueDate
            """)
    List<Task> getTaskByStatusAndPriorityAndDueDate (@Param("status") Task.Status status,
                                                     @Param("priority") Task.Priority priority,
                                                     @Param("dueDate")LocalDate dueDate);
}
