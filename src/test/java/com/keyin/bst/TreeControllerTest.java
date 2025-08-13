package com.keyin.bst;


import com.keyin.bst.controller.TreeController;
import com.keyin.bst.service.TreeService;
import org.junit.jupiter.api.Test;

import org.mockito.Mock;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;


@WebMvcTest(TreeController.class)
public class TreeControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private TreeService treeService;

    @Test
    void testProcessNumbersSuccessfully() throws Exception {
        String expectedJson = "{\"value\":10,\"left\":null,\"right\":null}";
        when(treeService.buildAndSaveTree(anyList())).thenReturn(expectedJson);

        mockMvc.perform(post("/process-numbers")
                        .param("numbers", "10")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isOk())
                .andExpect(content().json(expectedJson));
    }

    @Test
    void testProcessNumbersWithInvalidInput() throws Exception {
        mockMvc.perform(post("/process-numbers")
                        .param("numbers", "10, twenty, 30")
                        .contentType(MediaType.APPLICATION_FORM_URLENCODED))
                .andExpect(status().isBadRequest())
                .andExpect(content().string("Invalid input. Please enter a comma-separated list of integers."));
    }
}