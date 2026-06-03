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
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFColor;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public final class All_Student extends javax.swing.JInternalFrame {

    Connection conn = null;
    ResultSet rs = null;
    PreparedStatement pst = null;

    public All_Student() {
        initComponents();
        setFrameIcon(null);
        conn = hms.db.connect();
        currentDate();
        shotime();
        tableHeader();
        Update_table();
        student_table.setAutoCreateRowSorter(true);
        Toolkit toolkit = getToolkit();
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

    public void tableHeader() {
        JTableHeader header1 = student_table.getTableHeader();
        header1.setFont(new Font("Tahoma", Font.BOLD, 13));
    }

    private void Update_table() {
        try {
            String sql = "select * from student";
            pst = conn.prepareStatement(sql);
            rs = pst.executeQuery();
            student_table.setModel(net.proteanit.sql.DbUtils.resultSetToTableModel(rs));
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
        protected JDialog createDialog(Component parent) throws HeadlessException {
            JDialog dlg = super.createDialog(parent);
            dlg.setLocation(500, 300);
            return dlg;
        }
    }

    @SuppressWarnings("unchecked")
    private void initComponents() {

        jPanel3 = new javax.swing.JPanel();
        jPanel1 = new javax.swing.JPanel();
        jPanel4 = new javax.swing.JPanel();
        jLabel2 = new javax.swing.JLabel();
        txt_search = new javax.swing.JTextField();
        btnreset = new javax.swing.JButton();
        jPanel8 = new javax.swing.JPanel();
        jScrollPane1 = new javax.swing.JScrollPane();
        student_table = new javax.swing.JTable();
        jPanel2 = new javax.swing.JPanel();
        btnpdf = new javax.swing.JButton();
        btnexcel = new javax.swing.JButton();

        javax.swing.GroupLayout jPanel3Layout = new javax.swing.GroupLayout(jPanel3);
        jPanel3.setLayout(jPanel3Layout);
        jPanel3Layout.setHorizontalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 100, Short.MAX_VALUE));
        jPanel3Layout.setVerticalGroup(jPanel3Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGap(0, 100, Short.MAX_VALUE));

        setBorder(javax.swing.BorderFactory.createEtchedBorder());
        setVisible(true);

        jPanel1.setBackground(new java.awt.Color(251, 251, 251));
        jPanel1.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jPanel4.setBackground(new java.awt.Color(251, 251, 251));
        jPanel4.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Search", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 18), new java.awt.Color(32, 40, 53)));
        jPanel4.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        jLabel2.setFont(new java.awt.Font("Tahoma", 0, 15));
        jLabel2.setForeground(new java.awt.Color(32, 40, 53));
        jLabel2.setText("Student ID: ");
        jPanel4.add(jLabel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(21, 30, 90, 40));

        txt_search.setToolTipText("Type here to search");
        txt_search.addKeyListener(new java.awt.event.KeyAdapter() {
            public void keyReleased(java.awt.event.KeyEvent evt) { txt_searchKeyReleased(evt); }
        });
        jPanel4.add(txt_search, new org.netbeans.lib.awtextra.AbsoluteConstraints(110, 30, 750, 37));

        btnreset.setText("Reset");
        btnreset.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnreset.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnresetActionPerformed(evt); }
        });
        jPanel4.add(btnreset, new org.netbeans.lib.awtextra.AbsoluteConstraints(880, 30, 102, 38));

        jPanel1.add(jPanel4, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 360, 1010, 90));

        jPanel8.setBackground(new java.awt.Color(251, 251, 251));
        jPanel8.setBorder(javax.swing.BorderFactory.createTitledBorder(null, "Student Details", javax.swing.border.TitledBorder.DEFAULT_JUSTIFICATION, javax.swing.border.TitledBorder.DEFAULT_POSITION, new java.awt.Font("Tahoma", 0, 18), new java.awt.Color(32, 40, 53)));
        jPanel8.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        student_table.setModel(new javax.swing.table.DefaultTableModel(
            new Object[][] {{null,null,null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null,null,null},{null,null,null,null,null,null,null,null,null,null,null,null}},
            new String[]{"Name","Address","Gender","Guardian","Student ID","Study Year","NIC/Passport","Contact No","Email","Emg Contact","Study Programme","Room No"}
        ));
        student_table.setEnabled(false);
        student_table.getTableHeader().setReorderingAllowed(false);
        jScrollPane1.setViewportView(student_table);
        jPanel8.add(jScrollPane1, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 41, 970, 290));
        jPanel1.add(jPanel8, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 0, 1010, 350));

        jPanel2.setBorder(javax.swing.BorderFactory.createTitledBorder(""));
        jPanel2.setLayout(new org.netbeans.lib.awtextra.AbsoluteLayout());

        btnpdf.setText("Export as Pdf");
        btnpdf.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnpdf.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnpdfActionPerformed(evt); }
        });
        jPanel2.add(btnpdf, new org.netbeans.lib.awtextra.AbsoluteConstraints(680, 10, 140, 38));

        btnexcel.setText("Export to Excel");
        btnexcel.setCursor(new java.awt.Cursor(java.awt.Cursor.HAND_CURSOR));
        btnexcel.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) { btnexcelActionPerformed(evt); }
        });
        jPanel2.add(btnexcel, new org.netbeans.lib.awtextra.AbsoluteConstraints(830, 10, 150, 38));

        jPanel1.add(jPanel2, new org.netbeans.lib.awtextra.AbsoluteConstraints(20, 450, 1010, 60));

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addComponent(jPanel1, javax.swing.GroupLayout.DEFAULT_SIZE, 1063, Short.MAX_VALUE));
        layout.setVerticalGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING).addGroup(layout.createSequentialGroup().addComponent(jPanel1, javax.swing.GroupLayout.PREFERRED_SIZE, 611, javax.swing.GroupLayout.PREFERRED_SIZE).addGap(0, 396, Short.MAX_VALUE)));

        getAccessibleContext().setAccessibleDescription("");
        pack();
    }

    private void btnresetActionPerformed(java.awt.event.ActionEvent evt) {
        Update_table();
        txt_search.setText("");
    }

    private void btnpdfActionPerformed(java.awt.event.ActionEvent evt) {
        Chooser j = new Chooser();
        j.setDialogTitle("Export Student Report as PDF");
        j.setFileFilter(new FileNameExtensionFilter("PDF FILE", "pdf"));
        if (j.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        String path = j.getSelectedFile().getPath();
        com.itextpdf.text.Document doc = new com.itextpdf.text.Document(PageSize.A4.rotate());

        try {
            PdfWriter.getInstance(doc, new FileOutputStream(path + ".pdf"));
            doc.open();

            com.itextpdf.text.Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 22, new BaseColor(15, 110, 86));
            com.itextpdf.text.Font subFont   = FontFactory.getFont(FontFactory.HELVETICA, 11, new BaseColor(100, 100, 100));
            com.itextpdf.text.Font whiteFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 9, BaseColor.WHITE);
            com.itextpdf.text.Font normalFont= FontFactory.getFont(FontFactory.HELVETICA, 8, new BaseColor(50, 50, 50));
            com.itextpdf.text.Font boldFont  = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 10, new BaseColor(15, 110, 86));

            // Title
            Paragraph title = new Paragraph("HMS · Hostel Management System\n", titleFont);
            title.setAlignment(ALIGN_CENTER);
            doc.add(title);

            Paragraph subtitle = new Paragraph("All Student Living Report \n\n", subFont);
            subtitle.setAlignment(ALIGN_CENTER);
            doc.add(subtitle);

            // Date & User
            Calendar cal = new GregorianCalendar();
            String dateStr = cal.get(Calendar.YEAR) + "." + (cal.get(Calendar.MONTH)+1) + "." + cal.get(Calendar.DAY_OF_MONTH);
            Paragraph meta = new Paragraph("Date: " + dateStr + "     Generated by: " + Emp.UserName + "     Total Students: " + student_table.getRowCount(), subFont);
            meta.setAlignment(ALIGN_CENTER);
            doc.add(meta);
            doc.add(new Paragraph("\n"));

            // Summary Cards
            PdfPTable summary = new PdfPTable(3);
            summary.setWidthPercentage(100);
            summary.setSpacingBefore(8f);
            summary.setSpacingAfter(16f);

            String[][] cards = {
                {"Total Students", String.valueOf(student_table.getRowCount())},
                {"Report Type", "Student Living"},
                {"Generated By", Emp.UserName}
            };
            BaseColor[] cardColors = {
                new BaseColor(225,245,238),
                new BaseColor(230,241,251),
                new BaseColor(241,245,241)
            };

            for (int c = 0; c < 3; c++) {
                PdfPCell sc = new PdfPCell();
                sc.setBackgroundColor(cardColors[c]);
                sc.setPadding(12f);
                Paragraph sp = new Paragraph();
                sp.add(new Chunk(cards[c][0] + "\n", subFont));
                sp.add(new Chunk(cards[c][1], titleFont));
                sc.addElement(sp);
                summary.addCell(sc);
            }
            doc.add(summary);

            // Student Table
            PdfPTable tb1 = new PdfPTable(12);
            tb1.setWidthPercentage(100);
            float[] widths = {1.8f,1.5f,1f,1.5f,1.2f,1.2f,1.2f,1.5f,2f,1.5f,1.8f,1.2f};
            tb1.setWidths(widths);
            tb1.setSpacingBefore(5f);

            String[] headers = {"Name","Address","Gender","Guardian","Student ID","Study Year","NIC","Contact","Email","Emg Contact","Programme","Room No"};
            for (String h : headers) {
                PdfPCell hc = new PdfPCell(new Paragraph(h, whiteFont));
                hc.setBackgroundColor(new BaseColor(15,110,86));
                hc.setPadding(7f);
                hc.setHorizontalAlignment(ALIGN_CENTER);
                tb1.addCell(hc);
            }

            for (int i = 0; i < student_table.getRowCount(); i++) {
                BaseColor rowColor = (i % 2 == 0) ? BaseColor.WHITE : new BaseColor(245,250,248);
                for (int col = 0; col < 12; col++) {
                    Object val = student_table.getValueAt(i, col);
                    PdfPCell dc = new PdfPCell(new Paragraph(val != null ? val.toString() : "-", normalFont));
                    dc.setBackgroundColor(rowColor);
                    dc.setPadding(6f);
                    dc.setHorizontalAlignment(ALIGN_CENTER);
                    tb1.addCell(dc);
                }
            }

            // Total row
            PdfPCell totalCell = new PdfPCell(new Paragraph("Total Students: " + student_table.getRowCount(), boldFont));
            totalCell.setColspan(12);
            totalCell.setBackgroundColor(new BaseColor(225,245,238));
            totalCell.setPadding(8f);
            totalCell.setHorizontalAlignment(com.itextpdf.text.Element.ALIGN_RIGHT);
            tb1.addCell(totalCell);
            doc.add(tb1);

            // Footer
            doc.add(new Paragraph("\n"));
            Paragraph footer = new Paragraph("HMS · Hostel Management System · Page 1 of 1", subFont);
            footer.setAlignment(ALIGN_CENTER);
            doc.add(footer);

            getToolkit().beep();
            JOptionPane.showMessageDialog(null, "PDF Export Successfully!");

        } catch (FileNotFoundException | DocumentException ex) {
            JOptionPane.showMessageDialog(null, ex);
        } finally {
            doc.close();
        }

        // Log
        try {
            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            DateFormat df = DateFormat.getDateInstance();
            String reg = "insert into logs (User_id,Date,Status) values ('" + Emp.UserId + "','" + sdf.format(d) + " / " + df.format(d) + "','Export student details as PDF')";
            pst = conn.prepareStatement(reg);
            pst.execute();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try { pst.close(); } catch (SQLException e) {}
        }
    }

    private void btnexcelActionPerformed(java.awt.event.ActionEvent evt) {
        Chooser excelFileChooser = new Chooser();
        excelFileChooser.setDialogTitle("Export to Excel");
        excelFileChooser.setFileFilter(new FileNameExtensionFilter("EXCEL FILE", "xlsx"));
        if (excelFileChooser.showSaveDialog(this) != JFileChooser.APPROVE_OPTION) return;

        FileOutputStream excelFOU = null;
        BufferedOutputStream excelBOU = null;
        XSSFWorkbook workbook = null;

        try {
            workbook = new XSSFWorkbook();
            XSSFSheet sheet = workbook.createSheet("Student Living Report");

            // Column widths
            int[] colWidths = {5000,5000,3000,5000,3500,3500,4000,4500,7000,4500,5000,3500};
            for (int i = 0; i < colWidths.length; i++) sheet.setColumnWidth(i, colWidths[i]);

            // Title style
            XSSFCellStyle titleStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font titleFont = workbook.createFont();
            titleFont.setBold(true);
            titleFont.setFontHeightInPoints((short) 16);
            titleFont.setColor(new XSSFColor(new byte[]{(byte)15,(byte)110,(byte)86}));
            titleStyle.setFont(titleFont);
            titleStyle.setAlignment(HorizontalAlignment.CENTER);

            // Header style
            XSSFCellStyle headerStyle = workbook.createCellStyle();
            org.apache.poi.ss.usermodel.Font headerFont = workbook.createFont();
            headerFont.setBold(true);
            headerFont.setFontHeightInPoints((short) 11);
            headerFont.setColor(IndexedColors.WHITE.getIndex());
            headerStyle.setFont(headerFont);
            headerStyle.setFillForegroundColor(new XSSFColor(new byte[]{(byte)15,(byte)110,(byte)86}));
            headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            headerStyle.setAlignment(HorizontalAlignment.CENTER);

            // Even row style
            XSSFCellStyle evenStyle = workbook.createCellStyle();
            evenStyle.setFillForegroundColor(new XSSFColor(new byte[]{(byte)245,(byte)250,(byte)248}));
            evenStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
            evenStyle.setAlignment(HorizontalAlignment.CENTER);

            // Normal row style
            XSSFCellStyle normalStyle = workbook.createCellStyle();
            normalStyle.setAlignment(HorizontalAlignment.CENTER);

            // Row 0 - Title
            XSSFRow titleRow = sheet.createRow(0);
            titleRow.setHeightInPoints(30);
            XSSFCell titleCell = titleRow.createCell(0);
            titleCell.setCellValue("HMS · Hostel Management System — Student Living Report");
            titleCell.setCellStyle(titleStyle);
            sheet.addMergedRegion(new CellRangeAddress(0,0,0,11));

            // Row 1 - Meta
            XSSFRow metaRow = sheet.createRow(1);
            XSSFCell metaCell = metaRow.createCell(0);
            Calendar cal = new GregorianCalendar();
            metaCell.setCellValue("Date: " + cal.get(Calendar.YEAR) + "." + (cal.get(Calendar.MONTH)+1) + "." + cal.get(Calendar.DAY_OF_MONTH) + "     Generated by: " + Emp.UserName + "     Total Students: " + student_table.getRowCount());
            sheet.addMergedRegion(new CellRangeAddress(1,1,0,11));

            // Row 2 - Empty
            sheet.createRow(2);

            // Row 3 - Headers
            XSSFRow headerRow = sheet.createRow(3);
            headerRow.setHeightInPoints(20);
            String[] headers = {"Name","Address","Gender","Guardian","Student ID","Study Year","NIC/Passport","Contact No","Email","Emg Contact","Study Programme","Room No"};
            for (int i = 0; i < headers.length; i++) {
                XSSFCell cell = headerRow.createCell(i);
                cell.setCellValue(headers[i]);
                cell.setCellStyle(headerStyle);
            }

            // Data rows
            DefaultTableModel model = (DefaultTableModel) student_table.getModel();
            for (int i = 0; i < model.getRowCount(); i++) {
                XSSFRow row = sheet.createRow(i + 4);
                row.setHeightInPoints(18);
                for (int j = 0; j < model.getColumnCount(); j++) {
                    XSSFCell cell = row.createCell(j);
                    Object val = model.getValueAt(i, j);
                    cell.setCellValue(val != null ? val.toString() : "");
                    cell.setCellStyle(i % 2 == 0 ? normalStyle : evenStyle);
                }
            }

            excelFOU = new FileOutputStream(excelFileChooser.getSelectedFile() + ".xlsx");
            excelBOU = new BufferedOutputStream(excelFOU);
            workbook.write(excelBOU);
            getToolkit().beep();
            JOptionPane.showMessageDialog(null, "Excel Export Successfully!");

        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try {
                if (excelBOU != null) excelBOU.close();
                if (excelFOU != null) excelFOU.close();
                if (workbook != null) workbook.close();
            } catch (IOException e) {
                JOptionPane.showMessageDialog(null, e);
            }
        }

        // Log
        try {
            Date d = new Date();
            SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss");
            DateFormat df = DateFormat.getDateInstance();
            String reg = "insert into logs (User_id,Date,Status) values ('" + Emp.UserId + "','" + sdf.format(d) + " / " + df.format(d) + "','Export student details to Excel')";
            pst = conn.prepareStatement(reg);
            pst.execute();
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try { pst.close(); } catch (SQLException e) {}
        }
    }

    private void txt_searchKeyReleased(java.awt.event.KeyEvent evt) {
        try {
            String sql = "select * from student where Student_id=?";
            pst = conn.prepareStatement(sql);
            pst.setString(1, txt_search.getText());
            rs = pst.executeQuery();
            student_table.setModel(DbUtils.resultSetToTableModel(rs));
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null, e);
        } finally {
            try { rs.close(); pst.close(); } catch (SQLException e) {}
        }
    }

    // Variables declaration
    private javax.swing.JButton btnexcel;
    private javax.swing.JButton btnpdf;
    private javax.swing.JButton btnreset;
    private javax.swing.JLabel jLabel2;
    private javax.swing.JPanel jPanel1;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JPanel jPanel3;
    private javax.swing.JPanel jPanel4;
    private javax.swing.JPanel jPanel8;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTable student_table;
    private javax.swing.JTextField txt_search;
}
