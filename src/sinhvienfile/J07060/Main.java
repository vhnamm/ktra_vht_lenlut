/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.J07060;

import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


/**
 *
 * @author ADMIN
 */
public class Main {
    public static final DateTimeFormatter fmt = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");
    public static void main(String[] args) throws FileNotFoundException {
        Scanner sc = new Scanner(new File("MONTHI.in"));
        int soMon = Integer.parseInt(sc.nextLine());
        Map<String, MonThi> mapM = new HashMap<>();
        Map<String, CaThi> mapC = new HashMap<>();
        List<LichThi> list = new ArrayList<>();
        
        while(soMon-- >0){
            MonThi mon = new MonThi(sc.nextLine(), sc.nextLine(), sc.nextLine());
            mapM.put(mon.getMaMon(), mon);
            
        }
        sc.close();
        
        sc = new Scanner(new File("CATHI.in"));
        int soCa = Integer.parseInt(sc.nextLine());
        while(soCa-- >0){
            String ngay = sc.nextLine();
            String gio = sc.nextLine();
            LocalDateTime lcDateTime = LocalDateTime.parse(ngay + " " + gio, fmt);
            
            CaThi ct = new CaThi(sc.nextLine(), lcDateTime);
            mapC.put(ct.getMaCa(), ct);
        }
        
        sc.close();
        sc = new Scanner(new File("LICHTHI.in"));
        int soLich = Integer.parseInt(sc.nextLine());
        while(soLich-- >0){
            String maCa = sc.next();
            String maMon = sc.next();
            String nhom= sc.next();
            int soSV = sc.nextInt();
            
            LichThi lt = new LichThi(mapM.get(maMon), mapC.get(maCa), nhom, soSV);
            list.add(lt);
            if(sc.hasNext()){
                sc.nextLine();
            }
        }
        
        Collections.sort(list, new Comparator<LichThi>(){
            @Override
            public int compare(LichThi o1, LichThi o2) {
                if(o1.getCa().getNgayThi().isEqual(o2.getCa().getNgayThi())){
                    return o1.getCa().getMaCa().compareTo(o2.getCa().getMaCa());
                }else{
                    if(o1.getCa().getNgayThi().isBefore(o2.getCa().getNgayThi())){
                        return -1;
                    }else{
                        return 1;
                    }
                }
            }
            
        });
        
        list.forEach(lich -> System.out.println(lich));
    }
}
