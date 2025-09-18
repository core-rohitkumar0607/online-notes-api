package com.example.demo.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.demo.entities.Notes;
import com.example.demo.entities.User;
import com.example.demo.repositories.NotesRepository;
import com.example.exception.ResourceNotFoundException;

@Service
public class NotesServices_impl implements NotesService {
	@Autowired
	private NotesRepository notesRepository;
	
	@Override
	public Notes createNote(Notes note) {
		
		return notesRepository.save(note);
	}
	
	@Override
	public Notes updaNotes(Long id, Notes note) {
		Notes ne=notesRepository.findById(id)
				.orElseThrow (() -> new ResourceNotFoundException("Note Not Found by id !" + id)); 
		   ne.setTitle(note.getTitle());
	        ne.setContent(note.getContent());
	        return notesRepository.save(ne);
	    }
	
    @Override
    public void delNotes(Long id) {
        Notes note = notesRepository.findById(id)
            .orElseThrow(() -> new ResourceNotFoundException("Note not found with id " + id));
        notesRepository.delete(note);
    }

//    @Override
//    public List<Notes> getNotesByUserNotes(Long userId) {
//        return notesRepository.findByUser(userId);
//    }
    @Override
    public List<Notes> getNotesByUser(Long userId) {
   
    	return notesRepository.findByUser_Id(userId);
    }
}
