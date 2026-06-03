package hms.admin;

import com.itextpdf.text.BaseColor;
import com.itextpdf.text.Chunk;
import com.itextpdf.text.DocumentException;
import static com.itextpdf.text.Element.ALIGN_CENTER;
import com.itextpdf.text.FontFactory;
import com.itextpdf.text.PageSize;
import com.itextpdf.text.Paragraph;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import hms.Emp;
import java.awt.Component;
import java.awt.Font;
import java.awt.HeadlessException;
import java.awt.Toolkit;
import java.awt.event.ActionEvent;
import java.io.BufferedOutputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import javax.swing.JDialog;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import javax.swing.Timer;
import javax.swing.filechooser.FileNameExtensionFilter;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.JTableHeader;
import net.proteanit.sql.DbUtils;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class Fees extends javax.swing.JInternalFrame {

    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    public Fees() {
        initComponents();
        setFrameIcon(null);
        conn = hms.db.connect();
        currentDate();
        shotime();
        tableHeader();
        Update_table();
        txtname.requestFocus();
        fees_table.setAutoCreateRowSorter(true);
        Toolkit toolkit = getToolkit();
    }

    public void tableHeader() {
        JTableHeader header1 = fees_table.getTableHeader();
        header1.setFont(new Font("Tahoma", Font.BOLD, 13));
    }

    public static String now(String dateFormat) {
        Calendar cal = Calendar.getInstance();
        SimpleDateFormat sdf = new SimpleDateFormat(dateFormat);
        return sdf.format(cal.getTime());
    }

    public void currentDate() {
        Date d = new Date();
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy MMMM dd");
    }

    public void shotime() {
        new Timer(0, (ActionEvent e) -> {
            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("hh:mm:ss:a");
        }).start();
    }

    private void Update_table() {

        try {
            String sql = "select * from fees";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
            fees_table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {

            try {
                rs.close();
                pst.close();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            }
        }
    }

    static class Chooser extends JFileChooser {

        protected JDialog createDialog(Component parent)
                throws HeadlessException {
            JDialog dlg = super.createDialog(parent);
            dlg.setLocation(500, 300);
            return dlg;
        }
    }

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel1 = new javax.swing.JPanel();
        jPanel7 = new javax.swing.JPanel();
        jLabel6 = new javax.swing.JLabel();
        jLabel8 = new javax.swing.JLabel();
        txtname = new javax.swing.JTextField();
        txtstuid = new javax.swing.JTextField();
        jLabel10 = new javax.swing.JLabel();
        txtmonth = new javax.swing.JComboBox<>();
        txtinvoice = new javax.swing.JTextField();
        jLabel11 = new javax.swing.JLabel();
        jLabel9 = new javax.swing.JLabel();
        add_date = new com.toedter.calendar.JDateChooser();
        jLabel12 = new javax.swing.JLabel();
        txtamount = new javax.swing.JTextField();
        jPanel2 = new javax.swing.JPanel();
        clear_btn = new javax.swing.JButton();
        delete_btn = new javax.swing.JButton();
        update_btn = new javax.swing.JButton();
        add_btn = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        fees_table = new javax.swing.JTable();
        jPanel3 = new javax.swing.JPanel();
        btnpdf = new javax.swing.JButton();
        btnexcel = new javax.swing.JButton();
        btnreset = new javax.swing.JButton();
        txt_search = new javax.swing.JTextField();
        jLabel2 = new javax.swing.JLabel();
        jSeparator1 = new javax.swing.JSeparator();

        setBorder(javax.swing.BorderFactory.createEtchedBorder());
        setVisible(true);

        jPanel1.setBackground(new java.awt.Color(251, 251, 251));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel7.setBackground(new java.awt.Color(251, 251, 251));
        jPanel7.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Add Fees", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 18), new java.awt.Color(32, 40, 53))); // NOI18N
        jPanel7.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel6.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        jLabel6.setForeground(new java.awt.Color(32, 40, 53));
        jLabel6.setText("Student ID:");
        jPanel7.add(jLabel6, new org.netbeans.lib.awtextra.AbsoluteConstraints(80, 30, 80, 31));

        jLabel8.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        jLabel8.setForeground(new java.awt.Color(32, 40, 53));
        jLabel8.setText("Name:");
        jPanel7.add(jLabel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 70, 60, 30));
        jPanel7.add(txtname, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 70, 290, 30));

        txtstuid.setToolTipText("No need to add. System automatic generated.");
        jPanel7.add(txtstuid, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 30, 290, 30));

        jLabel10.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        jLabel10.setForeground(new java.awt.Color(32, 40, 53));
        jLabel10.setText("Month:");
        jPanel7.add(jLabel10, new org.netbeans.lib.awtextra.AbsoluteConstraints(560, 30, 60, 30));

        txtmonth.setModel(new javax.swing.DefaultComboBoxModel<>(new String[] { "Select", "January", "February", "March", "April", "May", "June", "July", "August", "September", "October", "November", "December" }));
        jPanel7.add(txtmonth, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 30, 290, 30));
        jPanel7.add(txtinvoice, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 70, 290, 30));

        jLabel11.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        jLabel11.setForeground(new java.awt.Color(32, 40, 53));
        jLabel11.setText("Invoice No:");
        jPanel7.add(jLabel11, new org.netbeans.lib.awtextra.AbsoluteConstraints(530, 70, 80, 30));

        jLabel9.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        jLabel9.setForeground(new java.awt.Color(32, 40, 53));
        jLabel9.setText("Date:");
        jPanel7.add(jLabel9, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 110, 50, 30));
        jPanel7.add(add_date, new org.netbeans.lib.awtextra.AbsoluteConstraints(170, 110, 290, 30));

        jLabel12.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        jLabel12.setForeground(new java.awt.Color(32, 40, 53));
        jLabel12.setText("Amount:");
        jPanel7.add(jLabel12, new org.netbeans.lib.awtextra.AbsoluteConstraints(550, 110, 70, 30));
        jPanel7.add(txtamount, new org.netbeans.lib.awtextra.AbsoluteConstraints(620, 110, 290, 30));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(""));

        clear_btn.setText("Clear");
        clear_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        clear_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                clear_btnActionPerformed(evt);
            }
        });

        delete_btn.setText("Delete");
        delete_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        delete_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                delete_btnActionPerformed(evt);
            }
        });

        update_btn.setText("Update");
        update_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        update_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                update_btnActionPerformed(evt);
            }
        });

        add_btn.setText("Add Record");
        add_btn.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        add_btn.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                add_btnActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(526, 526, 526)
                .addComponent(add_btn)
                .addGap(11, 11, 11)
                .addComponent(update_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 99, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(11, 11, 11)
                .addComponent(delete_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 108, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(12, 12, 12)
                .addComponent(clear_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 102, javax.swing.GroupLayout.PREFERRED_SIZE))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(8, 8, 8)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addComponent(add_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(update_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(delete_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(clear_btn, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)))
        );

        jPanel7.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 160, 1010, 60));

        jPanel1.add(jPanel7, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, -4, 1010, 220));

        jPanel8.setBackground(new java.awt.Color(251, 251, 251));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Payment Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 18), new java.awt.Color(32, 40, 53))); // NOI18N
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        fees_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object [][] {
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null},
                {null, null, null, null, null, null}
            },
            new String [] {
                "Student_id", "Name", "Date", "Month", "Invoice_no", "Amount"
            }
        ));
        fees_table.getTableHeader().setReorderingAllowed(false);
        fees_table.addMouseListener(new java.awt.event.MouseAdapter() {
            public void mouseClicked(java.awt.event.MouseEvent evt) {
                fees_tableMouseClicked(evt);
            }
        });
        jScrollPane1.setViewportView(fees_table);

        jPanel8.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 41, 970, 160));

        jPanel3.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel3.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnpdf.setText("Export as Pdf");
        btnpdf.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnpdf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnpdfActionPerformed(evt);
            }
        });
        jPanel3.add(btnpdf, new org.netbeans.lib.awtextra.AbsoluteConstraints(670, 10, 140, 38));

        btnexcel.setText("Export to Excel");
        btnexcel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnexcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnexcelActionPerformed(evt);
            }
        });
        jPanel3.add(btnexcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(820, 10, 150, 38));

        btnreset.setText("Reset");
        btnreset.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnreset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnresetActionPerformed(evt);
            }
        });
        jPanel3.add(btnreset, new org.netbeans.lib.awtextra.AbsoluteConstraints(490, 10, 102, 38));

        txt_search.setToolTipText("Type here to search");
        txt_search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) {
                txt_searchKeyReleased(evt);
            }
        });
        jPanel3.add(txt_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(120, 10, 350, 37));

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 15)); // NOI18N
        jLabel2.setForeground(new java.awt.Color(32, 40, 53));
        jLabel2.setText("Student ID: ");
        jPanel3.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(30, 10, 90, 40));

        jSeparator1.setOrientation(javax.swing.SwingConstants.VERTICAL);
        jPanel3.add(jSeparator1, new org.netbeans.lib.awtextra.AbsoluteConstraints(630, 0, 40, 60));

        jPanel8.add(jPanel3, new org.netbeans.lib.awtextra.AbsoluteConstraints(0, 220, 1010, 60));

        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 230, 1010, 280));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1063, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 611, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(0, 392, Short.MAX_VALUE))
        );

        getAccessibleContext().setAccessibleDescription("");

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void add_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_add_btnActionPerformed
        if (!(txtstuid.getText().isEmpty() || txtname.getText().isEmpty() || add_date.getDate() == null || txtmonth.getSelectedItem().equals("Select") || txtinvoice.getText().isEmpty() || txtamount.getText().isEmpty())) {
            try {
                String sql = "insert into fees"
                        + "(Student_id,Name,Date,Month,Invoice_no,Amount) values (?,?,?,?,?,?)";

                pst = conn.prepareStatement(sql);
                pst.setString(1, txtstuid.getText());
                pst.setString(2, txtname.getText());

                SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");
                String date = sdf.format(add_date.getDate());

                pst.setString(3, date);
                pst.setString(4, txtmonth.getSelectedItem().toString());
                pst.setString(5, txtinvoice.getText());
                pst.setString(6, txtamount.getText());

                pst.execute();
                getToolkit().beep();
                JOptionPane.showMessageDialog(null, "Data is saved successfully");

            } catch (HeadlessException | SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            }

            Date currentDate = GregorianCalendar.getInstance().getTime();
            DateFormat df = DateFormat.getDateInstance();
            String dateString = df.format(currentDate);

            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            String timeString = sdf.format(d);

            String value0 = timeString;
            String value1 = dateString;
            int value = Emp.UserId;

            try {

                String reg = "insert into logs (User_id, Date, Status) values ('" + value + "','" + value0 + " / " + value1 + "','New Payments Added')";
                pst = conn.prepareStatement(reg);
                pst.execute();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            } finally {

                try {
                    rs.close();
                    pst.close();

                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, e);
                }
            }
            Update_table();
        } else {
            getToolkit().beep();
            JOptionPane.showMessageDialog(null, "One or more required fields are empty", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_add_btnActionPerformed

    private void update_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_update_btnActionPerformed
        if (!(txtstuid.getText().isEmpty() || txtname.getText().isEmpty() || add_date.getDate() == null || txtmonth.getSelectedItem().equals("Select") || txtinvoice.getText().isEmpty() || txtamount.getText().isEmpty())) {

            getToolkit().beep();
            int p = JOptionPane.showConfirmDialog(null, "Are you sure you want to update?", "Update Record", JOptionPane.YES_NO_OPTION);

            if (p == 0) {

                try {

                    String value1 = txtstuid.getText();
                    String value2 = txtname.getText();

                    SimpleDateFormat sdf = new SimpleDateFormat("yyyy.MM.dd");
                    String date = sdf.format(add_date.getDate());

                    String value3 = date;

                    String value4 = txtmonth.getSelectedItem().toString();
                    String value5 = txtinvoice.getText();
                    String value6 = txtamount.getText();

                    String sql = "update fees set Student_id='" + value1 + "', Name='" + value2 + "', Date='" + value3 + "', "
                            + "Month='" + value4 + "', Invoice_no='" + value5 + "', Amount='" + value6 + "'"
                            + "where Invoice_no='" + value5 + "' ";

                    pst = conn.prepareStatement(sql);
                    pst.execute();
                    getToolkit().beep();
                    JOptionPane.showMessageDialog(null, "Record Updated");

                } catch (HeadlessException | SQLException e) {
                    JOptionPane.showMessageDialog(null, e);
                }

                Date currentDate = GregorianCalendar.getInstance().getTime();
                DateFormat df = DateFormat.getDateInstance();
                String dateString = df.format(currentDate);

                Date d = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
                String timeString = sdf.format(d);

                String value0 = timeString;
                String values = dateString;
                int value = Emp.UserId;

                try {
                    String reg = "insert into logs (User_id, Date, Status) values ('" + value + "','" + value0 + " / " + values + "','Payments Details Updated')";
                    pst = conn.prepareStatement(reg);
                    pst.execute();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, e);
                } finally {

                    try {
                        rs.close();
                        pst.close();

                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
                Update_table();
            }
        } else {
            getToolkit().beep();
            JOptionPane.showMessageDialog(null, "One or more required fields are empty", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_update_btnActionPerformed

    private void delete_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_delete_btnActionPerformed
        if (!(txtstuid.getText().isEmpty() || txtname.getText().isEmpty() || add_date.getDate() == null || txtmonth.getSelectedItem().equals("Select") || txtinvoice.getText().isEmpty() || txtamount.getText().isEmpty())) {

            getToolkit().beep();
            int p = JOptionPane.showConfirmDialog(null, "Are you sure you want to delete record?", "Delete", JOptionPane.YES_NO_OPTION);

            if (p == 0) {
                Date currentDate = GregorianCalendar.getInstance().getTime();
                DateFormat df = DateFormat.getDateInstance();
                String dateString = df.format(currentDate);

                Date d = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
                String timeString = sdf.format(d);

                String value0 = timeString;
                String value1 = dateString;
                int value = Emp.UserId;

                try {
                    String reg = "insert into logs (User_id, Date, Status) values ('" + value + "','" + value0 + " / " + value1 + "','Payments Details Removed')";
                    pst = conn.prepareStatement(reg);
                    pst.execute();
                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, e);
                }
                String sql = "delete from fees where Invoice_no=? ";
                try {
                    pst = conn.prepareStatement(sql);
                    pst.setString(1, txtinvoice.getText());
                    pst.execute();

                    getToolkit().beep();
                    JOptionPane.showMessageDialog(null, "Record Removed");

                } catch (HeadlessException | SQLException e) {
                    JOptionPane.showMessageDialog(null, e);
                } finally {

                    try {
                        rs.close();
                        pst.close();

                    } catch (SQLException e) {
                        JOptionPane.showMessageDialog(null, e);
                    }
                }
                Update_table();
            }
        } else {
            getToolkit().beep();
            JOptionPane.showMessageDialog(null, "One or more required fields are empty", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }//GEN-LAST:event_delete_btnActionPerformed

    private void clear_btnActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_clear_btnActionPerformed
        txtstuid.setText("");
        txtname.setText("");
        add_date.setDate(null);
        txtinvoice.setText("");
        txtamount.setText("");
        txtmonth.setSelectedIndex(0);
    }//GEN-LAST:event_clear_btnActionPerformed

    private void fees_tableMouseClicked(java.awt.event.MouseEvent evt) {//GEN-FIRST:event_fees_tableMouseClicked
        DefaultTableModel model = (DefaultTableModel) fees_table.getModel();
        int SelectedRowIndex = fees_table.getSelectedRow();

        txtstuid.setText(model.getValueAt(SelectedRowIndex, 0).toString());
        txtname.setText(model.getValueAt(SelectedRowIndex, 1).toString());

        try {
            int srow = fees_table.getSelectedRow();
            Date date = new SimpleDateFormat("yyyy.MM.dd").parse((String) model.getValueAt(srow, 2));
            add_date.setDate(date);
        } catch (ParseException e) {
            JOptionPane.showMessageDialog(null, e);
        }

        month = (model.getValueAt(SelectedRowIndex, 3).toString());
        for (int i = 0; i < txtmonth.getItemCount(); i++) {
            if (txtmonth.getItemAt(i).equalsIgnoreCase(month)) {
                txtmonth.setSelectedIndex(i);
            }
        }

        txtinvoice.setText(model.getValueAt(SelectedRowIndex, 4).toString());
        txtamount.setText(model.getValueAt(SelectedRowIndex, 5).toString());
    }//GEN-LAST:event_fees_tableMouseClicked

    private void btnpdfActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnpdfActionPerformed
        String path = "";
    Chooser j = new Chooser();
    j.setDialogTitle("Export as Pdf");
    FileNameExtensionFilter fnef = new FileNameExtensionFilter("PDF FILE", "pdf");
    j.setFileFilter(fnef);
    int pdfChooser = j.showSaveDialog(this);

    if (pdfChooser == JFileChooser.APPROVE_OPTION) {
        path = j.getSelectedFile().getPath();
        com.itextpdf.text.Document doc = new com.itextpdf.text.Document(PageSize.A4);

        try {
            PdfWriter.getInstance(doc, new FileOutputStream(path + ".pdf"));
            doc.open();

            // ✅ Header
            com.itextpdf.text.Font titleFont = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD, 20, new BaseColor(15, 110, 86));
            com.itextpdf.text.Font subFont = FontFactory.getFont(
                FontFactory.HELVETICA, 11, new BaseColor(100, 100, 100));
            com.itextpdf.text.Font boldFont = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD, 11, new BaseColor(30, 30, 30));
            com.itextpdf.text.Font normalFont = FontFactory.getFont(
                FontFactory.HELVETICA, 10, new BaseColor(60, 60, 60));
            com.itextpdf.text.Font whiteFont = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD, 11, BaseColor.WHITE);
            com.itextpdf.text.Font totalFont = FontFactory.getFont(
                FontFactory.HELVETICA_BOLD, 13, new BaseColor(15, 110, 86));

            // HMS Title
            Paragraph title = new Paragraph("HMS · Hostel Management System\n", titleFont);
            title.setAlignment(ALIGN_CENTER);
            doc.add(title);

            Paragraph subtitle = new Paragraph("Student Payment Details Report\n\n", subFont);
            subtitle.setAlignment(ALIGN_CENTER);
            doc.add(subtitle);

            // Date & Generated by
            Calendar cal = new GregorianCalendar();
            String dateStr = cal.get(Calendar.YEAR) + "." + 
                (cal.get(Calendar.MONTH)+1) + "." + 
                cal.get(Calendar.DAY_OF_MONTH);

            Paragraph meta = new Paragraph("Date: " + dateStr + 
                "     Generated by: " + Emp.UserName, subFont);
            meta.setAlignment(ALIGN_CENTER);
            doc.add(meta);
            doc.add(new Paragraph("\n"));

            // ✅ Summary Box
            PdfPTable summaryTable = new PdfPTable(3);
            summaryTable.setWidthPercentage(100);
            summaryTable.setSpacingBefore(10f);
            summaryTable.setSpacingAfter(10f);

            // Total Records
            PdfPCell s1 = new PdfPCell();
            s1.setBackgroundColor(new BaseColor(241, 245, 241));
            s1.setPadding(12f);
            s1.setBorderColor(new BaseColor(200, 220, 200));
            Paragraph s1p = new Paragraph();
            s1p.add(new Chunk("Total Records\n", subFont));
            s1p.add(new Chunk(String.valueOf(fees_table.getRowCount()), titleFont));
            s1.addElement(s1p);
            summaryTable.addCell(s1);

            // Total Amount
            long total = 0;
            for (int i = 0; i < fees_table.getRowCount(); i++) {
                try { total += Long.parseLong(
                    fees_table.getValueAt(i,5).toString().trim()); 
                } catch(Exception e2) {}
            }
            PdfPCell s2 = new PdfPCell();
            s2.setBackgroundColor(new BaseColor(225, 245, 238));
            s2.setPadding(12f);
            s2.setBorderColor(new BaseColor(200, 220, 200));
            Paragraph s2p = new Paragraph();
            s2p.add(new Chunk("Total Amount\n", subFont));
            s2p.add(new Chunk("Rs. " + total, titleFont));
            s2.addElement(s2p);
            summaryTable.addCell(s2);

            // Students
            PdfPCell s3 = new PdfPCell();
            s3.setBackgroundColor(new BaseColor(230, 241, 251));
            s3.setPadding(12f);
            s3.setBorderColor(new BaseColor(200, 220, 200));
            Paragraph s3p = new Paragraph();
            s3p.add(new Chunk("Report By\n", subFont));
            s3p.add(new Chunk(Emp.UserRole, titleFont));
            s3.addElement(s3p);
            summaryTable.addCell(s3);

            doc.add(summaryTable);
            doc.add(new Paragraph("\n"));

            // ✅ Payment Records Table
            PdfPTable tb1 = new PdfPTable(6);
            tb1.setWidthPercentage(100);
            float[] widths = {1.2f, 2f, 1.8f, 1.5f, 1.5f, 1.5f};
            tb1.setWidths(widths);
            tb1.setSpacingBefore(5f);

            // Header Row
            String[] headers = {"Student ID","Name","Date","Month","Invoice No","Amount"};
            for (String h : headers) {
                PdfPCell hCell = new PdfPCell(new Paragraph(h, whiteFont));
                hCell.setBackgroundColor(new BaseColor(15, 110, 86));
                hCell.setPadding(8f);
                hCell.setHorizontalAlignment(ALIGN_CENTER);
                tb1.addCell(hCell);
            }

            // Data Rows
            for (int i = 0; i < fees_table.getRowCount(); i++) {
                BaseColor rowColor = (i % 2 == 0) ? 
                    BaseColor.WHITE : new BaseColor(245, 250, 248);
                    
                for (int col = 0; col < 6; col++) {
                    String val = fees_table.getValueAt(i, col) != null ? 
                        fees_table.getValueAt(i, col).toString() : "";
                    PdfPCell dCell = new PdfPCell(new Paragraph(val, normalFont));
                    dCell.setBackgroundColor(rowColor);
                    dCell.setPadding(7f);
                    dCell.setHorizontalAlignment(col == 5 ? 
                        com.itextpdf.text.Element.ALIGN_RIGHT : ALIGN_CENTER);
                    tb1.addCell(dCell);
                }
            }

            // Total Row
            PdfPCell emptyCell = new PdfPCell(new Paragraph(""));
            emptyCell.setColspan(4);
            emptyCell.setBackgroundColor(new BaseColor(225, 245, 238));
            emptyCell.setBorder(0);
            tb1.addCell(emptyCell);

            PdfPCell totalLabel = new PdfPCell(
                new Paragraph("Grand Total", boldFont));
            totalLabel.setBackgroundColor(new BaseColor(225, 245, 238));
            totalLabel.setPadding(8f);
            totalLabel.setHorizontalAlignment(ALIGN_CENTER);
            tb1.addCell(totalLabel);

            PdfPCell totalVal = new PdfPCell(
                new Paragraph("Rs. " + total, totalFont));
            totalVal.setBackgroundColor(new BaseColor(225, 245, 238));
            totalVal.setPadding(8f);
            totalVal.setHorizontalAlignment(
                com.itextpdf.text.Element.ALIGN_RIGHT);
            tb1.addCell(totalVal);

            doc.add(tb1);

            // Footer
            doc.add(new Paragraph("\n"));
            Paragraph footer = new Paragraph(
                "HMS · Hostel Management System · Page 1 of 1", subFont);
            footer.setAlignment(ALIGN_CENTER);
            doc.add(footer);

            getToolkit().beep();
            JOptionPane.showMessageDialog(null, "Export Successfully!");

        } catch (FileNotFoundException | DocumentException ex) {
            JOptionPane.showMessageDialog(null, ex);
        } finally {
            doc.close();
        }

        // Log
        try {
            Date currentDate = GregorianCalendar.getInstance().getTime();
            DateFormat df = DateFormat.getDateInstance();
            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            int value = Emp.UserId;
            String reg = "insert into logs (User_id,Date,Status) values ('" + 
                value + "','" + sdf.format(d) + " / " + 
                df.format(currentDate) + "','Export payment as PDF')";
            pst = conn.prepareStatement(reg);
            pst.execute();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try { pst.close(); } catch (SQLException e) {}
        }
    }
    }//GEN-LAST:event_btnpdfActionPerformed

    private void btnexcelActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnexcelActionPerformed
        FileOutputStream excelFOU = null;
        BufferedOutputStream excelBOU = null;
        XSSFWorkbook excelJTableExport = null;

        DefaultTableModel model = (DefaultTableModel) fees_table.getModel();

        Chooser excelFileChooser = new Chooser();
        excelFileChooser.setDialogTitle("Export to Excel");
        FileNameExtensionFilter fnef = new FileNameExtensionFilter("EXCEL FILE", "xls", "xlsx", "xlsm");
        excelFileChooser.setFileFilter(fnef);
        int excelChooser = excelFileChooser.showSaveDialog(this);

        if (excelChooser == JFileChooser.APPROVE_OPTION) {

            try {
                excelJTableExport = new XSSFWorkbook();
                XSSFSheet excelSheet = excelJTableExport.createSheet("Student Payment Details Report");
                
                excelSheet.setColumnWidth(0, 8000);
                excelSheet.setColumnWidth(1, 4000);
                excelSheet.setColumnWidth(2, 4000);
                excelSheet.setColumnWidth(3, 4000);
                excelSheet.setColumnWidth(4, 4000);
                excelSheet.setColumnWidth(5, 4000);
                excelSheet.setColumnWidth(6, 4000);

                XSSFRow header = excelSheet.createRow(0);

                for (int i = 0; i < model.getColumnCount(); i++) {
                    XSSFCell cell = header.createCell(i);
                    cell.setCellValue(model.getColumnName(i));
                }

                for (int i = 0; i < model.getRowCount(); i++) {

                    XSSFRow excelRow = excelSheet.createRow(i + 1);

                    for (int j = 0; j < model.getColumnCount(); j++) {
                        XSSFCell excelCell = excelRow.createCell(j);
                        excelCell.setCellValue(model.getValueAt(i, j).toString());
                    }
                }
                excelFOU = new FileOutputStream(excelFileChooser.getSelectedFile() + ".xlsx");
                excelBOU = new BufferedOutputStream(excelFOU);
                excelJTableExport.write(excelBOU);
                getToolkit().beep();
                JOptionPane.showMessageDialog(null, "Export Successfully");

            } catch (FileNotFoundException e) {
                JOptionPane.showMessageDialog(null, e);
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, e);
            } finally {
                try {
                    if (excelBOU != null) {
                        excelBOU.close();
                    }
                    if (excelFOU != null) {
                        excelFOU.close();
                    }
                    if (excelJTableExport != null) {
                        excelJTableExport.close();
                    }
                } catch (IOException e) {
                    JOptionPane.showMessageDialog(null, e);
                }
            }
            try {
                Date currentDate = GregorianCalendar.getInstance().getTime();
                DateFormat df = DateFormat.getDateInstance();
                String dateString = df.format(currentDate);

                Date d = new Date();
                SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
                String timeString = sdf.format(d);

                String value0 = timeString;
                String values = dateString;

                int value = Emp.UserId;
                String reg = "insert into logs (User_id,Date,Status) values ('" + value + "','" + value0 + " / " + values + "','Export payment details to Excel')";
                pst = conn.prepareStatement(reg);
                pst.execute();
            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            } finally {

                try {
                    pst.close();

                } catch (SQLException e) {
                    JOptionPane.showMessageDialog(null, e);
                }
            }
        }
    }//GEN-LAST:event_btnexcelActionPerformed

    private void txt_searchKeyReleased(java.awt.event.KeyEvent evt) {//GEN-FIRST:event_txt_searchKeyReleased
        try {
            String sql = "select * from fees where Student_id=? ";

            pst = conn.prepareStatement(sql);
            pst.setString(1, txt_search.getText());
            rs = pst.executeQuery();
            fees_table.setModel(DbUtils.resultSetToTableModel(rs));

        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {

            try {
                rs.close();
                pst.close();

            } catch (SQLException e) {
                JOptionPane.showMessageDialog(null, e);
            }
        }
    }//GEN-LAST:event_txt_searchKeyReleased

    private void btnresetActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnresetActionPerformed
        Update_table();
        txt_search.setText("");
    }//GEN-LAST:event_btnresetActionPerformed

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton add_btn;
    private com.toedter.calendar.JDateChooser add_date;
    private javax.swing.JButton btnexcel;
    private javax.swing.JButton btnpdf;
    private javax.swing.JButton btnreset;
    private javax.swing.JButton clear_btn;
    private javax.swing.JButton delete_btn;
    private javax.swing.JTable fees_table;
    private javax.swing.JLabel jLabel10;
    private javax.swing.JLabel jLabel11;
    private javax.swing.JLabel jLabel12;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JLabel jLabel6;
    private javax.swing.JLabel jLabel8;
    private javax.swing.JLabel jLabel9;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel7;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JSeparator jSeparator1;
    private javax.swing.JTextField txt_search;
    private javax.swing.JTextField txtamount;
    private javax.swing.JTextField txtinvoice;
    private javax.swing.JComboBox<String> txtmonth;
    private javax.swing.JTextField txtname;
    private javax.swing.JTextField txtstuid;
    private javax.swing.JButton update_btn;
    // End of variables declaration//GEN-END:variables
    private String month;
}
