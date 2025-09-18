package com.example.demo.controllers;
	
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.demo.Service.NotesService;
import com.example.demo.entities.Notes;

@RestController
@RequestMapping("/notes")
public class NotesController {

    @Autowired
    private NotesService notesService;

    @PostMapping
    public Notes createNote(@RequestBody Notes note){
        return notesService.createNote(note);
    }

    @PutMapping("/{id}")
    public Notes updateNote(@PathVariable Long id, @RequestBody Notes note){
        return notesService.updaNotes(id, note);
    }

    @DeleteMapping("/{id}")
    public String deleteNote(@PathVariable Long id){
        notesService.delNotes(id);
        return "Note deleted successfully";
    }

    @GetMapping("/user/{userId}")
    public List<Notes> getNotesByUser(@PathVariable Long userId){
        return notesService.getNotesByUser(userId);
    }
}
