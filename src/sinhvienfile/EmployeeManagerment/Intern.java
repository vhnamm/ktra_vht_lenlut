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
public class Intern extends Employee{
    private String major;
    private String uni;

    public Intern(String name, String dob, String tel, String email, List<Certificate> certs, String major, String uni) {
        super(name, dob, tel, email, certs);
        this.major = major;
        this.uni = uni;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public String getUni() {
        return uni;
    }

    public void setUni(String uni) {
        this.uni = uni;
    }
    
    
    @Override
    public void showInfo() {
        System.out.println("[" + "Intern" + "]" + name + " " + tel + " | Major: " + major + " in " + uni);
    }
    
}
