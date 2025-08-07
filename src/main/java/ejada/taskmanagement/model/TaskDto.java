package ejada.taskmanagement.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.time.LocalDate;

@Data
public class TaskDto {
    private String title;
    private String description;
    private String status;
    private String priority;
    @JsonProperty(value = "due_date")
    private LocalDate dueDate;
}
