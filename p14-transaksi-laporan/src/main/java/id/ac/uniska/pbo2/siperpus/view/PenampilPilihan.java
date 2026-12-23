package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.model.Anggota;
import id.ac.uniska.pbo2.siperpus.model.Buku;
import java.awt.Component;
import javax.swing.DefaultListCellRenderer;
import javax.swing.JList;

/** Teks pilihan anggota dan buku pada Combo Box. */
public class PenampilPilihan extends DefaultListCellRenderer {
    @Override
    public Component getListCellRendererComponent(JList<?> list, Object value,
            int index, boolean isSelected, boolean cellHasFocus) {
        super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
        if (value instanceof Anggota a) {
            setText(a.npm() + "  " + a.nama());
        } else if (value instanceof Buku b) {
            setText(b.kode() + "  " + b.judul() + " (stok " + b.stok() + ")");
        }
        return this;
    }
}