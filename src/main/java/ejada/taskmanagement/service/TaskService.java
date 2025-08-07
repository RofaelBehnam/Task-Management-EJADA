package ejada.taskmanagement.service;

import ejada.taskmanagement.mapper.TaskMapper;
import ejada.taskmanagement.model.Task;
import ejada.taskmanagement.model.TaskDto;
import ejada.taskmanagement.model.TaskRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class TaskService {
    @Autowired
    private TaskRepository repository;

    @Autowired
    private TaskMapper taskMapper;

    public void createTask(TaskDto taskDto) {
        Task task = taskMapper.toEntity(taskDto);
        if(!repository.exists(Example.of(task))) {
            repository.save(task);
        }
    }

    public List<TaskDto> getAllTasks() {
        List<Task> tasks = repository.findAll();
        List<TaskDto> taskDtos = new ArrayList<>();
        tasks.forEach(task -> taskDtos.add(taskMapper.toDto(task)));
        return taskDtos;
    }

    public TaskDto getTaskById(Long id) {
        Optional<Task> task = repository.findById(id);
        return taskMapper.toDto(task.orElseThrow());
    }

    public void updateTask(Long id, TaskDto taskDto) {
        Optional<Task> task = repository.findById(id);
        TaskDto taskDto1 = taskMapper.toDto(task.orElseThrow());
        taskDto1.setTitle(taskDto.getTitle());
        taskDto1.setStatus(taskDto.getStatus());
        taskDto1.setPriority(taskDto.getPriority());
        taskDto1.setDueDate(taskDto.getDueDate());
        repository.save(taskMapper.toEntity(taskDto1));
    }

    public void deleteTaskById(Long id) {
        repository.delete(repository.findById(id).orElseThrow());
    }

    public List<TaskDto> searchTaskByTitle(String title) {
        List<Task> tasks = repository.findByTitleContaining(title);
        return tasks.stream().map(t -> taskMapper.toDto(t)).collect(Collectors.toList());
    }


    public List<TaskDto> filterTasks(String status, String priority, LocalDate dueDate) {
        List<Task> tasks = repository.getTaskByStatusAndPriorityAndDueDate(Task.Status.valueOf(status), Task.Priority.valueOf(priority), dueDate);
        return tasks.stream().map(t -> taskMapper.toDto(t)).collect(Collectors.toList());
    }
}
