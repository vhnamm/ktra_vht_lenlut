/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.OnKeThua.Bai1;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author ADMIN
 */
public class QuanLyCanBo {
    private List<CanBo> list ;

    public QuanLyCanBo() {
        list = new ArrayList<>();
    }
    
    
    public void addCanBo(CanBo cb){
        this.list.add(cb);
    }
    
    public List<CanBo> findByName(String name){
        List<CanBo> filtered = new ArrayList<>();
        if(list.size() != 0){
            
            
            list.forEach(cb -> {
                if(cb.getName().equals(name.trim())){
                    filtered.add(cb);
                }
            });
        }
        return filtered;
    }
    
    public void showCanBo(){
        list.forEach(cb -> System.out.println(cb.toString()));
    }
    
}
