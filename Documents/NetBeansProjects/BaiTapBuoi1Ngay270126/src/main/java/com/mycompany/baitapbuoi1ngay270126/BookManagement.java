package com.mycompany.baitapbuoi1ngay270126;

import java.util.*;
import java.util.stream.Collectors;

public class BookManagement {
    public static void main(String[] args) {
        List<Book> listBook = new ArrayList<>();
        Scanner sc = new Scanner(System.in);
        int choice = -1;

        String menu = """
                \n========== QUAN LY SACH ==========
                1. Them 1 cuon sach
                2. Xoa 1 cuon sach theo ID
                3. Thay đoi thong tin sach theo ID
                4. Xuat thong tin tat ca sach
                5. Tim sach co tua de chua 'Lap trinh'
                6. Lay toi da K cuon sach co gia <= P
                7. Tim sach theo danh sach tac gia
                0. Thoat
                ==================================
                Chon chuc nang:\s""";

        do {
            System.out.print(menu);
            try {
                choice = Integer.parseInt(sc.nextLine());
            } catch (NumberFormatException e) {
                System.out.println("Vui long nhap so tu 0-7!");
                continue;
            }

            switch (choice) {
                case 1 -> {
                    Book b = new Book();
                    b.input();
                    listBook.add(b);
                    System.out.println("Them thanh cong!");
                }
                case 2 -> {
                    System.out.print("Nhap ma sach can xoa: ");
                    int id = Integer.parseInt(sc.nextLine());
                    boolean removed = listBook.removeIf(b -> b.getId() == id);
                    System.out.println(removed ? "Da xoa thanh cong." : "Khong tim thay ID.");
                }
                case 3 -> {
                    System.out.print("Nhap ma sach can sua: ");
                    int id = Integer.parseInt(sc.nextLine());
                    listBook.stream()
                            .filter(b -> b.getId() == id)
                            .findFirst()
                            .ifPresentOrElse(
                                b -> { b.input(); System.out.println("Cap nhat thanh cong!"); },
                                () -> System.out.println("Khong tim thay ma sach!")
                            );
                }
                case 4 -> {
                    System.out.println("\nDANH SACH SACH HIEN CO:");
                    listBook.forEach(Book::output); 
                }
                case 5 -> {
                    System.out.println("\nKET QUA TIM KIEM ('Lap trinh'):");
                    listBook.stream()
                            .filter(b -> b.getTitle().toLowerCase().contains("lập trình"))
                            .forEach(Book::output);
                }
                case 6 -> {
                    System.out.print("Nhap gia P toi đa: ");
                    double p = Double.parseDouble(sc.nextLine());
                    System.out.print("Nhap so luong K toi đa: ");
                    int k = Integer.parseInt(sc.nextLine());
                    listBook.stream()
                            .filter(b -> b.getPrice() <= p)
                            .limit(k) 
                            .forEach(Book::output);
                }
                case 7 -> {
                    System.out.print("Nhap ten cac tac gia (cach nhau bang dau phay): ");
                    String input = sc.nextLine();
                    Set<String> targetAuthors = Arrays.stream(input.split(","))
                                                      .map(String::trim)
                                                      .collect(Collectors.toSet());
                    listBook.stream()
                            .filter(b -> targetAuthors.contains(b.getAuthor()))
                            .forEach(Book::output);
                }
                case 0 -> System.out.println("Đa thoat chuong trinh.");
                default -> System.out.println("Lua chon khong hop le!");
            }
        } while (choice != 0);
    }
}