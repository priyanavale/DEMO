package com.example.demo.main;

import com.example.demo.model.Note;
import com.example.demo.service.NoteService;

// public class MainApp {

//     public static void main(String[] args) {

//         NoteService service = new NoteService();

//         Note note = new Note();
//         note.setNoteId(1);
//         note.setTitle("First Note");
//         note.setContent("This is my first note");
//         note.setFolderId(1);
//         note.setPinned(true);

//         service.createNote(note);
//     }
// }

import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        NoteService service = new NoteService();

        while (true) {

            System.out.println("\n===== NOTES APPLICATION =====");
            System.out.println("1. Create Note");
            System.out.println("2. Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {

                case 1:
                    Note note = new Note();

                    System.out.print("Enter Note ID: ");
                    note.setNoteId(sc.nextInt());
                    sc.nextLine();

                    System.out.print("Enter Title: ");
                    note.setTitle(sc.nextLine());

                    System.out.print("Enter Content: ");
                    note.setContent(sc.nextLine());

                    System.out.print("Enter Folder ID: ");
                    note.setFolderId(sc.nextInt());

                    System.out.print("Is Pinned? (true/false): ");
                    note.setPinned(sc.nextBoolean());

                    service.createNote(note);
                    break;

                case 2:1
                    System.out.println("Exiting...");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}