//package com.employeeapi.controller;
//
//import com.employeeapi.entity.EmployeeEntity;
//import com.employeeapi.entity.UserEntity;
//import com.employeeapi.service.UserServiceImpl;
//import com.fasterxml.jackson.databind.ObjectMapper;
//import org.junit.jupiter.api.Test;
//import org.mockito.Mockito;
//
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
//import org.springframework.boot.test.mock.mockito.MockBean;
//import org.springframework.http.MediaType;
//
//import org.springframework.test.web.servlet.MockMvc;
//
//import java.util.Arrays;
//import java.util.List;
//
//import static org.mockito.ArgumentMatchers.any;
//import static org.mockito.ArgumentMatchers.eq;
//
//import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
//
//import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;
//
//@WebMvcTest(EmployeeController.class)
//public class UserControllerTest {
//
//    @Autowired
//    private MockMvc mockMvc;
//
//    @MockBean
//    private UserServiceImpl userService;
//
//    @Autowired
//    private ObjectMapper objectMapper;
//
//    // CREATE USER TEST
//    @Test
//    void testSaveUser() throws Exception {
//
//        UserEntity user = new UserEntity();
//        user.setId(1L);
//        user.setName("Praveen");
//
//        Mockito.when(userService.saveUser(any(UserEntity.class)))
//                .thenReturn(user);
//
//        mockMvc.perform(post("/api/users")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(user)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("Praveen"));
//    }
//
//    // GET ALL USERS TEST
//    @Test
//    void testGetAllUsers() throws Exception {
//
//        EmployeeEntity user1 = new EmployeeEntity();
//        user1.setId(1L);
//        user1.setName("Praveen");
//
//        EmployeeEntity user2 = new EmployeeEntity();
//        user2.setId(2L);
//        user2.setName("Rahul");
//
//        List<EmployeeEntity> users = Arrays.asList(user1, user2);
//
//        Mockito.when(userService.getAllUsers())
//                .thenReturn(users);
//
//        mockMvc.perform(get("/api/users"))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.size()").value(2));
//    }
//
//    // UPDATE USER TEST
//    @Test
//    void testUpdateUser() throws Exception {
//
//        EmployeeEntity user = new EmployeeEntity();
//        user.setId(1L);
//        user.setName("Updated User");
//
//        Mockito.when(userService.updateUser(any(EmployeeEntity.class)))
//                .thenReturn(user);
//
//        mockMvc.perform(put("/api/users")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(user)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("Updated User"));
//    }
//
//    // PATCH USER TEST
//    @Test
//    void testPatchUser() throws Exception {
//
//        EmployeeEntity user = new EmployeeEntity();
//        user.setId(1L);
//        user.setName("Patched User");
//
//        Mockito.when(userService.patchUser(eq(1L), any(EmployeeEntity.class)))
//                .thenReturn(user);
//
//        mockMvc.perform(patch("/api/users/1")
//                .contentType(MediaType.APPLICATION_JSON)
//                .content(objectMapper.writeValueAsString(user)))
//                .andExpect(status().isOk())
//                .andExpect(jsonPath("$.name").value("Patched User"));
//    }
//
//    // DELETE USER TEST
//    @Test
//    void testDeleteUser() throws Exception {
//
//        mockMvc.perform(delete("/api/users/1"))
//                .andExpect(status().isOk())
//                .andExpect(content().string("User deleted successfully"));
//    }
//}