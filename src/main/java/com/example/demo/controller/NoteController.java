// package com.example.demo.controller;

// import com.example.demo.service.NoteService;
// import org.springframework.beans.factory.annotation.Autowired;
// import org.springframework.stereotype.Controller;
// import org.springframework.ui.Model;
// import org.springframework.web.bind.annotation.*;

// @Controller
// public class NoteController {

//     @Autowired
//     private NoteService noteService;

//     @GetMapping("/")
//     public String home(Model model) {
//         model.addAttribute("notes", noteService.getAllNotes());
//         return "index";
//     }

//     @PostMapping("/add")
//     public String addNote(@RequestParam String title,
//                           @RequestParam String content) {
//         noteService.addNote(title, content);
//         return "redirect:/";
//     }

//     @GetMapping("/delete/{id}")
//     public String deleteNote(@PathVariable int id) {
//         noteService.deleteNote(id);
//         return "redirect:/";
//     }
// }