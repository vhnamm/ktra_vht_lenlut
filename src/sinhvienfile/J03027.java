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
public class J03027 {
    public static String loop(String s){

        for(int i=1; i<s.length(); i++){
            
            if(s.charAt(i) == s.charAt(i-1)){
                return loop(s.substring(0, i-1) + s.substring(i+1));
            }
        }  
        return s;
    }
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String in = sc.nextLine();
        
        String rs = loop(in);
        if(rs.isEmpty()){
            System.out.println("Empty String");
        }else{
            System.out.println(rs);
        }
    }
}

