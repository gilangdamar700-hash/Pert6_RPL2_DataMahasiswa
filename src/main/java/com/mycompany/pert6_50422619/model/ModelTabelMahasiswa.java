/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.Pert6_50422619.model;

// Import yang dibutuhkan
import java.util.List;
import javax.swing.table.AbstractTableModel; // **FIXED: AbstractTabelModel -> AbstractTableModel**

/**
 *
 * @author GILANG
 * Class ini berfungsi sebagai model untuk JTabel,
 * menghubungkan data List<ModelMahasiswa> dengan tampilan tabel.
 */
public class ModelTabelMahasiswa extends AbstractTableModel { // **FIXED: AbstractTabelModel -> AbstractTableModel**

    private List<ModelMahasiswa> mahasiswaList;
    private final String[] columnNames = {"ID", "NPM", "Nama", "Semester", "IPK"};

    public ModelTabelMahasiswa(List<ModelMahasiswa> mahasiswaList) {
        this.mahasiswaList = mahasiswaList;
    }

    @Override
    public int getRowCount() {
        return mahasiswaList.size(); // Jumlah baris sesuai dengan jumlah data mahasiswa
    }

    @Override
    public int getColumnCount() {
        return columnNames.length; // Jumlah kolom sesuai dengan jumlah header
    }

    @Override
    public Object getValueAt(int rowIndex, int columnIndex) {
        // Asumsi ModelMahasiswa memiliki getter: getId(), getNpm(), getNama(), getSemester(), getIpk()
        ModelMahasiswa mahasiswa = mahasiswaList.get(rowIndex);
        switch (columnIndex) {
            case 0:
                return mahasiswa.getId();
            case 1:
                return mahasiswa.getNpm();
            case 2:
                return mahasiswa.getNama();
            case 3:
                return mahasiswa.getSemester();
            case 4:
                return mahasiswa.getIpk();
            default:
                return null;
        }
    }

    @Override
    public String getColumnName(int column) {
        return columnNames[column]; // Mengatur nama header kolom
    }

    @Override
    public boolean isCellEditable(int rowIndex, int columnIndex) {
        return false; // Membuat semua sel tidak dapat diedit oleh pengguna
    }

    // Method untuk memperbarui data di dalam tabel
    public void setMahasiswaList(List<ModelMahasiswa> mahasiswaList) {
        this.mahasiswaList = mahasiswaList;
        fireTableDataChanged(); // **FIXED: fireTabelDataChanged() -> fireTableDataChanged()**
    }
    
    // Opsional: Implementasi getTypeColumn untuk memastikan JTable menampilkan tipe data yang benar
    @Override
    public Class<?> getColumnClass(int columnIndex) {
        switch (columnIndex) {
            case 0: // ID
                return Integer.class; // Asumsi ID bertipe Integer
            case 1: // NPM
                return String.class; // Asumsi NPM bertipe String
            case 2: // Nama
                return String.class; // Asumsi Nama bertipe String
            case 3: // Semester
                return Integer.class; // Asumsi Semester bertipe Integer
            case 4: // IPK
                return Double.class; // Asumsi IPK bertipe Double
            default:
                return Object.class;
        }
    }
}