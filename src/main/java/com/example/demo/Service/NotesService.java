package com.example.demo.Service;

import java.util.List;

import com.example.demo.entities.Notes;
import com.example.demo.entities.User;

public interface NotesService {
	public Notes createNote(Notes note);
	public Notes updaNotes(Long id, Notes note);
	public List<Notes> getNotesByUser(Long userId);
	public void delNotes(Long id);
}
