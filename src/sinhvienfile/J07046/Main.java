/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.J07046;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class Main {
    public static DateTimeFormatter fmt =  DateTimeFormatter.ofPattern("dd/MM/yyyy");
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("KHACH.in"));
        int n = Integer.parseInt(sc.nextLine());
        List<Khach> list = new ArrayList<>();
        
        while(n-- > 0){
            String name = sc.nextLine();
            String phong = sc.nextLine();
            LocalDate ngayDen = LocalDate.parse(sc.nextLine(), fmt);
            LocalDate ngayDi = LocalDate.parse(sc.nextLine(), fmt);
            
            Khach k = new Khach(name, phong, ngayDen, ngayDi);
            list.add(k);
        }
        
        Collections.sort(list, new Comparator<Khach>(){
            @Override
            public int compare(Khach o1, Khach o2) {
                return (int) (o2.calStayLong() -   o1.calStayLong());
            }
            
        });
        
        list.forEach(k -> System.out.println(k));
    }
}
