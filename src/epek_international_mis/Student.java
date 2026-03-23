/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package epek_international_mis;

/**
 *
 * @author DE LL
 */
public class Student {

    private String documentType;
    private String className;
    private String subjectName;
    private String remarks;
    private String email;
    private String contact_nr;
    private byte[] Image;
    private String tazkiraNr;
    private int dob;
    private String fname;
    private String name;
    private String codenr;

    public Student(
            String document_type,
            String class_name,
            String sub_name,
            String remark,
            String emailAddress,
            String contactNo,
            byte[] photo,
            String tazkira_nr,
            int dob,
            String f_name,
            String name,
            String code_nr
    ) {

        this.documentType = document_type;
        this.className = class_name;
        this.subjectName = sub_name;
        this.remarks = remark;
        this.email = emailAddress;
        this.contact_nr = contactNo;
        this.Image = photo;
        this.tazkiraNr = tazkira_nr;
        this.dob = dob;
        this.fname = f_name;
        this.name = name;
        this.codenr = code_nr;

    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContact_nr(String contact_nr) {
        this.contact_nr = contact_nr;
    }

    public String getEmail() {
        return email;
    }

    public String getContact_nr() {
        return contact_nr;
    }

    public void setDocumentType(String documentType) {
        this.documentType = documentType;
    }

    public void setClassName(String className) {
        this.className = className;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public void setRemarks(String remarks) {
        this.remarks = remarks;
    }

    public void setMyImage(byte[] Image) {
        this.Image = Image;
    }

    public void setTazkiraNr(String tazkiraNr) {
        this.tazkiraNr = tazkiraNr;
    }

    public void setDob(int dob) {
        this.dob = dob;
    }

    public void setFname(String fname) {
        this.fname = fname;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setCodenr(String codenr) {
        this.codenr = codenr;
    }

    public String getDocumentType() {
        return documentType;
    }

    public String getClassName() {
        return className;
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getRemarks() {
        return remarks;
    }

    public byte[] geMyImage() {
        return Image;
    }

    public String getTazkiraNr() {
        return tazkiraNr;
    }

    public int getDob() {
        return dob;
    }

    public String getFname() {
        return fname;
    }

    public String getName() {
        return name;
    }

    public String getCodenr() {
        return codenr;
    }

}
