package Model;

import java.util.List;
import javax.swing.table.AbstractTableModel;

public class TabelData extends AbstractTableModel {
    private List<ManajemenPersonal> list;

    public TabelData(List<ManajemenPersonal> list) {
        this.list = list;
    }

    @Override
    public int getRowCount() {
        return list.size();
    }

    @Override
    public int getColumnCount() {
        return 6;
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        ManajemenPersonal mp = list.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return mp.getTransaksi_id();
            case 1:
                return mp.getKategori();
            case 2:
                return mp.getJenis();
            case 3:
                return mp.getNominal();
            case 4:
                return mp.getCatatan();
            case 5:
                return mp.getTanggal();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        switch (column) {
            case 0:
                return "ID Transaksi";
            case 1:
                return "Kategori";
            case 2:
                return "Jenis";
            case 3:
                return "Nominal";
            case 4:
                return "Catatan";
            case 5:
                return "Tanggal";
            default:
                return null;
        }
    }
}
