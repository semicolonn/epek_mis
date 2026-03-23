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
public class Person {

    private String degree_;
    private String documentType;
    private String className;
    private String subjectName;
    private String remarks;
    private String email;
    private int contact_nr;
    private byte[] Image;
    private String tazkiraNr;
    private int dob;
    private String last_name;
    private String fname;
    private String name;
    private String codenr;

    //constructor for the students table
    public Person(String documentType, String className, String subjectName,
            String remarks, String email, int contact_nr, byte[] Image,
            String tazkiraNr, int dob, String fname, String name, String codenr) {
        this.documentType = documentType;
        this.className = className;
        this.subjectName = subjectName;
        this.remarks = remarks;
        this.email = email;
        this.contact_nr = contact_nr;
        this.Image = Image;
        this.tazkiraNr = tazkiraNr;
        this.dob = dob;
        this.fname = fname;
        this.name = name;
        this.codenr = codenr;
    }

    //constructor for the teachers table
    public Person(
            String degree,
            String documentType,
            byte[] Image,
            String email,
            int contact_nr,
            int dob,
            String tazkiraNr,
            String lastName,
            String fname,
            String name,
            String codenr
    ) {
        this.degree_ = degree;
        this.documentType = documentType;
        this.email = email;
        this.Image = Image;
        this.contact_nr = contact_nr;
        this.dob = dob;
        this.tazkiraNr = tazkiraNr;
        this.last_name = lastName;
        this.fname = fname;
        this.name = name;
        this.codenr = codenr;
    }

    public void setDegree(String degree) {
        this.degree_ = degree;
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

    public void setEmail(String email) {
        this.email = email;
    }

    public void setContact_nr(int contact_nr) {
        this.contact_nr = contact_nr;
    }

    public void setImage(byte[] Image) {
        this.Image = Image;
    }

    public void setTazkiraNr(String tazkiraNr) {
        this.tazkiraNr = tazkiraNr;
    }

    public void setDob(int dob) {
        this.dob = dob;
    }

    public void setLast_name(String last_name) {
        this.last_name = last_name;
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

    public String getDegree_() {
        return degree_;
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

    public String getEmail() {
        return email;
    }

    public int getContact_nr() {
        return contact_nr;
    }

    public byte[] getImage() {
        return Image;
    }

    public String getTazkiraNr() {
        return tazkiraNr;
    }

    public int getDob() {
        return dob;
    }

    public String getLast_name() {
        return last_name;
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
