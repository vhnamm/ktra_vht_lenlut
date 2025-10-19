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
public class Experience extends Employee{
    private int expYear;
    private String skill;
    
    public Experience(String name, String dob, String tel, String email, List<Certificate> certs,int expYear, String skill) {
        super(name, dob, tel, email, certs);
        this.expYear = expYear;
        this.skill = skill;
    }

    public int getExpYear() {
        return expYear;
    }

    public void setExpYear(int expYear) {
        this.expYear = expYear;
    }

    public String getSkill() {
        return skill;
    }

    public void setSkill(String skill) {
        this.skill = skill;
    }

    
    @Override
    public void showInfo() {
        System.out.println("[" + "Experience" + "]" + name + " " + tel + " | expYear: " + expYear + " in " + skill);
    }
    
}
