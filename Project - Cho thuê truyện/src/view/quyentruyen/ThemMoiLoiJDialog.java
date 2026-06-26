package view.quyentruyen;

import dao.DanhMucLoiDAO;
import model.DanhMucLoi;

import java.awt.Frame;
import java.awt.Window;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.GroupLayout;
import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;
import javax.swing.LayoutStyle;

/**
 *
 * @author trant
 */
public class ThemMoiLoiJDialog extends JDialog implements ActionListener {

    /**
     * Creates new form ThemMoiLoiJDialog
     */
    public ThemMoiLoiJDialog(Window parent, boolean modal) {
        super(parent, "Thêm mới lỗi", modal ? ModalityType.APPLICATION_MODAL : ModalityType.MODELESS);
        initComponents();
        btnLuu.addActionListener(this);
        btnHuy.addActionListener(this);
        pack();
        setLocationRelativeTo(parent);
    }

    public ThemMoiLoiJDialog(Frame parent, boolean modal) {
        this((Window) parent, modal);
    }

    public boolean isDaLuu() {
        return daLuu;
    }

    private void initComponents() {
        lblTieuDe = new JLabel("Thêm mới lỗi");
        lblTenLoi = new JLabel("Tên lỗi");
        lblMoTaLoi = new JLabel("Mô tả lỗi");
        txtTenLoi = new JTextField();
        txtMoTaLoi = new JTextArea(4, 20);
        scrollMoTa = new JScrollPane(txtMoTaLoi);
        btnLuu = new JButton("Lưu");
        btnHuy = new JButton("Hủy");

        btnLuu.setBackground(new java.awt.Color(102, 255, 255));
        btnHuy.setBackground(new java.awt.Color(102, 255, 255));
        lblTieuDe.setFont(new java.awt.Font("Segoe UI", 0, 18));
        txtMoTaLoi.setLineWrap(true);
        txtMoTaLoi.setWrapStyleWord(true);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        GroupLayout layout = new GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setAutoCreateGaps(true);
        layout.setAutoCreateContainerGaps(true);

        layout.setHorizontalGroup(
            layout.createParallelGroup(GroupLayout.Alignment.CENTER)
                .addComponent(lblTieuDe)
                .addGroup(layout.createSequentialGroup()
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(lblTenLoi)
                        .addComponent(lblMoTaLoi))
                    .addGap(18, 18, 18)
                    .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                        .addComponent(txtTenLoi, GroupLayout.PREFERRED_SIZE, 260, GroupLayout.PREFERRED_SIZE)
                        .addComponent(scrollMoTa, GroupLayout.PREFERRED_SIZE, 260, GroupLayout.PREFERRED_SIZE)))
                .addGroup(GroupLayout.Alignment.TRAILING, layout.createSequentialGroup()
                    .addComponent(btnHuy)
                    .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                    .addComponent(btnLuu))
        );

        layout.setVerticalGroup(
            layout.createSequentialGroup()
                .addComponent(lblTieuDe)
                .addGap(12, 12, 12)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(lblTenLoi)
                    .addComponent(txtTenLoi, GroupLayout.PREFERRED_SIZE, GroupLayout.DEFAULT_SIZE, GroupLayout.PREFERRED_SIZE))
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.LEADING)
                    .addComponent(lblMoTaLoi)
                    .addComponent(scrollMoTa, GroupLayout.PREFERRED_SIZE, 90, GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(GroupLayout.Alignment.BASELINE)
                    .addComponent(btnHuy)
                    .addComponent(btnLuu))
        );
    }


    // Variables declaration - do not modify//GEN-BEGIN:variables
    private boolean daLuu;
    private JButton btnHuy;
    private JButton btnLuu;
    private JLabel lblMoTaLoi;
    private JLabel lblTenLoi;
    private JLabel lblTieuDe;
    private JScrollPane scrollMoTa;
    private JTextArea txtMoTaLoi;
    private JTextField txtTenLoi;
    // End of variables declaration//GEN-END:variables



    @Override
    public void actionPerformed(ActionEvent e) {
        if (e.getSource() == btnHuy) {
            dispose();
            return;
        }

        if (e.getSource() == btnLuu) {
            String tenLoi = txtTenLoi.getText().trim();
            String moTaLoi = txtMoTaLoi.getText().trim();

            DanhMucLoi danhMucLoi = new DanhMucLoi();
            danhMucLoi.setTenLoi(tenLoi);
            danhMucLoi.setMoTaLoi(moTaLoi);

            DanhMucLoiDAO danhMucLoiDAO = new DanhMucLoiDAO();
            boolean ketQua = danhMucLoiDAO.themDanhMucLoi(danhMucLoi);

            if (ketQua) {
                daLuu = true;
                dispose();
            }
            else {
                JOptionPane.showMessageDialog(
                        this,
                        "Không thể lưu lỗi mới"
                );
            }
        }
    }
}
