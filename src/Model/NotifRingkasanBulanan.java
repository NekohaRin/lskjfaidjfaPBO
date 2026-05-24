/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Model;

/**
 *
 * @author jakiin
 */

public class NotifRingkasanBulanan extends Notifikasi {

    private float totalPemasukan;
    private float totalPengeluaran;
    private String namaBulan;

    public NotifRingkasanBulanan(String username, String namaBulan,
                                   float totalPemasukan, float totalPengeluaran) {
        super(username, totalPemasukan - totalPengeluaran);
        this.totalPemasukan = totalPemasukan;
        this.totalPengeluaran = totalPengeluaran;
        this.namaBulan = namaBulan;
    }

    @Override
    public String getPesan() {
        float rasio = totalPemasukan > 0 ? (totalPengeluaran / totalPemasukan) * 100 : 0;
        String evaluasi = rasio > 90 ? "Pengeluaran sangat tinggi, harap hemat bulan depan." :
                          rasio > 70 ? "Pengeluaran cukup tinggi, pertahankan penghematan." :
                                       "Keuangan bulan ini sehat!";
        return String.format(
            "Ringkasan %s:\n• Pemasukan : %s\n• Pengeluaran: %s\n• Saldo bersih: %s\n• %s",
            namaBulan,
            formatRupiah(totalPemasukan),
            formatRupiah(totalPengeluaran),
            formatRupiah(nilaiAktual),
            evaluasi
        );
    }

    @Override
    public String getJudul() {
        return "📊 Ringkasan Bulan " + namaBulan;
    }

    @Override
    public Level getLevel() {
        return Level.INFO;
    }

    @Override
    public boolean perluDitampilkan() {
        return true; // selalu tampil sebagai ringkasan
    }

    public float getTotalPemasukan() { return totalPemasukan; }
    public float getTotalPengeluaran() { return totalPengeluaran; }
    public String getNamaBulan() { return namaBulan; }
}