package ejada.taskmanagement.controller;

import ejada.taskmanagement.model.Task;
import ejada.taskmanagement.model.TaskDto;
import ejada.taskmanagement.model.User;
import ejada.taskmanagement.model.UserRepository;
import ejada.taskmanagement.service.JwtService;
import ejada.taskmanagement.service.TaskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.skyscreamer.jsonassert.JSONAssert;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.test.context.support.WithUserDetails;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.RequestBuilder;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

@ExtendWith(SpringExtension.class)
//@ContextConfiguration(classes = {SecurityConfig.class, ApplicationConfiguration.class,
//        SecurityConfiguration.class, JwtAuthenticationFilter.class})
@WebMvcTest(value = TaskController.class)
@WebAppConfiguration
public class TaskControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private TaskService taskService;

    @MockBean
    private UserRepository userRepository;

    @MockBean
    private JwtService jwtService;
    @MockBean
    private UserDetails userDetails;
    @MockBean
    User user;

    String mockTask = "{\"title\":\"Task1\",\"description\":\"task description\",\"status\":\"todo\",\"priority\":\"high\",\"due_date\":\"2025-08-07\"}";
    TaskDto taskDto = new TaskDto();

    @BeforeEach
    public void setup() {
        taskDto.setTitle("Task1");
        taskDto.setDescription("Task description");
        taskDto.setStatus(Task.Status.todo.name());
        taskDto.setPriority(Task.Priority.high.name());
        taskDto.setDueDate(LocalDate.now());
        when(userRepository.findByEmail(anyString())).thenReturn(Optional.of(new User()));
        when(jwtService.extractUsername(anyString())).thenReturn("Joe.Doe@email.com");
        when(jwtService.isTokenValid(anyString(), any())).thenReturn(true);
    }

    @Test
    @WithUserDetails
    public void getAllTasks() throws Exception {

        when(taskService.getAllTasks()).thenReturn(List.of(taskDto));
        RequestBuilder requestBuilder = MockMvcRequestBuilders.get(
                "/tasks").header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJKb2UuRG9lQGVtYWlsLmNvbSIsImlhdCI6MTcyMTI4OTM0MSwiZXhwIjoxNzIxMjkyOTQxfQ.NtrGT5tbup_zSFW6U_2DR0sQzP_lO_oPefykjurRrbc").accept(
                MediaType.APPLICATION_JSON_VALUE);

        MvcResult result = mockMvc.perform(requestBuilder).andReturn();

        System.out.println(result.getResponse());

        JSONAssert.assertEquals("[" + mockTask + "]", result.getResponse()
                .getContentAsString(), false);
    }


    @Test
    @WithUserDetails
    public void searchTaskByTitle() throws Exception {

        when(taskService.searchTaskByTitle(anyString())).thenReturn(List.of(taskDto));
        RequestBuilder requestBuilder = MockMvcRequestBuilders.get(
                "/task/search/Task").header("Authorization", "Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiJKb2UuRG9lQGVtYWlsLmNvbSIsImlhdCI6MTcyMTI4OTM0MSwiZXhwIjoxNzIxMjkyOTQxfQ.NtrGT5tbup_zSFW6U_2DR0sQzP_lO_oPefykjurRrbc").accept(
                MediaType.APPLICATION_JSON_VALUE);

        MvcResult result = mockMvc.perform(requestBuilder).andReturn();

        System.out.println(result.getResponse());

        JSONAssert.assertEquals("[" + mockTask + "]", result.getResponse()
                .getContentAsString(), false);
    }
}
