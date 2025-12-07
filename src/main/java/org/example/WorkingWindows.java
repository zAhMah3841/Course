package org.example;

import java.util.*;

public class WorkingWindows {
    static Scanner scan = new Scanner(System.in);

    public static void adminWindow() {
        int stop = 0;
        while (stop == 0) {
            String main_window_output = "----------------------------------------------МЕНЮ АДМИНИСТРАТОРА----------------------------------------------\n"
                    + "1. Управление учетными записями\n"
                    + "2. Управление данными об звонках\n"
                    + "3. Выход";

            System.out.printf(main_window_output);
            int choose_option = scan.nextInt();
            switch (choose_option) {
                case 1:
                    ProgramTools.manageAccounts();
                    break;
                case 2:
                    ProgramTools.manageCallRecords();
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
        while (stop == 0) {
            String window_output = "----------------------------------------------МЕНЮ ПОЛЬЗОВАТЕЛЯ----------------------------------------------\n"
                    + "1. Просмотр всех данных о звонках\n"
                    + "2. Поиск и фильтрация данных\n"
                    + "3. Сортировка данных"
                    + "4. Выход";

            System.out.printf(window_output);
            int check_number_method = scan.nextInt();
            switch (check_number_method) {
                case 1:
                    ProgramTools.viewUserCallRecords();
                    break;
                case 2:
                    ProgramTools.findUserCallRecords();
                    break;
                case 3:
                    ProgramTools.sortUserCallRecords();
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
    public static void manageAccounts() {
        int stop = 0;
        while(stop == 0) {
            String window_output = "----------------------------------------------УПРАВЛЕНИЕ УЧЕТНЫМИ ЗАПИСЯМИ----------------------------------------------\n"
                    + "1. Добавление учетной записи\n"
                    + "2. Редактирование учетной записи\n"
                    + "3. Удаление учетных записей\n"
                    + "4. Просмотр всех учетных записей\n"
                    + "5. Активация/блокировка учетной записи\n"
                    + "6. Сортировка учетных записей\n"
                    + "7. Выход\n";
            System.out.printf(window_output);
            int choose_option = scan.nextInt();

            switch (choose_option) {
                case 1:
                    AddAccount();
                    break;
                case 2:
                    editAccount();
                    break;
                case 3:
                    removeAccount();
                    break;
                case 4:
                    showAccounts();
                    break;
                case 5:
                    activateAccount();
                    break;
                case 6:
                    sortAccounts();
                    break;
                case 7:
                    stop = 1;
                    break;
                default:
                    System.out.println("Неверный номер, повторите попытку");
            }
        }
    }
    public static void manageCallRecords() {
        int stop = 0;
        while(stop == 0) {
            String window_output = "----------------------------------------------УПРАВЛЕНИЕ ЗАПИСЯМИ ЗВОНКОВ----------------------------------------------\n"
                    + "1. Просмотр всех записей\n"
                    + "2. Удаление записи\n"
                    + "3. Поиск записи\n"
                    + "4. Сортировка записей\n"
                    + "5. Выход\n";
            System.out.printf(window_output);
            int choose_option = scan.nextInt();

            switch (choose_option) {
                case 1:
                    showAllPhoneRecords();
                    break;
                case 2:
                    removePhoneRecord();
                    break;
                case 3:
                    findPhoneRecord();
                    break;
                case 4:
                    sortPhoneRecords();
                    break;
                case 5:
                    stop = 1;
                    break;
                default:
                    System.out.println("Неверный номер, повторите попытку");
            }
        }
    }
}