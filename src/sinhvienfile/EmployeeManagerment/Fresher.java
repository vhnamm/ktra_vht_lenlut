/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.EmployeeManagerment;

import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Fresher extends Employee{
    
    private String graduateDate;
    private String graduateRank;

    public Fresher(String name, String dob, String tel, String email, List<Certificate> certs, String graduateDate, String graduateRank) {
        super(name, dob, tel, email, certs);
        this.graduateDate = graduateDate;
        this.graduateRank = graduateRank;
        
    }

    public String getGraduateDate() {
        return graduateDate;
    }

    public void setGraduateDate(String graduateDate) {
        this.graduateDate = graduateDate;
    }

    public String getGraduateRank() {
        return graduateRank;
    }

    public void setGraduateRank(String graduateRank) {
        this.graduateRank = graduateRank;
    }
    
    
    @Override
    public void showInfo() {
        System.out.println("[" + "Fresher" + "]" + name + " " + tel + " | gradDate: " + graduateDate + " gradRank " + graduateRank);
    }
    
}
