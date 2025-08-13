package com.keyin.bst;


import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.keyin.bst.model.TreeRecord;
import com.keyin.bst.repository.TreeRecordRepository;
import com.keyin.bst.service.TreeService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class TreeServiceTest {

    @Mock
    private TreeRecordRepository mockRepository; // The dependency we are mocking

    private final ObjectMapper realMapper = new ObjectMapper(); // A real dependency we will use

    private TreeService treeService; // The class we are testing

    @BeforeEach
    void setUp() {

        treeService = new TreeService(mockRepository, realMapper);
    }

    @Test
    void testBuildAndSaveTree() throws JsonProcessingException {
        // Arrange
        List<Integer> numbers = List.of(50, 30, 70);
        when(mockRepository.save(any(TreeRecord.class))).thenAnswer(invocation -> invocation.getArgument(0));

        // Act
        String resultJson = treeService.buildAndSaveTree(numbers);

        // Assert
        assertNotNull(resultJson);
        assertTrue(resultJson.contains("\"value\" : 50"));
        assertTrue(resultJson.contains("\"left\""));
        assertTrue(resultJson.contains("\"right\""));


        verify(mockRepository).save(any(TreeRecord.class));
    }
}