/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.EmployeeManagerment;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class Managerment {
    private List<Employee> list;

    public Managerment() {
        list = new ArrayList<>();
    }
    
    public void addEmployee(Employee em){
        list.add(em);
    }
    
    public void showAllEm(){
        list.forEach(em -> {
            em.showInfo();
        });
    }
    
    public Employee findByCode(String code){
        Employee employee = null;
        for(Employee em : list){
            if(em.getID().equals(code)){
                employee = em;
                break;
            }
        }
        return employee;
    }
}
