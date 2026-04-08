// package dao;

// public class NoteDAO {
    
// }
package com.example.demo.dao;

import com.example.demo.model.Note;
import com.example.demo.util.DBConnection;

import java.sql.Connection;
import java.sql.PreparedStatement;

public class NoteDAO {

    public void createNote(Note note) {

        try {
            Connection con = DBConnection.getConnection();

            String sql = "INSERT INTO NOTES (note_id, title, content, folder_id, is_pinned, created_at) VALUES (?, ?, ?, ?, ?, SYSDATE)";

            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, note.getNoteId());
            ps.setString(2, note.getTitle());
            ps.setString(3, note.getContent());
            ps.setInt(4, note.getFolderId());
            ps.setBoolean(5, note.isPinned());

            ps.executeUpdate();

            System.out.println("✅ Note inserted successfully");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}