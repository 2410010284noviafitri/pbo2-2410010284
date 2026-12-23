package id.ac.uniska.pbo2.siperpus.view;

import id.ac.uniska.pbo2.siperpus.util.Format;
import javax.swing.SwingConstants;
import javax.swing.table.DefaultTableCellRenderer;

/** Menampilkan angka Long sebagai rupiah, rata kanan. */
public class RupiahRenderer extends DefaultTableCellRenderer {
    public RupiahRenderer() {
        setHorizontalAlignment(SwingConstants.RIGHT);
    }

    @Override
    protected void setValue(Object nilai) {
        setText(nilai instanceof Long angka ? Format.rupiah(angka) : "");
    }
}