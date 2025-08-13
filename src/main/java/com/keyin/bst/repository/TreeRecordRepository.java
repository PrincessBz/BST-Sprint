package com.keyin.bst.repository;

import com.keyin.bst.model.TreeRecord;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface TreeRecordRepository extends JpaRepository<TreeRecord, Long> {
    // This interface will automatically provide CRUD operations for TreeRecord entities
}
