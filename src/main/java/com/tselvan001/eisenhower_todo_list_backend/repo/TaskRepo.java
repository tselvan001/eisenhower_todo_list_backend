package com.tselvan001.eisenhower_todo_list_backend.repo;

import com.tselvan001.eisenhower_todo_list_backend.model.*;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface TaskRepo extends JpaRepository<Task, Long> {
	List<Task> findByQuadrantOrderByCompletedAscIdAsc(Quadrant q);
}
