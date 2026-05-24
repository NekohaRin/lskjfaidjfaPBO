/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

import java.util.List;
import java.util.Map;

/**
 *
 * @author jakiin
 */
public abstract class LaporanChart {

    protected String username;
    protected List<ManajemenPersonal> dataTransaksi;

    public LaporanChart(String username, List<ManajemenPersonal> dataTransaksi) {
        this.username = username;
        this.dataTransaksi = dataTransaksi;
    }

    public abstract Map<String, Float> hitungData();

    public abstract String getJudul();

    public abstract String[] getLabelSumbu();

    public float getTotalPemasukan() {
        return dataTransaksi.stream()
            .filter(t -> "pemasukan".equalsIgnoreCase(t.getJenis()))
            .map(ManajemenPersonal::getNominal)
            .reduce(0f, Float::sum);
    }

    public float getTotalPengeluaran() {
        return dataTransaksi.stream()
            .filter(t -> "pengeluaran".equalsIgnoreCase(t.getJenis()))
            .map(ManajemenPersonal::getNominal)
            .reduce(0f, Float::sum);
    }

    public float getSaldoBersih() {
        return getTotalPemasukan() - getTotalPengeluaran();
    }

    public String getUsername() { return username; }
    public List<ManajemenPersonal> getDataTransaksi() { return dataTransaksi; }
}