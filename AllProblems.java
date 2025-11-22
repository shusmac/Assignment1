import java.util.*;

public class AllProblems {

    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int choice;

        do {
            System.out.println("\n===== MAIN MENU =====");
            System.out.println("1. Problem 1 - Student Grade Calculator");
            System.out.println("2. Problem 2 - Electricity Bill Calculator");
            System.out.println("3. Problem 3 - Arithmetic Operations (Switch)");
            System.out.println("4. Problem 4 - Print Numbers 1 to N (for)");
            System.out.println("5. Problem 5 - Sum of Digits (while)");
            System.out.println("6. Problem 6 - Ask Password Until Correct (do-while)");
            System.out.println("7. Problem 7 - Multiplication Table 1-10");
            System.out.println("8. Problem 8 - Square Matrix Pattern");
            System.out.println("9. Problem 9 - Stop Loop on 0");
            System.out.println("10. Problem 10 - Skip Multiples of 3");
            System.out.println("11. Problem 11 - Right-Angled Triangle");
            System.out.println("12. Problem 12 - Number Pyramid");
            System.out.println("13. Problem 13 - Inverted Triangle");
            System.out.println("14. Problem 14 - Fibonacci");
            System.out.println("15. Problem 15 - Prime Numbers 1–100");
            System.out.println("16. Problem 16 - Armstrong Number");
            System.out.println("17. Problem 17 - Menu Driven Calculator");
            System.out.println("18. Problem 18 - Student Record System");
            System.out.println("19. Problem 19 - Multi Function Menu");
            System.out.println("20. Problem A");
            System.out.println("21. Problem B");
            System.out.println("22. Problem C");
            System.out.println("23. Problem D");
            System.out.println("24. Problem E");
            System.out.println("25. Problem F");
            System.out.println("26. Problem G");
            System.out.println("27. Problem H");
            System.out.println("28. Problem I");
            System.out.println("29. Problem J");
            System.out.println("30. Problem K");
            System.out.println("31. Problem L");
            System.out.println("32. Problem M");
            System.out.println("33. Problem N");
            System.out.println("34. Problem O");
            System.out.println("35. Problem P");
            System.out.println("36. Problem Q");
            System.out.println("37. Problem R");
            System.out.println("38. Problem S");
            System.out.println("39. Problem T");
            System.out.println("40. Problem U");
            System.out.println("41. Problem V");
            System.out.println("42. Problem W");
            System.out.println("43. Problem X");
            System.out.println("44. Problem Y");
            System.out.println("0. EXIT");
            System.out.print("Enter choice: ");

            choice = sc.nextInt();

            switch (choice) {
                case 1: problem1(); break;
                case 2: problem2(); break;
                case 3: problem3(); break;
                case 4: problem4(); break;
                case 5: problem5(); break;
                case 6: problem6(); break;
                case 7: problem7(); break;
                case 8: problem8(); break;
                case 9: problem9(); break;
                case 10: problem10(); break;
                case 11: problem11(); break;
                case 12: problem12(); break;
                case 13: problem13(); break;
                case 14: problem14(); break;
                case 15: problem15(); break;
                case 16: problem16(); break;
                case 17: problem17(); break;
                case 18: problem18(); break;
                case 19: problem19(); break;
                case 20: problemA(); break;
                case 21: problemB(); break;
                case 22: problemC(); break;
                case 23: problemD(); break;
                case 24: problemE(); break;
                case 25: problemF(); break;
                case 26: problemG(); break;
                case 27: problemH(); break;
                case 28: problemI(); break;
                case 29: problemJ(); break;
                case 30: problemK(); break;
                case 31: problemL(); break;
                case 32: problemM(); break;
                case 33: problemN(); break;
                case 34: problemO(); break;
                case 35: problemP(); break;
                case 36: problemQ(); break;
                case 37: problemR(); break;
                case 38: problemS(); break;
                case 39: problemT(); break;
                case 40: problemU(); break;
                case 41: problemV(); break;
                case 42: problemW(); break;
                case 43: problemX(); break;
                case 44: problemY(); break;

                case 0: System.out.println("Exiting..."); break;
                default: System.out.println("Invalid Selection!");
            }
        } while (choice != 0);
    }


    // ============================================================
    // Problem 1: Student Grade Calculator
    // ============================================================
    public static void problem1() {
        System.out.print("Enter marks: ");
        int marks = sc.nextInt();

        if (marks >= 90 && marks <= 100) System.out.println("Grade A");
        else if (marks >= 75) System.out.println("Grade B");
        else if (marks >= 60) System.out.println("Grade C");
        else if (marks >= 50) System.out.println("Grade D");
        else System.out.println("Fail");
    }

    // ============================================================
    // Problem 2: Electricity Bill
    // ============================================================
    public static void problem2() {
        System.out.print("Enter units consumed: ");
        int units = sc.nextInt();
        int bill = 0;

        if (units <= 100) bill = units * 5;
        else if (units <= 200) bill = 100 * 5 + (units - 100) * 7;
        else bill = 100 * 5 + 100 * 7 + (units - 200) * 10;

        System.out.println("Electricity Bill: ₹" + bill);
    }

    // ============================================================
    // Problem 3: Arithmetic (switch)
    // ============================================================
    public static void problem3() {
        System.out.print("Enter number 1: ");
        double a = sc.nextDouble();
        System.out.print("Enter number 2: ");
        double b = sc.nextDouble();
        System.out.print("Enter operator (+ - * /): ");
        char op = sc.next().charAt(0);

        switch (op) {
            case '+': System.out.println("Result = " + (a + b)); break;
            case '-': System.out.println("Result = " + (a - b)); break;
            case '*': System.out.println("Result = " + (a * b)); break;
            case '/':
                if (b != 0) System.out.println("Result = " + (a / b));
                else System.out.println("Cannot divide by zero!");
                break;
            default: System.out.println("Invalid Operator!");
        }
    }

    // ============================================================
    // Problem 4: Print 1 to N
    // ============================================================
    public static void problem4() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // ============================================================
    // Problem 5: Sum of Digits
    // ============================================================
    public static void problem5() {
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int sum = 0;

        while (num > 0) {
            sum += num % 10;
            num /= 10;
        }

        System.out.println("Sum of digits = " + sum);
    }

    // ============================================================
    // Problem 6: Ask Password Until Correct
    // ============================================================
    public static void problem6() {
        final String correct = "admin123";
        String pass;

        do {
            System.out.print("Enter password: ");
            pass = sc.next();
        } while (!pass.equals(correct));

        System.out.println("Access Granted!");
    }

    // ============================================================
    // Problem 7: Multiplication Tables 1–10
    // ============================================================
    public static void problem7() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("\nTable of " + i);
            for (int j = 1; j <= 10; j++) {
                System.out.println(i + " x " + j + " = " + (i * j));
            }
        }
    }

    // ============================================================
    // Problem 8: Square Matrix Pattern
    // ============================================================
    public static void problem8() {
        System.out.print("Enter n: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem 9: Stop When Input is 0 (break)
    // ============================================================
    public static void problem9() {
        while (true) {
            System.out.print("Enter number (0 to stop): ");
            int x = sc.nextInt();
            if (x == 0) break;
            System.out.println("You entered: " + x);
        }
    }

    // ============================================================
    // Problem 10: Skip Multiples of 3
    // ============================================================
    public static void problem10() {
        for (int i = 1; i <= 50; i++) {
            if (i % 3 == 0) continue;
            System.out.print(i + " ");
        }
        System.out.println();
    }

    // ============================================================
    // Problem 11: Right-Angled Triangle
    // ============================================================
    public static void problem11() {
        System.out.print("Enter rows: ");
        int r = sc.nextInt();

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem 12: Number Pyramid
    // ============================================================
    public static void problem12() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(j);
            for (int j = i - 1; j >= 1; j--) System.out.print(j);
            System.out.println();
        }
    }

    // ============================================================
    // Problem 13: Inverted Triangle
    // ============================================================
    public static void problem13() {
        System.out.print("Enter rows: ");
        int r = sc.nextInt();

        for (int i = r; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    // ============================================================
    // Problem 14: Fibonacci Series
    // ============================================================
    public static void problem14() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        int a = 0, b = 1;
        System.out.print(a + " " + b + " ");

        for (int i = 3; i <= n; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }
        System.out.println();
    }

    // ============================================================
    // Problem 15: Prime Numbers 1–100
    // ============================================================
    public static void problem15() {
        for (int num = 2; num <= 100; num++) {
            boolean prime = true;

            for (int i = 2; i <= Math.sqrt(num); i++) {
                if (num % i == 0) {
                    prime = false;
                    break;
                }
            }

            if (prime) System.out.print(num + " ");
        }
        System.out.println();
    }

    // ============================================================
    // Problem 16: Armstrong Number
    // ============================================================
    public static void problem16() {
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int temp = num, sum = 0;

        while (temp > 0) {
            int d = temp % 10;
            sum += d * d * d;
            temp /= 10;
        }

        if (sum == num) System.out.println(num + " is an Armstrong Number");
        else System.out.println(num + " is NOT an Armstrong Number");
    }

    // ============================================================
    // Problem 17: Menu-Driven Calculator
    // ============================================================
    public static void problem17() {
        int choice;
        do {
            System.out.println("\n--- Calculator Menu ---");
            System.out.println("1. Add");
            System.out.println("2. Subtract");
            System.out.println("3. Multiply");
            System.out.println("4. Divide");
            System.out.println("5. Modulus");
            System.out.println("6. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            if (choice >= 1 && choice <= 5) {
                System.out.print("Enter num1: ");
                double a = sc.nextDouble();
                System.out.print("Enter num2: ");
                double b = sc.nextDouble();

                switch (choice) {
                    case 1: System.out.println("Result = " + (a + b)); break;
                    case 2: System.out.println("Result = " + (a - b)); break;
                    case 3: System.out.println("Result = " + (a * b)); break;
                    case 4:
                        if (b != 0) System.out.println("Result = " + (a / b));
                        else System.out.println("Cannot divide by zero!");
                        break;
                    case 5: System.out.println("Result = " + (a % b)); break;
                }
            }
        } while (choice != 6);
    }

    // ============================================================
    // Problem 18: Student Record Management
    // ============================================================
    static class Student {
        int roll;
        String name;
        int marks;

        Student(int r, String n, int m) {
            roll = r; name = n; marks = m;
        }
    }

    static ArrayList<Student> students = new ArrayList<>();

    public static void problem18() {
        int choice;
        do {
            System.out.println("\n--- Student Menu ---");
            System.out.println("1. Add Student");
            System.out.println("2. Display All");
            System.out.println("3. Search by Roll");
            System.out.println("4. Highest Marks");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Roll: ");
                    int r = sc.nextInt();
                    System.out.print("Name: ");
                    String name = sc.next();
                    System.out.print("Marks: ");
                    int m = sc.nextInt();
                    students.add(new Student(r, name, m));
                    break;

                case 2:
                    for (Student s : students) {
                        System.out.println(s.roll + " " + s.name + " " + s.marks);
                    }
                    break;

                case 3:
                    System.out.print("Enter roll: ");
                    int sr = sc.nextInt();
                    boolean found = false;
                    for (Student s : students) {
                        if (s.roll == sr) {
                            System.out.println("Found: " + s.name + " " + s.marks);
                            found = true;
                            break;
                        }
                    }
                    if (!found) System.out.println("Record Not Found");
                    break;

                case 4:
                    if (students.isEmpty()) {
                        System.out.println("No Records!");
                    } else {
                        Student top = students.get(0);
                        for (Student s : students) {
                            if (s.marks > top.marks) top = s;
                        }
                        System.out.println("Topper: " + top.name + " (" + top.marks + ")");
                    }
                    break;
            }
        } while (choice != 5);
    }

    // ============================================================
    // Problem 19: Multi-Function Menu
    // ============================================================
    public static void problem19() {
        int choice;

        do {
            System.out.println("\n--- Multi-Function Menu ---");
            System.out.println("1. Check Even/Odd");
            System.out.println("2. Factorial");
            System.out.println("3. Reverse Number");
            System.out.println("4. Fibonacci");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter number: ");
                    int x = sc.nextInt();
                    System.out.println(x % 2 == 0 ? "Even" : "Odd");
                    break;

                case 2:
                    System.out.print("Enter number: ");
                    int n = sc.nextInt();
                    long f = 1;
                    for (int i = 1; i <= n; i++) f *= i;
                    System.out.println("Factorial = " + f);
                    break;

                case 3:
                    System.out.print("Enter number: ");
                    int num = sc.nextInt();
                    int rev = 0;
                    while (num > 0) {
                        rev = rev * 10 + num % 10;
                        num /= 10;
                    }
                    System.out.println("Reversed = " + rev);
                    break;

                case 4:
                    System.out.print("Enter N: ");
                    int t = sc.nextInt();
                    int a = 0, b = 1;
                    System.out.print(a + " " + b + " ");
                    for (int i = 3; i <= t; i++) {
                        int c = a + b;
                        System.out.print(c + " ");
                        a = b;
                        b = c;
                    }
                    System.out.println();
                    break;
            }
        } while (choice != 5);
    }

    // ============================================================
    // Problem A
    // ============================================================
    public static void problemA() {
        for (int i = 1; i <= 100; i++)
            System.out.print(i + " ");
        System.out.println();
    }

    // ============================================================
    // Problem B
    // ============================================================
    public static void problemB() {
        int i = 1;
        while (i <= 50) {
            if (i % 2 == 0) System.out.print(i + " ");
            i++;
        }
        System.out.println();
    }

    // ============================================================
    // Problem C
    // ============================================================
    public static void problemC() {
        int i = 1;
        do {
            if (i % 2 != 0) System.out.print(i + " ");
            i++;
        } while (i <= 100);
        System.out.println();
    }

    // ============================================================
    // Problem D
    // ============================================================
    public static void problemD() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();
        int sum = 0;

        for (int i = 1; i <= n; i++) sum += i;

        System.out.println("Sum = " + sum);
    }

    // ============================================================
    // Problem E
    // ============================================================
    public static void problemE() {
        System.out.print("Enter number: ");
        int n = sc.nextInt();
        long fact = 1;
        for (int i = 1; i <= n; i++) fact *= i;
        System.out.println("Factorial = " + fact);
    }

    // ============================================================
    // Problem F
    // ============================================================
    public static void problemF() {
        System.out.print("Enter rows: ");
        int r = sc.nextInt();
        for (int i = r; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    // ============================================================
    // Problem G
    // ============================================================
    public static void problemG() {
        System.out.print("Enter size: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if (i == 1 || i == n || j == 1 || j == n)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem H
    // ============================================================
    public static void problemH() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i * 2 - 1; j++) System.out.print("*");
            System.out.println();
        }
    }

    // ============================================================
    // Problem I
    // ============================================================
    public static void problemI() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(j);
            System.out.println();
        }
    }

    // ============================================================
    // Problem J
    // ============================================================
    public static void problemJ() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(i);
            System.out.println();
        }
    }

    // ============================================================
    // Problem K - Floyd Triangle
    // ============================================================
    public static void problemK() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();
        int num = 1;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(num++ + " ");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem L
    // ============================================================
    public static void problemL() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = n; j >= n - i + 1; j--) {
                System.out.print(j);
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem M
    // ============================================================
    public static void problemM() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                if ((i + j) % 2 == 0)
                    System.out.print("1");
                else
                    System.out.print("0");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem N
    // ============================================================
    public static void problemN() {
        System.out.print("Enter N: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            System.out.print(i * i + " ");
        }
        System.out.println();
    }

    // ============================================================
    // Problem O
    // ============================================================
    public static void problemO() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print(j + " ");
            System.out.println();
        }
    }

    // ============================================================
    // Problem P
    // ============================================================
    public static void problemP() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i * j + " ");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem Q
    // ============================================================
    public static void problemQ() {
        System.out.print("Enter rows: ");
        int r = sc.nextInt();

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i || i == r)
                    System.out.print("*");
                else
                    System.out.print(" ");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem R
    // ============================================================
    public static void problemR() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int j = 1; j <= 2 * (n - i); j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i; j++) System.out.print("*");
            for (int j = 1; j <= 2 * (n - i); j++) System.out.print(" ");
            for (int j = 1; j <= i; j++) System.out.print("*");
            System.out.println();
        }
    }

    // ============================================================
    // Problem S
    // ============================================================
    public static void problemS() {
        System.out.print("Enter number: ");
        int num = sc.nextInt();
        int temp = num;
        int rev = 0;

        while (temp > 0) {
            rev = rev * 10 + temp % 10;
            temp /= 10;
        }

        if (rev == num) System.out.println("Palindrome");
        else System.out.println("Not Palindrome");
    }

    // ============================================================
    // Problem T
    // ============================================================
    public static void problemT() {
        System.out.print("Enter rows: ");
        int r = sc.nextInt();
        System.out.print("Enter columns: ");
        int c = sc.nextInt();

        for (int i = 1; i <= r; i++) {
            for (int j = 1; j <= c; j++) {
                if (j % 2 == 0) System.out.print("#");
                else System.out.print("*");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem U
    // ============================================================
    public static void problemU() {
        System.out.print("Enter size: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }

        for (int i = n; i >= 1; i--) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 1; j <= i; j++) {
                if (j == 1 || j == i) System.out.print("* ");
                else System.out.print("  ");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem V
    // ============================================================
    public static void problemV() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        for (int i = n; i >= 1; i--) {
            for (int j = 1; j <= i * 2 - 1; j++) System.out.print("*");
            System.out.println();
        }

        for (int i = 2; i <= n; i++) {
            for (int j = 1; j <= i * 2 - 1; j++) System.out.print("*");
            System.out.println();
        }
    }

    // ============================================================
    // Problem W
    // ============================================================
    public static void problemW() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        char ch = 'A';
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) System.out.print(ch);
            ch++;
            System.out.println();
        }
    }

    // ============================================================
    // Problem X
    // ============================================================
    public static void problemX() {
        System.out.print("Enter size: ");
        int n = sc.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n; j++) {
                if ((i + j) % 2 == 0)
                    System.out.print("0 ");
                else
                    System.out.print("1 ");
            }
            System.out.println();
        }
    }

    // ============================================================
    // Problem Y
    // ============================================================
    public static void problemY() {
        System.out.print("Enter rows: ");
        int n = sc.nextInt();

        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            arr[i][0] = arr[i][i] = 1;
            for (int j = 1; j < i; j++) {
                arr[i][j] = arr[i - 1][j - 1] + arr[i - 1][j];
            }
        }

        for (int i = 0; i < n; i++) {
            for (int s = 1; s <= n - i; s++) System.out.print(" ");
            for (int j = 0; j <= i; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

}   // END OF CLASS
