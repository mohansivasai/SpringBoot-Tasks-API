package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Task;
import com.example.demo.model.TaskComment;
import com.example.demo.model.User;

/**
 * Repository interface for TaskComment entity operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Repository
public interface ITaskCommentRepository extends JpaRepository<TaskComment, Long> {
    
    /**
     * Find comments by task
     */
    List<TaskComment> findByTask(Task task);
    
    /**
     * Find comments by task UUID
     */
    @Query("SELECT tc FROM TaskComment tc WHERE tc.task.uuid = :taskUuid ORDER BY tc.createdAt DESC")
    List<TaskComment> findByTaskUuid(@Param("taskUuid") String taskUuid);
    
    /**
     * Find comments by user
     */
    List<TaskComment> findByUser(User user);
    
    /**
     * Find comments by user UUID
     */
    @Query("SELECT tc FROM TaskComment tc WHERE tc.user.uuid = :userUuid ORDER BY tc.createdAt DESC")
    List<TaskComment> findByUserUuid(@Param("userUuid") String userUuid);
    
    /**
     * Find comments by task and user
     */
    List<TaskComment> findByTaskAndUser(Task task, User user);
    
    /**
     * Find comments by task UUID and user UUID
     */
    @Query("SELECT tc FROM TaskComment tc WHERE tc.task.uuid = :taskUuid AND tc.user.uuid = :userUuid ORDER BY tc.createdAt DESC")
    List<TaskComment> findByTaskUuidAndUserUuid(@Param("taskUuid") String taskUuid, @Param("userUuid") String userUuid);
    
    /**
     * Find recent comments
     */
    @Query("SELECT tc FROM TaskComment tc ORDER BY tc.createdAt DESC")
    List<TaskComment> findRecentComments();
    
    /**
     * Count comments by task
     */
    @Query("SELECT COUNT(tc) FROM TaskComment tc WHERE tc.task.uuid = :taskUuid")
    long countByTaskUuid(@Param("taskUuid") String taskUuid);
    
    /**
     * Count comments by user
     */
    @Query("SELECT COUNT(tc) FROM TaskComment tc WHERE tc.user.uuid = :userUuid")
    long countByUserUuid(@Param("userUuid") String userUuid);
    
    /**
     * Find comments containing text
     */
    @Query("SELECT tc FROM TaskComment tc WHERE tc.content LIKE %:text% ORDER BY tc.createdAt DESC")
    List<TaskComment> findByContentContaining(@Param("text") String text);
}
