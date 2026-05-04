package com.rakesh.taskmanagement.repository;

import com.rakesh.taskmanagement.model.Task;
import com.rakesh.taskmanagement.model.TaskPriority;
import com.rakesh.taskmanagement.model.TaskStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface TaskRepository extends JpaRepository<Task, Long> {

    List<Task> findByStatus(TaskStatus status);

    List<Task> findByPriority(TaskPriority priority);

    List<Task> findByAssignedTo(String assignedTo);

    List<Task> findByStatusAndPriority(TaskStatus status, TaskPriority priority);

    @Query("SELECT t FROM Task t WHERE t.title LIKE %:keyword% OR t.description LIKE %:keyword%")
    List<Task> searchByKeyword(String keyword);
}
