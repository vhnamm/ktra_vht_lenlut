/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.OnKeThua.Bai1;

/**
 *
 * @author ADMIN
 */
public class CongNhan extends CanBo{
    private int level;

    public CongNhan(String name, String sex, String address, int age, int level) {
        super(name, sex, address, age);
        this.level = level;
        
    }

    public int getLevel() {
        return level;
    }

    public void setLevel(int level) {
        this.level = level;
    }
    
    @Override
    public String toString(){
        return "[" + "Cong Nhan" + "]" + super.toString() + " | " + level;
    }
    
}
