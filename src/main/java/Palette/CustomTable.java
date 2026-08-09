package Palette;

import java.awt.*;
import javax.swing.*;
import javax.swing.table.*;

public class CustomTable extends JTable {

    public CustomTable() {

        // HEADER
        getTableHeader().setFont(new Font("Segoe UI", Font.BOLD, 14));
        getTableHeader().setOpaque(false);
        getTableHeader().setBackground(new Color(71, 120, 197));
        getTableHeader().setForeground(Color.WHITE);
        getTableHeader().setPreferredSize(new Dimension(0, 35));

        // ISI TABLE
        setRowHeight(30);
        setFont(new Font("Segoe UI", Font.PLAIN, 13));
        setShowHorizontalLines(true);
        setGridColor(new Color(230, 230, 230));
        setSelectionBackground(new Color(102, 153, 255));
        setSelectionForeground(Color.WHITE);

        // HEADER RENDER
        ((DefaultTableCellRenderer)getTableHeader()
                .getDefaultRenderer())
                .setHorizontalAlignment(JLabel.CENTER);

        // MODEL CONTOH
        setModel(new DefaultTableModel(
    new Object [][] {
        {"1", "Fachri Djohar", "fachri", "admin", "-"},
        {"2", "Budi Santoso", "budi", "karyawan", "Backend Developer"},
        {"3", "Siti Aulia", "siti", "karyawan", "UI UX Designer"}
    },
    new String [] {
        "No",
        "Nama Lengkap",
        "Username",
        "Role",
        "Jabatan"
    }
));
    }
}