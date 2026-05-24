package Controller;

import javax.swing.JTable;
import java.util.List;
import Implemence.ManajemenPersonalDAO;
import Interface.ManajemenPersonalImplement;
import javax.swing.JOptionPane;
import Model.ManajemenPersonal;
import Model.TabelData;
import View.MainView;
import com.toedter.calendar.JDateChooser;
import java.util.Date;
import java.text.SimpleDateFormat;
import java.text.ParseException;
import Model.UserSession;
import View.FrameDashboard;

public class ControllerMP {
    private MainView frame;
    private ManajemenPersonalImplement implmp;
    private List<ManajemenPersonal> mpl;
    private FrameDashboard dashboardFrame; 

    public ControllerMP(MainView frame) {
        this.frame = frame;
        implmp = new ManajemenPersonalDAO();
        // Ambil data hanya milik user yang login
        mpl = implmp.getAllByUsername(UserSession.getUser().getUsername());
    }
    public ControllerMP(FrameDashboard dashboardFrame) {
    this.dashboardFrame = dashboardFrame;
    implmp = new ManajemenPersonalDAO();
    mpl = implmp.getAllByUsername(UserSession.getUser().getUsername());
}

    public void isitable() {
        mpl = implmp.getAllByUsername(UserSession.getUser().getUsername());
        TabelData td = new TabelData(mpl);
        frame.getjTableData().setModel(td);
    }

    public void insert() {
        try {
            ManajemenPersonal mp = new ManajemenPersonal();
            mp.setKategori(frame.getjComboBoxKategori().getSelectedItem().toString());
            mp.setJenis(frame.getjComboBoxJenis().getSelectedItem().toString());
            mp.setNominal(Float.parseFloat(frame.getjTextFieldNominal().getText()));
            mp.setCatatan(frame.getjTextAreaCatatan().getText());
            mp.setTanggal(frame.getjDateChooserTanggal().getDate());

            implmp.insert(mp);
            isitable();
            clear();
            JOptionPane.showMessageDialog(frame, "Data berhasil ditambahkan!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Input nominal harus angka!");
        }
    }

    public void update() {
        try {
            int id = Integer.parseInt(frame.getjTextFieldID().getText());
            if (id <= 0) {
                JOptionPane.showMessageDialog(frame, "ID tidak valid untuk update!");
                return;
            }
            ManajemenPersonal mp = new ManajemenPersonal();
            mp.setTransaksi_id(id);
            mp.setKategori(frame.getjComboBoxKategori().getSelectedItem().toString());
            mp.setJenis(frame.getjComboBoxJenis().getSelectedItem().toString());
            mp.setNominal(Float.parseFloat(frame.getjTextFieldNominal().getText()));
            mp.setCatatan(frame.getjTextAreaCatatan().getText());
            mp.setTanggal(frame.getjDateChooserTanggal().getDate());

            implmp.update(mp);
            isitable();
            clear();
            JOptionPane.showMessageDialog(frame, "Data berhasil diupdate!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "Input nominal harus angka dan ID harus valid!");
        }
    }

    public void delete() {
        try {
            int id = Integer.parseInt(frame.getjTextFieldID().getText());
            implmp.delete(id);
            isitable();
            clear();
            JOptionPane.showMessageDialog(frame, "Data berhasil dihapus!");
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(frame, "ID tidak valid atau kosong!");
        } catch (Exception e) {
            JOptionPane.showMessageDialog(frame, "Error hapus data: " + e.getMessage());
        }
    }

    public void clear() {
        frame.getjTextFieldID().setText("");
        frame.getjComboBoxKategori().setSelectedIndex(0);
        frame.getjComboBoxJenis().setSelectedIndex(0);
        frame.getjTextFieldNominal().setText("");
        frame.getjTextAreaCatatan().setText("");
        frame.getjDateChooserTanggal().setDate(null);
    }
public void isitableDashboard() {
    if(dashboardFrame == null) {
        throw new IllegalStateException("FrameDashboard belum diset");
    }
    mpl = implmp.getAllByUsername(UserSession.getUser().getUsername());
    TabelData td = new TabelData(mpl);
     dashboardFrame.jTable1.setModel(td);
}
    public void isiField(int row) {
        if (row >= 0 && row < frame.getjTableData().getRowCount()) {
            String id = frame.getjTableData().getValueAt(row, 0).toString();
            String kategori = frame.getjTableData().getValueAt(row, 1).toString();
            String jenis = frame.getjTableData().getValueAt(row, 2).toString();
            String nominal = frame.getjTableData().getValueAt(row, 3).toString();
            String catatan = frame.getjTableData().getValueAt(row, 4).toString();

            Object value = frame.getjTableData().getValueAt(row, 5);
            Date tanggal = null;

            if (value instanceof Date) {
                tanggal = (Date) value;
            } else if (value instanceof String) {
                try {
                    tanggal = new SimpleDateFormat("yyyy-MM-dd").parse((String) value);
                } catch (ParseException e) {
                    tanggal = null;
                }
            }

            frame.getjTextFieldID().setText(id);
            frame.getjComboBoxKategori().setSelectedItem(kategori);
            frame.getjComboBoxJenis().setSelectedItem(jenis);
            frame.getjTextFieldNominal().setText(nominal);
            frame.getjTextAreaCatatan().setText(catatan);
            frame.getjDateChooserTanggal().setDate(tanggal);
        }
    }
}
