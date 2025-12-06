package org.example;

import java.util.*;

public class WorkingWindows {
    static Scanner scan = new Scanner(System.in);
    public static void adminWindow() {
        int stop = 0;
        while(stop == 0) {
            String main_window_output = "----------------------------------------------МЕНЮ АДМИНИСТРАТОРА----------------------------------------------\n"
                    + "1. Управление учетными записями\n"
                    + "2. Управление данными об звонках\n"
                    + "3. Выход";

            System.out.printf(main_window_output);
            int check_number_method = scan.nextInt();
            switch (check_number_method) {
                case 1:
                    manageAccounts();
                    break;
                case 2:
                    manageCallRecords();
                    break;
                case 3:
                    stop = 1;
                    break;
                default:
                    System.out.println("Неверный номер, повторите попытку");
                    scan.nextLine();
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
            }
        }
    }
    public static void userWindow() {
        int stop = 0;
        while(stop == 0) {
            String main_window_output = "----------------------------------------------МЕНЮ ПОЛЬЗОВАТЕЛЯ----------------------------------------------\n"
                    + "1. Просмотр всех данных о звонках\n"
                    + "2. Поиск и фильтрация данных\n"
                    + "3. Сортировка данных"
                    + "4. Выход";

            System.out.printf(main_window_output);
            int check_number_method = scan.nextInt();
            switch (check_number_method) {
                case 1:
                    viewUserCallRecords();
                    break;
                case 2:
                    findUserCallRecords();
                    break;
                case 3:
                    sortUserCallRecords();
                case 4:
                    stop = 1;
                    break;
                default:
                    System.out.println("Неверный номер, повторите попытку");
                    scan.nextLine();
                    System.out.print("\033[H\033[2J");
                    System.out.flush();
            }
    }
}
