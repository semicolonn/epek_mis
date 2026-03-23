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
public class subject {
    
    String subjectName;
    String teacherId;

    public subject(String subName, String teacherID) {
        this.subjectName=subName;
        this.teacherId=teacherID;
        
    }

    public String getSubjectName() {
        return subjectName;
    }

    public String getTeacherId() {
        return teacherId;
    }

    public void setSubjectName(String subjectName) {
        this.subjectName = subjectName;
    }

    public void setTeacherId(String teacherId) {
        this.teacherId = teacherId;
    }
    
    
    
    
}
