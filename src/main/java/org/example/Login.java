package org.example;

import java.util.*;

public class Login {
    static Scanner scan = new Scanner(System.in);

    public static void startWindow() {
        System.out.println("1. Вход в систему");
        System.out.println("2. Регистрация в системе");
        System.out.println("3. Выход");
        int typeLogin = scan.nextInt();

        System.out.print("\033[H\033[2J");
        System.out.flush();

        int stop = 0;
        while (stop == 0) {
            switch (typeLogin) {
                case 1:
                    loginWindow();
                    stop = 1;
                    break;
                case 2:
                    registerWindow();
                    stop = 1;
                    break;
                case 3:
                    stop = 1;
                    break;
                default:
                    System.out.println("Неверный пункт, попробуйте еще раз");
                    scan.nextLine();
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
            }
        }
    }
    public static void loginWindow() {
        System.out.println("Введите логин:");
        String login = scan.nextLine();

        System.out.println("Введите пароль:");
        String password = scan.nextLine();
    }
    public static void registerWindow() {
        System.out.println("Введите желаемый логин:");
        String login = scan.nextLine();

        int stop = 0;
        while (stop == 0) {
            System.out.println("Введите желаемый пароль:");
            String password = scan.nextLine();
            System.out.println("Повторите свой пароль:");
            String check_password = scan.nextLine();
            if (password == check_password) {
                stop = 1;
            }
            else {
                System.out.println("Пароли не совпадают, попробуйте еще раз");
            }
        }
        System.out.println("Введите свое имя");
        String first_name = scan.nextLine();
        System.out.println("Введите свою фамилию");
        String last_name = scan.nextLine();
        System.out.println("Введите свое отчество");
        String surname = scan.nextLine();
        System.out.println("Введите свой номер телефона");
        String phone_number = scan.nextLine();
    }
}
