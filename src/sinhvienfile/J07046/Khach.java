/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.J07046;

import java.time.LocalDate;
import java.time.temporal.ChronoUnit;

/**
 *
 * @author ADMIN
 */
public class Khach {
    public static int id =1;
    
    private String ma,name, maPhong;
    private LocalDate ngayDen, ngayDi;

    public Khach(String name, String maPhong, LocalDate ngayDen, LocalDate ngayDi) {
        this.name = name;
        this.maPhong = maPhong;
        this.ngayDen = ngayDen;
        this.ngayDi = ngayDi;
        this.ma = String.format("KH%02d", id++);
    }

    public static int getId() {
        return id;
    }

    public static void setId(int id) {
        Khach.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMaPhong() {
        return maPhong;
    }

    public void setMaPhong(String maPhong) {
        this.maPhong = maPhong;
    }

    public LocalDate getNgayDen() {
        return ngayDen;
    }

    public void setNgayDen(LocalDate ngayDen) {
        this.ngayDen = ngayDen;
    }

    public LocalDate getNgayDi() {
        return ngayDi;
    }

    public void setNgayDi(LocalDate ngayDi) {
        this.ngayDi = ngayDi;
    }
    
    public long calStayLong(){
        return ChronoUnit.DAYS.between(ngayDen, ngayDi);
    }
    
    @Override
    public String toString(){
        return ma + " " + name + " " + maPhong + " "  +  calStayLong();
    }
}
