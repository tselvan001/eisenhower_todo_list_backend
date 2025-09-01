package com.tselvan001.eisenhower_todo_list_backend.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDateTime;

@Entity
public class Task
{
	@Id @GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;

	@Column(nullable = false, length = 256)
	private String title;

	@Enumerated(EnumType.STRING) @Column(nullable = false)
	private Quadrant quadrant = Quadrant.DO_NOW;

	@Column(nullable = false)
	private boolean completed = false;

	public boolean isCompleted()
	{
		return completed;
	}

	public void setCompleted(boolean completed)
	{
		this.completed = completed;
	}

	public Long getId()
	{
		return id;
	}

	public void setId(Long id)
	{
		this.id = id;
	}

	public String getTitle()
	{
		return title;
	}

	public void setTitle(String title)
	{
		this.title = title;
	}

	public Quadrant getQuadrant()
	{
		return quadrant;
	}

	public void setQuadrant(Quadrant quadrant)
	{
		this.quadrant = quadrant;
	}

}
