package com.keyin.bst.model;

import lombok.Data;
import jakarta.persistence.*;

@Data
@Entity
public class TreeRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String inputNumbers;

    @Lob
    @Column(columnDefinition = "TEXT")
    private String treeJson;


}
