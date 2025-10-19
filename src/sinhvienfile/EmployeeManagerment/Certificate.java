/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sinhvienfile.EmployeeManagerment;

/**
 *
 * @author ADMIN
 */
public class Certificate {
    private String certCode, certRank, certName, certDate;

    public Certificate(String certCode, String certRank, String certName, String certDate) {
        this.certCode = certCode;
        this.certRank = certRank;
        this.certName = certName;
        this.certDate = certDate;
    }

    public String getCertCode() {
        return certCode;
    }

    public void setCertCode(String certCode) {
        this.certCode = certCode;
    }

    public String getCertRank() {
        return certRank;
    }

    public void setCertRank(String certRank) {
        this.certRank = certRank;
    }

    public String getCertName() {
        return certName;
    }

    public void setCertName(String certName) {
        this.certName = certName;
    }

    public String getCertDate() {
        return certDate;
    }

    public void setCertDate(String certDate) {
        this.certDate = certDate;
    }
    
    
}
