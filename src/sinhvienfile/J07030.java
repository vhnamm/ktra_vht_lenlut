/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeSet;

/**
 *
 * @author ADMIN
 */
public class J07030 {
    public static boolean isPrime(int n){
        if(n<2) return false;
        for(int i=2; i<= Math.sqrt(n); i++){
            if(n%i==0){
                return false;
            }
        }
        return true;
    }
    
    public static void main(String[] args) throws FileNotFoundException, IOException, ClassNotFoundException {
        FileInputStream fis = new FileInputStream("DATA1.in");
        ObjectInputStream ois = new ObjectInputStream(fis);
        
        FileInputStream fis2 = new FileInputStream("DATA2.in");
        ObjectInputStream ois2 = new ObjectInputStream(fis2);
        
        List<Integer> l1 = (ArrayList<Integer>) ois.readObject();
        List<Integer> l2 = (ArrayList<Integer>) ois2.readObject();
        
        ois.close();
        ois2.close();
        
        Set<Integer> set2 = new HashSet<>();
        l2.forEach((num) -> {
            if(isPrime(num)){
                set2.add(num);
            }
        });
        
        Set<Integer> resultSet = new TreeSet<>();
        for(int num : l1){
            int m = 1000000 - num;

            if(isPrime(num) && num < m && set2.contains(m)){
                resultSet.add(num);
            }
        }
        
        for(int num : resultSet){
            System.out.println(num + " " + (1000000 - num));
        }
    }
}
