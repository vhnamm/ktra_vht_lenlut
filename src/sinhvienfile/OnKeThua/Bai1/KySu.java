/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.OnKeThua.Bai1;

/**
 *
 * @author ADMIN
 */
public class KySu extends CanBo{
    private String major;

    public KySu(String name, String sex, String address, int age, String major) {
        super(name, sex, address, age);
        this.major = major;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }
    
    @Override
    public String toString(){
        return "[" + "Ky Su" + "]" + super.toString() + " | " + major;
    }
}
