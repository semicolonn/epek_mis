package epek_international_mis;

import java.awt.Image;
import java.awt.event.ActionEvent;
import java.awt.event.KeyEvent;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import static java.util.Collections.list;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.DefaultListModel;
import javax.swing.ImageIcon;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JOptionPane;
import javax.swing.JTable;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author DE LL
 */
public class function implements functionCollection {

    static Connection con;
    String getImagePath;
    // boolean flag = false;

    public function() {
        con = (Connection) databaseDetails.conDB();
    }

    //############################ GENRERAL FUNCTIONS OF THE APPLICATION ############################
    //load teacher name's to combobox
    protected void loadTeacherNames(JComboBox c) {
        try {
            String query = "SELECT*FROM teachers";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                c.addItem(rs.getString("name"));
            }
            //con.close();

        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end of the function

    //load subject name's to combobox
    protected void loadSubjects(JComboBox c) {
        try {
            String query = "SELECT*FROM subjects";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                c.addItem(rs.getString("subject_name"));
            }
            //con.close();

        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end of the function

    //load subject name's to combobox
    protected void loadClassType(JComboBox c) {
        try {
            String query = "SELECT*FROM classes";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {

                c.addItem(rs.getString("class_type"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end of the function

    //load documentation type for a student
    protected void loadDocumentationType(JComboBox c) {
        try {
            String query = "SELECT*FROM documents";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                c.addItem(rs.getString("document_status"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end of the function

    //load the degree for teachers
    protected void loadDegreeDetails(JComboBox c) {
        try {
            String query = "SELECT*FROM degree_documents";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(query);

            while (rs.next()) {
                c.addItem(rs.getString("degree_type"));
            }
        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end of the function

    //validation on add student panel
    protected void formValidation(
            String condeNr,
            String name,
            String fname,
            String dob,
            String tizkera,
            String photo
    ) {
        addNewStudent addNew_student = new addNewStudent();

        if (condeNr.equals("") || name.equals("") || fname.equals("") || dob.equals("")
                || tizkera.equals("") || photo.equals("")) {
            JOptionPane.showMessageDialog(addNew_student, "لطفن تمام فیلد ها را خانه  پری کنید!");
        }

    }//end

    //################## END OF THE GENRERAL FUNCTIONS OF THE APPLICATION ##################
    //######################## ADD          NEW             SUBJECT ########################   
    //form validation for subjects
    protected void formValidation(String subjectName) {
        add_new_subject newSubject = new add_new_subject();
        if (subjectName.equals("")) {
            JOptionPane.showMessageDialog(newSubject, "لطفن فیلد ها را خانه  پری کنید!");
        }

    }//end

    //insert new subject
    protected void addNewSubject(String subjectName, String teacherName) {
        add_new_subject addNewSubject = new add_new_subject();

        try {

            String query = "SELECT codenr FROM teachers WHERE name='" + teacherName + "'";

            Statement st_ = con.createStatement();

            ResultSet rs_ = st_.executeQuery(query);

            String idTeacher = "";

            while (rs_.next()) {
                idTeacher = rs_.getString("codenr");
            }

            String q_insert = "INSERT INTO `subjects`(`ID`, `subject_name`, "
                    + "`teacher_id_fk`) VALUES (null,?,?)";
            PreparedStatement pst = con.prepareStatement(q_insert);
            pst.setString(1, subjectName);
            pst.setString(2, idTeacher);
            pst.execute();
            System.out.println("Added Successfully");
            JOptionPane.showMessageDialog(addNewSubject, "مضمون درج سیستم شد!");
            con.close();
            admin_dashboard adminDashboard = new admin_dashboard();
            add_new_subject AddNewStudent = new add_new_subject();
            AddNewStudent.dispose();
            adminDashboard.show();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(addNewSubject, "در سیستم مشکل وجود دارد!");
            System.err.println("Function.java: " + ex.getMessage());
        }

    }//end

    //######################## END######################## 
    //######################## ADD NEW STUDENT ########################   
    //add new student function
    protected void addNewData(
            String codeNr,
            String name,
            String fname,
            int dob,
            String tazkiraNr,
            InputStream is,
            int contactNr,
            String email,
            String remark,
            String subjectName,
            String classType,
            String documentType,
            javax.swing.JTable jt,
            JComboBox getSortClass
    ) {

        addNewStudent AddNewStudent = new addNewStudent();

        try {
            String queryGetDocId = "SELECT id FROM documents WHERE document_status='" + documentType + "'";
            //String queryGetDocId = "SELECT * FROM documents";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(queryGetDocId);

            int idDoc = 0;

            while (rs.next()) {
                idDoc = rs.getInt("id");
            }

            String queryGetSubjectId = "SELECT ID FROM subjects WHERE subject_name='" + subjectName + "'";

            Statement st_ = con.createStatement();

            ResultSet rs_ = st_.executeQuery(queryGetSubjectId);

            int idSubject = 0;

            while (rs_.next()) {
                idSubject = rs_.getInt("ID");
            }

            String queryGetClassType = "SELECT id FROM classes WHERE class_type='" + classType + "'";

            Statement st_class = con.createStatement();

            ResultSet rs_class = st_class.executeQuery(queryGetClassType);

            int idClass = 0;

            while (rs_class.next()) {
                idClass = rs_class.getInt("id");
            }

            String q_insert = "INSERT INTO `students`(`codeNr`, `name`, `f_name`, `DoB`, "
                    + "`TazkiraNr`, `photo`, `contact_nr`, `email`, "
                    + "`remark`, `subject_id_fk`, `class_id_fk`,"
                    + " `documents_status_id_fk`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(q_insert);
            pst.setString(1, codeNr);
            pst.setString(2, name);
            pst.setString(3, fname);
            pst.setInt(4, dob);
            pst.setString(5, tazkiraNr);
            pst.setBlob(6, is);
            pst.setInt(7, contactNr);
            pst.setString(8, email);
            pst.setString(9, remark);
            pst.setInt(10, idSubject);
            pst.setInt(11, idClass);
            pst.setInt(12, idDoc);
            pst.execute();
            populateJTable(jt, getSortClass);
            JOptionPane.showMessageDialog(AddNewStudent, "محصل یا کارآموز درج سیستم شد!");
            //con.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(AddNewStudent, "در سیستم مشکل وجود دارد!");
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);

            System.err.println("Function.java: " + ex.getMessage());
        }

    }//end

    //search for update the students, teachers and interns details
    protected void searchPeopleDetails(
            String searchTarget,
            String search_option,
            String keyword,
            JTextField txtcodeNr,
            JTextField txtName,
            JTextField txtfname,
            JTextField txtLastName,
            JTextField txtdob,
            JTextField txtTazkira,
            JTextField txtMobileNr,
            JTextField txtEmail,
            JTextArea txtRemark,
            JComboBox comSubject,
            JComboBox comClass,
            JComboBox comDocument,
            JComboBox comDegree
    ) {
        admin_dashboard adminDashBoard = new admin_dashboard();

        if (searchTarget.equals("کار آموز")) {

            if (search_option.equals("کود نمبر")) {
                try {
                    String query = "SELECT*FROM studentslist_vw WHERE `کود نمبر`='"
                            + keyword + "'";

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(query);

                    if (rs.next()) {
                        txtcodeNr.setText(rs.getString("کود نمبر"));
                        txtName.setText(rs.getString("اسم"));
                        txtfname.setText(rs.getString("ولد"));

                        txtdob.setText(Integer.toString(rs.getInt("سال تولد")));
                        txtTazkira.setText(rs.getString("نمبر تذکره"));
                        txtRemark.setText(rs.getString("ملاحظات"));
                        comSubject.setSelectedItem(rs.getString("مضمون"));
                        comClass.setSelectedItem(rs.getString("صنف"));
                        comDocument.setSelectedItem(rs.getString("اسناد"));
                    } else if (!(rs.next())) {
                        JOptionPane.showMessageDialog(adminDashBoard, "اطلاعات کود نمبر وارد شده در سیستم نیست!");
                        txtcodeNr.setText("");
                        txtName.setText("");
                        txtfname.setText("");
                        txtdob.setText("");
                        txtTazkira.setText("");
                        txtRemark.setText("");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(adminDashBoard, "در سیستم مشکل وجود دارد!");
                    System.err.print("FUNCTION: " + ex);
                    //Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else if (search_option.equals("نمبر تذکره")) {

                try {
                    String query = "SELECT*FROM studentslist_vw WHERE `نمبر تذکره`='"
                            + keyword + "'";

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(query);

                    if (rs.next()) {
                        txtcodeNr.setText(rs.getString("کود نمبر"));
                        txtName.setText(rs.getString("اسم"));
                        txtfname.setText(rs.getString("ولد"));
                        txtdob.setText(Integer.toString(rs.getInt("سال تولد")));
                        txtTazkira.setText(rs.getString("نمبر تذکره"));
                        txtRemark.setText(rs.getString("ملاحظات"));
                        comSubject.setSelectedItem(rs.getString("مضمون"));
                        comClass.setSelectedItem(rs.getString("صنف"));
                        comDocument.setSelectedItem(rs.getString("اسناد"));
                    } else if (!(rs.next())) {
                        JOptionPane.showMessageDialog(adminDashBoard, "اطلاعات تذکره نمبر وارد شده در سیستم نیست!");
                        txtcodeNr.setText("");
                        txtName.setText("");
                        txtfname.setText("");
                        txtdob.setText("");
                        txtTazkira.setText("");
                        txtRemark.setText("");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(adminDashBoard, "در سیستم مشکل وجود دارد!");
                    System.err.print("FUNCTION: " + ex);
                    //Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        } else if (searchTarget.equals("آموزگار")) {
            if (search_option.equals("کود نمبر")) {
                try {
                    String query = "SELECT*FROM teachers_detailsvw WHERE `codenr`='"
                            + keyword + "'";

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(query);

                    if (rs.next()) {
                        txtcodeNr.setText(rs.getString("codenr"));
                        txtName.setText(rs.getString("name"));
                        txtfname.setText(rs.getString("f_name"));
                        txtLastName.setText(rs.getString("lastname"));
                        txtTazkira.setText(rs.getString("tazkira_nr"));
                        txtMobileNr.setText(rs.getString("ContactNr"));
                        txtEmail.setText(rs.getString("email_address"));
                        txtdob.setText(Integer.toString(rs.getInt("Dob")));
                        comDocument.setSelectedItem(rs.getString("document_status"));
                        comDegree.setSelectedItem(rs.getString("degree_type"));
                        comSubject.setEnabled(false);
                        comClass.setEnabled(false);
                        txtRemark.setEnabled(false);
                    } else if (!(rs.next())) {
                        JOptionPane.showMessageDialog(adminDashBoard, "اطلاعات کود نمبر وارد شده در سیستم نیست!");
                        txtcodeNr.setText("");
                        txtName.setText("");
                        txtfname.setText("");
                        txtLastName.setText("");
                        txtdob.setText("");
                        txtTazkira.setText("");
                        txtMobileNr.setText("");
                        txtEmail.setText("");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(adminDashBoard, "در سیستم مشکل وجود دارد!");
                    System.err.print("FUNCTION: " + ex);
                    //Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
                }
            } else if (search_option.equals("نمبر تذکره")) {

                try {
                    String query = "SELECT*FROM studentslist_vw WHERE `نمبر تذکره`='"
                            + keyword + "'";

                    Statement st = con.createStatement();

                    ResultSet rs = st.executeQuery(query);

                    if (rs.next()) {
                        txtcodeNr.setText(rs.getString("کود نمبر"));
                        txtName.setText(rs.getString("اسم"));
                        txtfname.setText(rs.getString("ولد"));
                        txtdob.setText(Integer.toString(rs.getInt("سال تولد")));
                        txtTazkira.setText(rs.getString("نمبر تذکره"));
                        txtRemark.setText(rs.getString("ملاحظات"));
                        comSubject.setSelectedItem(rs.getString("مضمون"));
                        comClass.setSelectedItem(rs.getString("صنف"));
                        comDocument.setSelectedItem(rs.getString("اسناد"));
                    } else if (!(rs.next())) {
                        JOptionPane.showMessageDialog(adminDashBoard, "اطلاعات تذکره نمبر وارد شده در سیستم نیست!");
                        txtcodeNr.setText("");
                        txtName.setText("");
                        txtfname.setText("");
                        txtdob.setText("");
                        txtTazkira.setText("");
                        txtRemark.setText("");
                    }
                } catch (SQLException ex) {
                    JOptionPane.showMessageDialog(adminDashBoard, "در سیستم مشکل وجود دارد!");
                    System.err.print("FUNCTION: " + ex);
                    //Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
                }
            }
        }
    }

//UPDATE THE STUDENT 
    protected void doOperation(
            JComboBox getSearchOption,
            String getSearchKey,
            JTextField txtcodeNr,
            JTextField txtName,
            JTextField txtfname,
            JTextField txtdob,
            JTextField txtTazkira,
            JTextArea txtRemark,
            JComboBox comSubject,
            JComboBox comClass,
            JComboBox comDocument,
            javax.swing.JTable jt,
            JComboBox getSortClass
    ) {

        try {

            admin_dashboard adminDash = new admin_dashboard();

            if (getSearchOption.getSelectedItem().toString().equals("کود نمبر")) {

                String queryGetDocId = "SELECT id FROM documents WHERE document_status='"
                        + comDocument.getSelectedItem().toString() + "'";

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(queryGetDocId);

                int idDoc = 0;

                while (rs.next()) {
                    idDoc = rs.getInt("id");
                }

                String queryGetSubjectId = "SELECT ID FROM subjects WHERE subject_name='"
                        + comSubject.getSelectedItem().toString() + "'";

                Statement st_ = con.createStatement();

                ResultSet rs_ = st_.executeQuery(queryGetSubjectId);

                int idSubject = 0;

                while (rs_.next()) {
                    idSubject = rs_.getInt("ID");
                }

                String queryGetClassType = "SELECT id FROM classes WHERE class_type='"
                        + comClass.getSelectedItem().toString() + "'";

                Statement st_class = con.createStatement();

                ResultSet rs_class = st_class.executeQuery(queryGetClassType);

                int idClass = 0;

                while (rs_class.next()) {
                    idClass = rs_class.getInt("id");
                }

                String queryUpdate = "UPDATE `students` SET "
                        + "`codeNr`=?,"
                        + "`name`=?,"
                        + "`f_name`=?,"
                        + "`DoB`=?,"
                        + "`TazkiraNr`=?,"
                        + "`remark`=?,"
                        + "`subject_id_fk`=?,"
                        + "`class_id_fk`=?,"
                        + "`documents_status_id_fk`=? "
                        + "WHERE `codeNr`='" + getSearchKey + "'";

                PreparedStatement ps = con.prepareStatement(queryUpdate);

                ps.setString(1, txtcodeNr.getText());
                ps.setString(2, txtName.getText());
                ps.setString(3, txtfname.getText());
                ps.setString(4, txtdob.getText());
                ps.setString(5, txtTazkira.getText());
                ps.setString(6, txtRemark.getText());
                ps.setInt(7, idSubject);
                ps.setInt(8, idClass);
                ps.setInt(9, idDoc);
                ps.executeUpdate();
                populateJTable(jt, getSortClass);
                JOptionPane.showMessageDialog(adminDash, "معلومات محصل یا کار آموز ترمیم شد!");
                //con.close();
            } else if (getSearchOption.getSelectedItem().toString().equals("نمبر تذکره")) {

                String queryGetDocId = "SELECT id FROM documents WHERE document_status='" + comDocument.getSelectedItem().toString() + "'";

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(queryGetDocId);

                int idDoc = 0;

                while (rs.next()) {
                    idDoc = rs.getInt("id");
                }

                String queryGetSubjectId = "SELECT ID FROM subjects WHERE subject_name='"
                        + comSubject.getSelectedItem().toString() + "'";

                Statement st_ = con.createStatement();

                ResultSet rs_ = st_.executeQuery(queryGetSubjectId);

                int idSubject = 0;

                while (rs_.next()) {
                    idSubject = rs_.getInt("ID");
                }

                String queryGetClassType = "SELECT id FROM classes WHERE class_type='"
                        + comClass.getSelectedItem().toString() + "'";

                Statement st_class = con.createStatement();

                ResultSet rs_class = st_class.executeQuery(queryGetClassType);

                int idClass = 0;

                while (rs_class.next()) {
                    idClass = rs_class.getInt("id");
                }

                String queryUpdate = "UPDATE `students` SET "
                        + "`codeNr`=?,"
                        + "`name`=?,"
                        + "`f_name`=?,"
                        + "`DoB`=?,"
                        + "`TazkiraNr`=?,"
                        + "`remark`=?,"
                        + "`subject_id_fk`=?,"
                        + "`class_id_fk`=?,"
                        + "`documents_status_id_fk`=? "
                        + "WHERE `TazkiraNr`='" + getSearchKey + "'";

                PreparedStatement ps = con.prepareStatement(queryUpdate);

                ps.setString(1, txtcodeNr.getText());
                ps.setString(2, txtName.getText());
                ps.setString(3, txtfname.getText());
                ps.setString(4, txtdob.getText());
                ps.setString(5, txtTazkira.getText());
                ps.setString(6, txtRemark.getText());
                ps.setInt(7, idSubject);
                ps.setInt(8, idClass);
                ps.setInt(9, idDoc);
                ps.executeUpdate();
                populateJTable(jt, getSortClass);
                JOptionPane.showMessageDialog(adminDash, "معلومات محصل یا کار آموز ترمیم شد!");
                //con.close();
            }

        } catch (SQLException ex) {
            admin_dashboard adminDash = new admin_dashboard();

            JOptionPane.showMessageDialog(adminDash, "در سیستم مشکل وجود دارد!");
            //Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);

            System.err.println("Function.java: " + ex.getMessage());
        }

    }

    
    //update teacher details
    
    protected void doOperation(
            JComboBox getSearchOption,
            String getSearchKey,
            JTextField txtcodeNr,
            JTextField txtName,
            JTextField txtfname,
            JTextField txtLastName,
            JTextField txtdob,
            JTextField txtTazkira,
            JTextField txtMobNr,
            JTextField txtEmail,
            JComboBox comDocument,
            JComboBox comDegree,
            javax.swing.JTable jt,
            JComboBox getSortClass
    ){
    
            try {

            admin_dashboard adminDash = new admin_dashboard();

            if (getSearchOption.getSelectedItem().toString().equals("کود نمبر")) {

                String queryGetDocId = "SELECT id FROM documents WHERE document_status='"
                        + comDocument.getSelectedItem().toString() + "'";

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(queryGetDocId);

                int idDoc = 0;

                while (rs.next()) {
                    idDoc = rs.getInt("id");
                }

                
                String queryGetDegId="SELECT id FROM degree_documents WHERE degree_type='"
                        + comDegree.getSelectedItem().toString() + "'";
                
                
                Statement stD = con.createStatement();

                ResultSet rsD = stD.executeQuery(queryGetDegId);

                int idDeg = 0;

                while (rsD.next()) {
                    idDeg = rsD.getInt("id");
                }

                String queryUpdate = "UPDATE `teachers` SET "
                        + "`codenr`=?,"
                        + "`name`=?,"
                        + "`f_name`=?,"
                        + "`lastname`=?,"
                        + "`tazkira_nr`=?,"
                        + "`Dob`=?,"
                        + "`ContactNr`=?,"
                        + "`email_address`=?,"
                        + "`document_id_fk`=?,"
                        + "`degree_id_fk`=?"
                        + "WHERE `codenr`='" + getSearchKey + "'";

                PreparedStatement ps = con.prepareStatement(queryUpdate);

                ps.setString(1, txtcodeNr.getText());
                ps.setString(2, txtName.getText());
                ps.setString(3, txtfname.getText());
                ps.setString(4, txtLastName.getText());
                ps.setString(5, txtTazkira.getText());
                ps.setString(6, txtdob.getText());
                ps.setString(7, txtMobNr.getText());
                ps.setString(8, txtEmail.getText());
                ps.setInt(9, idDoc);
                ps.setInt(10, idDeg);
                ps.executeUpdate();
                populateJTable(jt, getSortClass);
                JOptionPane.showMessageDialog(adminDash, "معلومات ترمیم شد!");
                //con.close();
            } else if (getSearchOption.getSelectedItem().toString().equals("نمبر تذکره")) {

                String queryGetDocId = "SELECT id FROM documents WHERE document_status='"
                        + comDocument.getSelectedItem().toString() + "'";

                Statement st = con.createStatement();

                ResultSet rs = st.executeQuery(queryGetDocId);

                int idDoc = 0;

                while (rs.next()) {
                    idDoc = rs.getInt("id");
                }

                
                String queryGetDegId="SELECT id FROM degree_documents WHERE degree_type='"
                        + comDegree.getSelectedItem().toString() + "'";
                
                
                Statement stD = con.createStatement();

                ResultSet rsD = stD.executeQuery(queryGetDegId);

                int idDeg = 0;

                while (rsD.next()) {
                    idDeg = rsD.getInt("id");
                }

                String queryUpdate = "UPDATE `teachers` SET "
                        + "`codenr`=?,"
                        + "`name`=?,"
                        + "`f_name`=?,"
                        + "`lastname`=?,"
                        + "`tazkira_nr`=?,"                        
                        + "`Dob`=?,"
                        +"`ContactNr`=?,"
                        +"`email_address`=?,"
                        + "`document_id_fk`=?,"
                        + "`degree_id_fk`=?"
                        + "WHERE `tazkira_nr`='" + getSearchKey + "'";

                PreparedStatement ps = con.prepareStatement(queryUpdate);

                ps.setString(1, txtcodeNr.getText());
                ps.setString(2, txtName.getText());
                ps.setString(3, txtfname.getText());
                ps.setString(4, txtLastName.getText());
                ps.setString(5, txtTazkira.getText());
                ps.setString(6, txtdob.getText());
                ps.setString(7, txtMobNr.getText());
                ps.setString(8, txtEmail.getText());
                ps.setInt(9, idDoc);
                ps.setInt(10, idDeg);
                ps.executeUpdate();
                populateJTable(jt, getSortClass);
                JOptionPane.showMessageDialog(adminDash, "معلومات ترمیم شد!");
 
            }

        } catch (SQLException ex) {
            admin_dashboard adminDash = new admin_dashboard();

            JOptionPane.showMessageDialog(adminDash, "در سیستم مشکل وجود دارد!");
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);

            System.err.println("Function.java: " + ex.getMessage());
        }

    
    }//end
    
    
    //delete student data
    protected void doOperation(JComboBox getSearchOption,
            String searchKey,
            javax.swing.JTable jt,
            JComboBox getSortClass
    ) {

        try {
            admin_dashboard adminDash = new admin_dashboard();
            if (getSearchOption.getSelectedItem().toString().equals("کود نمبر")) {

                String query = "DELETE FROM `students` WHERE `codeNr`='" + searchKey + "'";
                PreparedStatement ps = con.prepareStatement(query);
                ps.execute();
                populateJTable(jt, getSortClass);
                JOptionPane.showMessageDialog(adminDash, "معلومات محصل یا کار آموز حذف شد!");
                //con.close();
            } else if (getSearchOption.getSelectedItem().toString().equals("نمبر تذکره")) {

                String query = "DELETE FROM `students` WHERE `TazkiraNr`='" + searchKey + "'";
                PreparedStatement ps = con.prepareStatement(query);
                ps.execute();
                populateJTable(jt, getSortClass);
                JOptionPane.showMessageDialog(adminDash, "معلومات محصل یا کار آموز حذف شد!");
                //con.close();
            }

        } catch (SQLException ex) {
            admin_dashboard adminDash = new admin_dashboard();

            JOptionPane.showMessageDialog(adminDash, "در سیستم مشکل وجود دارد!");
            //Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);

            System.err.println("Function.java: " + ex.getMessage());
        }

    }

    protected void typeDataInAlphabet(KeyEvent evt, JFrame frame) {

        char ch = evt.getKeyChar();
        if (Character.isDigit(ch)) {
            JOptionPane.showMessageDialog(frame, "لطفن اسم به حروف درج شود!");
        }
    }

    protected void typeDataInNumeric(KeyEvent evt, JFrame frame, JTextField tf) {

        String value = tf.getText();
        int l = value.length();
        if (evt.getKeyChar() >= '0' && evt.getKeyChar() <= 9) {
            return;
        } else {

            JOptionPane.showMessageDialog(frame, "لطفن سال تولد به ارقام درج شود!");

        }

    }

    //bind table for all students and interns @ epek int inc
    protected ArrayList<Person> BindTable(String sortStudent) {
        ArrayList<Person> list = new ArrayList<Person>();
        Statement st;
        ResultSet rs;
        if (sortStudent.equals("تمام صنوف")) {
            try {
                st = con.createStatement();
                rs = st.executeQuery("SELECT * FROM epekmis.studentlistvw");
                Person s;
                while (rs.next()) {

                    s = new Person(
                            rs.getString("document_status"),
                            rs.getString("class_type"),
                            rs.getString("subject_name"),
                            rs.getString("remark"),
                            rs.getString("email"),
                            rs.getInt("contactno"),
                            rs.getBytes("photo"),
                            rs.getString("TazkiraNr"),
                            rs.getInt("DoB"),
                            rs.getString("f_name"),
                            rs.getString("name"),
                            rs.getString("codeNr")
                    );
                    list.add(s);
                }

            } catch (SQLException ex) {
                Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else if (sortStudent.equals("کامپیوتر")) {

            try {
                st = con.createStatement();
                rs = st.executeQuery("SELECT * FROM epekmis.studentlistvw WHERE subject_name='" + sortStudent + "'");
                Person s;
                while (rs.next()) {

                    s = new Person(
                            rs.getString("document_status"),
                            rs.getString("class_type"),
                            rs.getString("subject_name"),
                            rs.getString("remark"),
                            rs.getString("email"),
                            rs.getInt("contactno"),
                            rs.getBytes("photo"),
                            rs.getString("TazkiraNr"),
                            rs.getInt("DoB"),
                            rs.getString("f_name"),
                            rs.getString("name"),
                            rs.getString("codeNr")
                    );
                    list.add(s);
                }

            } catch (SQLException ex) {
                Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
            }
        } else if (sortStudent.equals("خیاطی")) {

            try {
                st = con.createStatement();
                rs = st.executeQuery("SELECT * FROM epekmis.studentlistvw WHERE subject_name='" + sortStudent + "'");
                Person s;
                while (rs.next()) {

                    s = new Person(
                            rs.getString("document_status"),
                            rs.getString("class_type"),
                            rs.getString("subject_name"),
                            rs.getString("remark"),
                            rs.getString("email"),
                            rs.getInt("contactno"),
                            rs.getBytes("photo"),
                            rs.getString("TazkiraNr"),
                            rs.getInt("DoB"),
                            rs.getString("f_name"),
                            rs.getString("name"),
                            rs.getString("codeNr")
                    );
                    list.add(s);
                }

            } catch (SQLException ex) {
                Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
            }

        }
        return list;

    }

    //populate table for students
    @Override
    public void populateJTable(javax.swing.JTable jt, JComboBox getSortTypeCombo) {

        String sortClass = getSortTypeCombo.getSelectedItem().toString();

        ArrayList<Person> list = BindTable(sortClass);
        String[] columnName = {"اسناد", "صنف", "مضمون", "ملاحظات", "ایمیل", "شماره تماس",
            "عکس", "تذکره", "سال تولد", "ولد", "اسم", "کود نمبر"};
        Object[][] rows = new Object[list.size()][12];

        for (int i = 0; i < list.size(); i++) {
            rows[i][0] = list.get(i).getDocumentType();
            rows[i][1] = list.get(i).getClassName();
            rows[i][2] = list.get(i).getSubjectName();
            rows[i][3] = list.get(i).getRemarks();
            rows[i][4] = list.get(i).getEmail();
            rows[i][5] = list.get(i).getContact_nr();
            if (list.get(i).getImage() != null) {
                ImageIcon image = new ImageIcon(new ImageIcon(list.get(i).
                        getImage()).getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH));
                rows[i][6] = image;
            } else {
                rows[i][6] = null;

            }
            rows[i][7] = list.get(i).getTazkiraNr();
            rows[i][8] = list.get(i).getDob();
            rows[i][9] = list.get(i).getFname();
            rows[i][10] = list.get(i).getName();
            rows[i][11] = list.get(i).getCodenr();

        }

        theModel model = new theModel(rows, columnName);
        jt.setModel(model);
        jt.setRowHeight(120);
        jt.getColumnModel().getColumn(6).setPreferredWidth(150);
    }

    //bind the teachers details for the JTable
    protected ArrayList<Person> BindTable() {

        ArrayList<Person> list = new ArrayList<Person>();
        Statement st;
        ResultSet rs;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM epekmis.teachers_detailsVW");
            Person t;
            while (rs.next()) {

                t = new Person(
                        rs.getString("degree_type"),
                        rs.getString("document_status"),
                        rs.getBytes("photo"),
                        rs.getString("email_address"),
                        rs.getInt("ContactNr"),
                        rs.getInt("Dob"),
                        rs.getString("tazkira_nr"),
                        rs.getString("lastname"),
                        rs.getString("f_name"),
                        rs.getString("name"),
                        rs.getString("codenr")
                );
                list.add(t);
            }
        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }
        return list;

    }//end

    //populate table for teachers
    @Override
    public void populateJTable(JTable jt) {

        ArrayList<Person> list = BindTable();
        String[] columnName = {"درجه تحصیل", "اسناد", "عکس", "ایمیل", "تلفون", "سال تولد", "تذکره", "تخلص",
            "ولد", "اسم", "کود نمبر"};
        Object[][] rows = new Object[list.size()][11];

        for (int i = 0; i < list.size(); i++) {
            rows[i][0] = list.get(i).getDegree_();
            rows[i][1] = list.get(i).getDocumentType();
            if (list.get(i).getImage() != null) {
                ImageIcon image = new ImageIcon(new ImageIcon(list.get(i).
                        getImage()).getImage().getScaledInstance(150, 120, Image.SCALE_SMOOTH));
                rows[i][2] = image;
            } else {
                rows[i][2] = null;

            }
            rows[i][3] = list.get(i).getEmail();
            rows[i][4] = list.get(i).getContact_nr();
            rows[i][5] = list.get(i).getDob();
            rows[i][6] = list.get(i).getTazkiraNr();
            rows[i][7] = list.get(i).getLast_name();
            rows[i][8] = list.get(i).getFname();
            rows[i][9] = list.get(i).getName();
            rows[i][10] = list.get(i).getCodenr();

        }

        theModel model = new theModel(rows, columnName);
        jt.setModel(model);
        jt.setRowHeight(120);
        jt.getColumnModel().getColumn(6).setPreferredWidth(150);
    }

    //Insert new teacher details
    protected void addNewData(
            String code_nr,
            String name_,
            String fname_,
            String lastname_,
            String tazkira_no,
            int dob,
            String contactNo,
            String email_address,
            InputStream is,
            String documentType,
            String degree_Type,
            javax.swing.JTable jt
    ) {

        addNewStudent AddNewStudent = new addNewStudent();

        try {
            String queryGetDocId = "SELECT id FROM documents WHERE document_status='" + documentType + "'";

            Statement st = con.createStatement();

            ResultSet rs = st.executeQuery(queryGetDocId);

            int idDoc = 0;

            while (rs.next()) {
                idDoc = rs.getInt("id");
            }

            String queryGetDegreeId = "SELECT id FROM degree_documents WHERE degree_type='" + degree_Type + "'";

            Statement st_ = con.createStatement();

            ResultSet rs_ = st_.executeQuery(queryGetDegreeId);

            int idDegree_doc = 0;

            while (rs_.next()) {
                idDegree_doc = rs_.getInt("id");
            }
            String q_insert = "INSERT INTO `teachers`(`codenr`, `name`, `f_name`, `lastname`, "
                    + "`tazkira_nr`, `Dob`, `ContactNr`, `email_address`, `photo`, "
                    + "`document_id_fk`, `degree_id_fk`) "
                    + "VALUES (?,?,?,?,?,?,?,?,?,?,?)";

            PreparedStatement pst = con.prepareStatement(q_insert);

            pst.setString(1, code_nr);
            pst.setString(2, name_);
            pst.setString(3, fname_);
            pst.setString(4, lastname_);
            pst.setString(5, tazkira_no);
            pst.setInt(6, dob);
            pst.setString(7, contactNo);
            pst.setString(8, email_address);
            pst.setBlob(9, is);
            pst.setInt(10, idDegree_doc);
            pst.setInt(11, idDoc);
            pst.execute();
            populateJTable(jt);
            JOptionPane.showMessageDialog(AddNewStudent, "استاد درج سیستم شد!");
            //con.close();
        } catch (SQLException ex) {
            JOptionPane.showMessageDialog(AddNewStudent, "در سیستم مشکل وجود دارد!");
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);

            System.err.println("Function.java: " + ex.getMessage());
        }

    }

    @Override
    public void checkDataBaseConnection(JFrame f) {
        databaseDetails dbDet = new databaseDetails();
        if (dbDet.flag == false) {
            JOptionPane.showMessageDialog(f, "مشکل در ارتباط با دیتابیس وجود دارد!");
            f.dispose();
        }
    }

    //load subject to the jtable
    public void loadSubjects(JTable jt) {

        Statement st;
        ResultSet rs;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM epekmis.subject_vw");

            DefaultTableModel dm = (DefaultTableModel) jt.getModel();
            while (rs.next()) {

                Object obj[] = {
                    rs.getString("subject_name"),
                    rs.getString("name")
                };
                dm.addRow(obj);

            }

        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }

    }//end of the function

    //search for student details Search Button in dashboard
    protected ArrayList<Person> searchStudentDetails(String keyword) {
        ArrayList<Person> list = new ArrayList<Person>();

        Statement st;
        ResultSet rs;
        try {
            st = con.createStatement();
            rs = st.executeQuery("SELECT * FROM epekmis.studentlistvw WHERE "
                    + "codeNr='" + keyword + "'");
            Person s;
            while (rs.next()) {

                s = new Person(
                        rs.getString("document_status"),
                        rs.getString("class_type"),
                        rs.getString("subject_name"),
                        rs.getString("remark"),
                        rs.getString("email"),
                        rs.getInt("contactno"),
                        rs.getBytes("photo"),
                        rs.getString("TazkiraNr"),
                        rs.getInt("DoB"),
                        rs.getString("f_name"),
                        rs.getString("name"),
                        rs.getString("codeNr")
                );
                list.add(s);
            }

        } catch (SQLException ex) {
            Logger.getLogger(function.class.getName()).log(Level.SEVERE, null, ex);
        }
                return list;

    }

    //####################END OF THE CLASS#####################
}
