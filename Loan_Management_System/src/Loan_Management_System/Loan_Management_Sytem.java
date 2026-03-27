package Loan_Management_System;

import java.time.LocalDate;
import java.util.Scanner;

import Loan_Management_System_Entity.AccountType;
import Loan_Management_System_Entity.Loan;
import Loan_Management_System_Entity.Loan_Status;
import Loan_Management_System_Services.Bank_Service;
import Loan_Management_System_Services.Loan_Service;
import Loan_Management_System_Services.Officer_Services;
import Loan_Management_System_Services.UserService;

public class Loan_Management_Sytem {



    public static int getInt(Scanner sc) {
        while (!sc.hasNextInt()) {
            System.out.println("Invalid input! Enter number:");
            sc.next();
        }
        return sc.nextInt();
    }

    public static long getLong(Scanner sc) {
        while (!sc.hasNextLong()) {
            System.out.println("Invalid phone! Enter digits:");
            sc.next();
        }
        return sc.nextLong();
    }

    public static double getDouble(Scanner sc) {
        while (!sc.hasNextDouble()) {
            System.out.println("Invalid amount!");
            sc.next();
        }
        return sc.nextDouble();
    }
    public static boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+$");
    }

    public static boolean isValidPassword(String pass) {
        return pass.matches("^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d).{8,}$");
    }
    public static boolean isValidPhone(long phone) {
        return String.valueOf(phone).matches("\\d{10}");
    }

    public static boolean isValidPan(String pan) {
        return pan.matches("[A-Z]{5}[0-9]{4}[A-Z]");
    }

    public static boolean isValidAadhar(String aadhar) {
        return aadhar.matches("\\d{12}");
    }
    

    
    public static void main(String[] args) {

    	UserService userservice = new UserService();
        Scanner sc = new Scanner(System.in);
        Loan loan;

        Officer_Services officer = new Officer_Services(userservice.loanservice);
        ool:
        while (true) {

            System.out.println("=========== Welcome to Loan Management System =========");
            System.out.println("Menu : \n1.Bank Officer \n2.user \n3.Exit");

            int n = getInt(sc);

            switch (n) {

                case 1: {
                    String username = "admin";
                    int passcode = 1234;

                    ol:
                    while (true) {

                        System.out.println("Bank Offer Menu :\n1.Login \n2.Exit");
                        int n1 = getInt(sc);

                        switch (n1) {

                            case 1: {
                                sc.nextLine();

                                System.out.println("Enter Username :");
                                String usname = sc.nextLine();

                                System.out.println("Enter Password :");
                                int upass = getInt(sc);

                                if (username.equals(usname) && passcode == upass) {

                                    while (true) {

                                        System.out.println("Menu :\n1.View Applications\n2.History\n3.logout");
                                        int n2 = getInt(sc);
                                        sc.nextLine();

                                        if (n2 == 1) {

                                            officer.viewApplications();
                                            
                                            System.out.println("Enter phone number or press anydigits to exit :");
                                            long phLong = getLong(sc);

                                            if (!isValidPhone(phLong)) {
                                                System.out.println("Invalid phone!");
                                                continue;
                                            }

                                            String ph = String.valueOf(phLong);

                                            System.out.println("1.Accept 2.Reject");
                                            int action = getInt(sc);

                                            if (action == 1) {
                                                officer.accept(ph);
                                            } else {
                                                officer.reject(ph);
                                            }
                                        }

                                        if (n2 == 2) {
                                            officer.viewHistory();
                                        }

                                        if (n2 == 3) break;
                                    }

                                } else {
                                    System.out.println("Wrong Credentials");
                                }
                                break;
                            }

                            case 2: break ol;
                        }
                    }
                    break;
                }

                case 2: {
                    ol:
                    while (true) {

                        System.out.println("User Menu :\n1.Register \n2.Login \n3.Exit");
                        int n1 = getInt(sc);

                        switch (n1) {

                            case 1: {
                                sc.nextLine();

                                System.out.println("Enter name:");
                                String name = sc.nextLine();

                                System.out.print("Enter Phone no:");
                                long phoneLong = getLong(sc);

                                if (!isValidPhone(phoneLong)) {
                                    System.out.println("Invalid Phone!");
                                    break;
                                }

                                String phoneno = String.valueOf(phoneLong);
                                sc.nextLine();

                                
                                String pass;
                                while (true) {
                                    System.out.print("Enter Password (Min 8 chars, 1 Upper, 1 Lower, 1 Digit): ");
                                    pass = sc.nextLine();

                                    if (isValidPassword(pass)) break;

                                    System.out.println("Invalid Password! Try again.");
                                }
                                System.out.println("Enter DOB (dd mm yyyy):");
                                int day = getInt(sc);
                                int month = getInt(sc);
                                int year = getInt(sc);

                                LocalDate dob = LocalDate.of(year, month, day);
                                sc.nextLine();

                                String email;
                                while (true) {
                                    System.out.print("Enter Email: ");
                                    email = sc.nextLine();

                                    if (isValidEmail(email)) break;

                                    System.out.println("Invalid Email format!");
                                }

                                System.out.print("Enter Address:");
                                String address = sc.nextLine();

                                userservice.create_user(name, phoneno, pass, dob, email, address);

                                System.out.println("User created!");
                                break;
                            }

                            case 2: {
                                sc.nextLine();

                                System.out.println("Enter Phone:");
                                long phoneLong = getLong(sc);

                                if (!isValidPhone(phoneLong)) {
                                    System.out.println("Invalid Phone!");
                                    break;
                                }

                                String phoneno = String.valueOf(phoneLong);
                                sc.nextLine();

                                System.out.println("Enter Password:");
                                String pass = sc.nextLine();

                                String login = userservice.login(phoneno, pass);

                                if (login != null) {

                                    System.out.println("Welcome " + login);

                                    while (true) {

                                        System.out.println("1.Balance\n2.Apply Loan\n3.Track\n4.Payment\n5.Exit");
                                        int n4 = getInt(sc);

                                        switch (n4) {

                                            case 1: {
                                                if (userservice.checkaccount(phoneno)) {
                                                    System.out.println(userservice.checkbalance(phoneno));
                                                } else {
                                                    System.out.println("No account!");
                                                }
                                                break;
                                            }

                                            case 2: {
                                                sc.nextLine();

                                                System.out.println("Enter Income:");
                                                int income = getInt(sc);
                                                sc.nextLine();

                                                String pan;
                                                while (true) {
                                                    System.out.println("Enter PAN:");
                                                    pan = sc.nextLine().toUpperCase();
                                                    if (isValidPan(pan)) break;
                                                    System.out.println("Invalid PAN!");
                                                }

                                                String aadhar;
                                                while (true) {
                                                    System.out.println("Enter Aadhar:");
                                                    aadhar = sc.nextLine();
                                                    if (isValidAadhar(aadhar)) break;
                                                    System.out.println("Invalid Aadhar!");
                                                }

                                                System.out.println("Source:");
                                                String source = sc.nextLine();

                                                System.out.println("Property:");
                                                String property = sc.nextLine();

                                                System.out.println("Amount:");
                                                double amount = getDouble(sc);

                                                userservice.applyloan(phoneno, income, pan, aadhar, source, property, amount);
                                                break;
                                            }

                                            case 3: {
                                                loan = userservice.getapplication(phoneno);
                                                if (loan != null) {
                                                    System.out.println(loan.getAmount() + " " + loan.getLoanstatus());
                                                }
                                                break;
                                            }

                                            case 4: {
                                                loan = userservice.getapplication(phoneno);

                                                if (loan != null && loan.getLoanstatus() == Loan_Status.APPROVED) {

                                                    System.out.println("1.EMI 2.Full");
                                                    int op = getInt(sc);

                                                    double amount = (op == 1)
                                                            ? userservice.getemi(phoneno)
                                                            : getDouble(sc);

                                                    userservice.payamount(amount, phoneno);
                                                } else {
                                                    System.out.println("Loan not approved!");
                                                }
                                                break;
                                            }

                                            case 5: break;
                                        }

                                        if (n4 == 5) break;
                                    }

                                } else {
                                    System.out.println("Invalid Login");
                                }
                                break;
                            }

                            case 3: break ol;
                        }
                    }
                    break;
                }

                case 3: {
                    System.out.println("Exit..");
                    break ool;
                }
            }
        }
    }
}