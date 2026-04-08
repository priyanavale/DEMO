package com.example.demo.service;

import com.example.demo.dao.NoteDAO;
import com.example.demo.model.Note;

public class NoteService {

    private NoteDAO noteDAO = new NoteDAO();

    public void createNote(Note note) {

        if (note.getTitle() == null || note.getTitle().isEmpty()) {
            System.out.println("❌ Title cannot be empty");
            return;
        }

        if (note.getContent() == null) {
            System.out.println("❌ Content cannot be null");
            return;
        }

        noteDAO.createNote(note);
    }
}