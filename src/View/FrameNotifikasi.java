/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package View;
import Controller.ControllerNotifikasi;
import Implemence.AnggaranDAO;
import Model.*;
import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.text.NumberFormat;
import java.util.*;
import java.util.List;

/**
 *
 * @author jakiin
 */

public class FrameNotifikasi extends JFrame {

    private JPanel panelNotif;
    private ControllerNotifikasi controller;
    private AnggaranDAO anggaranDAO;
    private NumberFormat fmt;

    private static final String[] KATEGORI = {
        "gaji", "bonus", "hadiah", "konsumsi", "transportasi",
        "tempat tinggal", "pendidikan", "hiburan"
    };

    public FrameNotifikasi() {
        fmt = NumberFormat.getNumberInstance(new Locale("id","ID"));
        setTitle("KeuanganKu — Notifikasi & Anggaran");
        setSize(700, 580);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        controller  = new ControllerNotifikasi();
        anggaranDAO = new AnggaranDAO();

        buildUI();
        muatNotifikasi();
        setVisible(true);
    }

    private void buildUI() {
        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(new Color(15,17,23));
        setContentPane(root);

        root.add(buildTopbar(), BorderLayout.NORTH);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT,
            buildPanelNotifikasi(), buildPanelAnggaran());
        split.setDividerLocation(370);
        split.setBorder(null);
        split.setBackground(new Color(15,17,23));
        root.add(split, BorderLayout.CENTER);
    }

    private JPanel buildTopbar() {
        JPanel bar = new JPanel(new BorderLayout());
        bar.setBackground(new Color(24,28,39));
        bar.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createMatteBorder(0,0,1,0, new Color(42,47,69)),
            BorderFactory.createEmptyBorder(12,20,12,20)
        ));
        JLabel title = new JLabel("Notifikasi & Pengingat Anggaran");
        title.setFont(new Font("Segoe UI", Font.BOLD, 15));
        title.setForeground(new Color(238,240,248));
        bar.add(title, BorderLayout.WEST);

        JButton btnBack = new JButton("← Kembali");
        btnBack.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btnBack.setForeground(new Color(139,143,168));
        btnBack.setBackground(new Color(30,34,53));
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> dispose());
        bar.add(btnBack, BorderLayout.EAST);
        return bar;
    }

    // ── PANEL KIRI: Daftar Notifikasi ───────────────────────────
    private JScrollPane buildPanelNotifikasi() {
        panelNotif = new JPanel();
        panelNotif.setLayout(new BoxLayout(panelNotif, BoxLayout.Y_AXIS));
        panelNotif.setBackground(new Color(15,17,23));
        panelNotif.setBorder(BorderFactory.createEmptyBorder(14,14,14,7));

        JLabel hdr = new JLabel("Notifikasi");
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 13));
        hdr.setForeground(new Color(238,240,248));
        hdr.setAlignmentX(LEFT_ALIGNMENT);
        panelNotif.add(hdr);
        panelNotif.add(Box.createVerticalStrut(10));

        JLabel loading = new JLabel("⏳ Memeriksa kondisi keuangan...");
        loading.setFont(new Font("Segoe UI", Font.ITALIC, 12));
        loading.setForeground(new Color(139,143,168));
        loading.setAlignmentX(LEFT_ALIGNMENT);
        panelNotif.add(loading);

        JScrollPane scroll = new JScrollPane(panelNotif);
        scroll.setBackground(new Color(15,17,23));
        scroll.getViewport().setBackground(new Color(15,17,23));
        scroll.setBorder(BorderFactory.createMatteBorder(0,0,0,1, new Color(42,47,69)));
        return scroll;
    }

    /** Muat dan tampilkan semua notifikasi via controller */
    private void muatNotifikasi() {
        controller.cekSemuaNotifikasi(new ControllerNotifikasi.NotifikasiCallback() {
            @Override
            public void onHasil(List<Notifikasi> daftarNotifikasi) {
                // Hapus komponen lama
                panelNotif.removeAll();

                JLabel hdr = new JLabel("Notifikasi  (" + daftarNotifikasi.size() + ")");
                hdr.setFont(new Font("Segoe UI", Font.BOLD, 13));
                hdr.setForeground(new Color(238,240,248));
                hdr.setAlignmentX(LEFT_ALIGNMENT);
                panelNotif.add(hdr);
                panelNotif.add(Box.createVerticalStrut(10));

                if (daftarNotifikasi.isEmpty()) {
                    JLabel ok = new JLabel("✓ Semua kondisi keuangan aman!");
                    ok.setFont(new Font("Segoe UI", Font.PLAIN, 12));
                    ok.setForeground(new Color(0,212,170));
                    ok.setAlignmentX(LEFT_ALIGNMENT);
                    panelNotif.add(ok);
                } else {
                    // POLYMORPHISM: semua diperlakukan sebagai Notifikasi
                    for (Notifikasi n : daftarNotifikasi) {
                        panelNotif.add(buatKartuNotif(n));
                        panelNotif.add(Box.createVerticalStrut(8));
                    }
                }

                panelNotif.add(Box.createVerticalGlue());
                panelNotif.revalidate();
                panelNotif.repaint();
            }

            @Override
            public void onError(String pesan) {
                JOptionPane.showMessageDialog(FrameNotifikasi.this,
                    pesan, "Error", JOptionPane.ERROR_MESSAGE);
            }
        });
    }

    private JPanel buatKartuNotif(Notifikasi n) {
        Color bg, border, textColor;
        switch (n.getLevel()) {
            case DANGER:
                bg = new Color(255,107,107,25); border = new Color(255,107,107,80);
                textColor = new Color(255,107,107); break;
            case WARNING:
                bg = new Color(255,209,102,25); border = new Color(255,209,102,80);
                textColor = new Color(255,209,102); break;
            default:
                bg = new Color(108,99,255,25); border = new Color(108,99,255,80);
                textColor = new Color(108,99,255);
        }

        JPanel card = new JPanel();
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setBackground(bg);
        card.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(border, 1),
            BorderFactory.createEmptyBorder(10,12,10,12)
        ));
        card.setMaximumSize(new Dimension(Integer.MAX_VALUE, 200));
        card.setAlignmentX(LEFT_ALIGNMENT);

        JLabel judul = new JLabel(n.getJudul());
        judul.setFont(new Font("Segoe UI", Font.BOLD, 12));
        judul.setForeground(textColor);
        judul.setAlignmentX(LEFT_ALIGNMENT);

        // Pesan multi-baris
        JTextArea pesan = new JTextArea(n.getPesan());
        pesan.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        pesan.setForeground(new Color(238,240,248));
        pesan.setBackground(bg);
        pesan.setEditable(false);
        pesan.setLineWrap(true);
        pesan.setWrapStyleWord(true);
        pesan.setAlignmentX(LEFT_ALIGNMENT);

        card.add(judul);
        card.add(Box.createVerticalStrut(4));
        card.add(pesan);
        return card;
    }

    // ── PANEL KANAN: Pengaturan Anggaran ────────────────────────
    private JPanel buildPanelAnggaran() {
        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBackground(new Color(15,17,23));
        panel.setBorder(BorderFactory.createEmptyBorder(14,7,14,14));

        JLabel hdr = new JLabel("Atur Batas Anggaran");
        hdr.setFont(new Font("Segoe UI", Font.BOLD, 13));
        hdr.setForeground(new Color(238,240,248));
        hdr.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(hdr);

        JLabel sub = new JLabel("Notifikasi otomatis jika pengeluaran melewati batas.");
        sub.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        sub.setForeground(new Color(139,143,168));
        sub.setAlignmentX(LEFT_ALIGNMENT);
        panel.add(sub);
        panel.add(Box.createVerticalStrut(12));

        // Form tambah anggaran
        JPanel form = new JPanel(new GridLayout(0, 1, 0, 8));
        form.setBackground(new Color(26,31,50));
        form.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(42,47,69), 1),
            BorderFactory.createEmptyBorder(12,12,12,12)
        ));
        form.setAlignmentX(LEFT_ALIGNMENT);
        form.setMaximumSize(new Dimension(Integer.MAX_VALUE, 300));

        JLabel lblKat = new JLabel("Kategori");
        lblKat.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblKat.setForeground(new Color(139,143,168));

        JComboBox<String> cbKategori = new JComboBox<>(KATEGORI);
        cbKategori.setBackground(new Color(30,34,53));
        cbKategori.setForeground(new Color(238,240,248));
        cbKategori.setFont(new Font("Segoe UI", Font.PLAIN, 12));

        JLabel lblBatas = new JLabel("Batas Anggaran (Rp)");
        lblBatas.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        lblBatas.setForeground(new Color(139,143,168));

        JTextField tfBatas = new JTextField();
        tfBatas.setBackground(new Color(30,34,53));
        tfBatas.setForeground(new Color(238,240,248));
        tfBatas.setCaretColor(new Color(238,240,248));
        tfBatas.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        tfBatas.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(42,47,69),1),
            BorderFactory.createEmptyBorder(7,10,7,10)
        ));

        JButton btnSimpan = new JButton("Simpan Anggaran");
        btnSimpan.setBackground(new Color(108,99,255));
        btnSimpan.setForeground(Color.WHITE);
        btnSimpan.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btnSimpan.setFocusPainted(false);
        btnSimpan.setBorderPainted(false);
        btnSimpan.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSimpan.addActionListener(e -> {
            try {
                String kat = (String) cbKategori.getSelectedItem();
                float batas = Float.parseFloat(tfBatas.getText().replace(",","").replace(".",""));
                Anggaran a = new Anggaran(UserSession.getUser().getUsername(), kat, batas);
                anggaranDAO.simpan(a);
                JOptionPane.showMessageDialog(this,
                    "Anggaran " + kat + " diset ke Rp " + fmt.format((long)batas),
                    "Tersimpan", JOptionPane.INFORMATION_MESSAGE);
                tfBatas.setText("");
                muatNotifikasi(); // refresh notifikasi
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Nominal tidak valid!", "Error", JOptionPane.ERROR_MESSAGE);
            }
        });

        form.add(lblKat);
        form.add(cbKategori);
        form.add(lblBatas);
        form.add(tfBatas);
        form.add(btnSimpan);
        panel.add(form);
        panel.add(Box.createVerticalStrut(12));

        // Tombol refresh notifikasi
        JButton btnRefresh = new JButton("🔄 Refresh Notifikasi");
        btnRefresh.setBackground(new Color(30,34,53));
        btnRefresh.setForeground(new Color(139,143,168));
        btnRefresh.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        btnRefresh.setFocusPainted(false);
        btnRefresh.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(42,47,69),1),
            BorderFactory.createEmptyBorder(7,14,7,14)
        ));
        btnRefresh.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRefresh.setAlignmentX(LEFT_ALIGNMENT);
        btnRefresh.addActionListener(e -> muatNotifikasi());
        panel.add(btnRefresh);

        panel.add(Box.createVerticalGlue());
        return panel;
    }
}