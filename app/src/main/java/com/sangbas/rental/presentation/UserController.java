package com.sangbas.rental.presentation;

import java.util.Scanner;

import com.sangbas.rental.domain.application.UserUseCase;
import com.sangbas.rental.domain.entity.Constant;
import com.sangbas.rental.domain.entity.User;
import com.sangbas.rental.util.Config;

public class UserController {
    private final UserUseCase userUseCase;
    private final Scanner scanner;

    public UserController(UserUseCase userUseCase, Scanner scanner) {
        this.userUseCase = userUseCase;
        this.scanner = scanner;
    }

    public String inputUser() {
        String AppName = Config.get("app.name");
        System.out.println("=== Sistem Manajemen Pelanggan " + AppName + " ===");
        System.out.print("Masukkan nama pelanggan baru: ");
        String name = scanner.nextLine();
        if (name.equals(Constant.EXIT_COMMAND)) return Constant.EXIT_COMMAND;

        try {
            User createdUser = userUseCase.createUser(name);
            System.out.println("\n[SUKSES] Pelanggan berhasil ditambahkan!");
            System.out.println("ID   : " + createdUser.getId());
            System.out.println("Nama : " + createdUser.getName());
        } catch (IllegalArgumentException e) {
            System.out.println("\n[GAGAL] " + e.getMessage());
        }

        return "";
    }

    public void viewUser() {
        System.out.print("Masukkan ID pengguna: ");
        String id = scanner.nextLine().trim();
        if (id.isEmpty()) {
            System.out.println("ID tidak boleh kosong.");
            return;
        }

        try {
            User user = userUseCase.findUserById(id);
            if (user == null) {
                System.out.println("Pengguna dengan ID tersebut tidak ditemukan.");
            } else {
                System.out.println("\n=== Detail Pengguna ===");
                System.out.println("ID   : " + user.getId());
                System.out.println("Nama : " + user.getName());
            }
        } catch (IllegalArgumentException e) {
            System.out.println("[GAGAL] " + e.getMessage());
        }
    }
}
