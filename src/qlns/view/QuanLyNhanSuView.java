package qlns.view;

import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.KeyAdapter;
import java.awt.event.KeyEvent;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import javax.swing.BorderFactory;
import javax.swing.ButtonGroup;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JMenu;
import javax.swing.JMenuBar;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JSpinner;
import javax.swing.JTable;
import javax.swing.JTextField;
import javax.swing.SpinnerDateModel;
import javax.swing.table.DefaultTableModel;
import qlns.model.NhanVien;

public class QuanLyNhanSuView extends JFrame {

    private JComboBox<String> cbTimQueQuan;
    private JTextField txtTimMaNV;
    private JButton btnTim;

    private JTable tblNhanVien;
    private DefaultTableModel bangDuLieu;

    private JTextField txtMaNV;
    private JTextField txtHoTen;
    private JComboBox<String> cbQueQuan;
    private JSpinner spinNgaySinh;
    private JRadioButton radNam;
    private JRadioButton radNu;
    private ButtonGroup nhomGioiTinh;
    private JTextField txtChucVu;
    private JTextField txtPhongBan;
    private JTextField txtLuong;

    private JButton btnThem, btnXoa, btnLuu, btnHuyBo;
    private SimpleDateFormat df = new SimpleDateFormat("dd/MM/yyyy");

