package ejada.taskmanagement.mapper;

import ejada.taskmanagement.model.Task;
import ejada.taskmanagement.model.TaskDto;
import ejada.taskmanagement.model.User;
import ejada.taskmanagement.model.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;

@Component
public class TaskMapper {
    @Autowired
    UserRepository userRepository;

    public TaskDto toDto(Task task) {
        TaskDto taskDto = new TaskDto();
        taskDto.setTitle(task.getTitle());
        taskDto.setDescription(task.getDescription());
        taskDto.setStatus(task.getStatus().name());
        taskDto.setPriority(task.getPriority().name());
        taskDto.setDueDate(task.getDueDate());
        return taskDto;
    }

    public Task toEntity(TaskDto taskDto) {
        Task task = new Task();
        task.setTitle(taskDto.getTitle());
        task.setDescription(taskDto.getDescription());
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        task.setCreatedBy(userRepository.findByEmail(user.getEmail()).get());
        task.setStatus(Task.Status.valueOf(taskDto.getStatus()));
        task.setPriority(Task.Priority.valueOf(taskDto.getPriority()));
        task.setDueDate(taskDto.getDueDate());
        return task;
    }
}
