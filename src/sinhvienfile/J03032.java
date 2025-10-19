/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile;

import java.util.Scanner;

/**
 *
 * @author ADMIN
 */
public class J03032 {
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        
        int t = sc.nextInt();
        sc.nextLine();
        while(t--  > 0){
            
            String line = sc.nextLine();
            String[] tmp = line.split("\\s+");
            
            
            String rs = "";
            for(String s : tmp){
                StringBuilder sb = new StringBuilder(s);
                rs += sb.reverse() + " ";
                
            }
            
            System.out.println(rs.trim());
        }
    }
}
