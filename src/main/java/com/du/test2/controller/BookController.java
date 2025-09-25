package com.du.test2.controller;

import com.du.test2.domain.Book;
import com.du.test2.domain.Comment;
import com.du.test2.service.BookService;
import com.du.test2.service.CommentService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@Controller
@RequiredArgsConstructor
public class BookController {

    private final BookService bookService;
    private final CommentService commentService;

    @GetMapping("/books")
    public String list(Model model) {
        List<Book> books = bookService.getAllBooks();
        model.addAttribute("books", books);
        return "books";
    }

    @GetMapping("/books/new")
    public String createForm() {
        return "form";
    }

    @PostMapping("/books")
    public String create(@RequestParam String title,
                         @RequestParam String author,
                         @RequestParam String genre) {
        Book book = new Book();
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        bookService.addBook(book);
        return "redirect:/books";
    }

    @GetMapping("/books/{id}")
    public String detail(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        model.addAttribute("comments", commentService.getCommentsByBookId(id));
        return "detail";
    }

    @PostMapping("/books/{id}/comments")
    public String addComment(@PathVariable Long id,
                             @RequestParam String writer,
                             @RequestParam String content) {
        Comment comment = new Comment();
        comment.setBookId(id);
        comment.setWriter(writer);
        comment.setContent(content);
        commentService.addComment(comment);
        return "redirect:/books/" + id;
    }

    @PostMapping("/books/{id}/comments/{id2}/delete")
    public String deleteComment(@PathVariable Long id,
                                @PathVariable Long id2) {
        commentService.deleteComment(id2);
        return "redirect:/books/" + id;
    }

    @GetMapping("/books/{id}/edit")
    public String editForm(@PathVariable Long id, Model model) {
        Book book = bookService.getBookById(id);
        model.addAttribute("book", book);
        return "form";
    }

    @PostMapping("/books/{id}/edit")
    public String update(@PathVariable Long id,
                         @RequestParam String title,
                         @RequestParam String author,
                         @RequestParam String genre) {
        Book book = new Book();
        book.setId(id);
        book.setTitle(title);
        book.setAuthor(author);
        book.setGenre(genre);
        bookService.updateBook(book);
        return "redirect:/books/" + id;
    }

    @PostMapping("/books/{id}/delete")
    public String delete(@PathVariable Long id) {
        bookService.deleteBook(id);
        return "redirect:/books";
    }
}
