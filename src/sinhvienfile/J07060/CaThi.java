/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.J07060;

import java.time.LocalDateTime;

/**
 *
 * @author ADMIN
 */
public class CaThi {
    private static int id = 1;
    private String maCa, phong;
    private LocalDateTime ngayThi;

    public CaThi(String phong, LocalDateTime ngayThi) {
        this.maCa = String.format("C%03d", id++);
        this.phong = phong;
        this.ngayThi = ngayThi;
    }

    
    
    
    public static void setId(int id) {
        CaThi.id = id;
    }

    public String getMaCa() {
        return maCa;
    }

    public void setMaCa(String maCa) {
        this.maCa = maCa;
    }

    

    public String getPhong() {
        return phong;
    }

    public void setPhong(String phong) {
        this.phong = phong;
    }

    public LocalDateTime getNgayThi() {
        return ngayThi;
    }

    public void setNgayThi(LocalDateTime ngayThi) {
        this.ngayThi = ngayThi;
    }
    
    
}
