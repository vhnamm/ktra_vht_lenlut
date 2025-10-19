/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.EmployeeManagerment;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Managerment mng = new Managerment();
        while(true){
            System.out.println("Application Manager Employee");
            System.out.println("Enter 1: To insert employee");
            System.out.println("Enter 2: To search officer by name: ");
            System.out.println("Enter 3: To show information employees");
            System.out.println("Enter 4: To exit:");
            
            String choice = sc.nextLine();
            switch (choice) {
                case "1":
                    System.out.println("Chon loai nhan vie muon them:");
                    System.out.println("Enter a: to insert Experience");
                    System.out.println("Enter b: to insert Fresher");
                    System.out.println("Enter c: to insert Intern");
                    String x = sc.nextLine();
                    
                    switch (x) {
                        case "a":
                            System.out.print("Enter name: ");
                            String name = sc.nextLine();
                            System.out.print("Enter dob:");
                            String dob = sc.nextLine();
                            System.out.print("Enter telephone: ");
                            String tel = sc.nextLine();
                            
                            System.out.print("Enter email: ");
                            String email = sc.nextLine();
                            System.out.print("Enter exp year: ");
                            int year  = sc.nextInt();
                            sc.nextLine();
                            System.out.print("Enter skill: ");
                            String skill = sc.nextLine();
                            System.out.print("Enter number of certs: ");
                            int num = sc.nextInt();
                            sc.nextLine();
                            List<Certificate> certs = new ArrayList<>();
                            
                            if(num != 0){
                                
                                
                                while(num-- > 0){
                                    System.out.print("Enter cert code: ");
                                    String code = sc.nextLine();
                                    System.out.print("Enter cert rank: ");
                                    String rank = sc.nextLine();
                                    System.out.print("Enter cert name: ");
                                    String certName = sc.nextLine();
                                    System.out.print("Enter cert date: ");
                                    String date = sc.nextLine();

                                    certs.add(new Certificate(code, rank, certName, date));
                                }
                                
                            }
                            Employee ex = new Experience(name, dob, tel, email, certs, year, skill);
                            mng.addEmployee(ex);
                            break;
                        case "b":
                            System.out.print("Enter name: ");
                            String name2 = sc.nextLine();
                            System.out.print("Enter dob:");
                            String dob2 = sc.nextLine();
                            System.out.print("Enter telephone: ");
                            String tel2 = sc.nextLine();
                            
                            System.out.print("Enter email: ");
                            String email2 = sc.nextLine();
                            System.out.print("Enter gradDate: ");
                            String gradDate = sc.nextLine();
                            
                            System.out.print("Enter grad rank: ");
                            String gradRank = sc.nextLine();
                            System.out.print("Enter number of certs: ");
                            int num2 = sc.nextInt();
                            sc.nextLine();
                            List<Certificate> certs2 = new ArrayList<>();
                            
                            if(num2 != 0){
                               
                                while(num2-- > 0){
                                    System.out.print("Enter cert code: ");
                                    String code = sc.nextLine();
                                    System.out.print("Enter cert rank: ");
                                    String rank = sc.nextLine();
                                    System.out.print("Enter cert name: ");
                                    String certName = sc.nextLine();
                                    System.out.print("Enter cert date: ");
                                    String date = sc.nextLine();

                                    certs2.add(new Certificate(code, rank, certName, date));
                                }
                                
                            }
                            Employee fresher = new Fresher(name2, dob2, tel2, email2, certs2, gradDate, gradRank);
                            mng.addEmployee(fresher);
                            break;
                            
                        default:
                            throw new AssertionError();
                    }
                    break;
                case "3":
                    mng.showAllEm();
                    break;
                default:
                    throw new AssertionError();
            }
        }
    }
}
