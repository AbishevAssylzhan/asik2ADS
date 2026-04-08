import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;
import java.util.Stack;

public class Main {
    static Scanner sc = new Scanner(System.in);

    static LinkedList<BankAccount> accounts = new LinkedList<>();
    static Stack<String> history = new Stack<>();
    static Queue<String> bills = new LinkedList<>();
    static Queue<BankAccount> requests = new LinkedList<>();

    public static void main(String[] args) {
        BankAccount[] arr = new BankAccount[3];
        arr[0] = new BankAccount("A101", "Alihan", 1508500);
        arr[1] = new BankAccount("A102", "Assylzhan", 450000);
        arr[2] = new BankAccount("A103", "Aknazar", 750000);

        System.out.println("Array");
        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i].name + " - " + arr[i].balance);
            accounts.add(arr[i]);
        }

        while (true) {
            System.out.println("\n1 Bank");
            System.out.println("2 ATM");
            System.out.println("3 Admin");
            System.out.println("4 Exit");
            System.out.print("Choose: ");
            int x = sc.nextInt();
            sc.nextLine();

            if (x == 1) bank();
            else if (x == 2) atm();
            else if (x == 3) admin();
            else if (x == 4) break;
            else System.out.println("Wrong choice");
        }
    }

    static void bank() {
        while (true) {
            System.out.println("\n1 Add account");
            System.out.println("2 Show accounts");
            System.out.println("3 Search");
            System.out.println("4 Deposit");
            System.out.println("5 Withdraw");
            System.out.println("6 Add bill");
            System.out.println("7 Add request");
            System.out.println("8 Last transaction");
            System.out.println("9 Undo transaction");
            System.out.println("10 Back");
            System.out.print("Choose: ");
            int x = sc.nextInt();
            sc.nextLine();

            if (x == 1) {
                System.out.print("Number: ");
                String number = sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Balance: ");
                double balance = sc.nextDouble();
                sc.nextLine();

                accounts.add(new BankAccount(number, name, balance));
                System.out.println("Added");
            }
            else if (x == 2) {
                for (BankAccount a : accounts) {
                    System.out.println(a.name + " - " + a.balance);
                }
            }
            else if (x == 3) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                BankAccount a = find(name);
                if (a == null) System.out.println("Not found");
                else System.out.println(a.number + " " + a.name + " " + a.balance);
            }
            else if (x == 4) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                BankAccount a = find(name);
                if (a == null) {
                    System.out.println("Not found");
                } else {
                    System.out.print("Money: ");
                    double money = sc.nextDouble();
                    sc.nextLine();
                    a.balance += money;
                    history.push("Deposit " + money + " to " + a.name);
                    System.out.println("New balance: " + a.balance);
                }
            }
            else if (x == 5) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                BankAccount a = find(name);
                if (a == null) {
                    System.out.println("Not found");
                } else {
                    System.out.print("Money: ");
                    double money = sc.nextDouble();
                    sc.nextLine();
                    if (money > a.balance) {
                        System.out.println("Not enough money");
                    } else {
                        a.balance -= money;
                        history.push("Withdraw " + money + " from " + a.name);
                        System.out.println("New balance: " + a.balance);
                    }
                }
            }
            else if (x == 6) {
                System.out.print("Bill: ");
                String bill = sc.nextLine();
                bills.add(bill);
                System.out.println("Added");
            }
            else if (x == 7) {
                System.out.print("Number: ");
                String number = sc.nextLine();
                System.out.print("Name: ");
                String name = sc.nextLine();
                System.out.print("Balance: ");
                double balance = sc.nextDouble();
                sc.nextLine();

                requests.add(new BankAccount(number, name, balance));
                System.out.println("Request added");
            }
            else if (x == 8) {
                if (history.isEmpty()) System.out.println("No history");
                else System.out.println(history.peek());
            }
            else if (x == 9) {
                if (history.isEmpty()) System.out.println("No history");
                else System.out.println("Removed: " + history.pop());
            }
            else if (x == 10) {
                break;
            }
            else {
                System.out.println("Wrong choice");
            }
        }
    }

    static void atm() {
        while (true) {
            System.out.println("\n1 Balance");
            System.out.println("2 Withdraw");
            System.out.println("3 Back");
            System.out.print("Choose: ");
            int x = sc.nextInt();
            sc.nextLine();

            if (x == 1) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                BankAccount a = find(name);
                if (a == null) System.out.println("Not found");
                else System.out.println("Balance: " + a.balance);
            }
            else if (x == 2) {
                System.out.print("Name: ");
                String name = sc.nextLine();
                BankAccount a = find(name);
                if (a == null) {
                    System.out.println("Not found");
                } else {
                    System.out.print("Money: ");
                    double money = sc.nextDouble();
                    sc.nextLine();
                    if (money > a.balance) {
                        System.out.println("Not enough money");
                    } else {
                        a.balance -= money;
                        history.push("Withdraw " + money + " from " + a.name);
                        System.out.println("New balance: " + a.balance);
                    }
                }
            }
            else if (x == 3) {
                break;
            }
            else {
                System.out.println("Wrong choice");
            }
        }
    }

    static void admin() {
        while (true) {
            System.out.println("\n1 Show requests");
            System.out.println("2 Process request");
            System.out.println("3 Show bills");
            System.out.println("4 Process bill");
            System.out.println("5 Back");
            System.out.print("Choose: ");
            int x = sc.nextInt();
            sc.nextLine();

            if (x == 1) {
                if (requests.isEmpty()) {
                    System.out.println("No requests");
                } else {
                    for (BankAccount a : requests) {
                        System.out.println(a.name + " - " + a.number + " - " + a.balance);
                    }
                }
            }
            else if (x == 2) {
                if (requests.isEmpty()) {
                    System.out.println("No requests");
                } else {
                    BankAccount a = requests.poll();
                    accounts.add(a);
                    System.out.println("Processed: " + a.name);
                }
            }
            else if (x == 3) {
                if (bills.isEmpty()) {
                    System.out.println("No bills");
                } else {
                    for (String s : bills) {
                        System.out.println(s);
                    }
                }
            }
            else if (x == 4) {
                if (bills.isEmpty()) {
                    System.out.println("No bills");
                } else {
                    System.out.println("Processed: " + bills.poll());
                }
            }
            else if (x == 5) {
                break;
            }
            else {
                System.out.println("Wrong choice");
            }
        }
    }

    static BankAccount find(String name) {
        for (BankAccount a : accounts) {
            if (a.name.equalsIgnoreCase(name)) {
                return a;
            }
        }
        return null;
    }
}