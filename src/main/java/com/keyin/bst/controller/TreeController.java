package com.keyin.bst.controller;

import com.keyin.bst.model.TreeRecord;
import com.keyin.bst.service.TreeService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import java.util.Arrays;
import java.util.List;


@Controller
public class TreeController {
    private final TreeService service;

    public TreeController(TreeService service) {
        this.service = service;
    }

    @GetMapping("/enter-numbers")
    public String showForm() {
        return "enter-numbers";
    }

    @PostMapping("/process-numbers")
    @ResponseBody
    public ResponseEntity<String> processNumbers(@RequestParam("numbers") String numbers) {
        try {
            List<Integer> numList = Arrays.stream(numbers.split(","))
                .map(String::trim)
                .filter(s -> !s.isEmpty())
                .map(Integer::parseInt)
                    .toList();

            if (numList.isEmpty()) {
                return ResponseEntity.badRequest().body("Please enter at least one number.");
        }
            String jsonTree = service.buildAndSaveTree(numList);
            return ResponseEntity.ok(jsonTree);
        } catch (NumberFormatException e) {
            return ResponseEntity.badRequest().body("Invalid input. Please enter a comma-separated list of integers.");
        } catch (Exception e) {
            return ResponseEntity.status(500).body("An error occurred while processing the numbers: " + e.getMessage());
        }
    }
    @GetMapping("/previous-trees")
    public String showPreviousTrees(Model model) {
        List<TreeRecord> trees = service.getAllRecords();
        model.addAttribute("records", trees);
        return "previous-trees";
    }
}
