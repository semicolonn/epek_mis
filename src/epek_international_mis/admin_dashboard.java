package epek_international_mis;

import java.awt.Color;
import java.awt.Image;
import java.sql.Connection;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.ImageIcon;
import javax.swing.JOptionPane;
import javax.swing.JTextField;

/**
 *
 * @author DE LL
 */
public class admin_dashboard extends javax.swing.JFrame {

    function f = new function();

    public admin_dashboard() {

        initComponents();

        f.checkDataBaseConnection(this);
        f.populateJTable(jTable_studentsInterns, jComboBox_sortSubjectStudents);
        f.populateJTable(jTable_teachersList);
        f.loadClassType(jComboBox_class);
        f.loadSubjects(jTable_subjects);
        f.loadSubjects(jComboBox_subject);
        f.loadDocumentationType(jComboBox_doc);
        f.loadDegreeDetails(jComboBox_degree);
        f.loadSubjects(jComboBox_sortSubjectStudents);
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanelـbody = new javax.swing.JPanel();
        Btnadd_new_teacher = new javax.swing.JButton();
        add_Student = new javax.swing.JButton();
        Btnadd_new_subject = new javax.swing.JButton();
        jTabbedPane_stud_list = new javax.swing.JTabbedPane();
        jPanel_studentsInterns_listvw = new javax.swing.JPanel();
        jButton_printTableData = new javax.swing.JButton();
        jScrollPane2 = new javax.swing.JScrollPane();
        jTable_studentsInterns = new javax.swing.JTable();
        jLabel2 = new javax.swing.JLabel();
        jComboBox_sortSubjectStudents = new javax.swing.JComboBox<>();
        jPanel3 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        jTable_subjects = new javax.swing.JTable();
        jPanel4 = new javax.swing.JPanel();
        jPanel_studentsInterns_listvw1 = new javax.swing.JPanel();
        jButton_printTableData1 = new javax.swing.JButton();
        jScrollPane4 = new javax.swing.JScrollPane();
        jTable_teachersList = new javax.swing.JTable();
        jPanel_tab_crud_op = new javax.swing.JPanel();
        jLabel_codeNr = new javax.swing.JLabel();
        jTextField_codeNr = new javax.swing.JTextField();
        jLabel_name = new javax.swing.JLabel();
        jTextField2_name = new javax.swing.JTextField();
        jLabel3_fname = new javax.swing.JLabel();
        jTextField_fname = new javax.swing.JTextField();
        jTextField_dob = new javax.swing.JTextField();
        jLabel_dob = new javax.swing.JLabel();
        jTextField_tazkira = new javax.swing.JTextField();
        jLabel_tazkira = new javax.swing.JLabel();
        jLabel6 = new javax.swing.JLabel();
        jLabel_class = new javax.swing.JLabel();
        jLabel8_doc = new javax.swing.JLabel();
        jLabel_remarks = new javax.swing.JLabel();
        jLabel11 = new javax.swing.JLabel();
        jTextField_search = new javax.swing.JTextField();
        jButton_update = new javax.swing.JButton();
        jButton_delete = new javax.swing.JButton();
        jButton_searchDetails = new javax.swing.JButton();
        jComboBox_doc = new javax.swing.JComboBox<>();
        jComboBox_subject = new javax.swing.JComboBox<>();
        jComboBox_class = new javax.swing.JComboBox<>();
        jScrollPane3 = new javax.swing.JScrollPane();
        jTextArea_remarks = new javax.swing.JTextArea();
        jComboBox_srchOPTIONS = new javax.swing.JComboBox<>();
        jLabel_contactNr = new javax.swing.JLabel();
        jTextField_contNr = new javax.swing.JTextField();
        jLabel_email = new javax.swing.JLabel();
        jTextField_email = new javax.swing.JTextField();
        jLabel3_fname1 = new javax.swing.JLabel();
        jTextField_lastName = new javax.swing.JTextField();
        jLabel8_doc1 = new javax.swing.JLabel();
        jComboBox_degree = new javax.swing.JComboBox<>();
        jComboBox_UserType = new javax.swing.JComboBox<>();
        jPanel_title = new javax.swing.JPanel();
        jLabel_CompanyTitle = new javax.swing.JLabel();
        jLabel_systemTitle = new javax.swing.JLabel();
        jLabel_logout = new javax.swing.JLabel();
        jLabel_adminDashbrd = new javax.swing.JLabel();
        jPanel_body = new javax.swing.JPanel();
        jMenuBar1 = new javax.swing.JMenuBar();
        jMenu1 = new javax.swing.JMenu();
        jMenu2 = new javax.swing.JMenu();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);
        setTitle("EPEK INT.inc - ADMIN DASHBOARD");
        setResizable(false);

