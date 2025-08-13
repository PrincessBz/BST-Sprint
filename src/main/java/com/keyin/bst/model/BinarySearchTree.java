package com.keyin.bst.model;

import java.util.LinkedHashMap;
import java.util.Map;

public class BinarySearchTree {
    private TreeNode root;

    public void insert(int value) {
        root = insertRec(root, value);
    }
    private TreeNode insertRec(TreeNode node, int value) {
        if (node == null) {
            return new TreeNode(value);
        }
        if (value < node.getValue()) {
            node.setLeft(insertRec(node.getLeft(), value));
        } else if (value > node.getValue()) {
            node.setRight(insertRec(node.getRight(), value));
        }
        return node;
    }

    public TreeNode getRoot() {
    return root;
    }

    public void setRoot(TreeNode root) {
        this.root = root;
    }

    public Map<String,Object> toMap(TreeNode node) {
        if (node == null) {
            return null;
        }

        Map<String,Object> map = new LinkedHashMap<>();
        map.put("value", node.getValue());
        map.put("left", toMap(node.getLeft()));
        map.put("right", toMap(node.getRight()));
        return map;
    }

}
