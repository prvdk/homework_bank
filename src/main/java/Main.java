import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner scanner = new Scanner(System.in);

        while (true) {
            printMenu();
            int choice = readInt(scanner, "Выберите пункт: ");

            switch (choice) {
                case 1: {
                    String name = readLine(scanner, "Введите ФИО клиента: ");
                    Customer c = bank.createCustomer(name);
                    if (c == null) {
                        System.out.println("Не удалось создать клиента: пустое имя.");
                    } else {
                        System.out.println("Клиент создан: id=" + c.getId() + ", name=" + c.getFullName());
                    }
                    break;
                }
                case 2: {
                    int customerId = readInt(scanner, "Введите id клиента: ");
                    Customer owner = bank.findCustomer(customerId);
                    if (owner == null) {
                        System.out.println("Клиент не найден.");
                        break;
                    }
                    Account acc = bank.openDebitAccount(owner);
                    if (acc == null) {
                        System.out.println("Не удалось открыть дебетовый счёт.");
                    } else {
                        System.out.println("Дебетовый счёт открыт: " + acc.getAccountNumber());
                    }
                    break;
                }
                case 3: {
                    int customerId = readInt(scanner, "Введите id клиента: ");
                    Customer owner = bank.findCustomer(customerId);
                    if (owner == null) {
                        System.out.println("Клиент не найден.");
                        break;
                    }
                    double limit = readDouble(scanner, "Введите кредитный лимит (>0): ");
                    Account acc = bank.openCreditAccount(owner, limit);
                    if (acc == null) {
                        System.out.println("Не удалось открыть кредитный счёт (проверьте лимит).");
                    } else {
                        System.out.println("Кредитный счёт открыт: " + acc.getAccountNumber());
                    }
                    break;
                }
                case 4: {
                    String accNo = readLine(scanner, "Введите номер счёта: ");
                    double amount = readDouble(scanner, "Введите сумму пополнения: ");
                    boolean ok = bank.deposit(accNo, amount);
                    System.out.println(ok ? "Пополнение успешно." : "Пополнение не выполнено.");
                    break;
                }
                case 5: {
                    String accNo = readLine(scanner, "Введите номер счёта: ");
                    double amount = readDouble(scanner, "Введите сумму снятия: ");
                    boolean ok = bank.withdraw(accNo, amount);
                    System.out.println(ok ? "Снятие успешно." : "Снятие не выполнено.");
                    break;
                }
                case 6: {
                    String from = readLine(scanner, "Введите номер счёта списания: ");
                    String to = readLine(scanner, "Введите номер счёта зачисления: ");
                    double amount = readDouble(scanner, "Введите сумму перевода: ");
                    boolean ok = bank.transfer(from, to, amount);
                    System.out.println(ok ? "Перевод успешен." : "Перевод не выполнен.");
                    break;
                }
                case 7: {
                    int customerId = readInt(scanner, "Введите id клиента: ");
                    bank.printCustomerAccounts(customerId);
                    break;
                }
                case 8: {
                    bank.printTransactions();
                    break;
                }
                case 9: {
                    bank.printReport();
                    break;
                }
                case 0: {
                    System.out.println("Выход.");
                    scanner.close();
                    return;
                }
                default: {
                    System.out.println("Неизвестный пункт меню.");
                }
            }

            System.out.println();
        }
    }

    private static void printMenu() {
        System.out.println("=== BANK CONSOLE APP ===");
        System.out.println("1. Создать клиента");
        System.out.println("2. Открыть дебетовый счёт");
        System.out.println("3. Открыть кредитный счёт");
        System.out.println("4. Пополнить");
        System.out.println("5. Снять");
        System.out.println("6. Перевести");
        System.out.println("7. Показать счета клиента");
        System.out.println("8. Показать транзакции");
        System.out.println("9. Отчёт банка");
        System.out.println("0. Выход");
    }

    private static int readInt(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите целое число.");
            }
        }
    }

    private static double readDouble(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine().trim().replace(',', '.');
            try {
                return Double.parseDouble(s);
            } catch (NumberFormatException e) {
                System.out.println("Ошибка: введите число (например 1000.50).");
            }
        }
    }

    private static String readLine(Scanner scanner, String prompt) {
        while (true) {
            System.out.print(prompt);
            String s = scanner.nextLine();
            if (s != null) {
                s = s.trim();
            }
            if (s == null || s.isEmpty()) {
                System.out.println("Ошибка: значение не должно быть пустым.");
                continue;
            }
            return s;
        }
    }
}
