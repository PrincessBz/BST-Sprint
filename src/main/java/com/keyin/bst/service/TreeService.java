package com.keyin.bst.service;

import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.keyin.bst.model.BinarySearchTree;
import com.keyin.bst.model.TreeNode;
import com.keyin.bst.model.TreeRecord;
import com.keyin.bst.repository.TreeRecordRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class TreeService {

    private final TreeRecordRepository repository;
    private final ObjectMapper mapper;

    public TreeService(TreeRecordRepository repository, ObjectMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    @Transactional
    public String buildAndSaveTree(List<Integer> numbers) throws JsonProcessingException {
        List<Integer> sortedUniqueNumbers = numbers.stream()
                .distinct()
                .sorted()
                .collect(Collectors.toList());

        BinarySearchTree bst = new BinarySearchTree();
        bst.setRoot(buildBalancedTreeRecursive(sortedUniqueNumbers, 0, sortedUniqueNumbers.size() - 1));


        String jsonTree = mapper.writerWithDefaultPrettyPrinter().writeValueAsString(bst.toMap(bst.getRoot()));

        TreeRecord record = new TreeRecord();
        record.setInputNumbers(numbers.toString());
        record.setTreeJson(jsonTree);
        repository.save(record);

        return jsonTree;
    }

    /**
     * Recursively builds a balanced binary search tree from a sorted list of unique integers.
     *
     * @param numbers The sorted list of unique integers.
     * @param start   The starting index of the sub-list to consider.
     * @param end     The ending index of the sub-list to consider.
     * @return The root node of the balanced binary search tree.
     */
    private TreeNode buildBalancedTreeRecursive(List<Integer> numbers, int start, int end) {
        if (start > end) {
            return null;
        }

        int mid = start + (end - start) / 2;

        // Create a new TreeNode with the middle element.
        TreeNode node = new TreeNode(numbers.get(mid));

        // Recursively build the left subtree from the left half of the list.
        node.setLeft(buildBalancedTreeRecursive(numbers, start, mid - 1));

        // Recursively build the right subtree from the right half of the list.
        node.setRight(buildBalancedTreeRecursive(numbers, mid + 1, end));

        return node;
    }


    @Transactional(readOnly = true)
    public List<TreeRecord> getAllRecords() {
        return repository.findAll();
    }
}
