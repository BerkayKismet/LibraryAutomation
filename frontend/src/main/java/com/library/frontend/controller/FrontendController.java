package com.library.frontend.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class FrontendController {

    // Ana sayfa yönlendirmesi
    @GetMapping("/")
    public String index() {
        return "redirect:/login";
    }

    // Kullanıcı işlemleri sayfaları
    @GetMapping("/login")
    public String login() {
        return "login.html";
    }

    @GetMapping("/register")
    public String register() {
        return "register.html";
    }

    @GetMapping("/profile")
    public String profile() {
        return "profile.html";
    }

    // Kitap işlemleri sayfaları
    @GetMapping("/books")
    public String books() {
        return "books.html";
    }

    @GetMapping("/books/add")
    public String addBook() {
        return "add-book.html";
    }

    @GetMapping("/books/edit/{id}")
    public String editBook() {
        return "edit-book.html";
    }

    // Ödünç işlemleri sayfaları
    @GetMapping("/loans")
    public String loans() {
        return "loans.html";
    }

    @GetMapping("/loans/new")
    public String newLoan() {
        return "new-loan.html";
    }

    // Bildirim sayfaları
    @GetMapping("/notifications")
    public String notifications() {
        return "notifications.html";
    }

    @GetMapping("/notifications/{id}")
    public String notificationDetail() {
        return "notification-detail.html";
    }

    // Hata sayfaları
    @GetMapping("/error")
    public String error() {
        return "error.html";
    }

    @GetMapping("/access-denied")
    public String accessDenied() {
        return "access-denied.html";
    }
} 