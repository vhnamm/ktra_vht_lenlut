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
public abstract class Employee {
    public static int count = 1;
    protected String ID, name, dob, tel, email;
    
    protected List<Certificate> list;
    
    public Employee(String name, String dob, String tel, String email,  List<Certificate> certs) {
        this.ID = String.format("NV%03d", count++);
        this.name = name;
        this.dob = dob;
        this.tel = tel;
        this.email = email;
        this.list = certs;
    }

    public String getID() {
        return ID;
    }

    public void setID(String ID) {
        this.ID = ID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getDob() {
        return dob;
    }

    public void setDob(String dob) {
        this.dob = dob;
    }

    public String getTel() {
        return tel;
    }

    public void setTel(String tel) {
        this.tel = tel;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public List<Certificate> getList() {
        return list;
    }

    public void setList(List<Certificate> list) {
        this.list = list;
    }

    
    
    
    public abstract void showInfo();
       
    
}
