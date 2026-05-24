/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;
import java.text.SimpleDateFormat;
import java.util.*;

/**
 *
 * @author jakiin
 */

public class LaporanPemasukan extends LaporanChart {

    // Data terpisah pemasukan & pengeluaran untuk bar chart ganda
    private Map<String, Float> dataPemasukan = new LinkedHashMap<>();
    private Map<String, Float> dataPengeluaran = new LinkedHashMap<>();

    public LaporanPemasukan(String username, List<ManajemenPersonal> dataTransaksi) {
        super(username, dataTransaksi);
    }

    @Override
    public Map<String, Float> hitungData() {
        // Return pemasukan - pengeluaran (net) per bulan
        SimpleDateFormat sdf = new SimpleDateFormat("MMM", new Locale("id", "ID"));
        Map<String, Float> net = new LinkedHashMap<>();

        for (ManajemenPersonal t : dataTransaksi) {
            if (t.getTanggal() == null) continue;
            String bulan = sdf.format(t.getTanggal());
            float nominal = t.getNominal();

            if ("pemasukan".equalsIgnoreCase(t.getJenis())) {
                dataPemasukan.merge(bulan, nominal, Float::sum);
                net.merge(bulan, nominal, Float::sum);
            } else {
                dataPengeluaran.merge(bulan, nominal, Float::sum);
                net.merge(bulan, -nominal, Float::sum);
            }
        }
        return net;
    }

    @Override
    public String getJudul() {
        return "Laporan Pemasukan vs Pengeluaran";
    }

    @Override
    public String[] getLabelSumbu() {
        return new String[]{"Bulan", "Nominal (Rp)"};
    }

    public Map<String, Float> getDataPemasukan() {
        if (dataPemasukan.isEmpty()) hitungData();
        return dataPemasukan;
    }

    public Map<String, Float> getDataPengeluaran() {
        if (dataPengeluaran.isEmpty()) hitungData();
        return dataPengeluaran;
    }
}