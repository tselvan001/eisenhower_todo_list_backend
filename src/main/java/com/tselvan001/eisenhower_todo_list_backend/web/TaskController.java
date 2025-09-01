package com.tselvan001.eisenhower_todo_list_backend.web;

import com.tselvan001.eisenhower_todo_list_backend.model.*;
import com.tselvan001.eisenhower_todo_list_backend.repo.TaskRepo;
import org.springframework.web.bind.annotation.*;
import java.util.*;

@RestController
@RequestMapping("/api/tasks")
@CrossOrigin(origins = "*") // dev only
public class TaskController {
	private final TaskRepo repo;
	public TaskController(TaskRepo repo){ this.repo = repo; }

	@GetMapping
	public List<Task> list(@RequestParam Quadrant quadrant){
		return repo.findByQuadrantOrderByCompletedAscIdAsc(quadrant);
	}

	@PostMapping
	public Task create(@RequestBody Task t){
		t.setId(null);
		if (t.getQuadrant()==null) t.setQuadrant(Quadrant.DO_NOW);
		t.setCompleted(false);
		return repo.save(t);
	}

	@PatchMapping("/{id}")
	public Task update(@PathVariable Long id, @RequestBody Map<String,Object> p){
		Task t = repo.findById(id).orElseThrow();
		if(p.containsKey("title")) t.setTitle((String)p.get("title"));
		if(p.containsKey("completed")) t.setCompleted((Boolean)p.get("completed"));
		if(p.containsKey("quadrant")) t.setQuadrant(Quadrant.valueOf((String)p.get("quadrant")));
		return repo.save(t);
	}

	@DeleteMapping("/{id}")
	public void delete(@PathVariable Long id){ repo.deleteById(id); }
}
