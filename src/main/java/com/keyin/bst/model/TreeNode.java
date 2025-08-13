package com.keyin.bst.model;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class TreeNode {
    private int value;
    private TreeNode left;
    private TreeNode right;

    public TreeNode(int value) {
        this.value = value;
        this.left = null;
        this.right = null;
    }
}