        jPanelـbody.setBackground(new java.awt.Color(21, 0, 105));
        jPanelـbody.setForeground(new java.awt.Color(0, 0, 153));

        Btnadd_new_teacher.setBackground(new java.awt.Color(204, 0, 0));
        Btnadd_new_teacher.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        Btnadd_new_teacher.setForeground(new java.awt.Color(255, 255, 255));
        Btnadd_new_teacher.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/people.png"))); // NOI18N
        Btnadd_new_teacher.setText("معلم جدید");
        Btnadd_new_teacher.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btnadd_new_teacherActionPerformed(evt);
            }
        });

        add_Student.setBackground(new java.awt.Color(204, 0, 0));
        add_Student.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        add_Student.setForeground(new java.awt.Color(255, 255, 255));
        add_Student.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/add-user.png"))); // NOI18N
        add_Student.setText("محصل/کار آموز جدید");
        add_Student.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add_StudentActionPerformed(evt);
            }
        });

        Btnadd_new_subject.setBackground(new java.awt.Color(204, 0, 0));
        Btnadd_new_subject.setFont(new java.awt.Font("Tahoma", 0, 24)); // NOI18N
        Btnadd_new_subject.setForeground(new java.awt.Color(255, 255, 255));
        Btnadd_new_subject.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/book.png"))); // NOI18N
        Btnadd_new_subject.setText("مضمون جدید");
        Btnadd_new_subject.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                Btnadd_new_subjectActionPerformed(evt);
            }
        });

        jTabbedPane_stud_list.setFont(new java.awt.Font("Tahoma", 0, 18)); // NOI18N

        jPanel_studentsInterns_listvw.setBackground(new java.awt.Color(51, 51, 255));

        jButton_printTableData.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButton_printTableData.setForeground(new java.awt.Color(204, 0, 0));
        jButton_printTableData.setText("چاپ");
        jButton_printTableData.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_printTableDataActionPerformed(evt);
            }
        });

        jTable_studentsInterns.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 3, true));
        jTable_studentsInterns.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jTable_studentsInterns.setForeground(new java.awt.Color(204, 0, 0));
        jTable_studentsInterns.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTable_studentsInterns.setToolTipText("لیست محصلین و کارآموزان");
        jTable_studentsInterns.setRowHeight(40);
        jScrollPane2.setViewportView(jTable_studentsInterns);

        jLabel2.setBackground(new java.awt.Color(255, 255, 255));
        jLabel2.setFont(new java.awt.Font("Tahoma", 1, 12)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(255, 255, 255));
        jLabel2.setText("ردیف");

        jComboBox_sortSubjectStudents.setForeground(new java.awt.Color(204, 0, 0));
        jComboBox_sortSubjectStudents.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "تمام صنوف" }));
        jComboBox_sortSubjectStudents.addItemListener(new java.awt.event.ItemListener() {
            public void itemStateChanged(java.awt.event.ItemEvent evt) {
                jComboBox_sortSubjectStudentsItemStateChanged(evt);
            }
        });

        javax.swing.GroupLayout jPanel_studentsInterns_listvwLayout = new javax.swing.GroupLayout(jPanel_studentsInterns_listvw);
        jPanel_studentsInterns_listvw.setLayout(jPanel_studentsInterns_listvwLayout);
        jPanel_studentsInterns_listvwLayout.setHorizontalGroup(
            jPanel_studentsInterns_listvwLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_studentsInterns_listvwLayout.createSequentialGroup()
                .addGroup(jPanel_studentsInterns_listvwLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_studentsInterns_listvwLayout.createSequentialGroup()
                        .addContainerGap()
                        .addComponent(jScrollPane2, javax.swing.GroupLayout.DEFAULT_SIZE, 1056, Short.MAX_VALUE))
                    .addGroup(jPanel_studentsInterns_listvwLayout.createSequentialGroup()
                        .addGap(96, 740, Short.MAX_VALUE)
                        .addComponent(jComboBox_sortSubjectStudents, javax.swing.GroupLayout.PREFERRED_SIZE, 111, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                        .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 64, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(26, 26, 26)
                        .addComponent(jButton_printTableData, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addContainerGap())
        );
        jPanel_studentsInterns_listvwLayout.setVerticalGroup(
            jPanel_studentsInterns_listvwLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_studentsInterns_listvwLayout.createSequentialGroup()
                .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addGroup(jPanel_studentsInterns_listvwLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(jLabel2, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(jButton_printTableData)
                    .addComponent(jComboBox_sortSubjectStudents, javax.swing.GroupLayout.PREFERRED_SIZE, 35, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addContainerGap(90, Short.MAX_VALUE))
        );

        jTabbedPane_stud_list.addTab("لیست محصلین و کارآموزان", jPanel_studentsInterns_listvw);

        jPanel3.setBackground(new java.awt.Color(51, 51, 255));

        jTable_subjects.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jTable_subjects.setForeground(new java.awt.Color(204, 0, 0));
        jTable_subjects.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {
                "مضمون", "کار آموز"
            }
        ));
        jTable_subjects.setToolTipText("لیست مضامین درسی");
        jTable_subjects.setRowHeight(40);
        jTable_subjects.setRowMargin(5);
        jScrollPane1.setViewportView(jTable_subjects);

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel3Layout.createSequentialGroup()
                .addContainerGap(279, Short.MAX_VALUE)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 608, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(189, 189, 189))
        );
        jPanel3Layout.setVerticalGroup(
            jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel3Layout.createSequentialGroup()
                .addGap(85, 85, 85)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 187, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addContainerGap(199, Short.MAX_VALUE))
        );

        jTabbedPane_stud_list.addTab("مضامین", jPanel3);

        jPanel_studentsInterns_listvw1.setBackground(new java.awt.Color(51, 51, 255));

        jButton_printTableData1.setFont(new java.awt.Font("Tahoma", 1, 18)); // NOI18N
        jButton_printTableData1.setForeground(new java.awt.Color(204, 0, 0));
        jButton_printTableData1.setText("چاپ");
        jButton_printTableData1.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_printTableData1ActionPerformed(evt);
            }
        });

        jTable_teachersList.setAutoCreateRowSorter(true);
        jTable_teachersList.setBorder(new javax.swing.border.LineBorder(new java.awt.Color(204, 0, 0), 3, true));
        jTable_teachersList.setFont(new java.awt.Font("Tahoma", 1, 14)); // NOI18N
        jTable_teachersList.setForeground(new java.awt.Color(204, 0, 0));
        jTable_teachersList.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {

            },
            new String [] {

            }
        ));
        jTable_teachersList.setToolTipText("لیست محصلین و کارآموزان");
        jTable_teachersList.setRowHeight(40);
        jScrollPane4.setViewportView(jTable_teachersList);

        javax.swing.GroupLayout jPanel_studentsInterns_listvw1Layout = new javax.swing.GroupLayout(jPanel_studentsInterns_listvw1);
        jPanel_studentsInterns_listvw1.setLayout(jPanel_studentsInterns_listvw1Layout);
        jPanel_studentsInterns_listvw1Layout.setHorizontalGroup(
            jPanel_studentsInterns_listvw1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_studentsInterns_listvw1Layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(jPanel_studentsInterns_listvw1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_studentsInterns_listvw1Layout.createSequentialGroup()
                        .addGap(116, 888, Short.MAX_VALUE)
                        .addComponent(jButton_printTableData1, javax.swing.GroupLayout.PREFERRED_SIZE, 121, javax.swing.GroupLayout.PREFERRED_SIZE))
                    .addComponent(jScrollPane4, javax.swing.GroupLayout.DEFAULT_SIZE, 1009, Short.MAX_VALUE))
                .addContainerGap())
        );
        jPanel_studentsInterns_listvw1Layout.setVerticalGroup(
            jPanel_studentsInterns_listvw1Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_studentsInterns_listvw1Layout.createSequentialGroup()
                .addComponent(jScrollPane4, javax.swing.GroupLayout.PREFERRED_SIZE, 311, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(34, 34, 34)
                .addComponent(jButton_printTableData1)
                .addContainerGap(65, Short.MAX_VALUE))
        );

        javax.swing.GroupLayout jPanel4Layout = new javax.swing.GroupLayout(jPanel4);
        jPanel4.setLayout(jPanel4Layout);
        jPanel4Layout.setHorizontalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1076, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel4Layout.createSequentialGroup()
                    .addGap(0, 0, Short.MAX_VALUE)
                    .addComponent(jPanel_studentsInterns_listvw1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 0, Short.MAX_VALUE)))
        );
        jPanel4Layout.setVerticalGroup(
            jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 471, Short.MAX_VALUE)
            .addGroup(jPanel4Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                .addGroup(jPanel4Layout.createSequentialGroup()
                    .addGap(0, 15, Short.MAX_VALUE)
                    .addComponent(jPanel_studentsInterns_listvw1, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGap(0, 15, Short.MAX_VALUE)))
        );

        jTabbedPane_stud_list.addTab("اساتید", jPanel4);

        jPanel_tab_crud_op.setBackground(new java.awt.Color(51, 51, 255));

        jLabel_codeNr.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_codeNr.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_codeNr.setText("کود نمبر");

        jTextField_codeNr.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel_name.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_name.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_name.setText("اسم");

        jTextField2_name.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel3_fname.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3_fname.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3_fname.setText("ولد");

        jTextField_fname.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jTextField_dob.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel_dob.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_dob.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_dob.setText("سال تولد");

        jTextField_tazkira.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel_tazkira.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_tazkira.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_tazkira.setText("تذکره");

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(255, 255, 255));
        jLabel6.setText("مضمون");

        jLabel_class.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_class.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_class.setText("صنف");

        jLabel8_doc.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel8_doc.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8_doc.setText("اسناد");

        jLabel_remarks.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_remarks.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_remarks.setText("ملاحظات");

        jLabel11.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(255, 255, 255));

        jTextField_search.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jTextField_search.setText("جستجو");
        jTextField_search.setToolTipText("کود نمبر یا تذکره نمبر محصل یا کار اموز");
        jTextField_search.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                jTextField_searchMouseClicked(evt);
            }
        });

        jButton_update.setBackground(new java.awt.Color(51, 255, 0));
        jButton_update.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jButton_update.setText("ترمیم");
        jButton_update.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_updateActionPerformed(evt);
            }
        });

        jButton_delete.setBackground(new java.awt.Color(204, 0, 0));
        jButton_delete.setFont(new java.awt.Font("Tahoma", 1, 11)); // NOI18N
        jButton_delete.setForeground(new java.awt.Color(255, 255, 255));
        jButton_delete.setText("حذف");
        jButton_delete.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_deleteActionPerformed(evt);
            }
        });

        jButton_searchDetails.setBackground(new java.awt.Color(153, 255, 204));
        jButton_searchDetails.setFont(new java.awt.Font("Tahoma", 3, 12)); // NOI18N
        jButton_searchDetails.setText("جستجو");
        jButton_searchDetails.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jButton_searchDetailsActionPerformed(evt);
            }
        });

        jTextArea_remarks.setColumns(20);
        jTextArea_remarks.setRows(5);
        jScrollPane3.setViewportView(jTextArea_remarks);

        jComboBox_srchOPTIONS.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "کود نمبر", "نمبر تذکره" }));

        jLabel_contactNr.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_contactNr.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_contactNr.setText("موبایل");

        jTextField_contNr.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel_email.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel_email.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_email.setText("ایمیل");

        jTextField_email.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel3_fname1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel3_fname1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel3_fname1.setText("تخلص");

        jTextField_lastName.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N

        jLabel8_doc1.setFont(new java.awt.Font("Tahoma", 0, 14)); // NOI18N
        jLabel8_doc1.setForeground(new java.awt.Color(255, 255, 255));
        jLabel8_doc1.setText("درجه تحصیل");

        jComboBox_UserType.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "کار آموز", "آموزگار" }));

        javax.swing.GroupLayout jPanel_tab_crud_opLayout = new javax.swing.GroupLayout(jPanel_tab_crud_op);
        jPanel_tab_crud_op.setLayout(jPanel_tab_crud_opLayout);
        jPanel_tab_crud_opLayout.setHorizontalGroup(
            jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                        .addGap(107, 107, 107)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addComponent(jScrollPane3)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel_remarks))
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addComponent(jButton_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jButton_update, javax.swing.GroupLayout.PREFERRED_SIZE, 96, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(59, 59, 59)))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                            .addComponent(jComboBox_doc, 0, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                            .addComponent(jComboBox_class, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGap(18, 18, 18)
                                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addComponent(jLabel8_doc)
                                            .addComponent(jLabel_class)))
                                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                        .addComponent(jComboBox_subject, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel6))
                                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                        .addComponent(jTextField_contNr, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel_contactNr))
                                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                        .addComponent(jTextField_email, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addGap(18, 18, 18)
                                        .addComponent(jLabel_email)))
                                .addGap(69, 69, 69))
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addComponent(jComboBox_degree, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                .addComponent(jLabel8_doc1)
                                .addGap(38, 38, 38))))
                    .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_tab_crud_opLayout.createSequentialGroup()
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addComponent(jComboBox_UserType, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)))
                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                        .addGap(15, 15, 15)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                        .addComponent(jTextField_fname, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel3_fname))
                                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.TRAILING, false)
                                            .addComponent(jTextField_codeNr)
                                            .addComponent(jTextField2_name, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE))
                                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                                .addComponent(jLabel_name))
                                            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_tab_crud_opLayout.createSequentialGroup()
                                                .addGap(10, 10, 10)
                                                .addComponent(jLabel_codeNr))))
                                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                        .addComponent(jTextField_lastName, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(jLabel3_fname1)))
                                .addGap(98, 98, 98)
                                .addComponent(jLabel11))
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addComponent(jTextField_tazkira, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(18, 18, 18)
                                .addComponent(jLabel_tazkira))
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addComponent(jTextField_dob, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                .addComponent(jLabel_dob))))
                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                        .addComponent(jComboBox_srchOPTIONS, javax.swing.GroupLayout.PREFERRED_SIZE, 97, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jTextField_search, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 178, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jButton_searchDetails, javax.swing.GroupLayout.Alignment.TRAILING, javax.swing.GroupLayout.PREFERRED_SIZE, 95, javax.swing.GroupLayout.PREFERRED_SIZE))))
                .addGap(26, 26, 26))
        );
        jPanel_tab_crud_opLayout.setVerticalGroup(
            jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel_tab_crud_opLayout.createSequentialGroup()
                .addGap(21, 21, 21)
                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField_search)
                    .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                        .addComponent(jComboBox_srchOPTIONS, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addComponent(jComboBox_UserType, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addComponent(jButton_searchDetails, javax.swing.GroupLayout.PREFERRED_SIZE, 31, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(18, 18, 18)
                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel11)
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTextField_codeNr, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_codeNr))
                                .addGap(15, 15, 15)
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField2_name, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_name))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField_fname, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3_fname))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField_lastName, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel3_fname1)))
                            .addComponent(jLabel_remarks)
                            .addComponent(jScrollPane3, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addGap(0, 0, Short.MAX_VALUE)
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jButton_delete, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jButton_update, javax.swing.GroupLayout.PREFERRED_SIZE, 32, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jTextField_dob, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_dob))
                                .addGap(18, 18, 18)
                                .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                                    .addComponent(jTextField_tazkira, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addComponent(jLabel_tazkira))
                                .addGap(0, 0, Short.MAX_VALUE)))
                        .addGap(129, 129, 129))
                    .addGroup(jPanel_tab_crud_opLayout.createSequentialGroup()
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_contNr, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_contactNr))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jTextField_email, javax.swing.GroupLayout.PREFERRED_SIZE, 29, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel_email))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel6)
                            .addComponent(jComboBox_subject, javax.swing.GroupLayout.PREFERRED_SIZE, 30, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jLabel_class)
                            .addComponent(jComboBox_class, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addComponent(jLabel8_doc)
                            .addComponent(jComboBox_doc, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE))
                        .addGap(18, 18, 18)
                        .addGroup(jPanel_tab_crud_opLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(jComboBox_degree, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                            .addComponent(jLabel8_doc1))
                        .addContainerGap(javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE))))
        );

        jTabbedPane_stud_list.addTab("اصلاح معلومات محصل-کاراموز", jPanel_tab_crud_op);

        javax.swing.GroupLayout jPanelـbodyLayout = new javax.swing.GroupLayout(jPanelـbody);
        jPanelـbody.setLayout(jPanelـbodyLayout);
        jPanelـbodyLayout.setHorizontalGroup(
            jPanelـbodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanelـbodyLayout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jTabbedPane_stud_list)
                .addGap(10, 10, 10)
                .addGroup(jPanelـbodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(Btnadd_new_subject, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(Btnadd_new_teacher, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(add_Student, javax.swing.GroupLayout.PREFERRED_SIZE, 214, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addGap(18, 18, 18))
        );
        jPanelـbodyLayout.setVerticalGroup(
            jPanelـbodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanelـbodyLayout.createSequentialGroup()
                .addGap(19, 19, 19)
                .addGroup(jPanelـbodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(jTabbedPane_stud_list, javax.swing.GroupLayout.PREFERRED_SIZE, 507, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addGroup(jPanelـbodyLayout.createSequentialGroup()
                        .addGap(26, 26, 26)
                        .addComponent(add_Student)
                        .addGap(18, 18, 18)
                        .addComponent(Btnadd_new_subject)
                        .addGap(18, 18, 18)
                        .addComponent(Btnadd_new_teacher)))
                .addContainerGap(50, Short.MAX_VALUE))
        );

        getContentPane().add(jPanelـbody, java.awt.BorderLayout.CENTER);

        jPanel_title.setBackground(new java.awt.Color(51, 51, 255));
        jPanel_title.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel_CompanyTitle.setFont(new java.awt.Font("Lucida Console", 1, 24)); // NOI18N
        jLabel_CompanyTitle.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_CompanyTitle.setIcon(new javax.swing.ImageIcon(getClass().getResource("/images/epeklogo.png"))); // NOI18N
        jPanel_title.add(jLabel_CompanyTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(380, 0, 480, 80));

        jLabel_systemTitle.setFont(new java.awt.Font("Lucida Console", 1, 14)); // NOI18N
        jLabel_systemTitle.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_systemTitle.setText("STUDENT MANAGEMENT INFORMATION SYSTEM");
        jPanel_title.add(jLabel_systemTitle, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 30, 360, -1));

        jLabel_logout.setFont(new java.awt.Font("Lucida Console", 0, 14)); // NOI18N
        jLabel_logout.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_logout.setText("Logout");
        jPanel_title.add(jLabel_logout, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 44, 237, 38));

        jLabel_adminDashbrd.setFont(new java.awt.Font("Lucida Console", 1, 18)); // NOI18N
        jLabel_adminDashbrd.setForeground(new java.awt.Color(255, 255, 255));
        jLabel_adminDashbrd.setText("Admin Dashboard");
        jPanel_title.add(jLabel_adminDashbrd, new org.netbeans.lib.awtextra.AbsoluteConstraints(10, 0, 237, 38));

        getContentPane().add(jPanel_title, java.awt.BorderLayout.PAGE_START);

        jPanel_body.setBackground(new java.awt.Color(0, 0, 204));

        javax.swing.GroupLayout jPanel_bodyLayout = new javax.swing.GroupLayout(jPanel_body);
        jPanel_body.setLayout(jPanel_bodyLayout);
        jPanel_bodyLayout.setHorizontalGroup(
            jPanel_bodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 1333, Short.MAX_VALUE)
        );
        jPanel_bodyLayout.setVerticalGroup(
            jPanel_bodyLayout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 0, Short.MAX_VALUE)
        );

        getContentPane().add(jPanel_body, java.awt.BorderLayout.PAGE_END);

        jMenu1.setText("File");
        jMenuBar1.add(jMenu1);

        jMenu2.setText("Edit");
        jMenuBar1.add(jMenu2);

        setJMenuBar(jMenuBar1);

        pack();
        setLocationRelativeTo(null);
    }// </editor-fold>//GEN-END:initComponents

    private void Btnadd_new_subjectActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btnadd_new_subjectActionPerformed
        add_new_subject addSubject = new add_new_subject();
        this.dispose();
        addSubject.show();
    }//GEN-LAST:event_Btnadd_new_subjectActionPerformed

    private void add_StudentActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_add_StudentActionPerformed
        addNewStudent addStudent = new addNewStudent();
        this.dispose();
        addStudent.show();
    }//GEN-LAST:event_add_StudentActionPerformed

    private void Btnadd_new_teacherActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_Btnadd_new_teacherActionPerformed
        addNewTeacher teacherFrame = new addNewTeacher();
        this.dispose();
        teacherFrame.show();
    }//GEN-LAST:event_Btnadd_new_teacherActionPerformed

    private void jButton_searchDetailsActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_searchDetailsActionPerformed

        if (jTextField_search.getText().equals("جستجو") || jTextField_search.getText().equals("")
                || jTextField_search.equals(null)) {
            JOptionPane.showMessageDialog(rootPane, "لطفن برای جستجو کود نمبر یا تذکره نمبر را وارد سازید!");
        } else {

            f.searchPeopleDetails(
                    jComboBox_UserType.getSelectedItem().toString(),
                    jComboBox_srchOPTIONS.getSelectedItem().toString(),
                    jTextField_search.getText(),
                    jTextField_codeNr,
                    jTextField2_name,
                    jTextField_fname,
                    jTextField_lastName,
                    jTextField_dob,
                    jTextField_tazkira,
                    jTextField_contNr,
                    jTextField_email,
                    jTextArea_remarks,
                    jComboBox_subject,
                    jComboBox_class,
                    jComboBox_doc,
                    jComboBox_degree
            );

        }

    }//GEN-LAST:event_jButton_searchDetailsActionPerformed

    private void jButton_deleteActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_deleteActionPerformed

        if (jTextField_search.getText().equals("") || jTextField_search.getText().equals("جستجو")) {
            JOptionPane.showMessageDialog(rootPane, "کود نمبر یا تذکره نمبر را وارد سازید!");
        } else {
            f.doOperation(jComboBox_srchOPTIONS, jTextField_search.getText(), jTable_studentsInterns, jComboBox_sortSubjectStudents);
        }
    }//GEN-LAST:event_jButton_deleteActionPerformed

    private void jButton_updateActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_updateActionPerformed

        if (jTextField_search.getText().equals("") || jTextField_search.getText().equals("جستجو")) {
            JOptionPane.showMessageDialog(rootPane, "کود نمبر یا تذکره نمبر را وارد سازید!");
        } else {

            if (jComboBox_UserType.getSelectedItem().equals("کار آموز")) {

                //update details
                f.doOperation(
                        jComboBox_srchOPTIONS,
                        jTextField_search.getText(),
                        jTextField_codeNr,
                        jTextField2_name,
                        jTextField_fname,
                        jTextField_dob,
                        jTextField_tazkira,
                        jTextArea_remarks,
                        jComboBox_subject,
                        jComboBox_class,
                        jComboBox_doc,
                        jTable_studentsInterns,
                        jComboBox_sortSubjectStudents
                );
            } else if (jComboBox_UserType.getSelectedItem().equals("آموزگار")) {
                f.doOperation(jComboBox_srchOPTIONS,
                        jTextField_search.getText(),
                        jTextField_codeNr,
                        jTextField2_name,
                        jTextField_fname,
                        jTextField_lastName,
                        jTextField_dob,
                        jTextField_tazkira,
                        jTextField_contNr,
                        jTextField_email,
                        jComboBox_doc,
                        jComboBox_degree,
                        jTable_teachersList,
                        jComboBox_class);
            }
        }
        jTextField_search.setText("");
        jTextField_codeNr.setText("");
        jTextField2_name.setText("");
        jTextField_fname.setText("");
        jTextField_dob.setText("");
        jTextField_tazkira.setText("");
        jTextArea_remarks.setText("");
    }//GEN-LAST:event_jButton_updateActionPerformed

    private void jTextField_searchMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_jTextField_searchMouseClicked
        jTextField_search.setText("");
    }//GEN-LAST:event_jTextField_searchMouseClicked

    private void jButton_printTableDataActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_printTableDataActionPerformed
        JOptionPane.showMessageDialog(rootPane, "Under development!");
    }//GEN-LAST:event_jButton_printTableDataActionPerformed

    private void jButton_printTableData1ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jButton_printTableData1ActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_jButton_printTableData1ActionPerformed

    private void jComboBox_sortSubjectStudentsItemStateChanged(java.awt.event.ItemEvent evt) {//GEN-FIRST:event_jComboBox_sortSubjectStudentsItemStateChanged
        f.populateJTable(jTable_studentsInterns, jComboBox_sortSubjectStudents);
    }//GEN-LAST:event_jComboBox_sortSubjectStudentsItemStateChanged

    /**
     * @param args the command line arguments
     */
    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(admin_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(admin_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(admin_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(admin_dashboard.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new admin_dashboard().setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton Btnadd_new_subject;
    private javax.swing.JButton Btnadd_new_teacher;
    private javax.swing.JButton add_Student;
    private javax.swing.JButton jButton_delete;
    private javax.swing.JButton jButton_printTableData;
    private javax.swing.JButton jButton_printTableData1;
    private javax.swing.JButton jButton_searchDetails;
    private javax.swing.JButton jButton_update;
    private javax.swing.JComboBox<String> jComboBox_UserType;
    private javax.swing.JComboBox<String> jComboBox_class;
    private javax.swing.JComboBox<String> jComboBox_degree;
    private javax.swing.JComboBox<String> jComboBox_doc;
    protected javax.swing.JComboBox<String> jComboBox_sortSubjectStudents;
    private javax.swing.JComboBox<String> jComboBox_srchOPTIONS;
    private javax.swing.JComboBox<String> jComboBox_subject;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel3_fname;
    private javax.swing.JLabel jLabel3_fname1;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8_doc;
    private javax.swing.JLabel jLabel8_doc1;
    private javax.swing.JLabel jLabel_CompanyTitle;
    private javax.swing.JLabel jLabel_adminDashbrd;
    private javax.swing.JLabel jLabel_class;
    private javax.swing.JLabel jLabel_codeNr;
    private javax.swing.JLabel jLabel_contactNr;
    private javax.swing.JLabel jLabel_dob;
    private javax.swing.JLabel jLabel_email;
    private javax.swing.JLabel jLabel_logout;
    private javax.swing.JLabel jLabel_name;
    private javax.swing.JLabel jLabel_remarks;
    private javax.swing.JLabel jLabel_systemTitle;
    private javax.swing.JLabel jLabel_tazkira;
    private javax.swing.JMenu jMenu1;
    private javax.swing.JMenu jMenu2;
    private javax.swing.JMenuBar jMenuBar1;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel_body;
    private javax.swing.JPanel jPanel_studentsInterns_listvw;
    private javax.swing.JPanel jPanel_studentsInterns_listvw1;
    private javax.swing.JPanel jPanel_tab_crud_op;
    private javax.swing.JPanel jPanel_title;
    private javax.swing.JPanel jPanelـbody;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JScrollPane jScrollPane3;
    private javax.swing.JScrollPane jScrollPane4;
    private javax.swing.JTabbedPane jTabbedPane_stud_list;
    public javax.swing.JTable jTable_studentsInterns;
    private javax.swing.JTable jTable_subjects;
    public javax.swing.JTable jTable_teachersList;
    private javax.swing.JTextArea jTextArea_remarks;
    private javax.swing.JTextField jTextField2_name;
    private javax.swing.JTextField jTextField_codeNr;
    private javax.swing.JTextField jTextField_contNr;
    private javax.swing.JTextField jTextField_dob;
    private javax.swing.JTextField jTextField_email;
    private javax.swing.JTextField jTextField_fname;
    private javax.swing.JTextField jTextField_lastName;
    private javax.swing.JTextField jTextField_search;
    private javax.swing.JTextField jTextField_tazkira;
    // End of variables declaration//GEN-END:variables
}
