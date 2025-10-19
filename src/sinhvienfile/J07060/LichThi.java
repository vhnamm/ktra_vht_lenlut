/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.J07060;

import java.time.format.DateTimeFormatter;

/**
 *
 * @author ADMIN
 */
public class LichThi {
    private MonThi mon;
    private CaThi ca;
    private String maNhom;
    private int soSV;
    
    public LichThi(MonThi mon, CaThi ca, String maNhom, int soSV) {
        this.mon = mon;
        this.ca = ca;
        this.maNhom = maNhom;
        this.soSV = soSV;
    }

    public MonThi getMon() {
        return mon;
    }

    public void setMon(MonThi mon) {
        this.mon = mon;
    }

    public CaThi getCa() {
        return ca;
    }

    public void setCa(CaThi ca) {
        this.ca = ca;
    }

    public String getMaNhom() {
        return maNhom;
    }

    public void setMaNhom(String maNhom) {
        this.maNhom = maNhom;
    }

    public int getSoSV() {
        return soSV;
    }

    public void setSoSV(int soSV) {
        this.soSV = soSV;
    }
    
    @Override
    public String toString(){
        DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
        String time = ca.getNgayThi().format(fmt);
        return time + " " + ca.getPhong() + " " + mon.getTenMon() + " " + maNhom + " " + soSV;
    }
}