    public QuanLyNhanSuView() {
        setTitle("Quản Lý Nhân Sự");
        setSize(850, 650);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JMenuBar thanhMenu = new JMenuBar();
        JMenu menuFile = new JMenu("File");
        JMenu menuAbout = new JMenu("About");
        thanhMenu.add(menuFile);
        thanhMenu.add(menuAbout);
        setJMenuBar(thanhMenu);

        JPanel pnChinh = new JPanel(new BorderLayout(10, 10));
        pnChinh.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        JPanel pnTren = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 10));
        pnTren.add(new JLabel("Quê quán"));
        String[] dsQueQuan = { "", "Hà Nội", "Đà Nẵng", "TP.HCM", "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Thái Nguyên", "Lào Cai", "Phú Thọ", "Bắc Ninh", "Hưng Yên", "TP. Hải Phòng", "Quảng Trị", "Gia Lai" };
        cbTimQueQuan = new JComboBox<>(dsQueQuan);
        cbTimQueQuan.setPreferredSize(new Dimension(150, 25));
        pnTren.add(cbTimQueQuan);

        pnTren.add(new JLabel("Mã nhân viên"));
        txtTimMaNV = new JTextField(15);
        pnTren.add(txtTimMaNV);

        btnTim = new JButton("Tìm");
        pnTren.add(btnTim);

        JPanel pnGiua = new JPanel(new BorderLayout());
        pnGiua.setBorder(BorderFactory.createTitledBorder("Danh sách nhân viên"));
        String[] tieuDeCot = { "Mã NV", "Họ tên", "Quê quán", "Ngày sinh", "Giới tính", "Chức vụ", "Phòng ban",
                "Lương" };
        bangDuLieu = new DefaultTableModel(tieuDeCot, 0);
        tblNhanVien = new JTable(bangDuLieu);
        pnGiua.add(new JScrollPane(tblNhanVien), BorderLayout.CENTER);

        JPanel pnDuoi = new JPanel(new BorderLayout(0, 15));
        pnDuoi.setBorder(BorderFactory.createTitledBorder("Thông tin nhân viên"));

        JPanel pnForm = new JPanel(new GridLayout(4, 4, 15, 10));
        pnForm.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        pnForm.add(new JLabel("Mã nhân viên"));
        txtMaNV = new JTextField();
        txtMaNV.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                if (!Character.isDigit(e.getKeyChar())) {
                    e.consume();
                }
            }
        });
        pnForm.add(txtMaNV);

        pnForm.add(new JLabel("Giới tính"));
        JPanel pnGioiTinh = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        radNam = new JRadioButton("Nam", true);
        radNu = new JRadioButton("Nữ");
        nhomGioiTinh = new ButtonGroup();
        nhomGioiTinh.add(radNam);
        nhomGioiTinh.add(radNu);
        pnGioiTinh.add(radNam);
        pnGioiTinh.add(radNu);
        pnForm.add(pnGioiTinh);

        pnForm.add(new JLabel("Họ và tên"));
        txtHoTen = new JTextField();
        pnForm.add(txtHoTen);

        pnForm.add(new JLabel("Chức vụ"));
        txtChucVu = new JTextField();
        pnForm.add(txtChucVu);

        pnForm.add(new JLabel("Quê quán"));
        cbQueQuan = new JComboBox<>(
                new String[] { "", "Hà Nội", "Đà Nẵng", "TP.HCM", "An Giang", "Bà Rịa - Vũng Tàu", "Bắc Giang", "Thái Nguyên", "Lào Cai", "Phú Thọ", "Bắc Ninh", "Hưng Yên", "TP. Hải Phòng", "Quảng Trị", "Gia Lai" });
        pnForm.add(cbQueQuan);

        pnForm.add(new JLabel("Phòng ban"));
        txtPhongBan = new JTextField();
        pnForm.add(txtPhongBan);

        pnForm.add(new JLabel("Ngày sinh"));
        spinNgaySinh = new JSpinner(new SpinnerDateModel());
        JSpinner.DateEditor dateEditor = new JSpinner.DateEditor(spinNgaySinh, "dd/MM/yyyy");
        spinNgaySinh.setEditor(dateEditor);
        pnForm.add(spinNgaySinh);

        pnForm.add(new JLabel("Lương"));
        txtLuong = new JTextField();
        pnForm.add(txtLuong);

        JPanel pnNut = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 10));
        btnThem = new JButton("Thêm");
        btnXoa = new JButton("Xóa");
        btnLuu = new JButton("Lưu");
        btnHuyBo = new JButton("Hủy bỏ");

        pnNut.add(btnThem);
        pnNut.add(btnXoa);
        pnNut.add(btnLuu);
        pnNut.add(btnHuyBo);

        pnDuoi.add(pnForm, BorderLayout.CENTER);
        pnDuoi.add(pnNut, BorderLayout.SOUTH);

        pnChinh.add(pnTren, BorderLayout.NORTH);
        pnChinh.add(pnGiua, BorderLayout.CENTER);
        pnChinh.add(pnDuoi, BorderLayout.SOUTH);
        add(pnChinh);
    }

    public void hienThiDanhSachNhanVien(List<NhanVien> ds) {
        bangDuLieu.setRowCount(0);
        for (NhanVien nv : ds) {
            String ngaySinhStr = (nv.getNgaySinh() != null) ? df.format(nv.getNgaySinh()) : "";
            bangDuLieu.addRow(new Object[] {
                    nv.getMaNV(), nv.getHoTen(), nv.getQueQuan(), ngaySinhStr,
                    nv.getGioiTinh(), nv.getChucVu(), nv.getPhongBan(), nv.getLuong()
            });
        }
    }

    public void xoaRongForm() {
        txtMaNV.setText("");
        txtHoTen.setText("");
        cbQueQuan.setSelectedIndex(0);
        spinNgaySinh.setValue(new Date());
        radNam.setSelected(true);
        txtChucVu.setText("");
        txtPhongBan.setText("");
        txtLuong.setText("");
        txtMaNV.setEditable(true);
        txtMaNV.requestFocus();
    }

    public void dienThongTinLenForm(NhanVien nv) {
        txtMaNV.setText(nv.getMaNV());
        txtHoTen.setText(nv.getHoTen());
        cbQueQuan.setSelectedItem(nv.getQueQuan());
        if (nv.getNgaySinh() != null) {
            spinNgaySinh.setValue(nv.getNgaySinh());
        }
        if (nv.getGioiTinh().equalsIgnoreCase("Nam")) {
            radNam.setSelected(true);
        } else {
            radNu.setSelected(true);
        }
        txtChucVu.setText(nv.getChucVu());
        txtPhongBan.setText(nv.getPhongBan());
        txtLuong.setText(String.valueOf(nv.getLuong()));
    }

    public NhanVien layThongTinTuForm() {
        String ma = txtMaNV.getText();
        String hoTen = txtHoTen.getText();
        String queQuan = cbQueQuan.getSelectedItem().toString();
        Date ngaySinh = (Date) spinNgaySinh.getValue();
        String gioiTinh = radNam.isSelected() ? "Nam" : "Nữ";
        String chucVu = txtChucVu.getText();
        String phongBan = txtPhongBan.getText();
        double luong = 0;
        try {
            luong = Double.parseDouble(txtLuong.getText());
        } catch (Exception e) {
        }

        return new NhanVien(ma, hoTen, queQuan, ngaySinh, gioiTinh, chucVu, phongBan, luong);
    }

    public JComboBox<String> getCbTimQueQuan() {
        return cbTimQueQuan;
    }

    public JTextField getTxtTimMaNV() {
        return txtTimMaNV;
    }

    public JButton getBtnTim() {
        return btnTim;
    }

    public JTable getTblNhanVien() {
        return tblNhanVien;
    }

    public DefaultTableModel getBangDuLieu() {
        return bangDuLieu;
    }

    public JButton getBtnThem() {
        return btnThem;
    }

    public JButton getBtnXoa() {
        return btnXoa;
    }

    public JButton getBtnLuu() {
        return btnLuu;
    }

    public JButton getBtnHuyBo() {
        return btnHuyBo;
    }

    public JTextField getTxtMaNV() {
        return txtMaNV;
    }
}
