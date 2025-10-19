/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.OnKeThua.Bai1;

/**
 *
 * @author ADMIN
 */
public class NhanVien extends CanBo{
    private String task;

    public NhanVien(String name, String sex, String address, int age, String task) {
        super(name, sex, address, age);
        this.task = task;
    }

    public String getTask() {
        return task;
    }

    public void setTask(String task) {
        this.task = task;
    }
    
    @Override
    public String toString(){
        return "[" + "Nhan Vien" + "]" + super.toString() + " | " + task;
    }
}
