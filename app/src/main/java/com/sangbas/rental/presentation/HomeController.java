package com.sangbas.rental.presentation;

import java.util.Scanner;

import com.sangbas.rental.domain.application.UserUseCase;
import com.sangbas.rental.util.Config;

public class HomeController {
    private final Scanner scanner;
    private final UserController userController;

    public HomeController(UserUseCase userUseCase, Scanner scanner) {
        this.scanner = scanner;
        this.userController = new UserController(userUseCase, scanner);
    }

    public void start() {
        while (true) {
            showMenu();
            String choice = scanner.nextLine().trim();
            switch (choice) {
                case "1" -> userController.inputUser();
                case "2" -> userController.viewUser();
                case "3" -> {
                    System.out.println("Keluar. Terima kasih.");
                    return;
                }
                default -> System.out.println("Pilihan tidak valid. Gunakan 1, 2, atau 3.");
            }
        }
    }

    private void showMenu() {
        System.out.println("\n=== Menu Utama " + Config.get("app.name") + " ===");
        System.out.println("1. Input Pengguna");
        System.out.println("2. Lihat Pengguna");
        System.out.println("3. Keluar");
        System.out.print("Pilih opsi: ");
    }

}
