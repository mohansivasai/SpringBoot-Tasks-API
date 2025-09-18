package com.example.demo.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.example.demo.model.Task;
import com.example.demo.model.TaskAttachment;
import com.example.demo.model.User;

/**
 * Repository interface for TaskAttachment entity operations.
 * 
 * @author Mohan Siva Sai T
 * @version 1.0
 * @since 2024
 */
@Repository
public interface ITaskAttachmentRepository extends JpaRepository<TaskAttachment, Long> {
    
    /**
     * Find attachments by task
     */
    List<TaskAttachment> findByTask(Task task);
    
    /**
     * Find attachments by task UUID
     */
    @Query("SELECT ta FROM TaskAttachment ta WHERE ta.task.uuid = :taskUuid ORDER BY ta.uploadedAt DESC")
    List<TaskAttachment> findByTaskUuid(@Param("taskUuid") String taskUuid);
    
    /**
     * Find attachments by user
     */
    List<TaskAttachment> findByUploadedBy(User user);
    
    /**
     * Find attachments by user UUID
     */
    @Query("SELECT ta FROM TaskAttachment ta WHERE ta.uploadedBy.uuid = :userUuid ORDER BY ta.uploadedAt DESC")
    List<TaskAttachment> findByUserUuid(@Param("userUuid") String userUuid);
    
    /**
     * Find attachments by task and user
     */
    List<TaskAttachment> findByTaskAndUploadedBy(Task task, User user);
    
    /**
     * Find attachments by task UUID and user UUID
     */
    @Query("SELECT ta FROM TaskAttachment ta WHERE ta.task.uuid = :taskUuid AND ta.uploadedBy.uuid = :userUuid ORDER BY ta.uploadedAt DESC")
    List<TaskAttachment> findByTaskUuidAndUserUuid(@Param("taskUuid") String taskUuid, @Param("userUuid") String userUuid);
    
    /**
     * Find attachments by content type
     */
    List<TaskAttachment> findByContentType(String contentType);
    
    /**
     * Find attachments by file name
     */
    List<TaskAttachment> findByFileName(String fileName);
    
    /**
     * Find attachments by file name containing
     */
    @Query("SELECT ta FROM TaskAttachment ta WHERE ta.fileName LIKE %:fileName% ORDER BY ta.uploadedAt DESC")
    List<TaskAttachment> findByFileNameContaining(@Param("fileName") String fileName);
    
    /**
     * Find recent attachments
     */
    @Query("SELECT ta FROM TaskAttachment ta ORDER BY ta.uploadedAt DESC")
    List<TaskAttachment> findRecentAttachments();
    
    /**
     * Count attachments by task
     */
    @Query("SELECT COUNT(ta) FROM TaskAttachment ta WHERE ta.task.uuid = :taskUuid")
    long countByTaskUuid(@Param("taskUuid") String taskUuid);
    
    /**
     * Count attachments by user
     */
    @Query("SELECT COUNT(ta) FROM TaskAttachment ta WHERE ta.uploadedBy.uuid = :userUuid")
    long countByUserUuid(@Param("userUuid") String userUuid);
    
    /**
     * Find attachments by file size range
     */
    @Query("SELECT ta FROM TaskAttachment ta WHERE ta.fileSize BETWEEN :minSize AND :maxSize ORDER BY ta.uploadedAt DESC")
    List<TaskAttachment> findByFileSizeRange(@Param("minSize") Long minSize, @Param("maxSize") Long maxSize);
    
    /**
     * Find large attachments
     */
    @Query("SELECT ta FROM TaskAttachment ta WHERE ta.fileSize > :minSize ORDER BY ta.fileSize DESC")
    List<TaskAttachment> findLargeAttachments(@Param("minSize") Long minSize);
}
