package qlns.controller;

import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.List;
import javax.swing.JOptionPane;
import qlns.dao.NhanVienDAO;
import qlns.model.NhanVien;
import qlns.view.QuanLyNhanSuView;

public class QuanLyNhanSuController {

    private QuanLyNhanSuView view;
    private NhanVienDAO dao;

    public QuanLyNhanSuController(QuanLyNhanSuView view, NhanVienDAO dao) {
        this.view = view;
        this.dao = dao;

        hienThiDanhSach();
        khoiTaoSuKien();
    }

    private void hienThiDanhSach() {
        List<NhanVien> ds = dao.layTatCa();
        view.hienThiDanhSachNhanVien(ds);
    }

    private void hienThiDanhSach(List<NhanVien> ds) {
        view.hienThiDanhSachNhanVien(ds);
    }

    private void khoiTaoSuKien() {
        view.getBtnThem().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                NhanVien nv = view.layThongTinTuForm();
                if (nv.getMaNV().isEmpty() || nv.getHoTen().isEmpty()) {
                    JOptionPane.showMessageDialog(view, "Vui lòng nhập đầy đủ mã và họ tên!");
                    return;
                }
                if (dao.them(nv)) {
                    JOptionPane.showMessageDialog(view, "Thêm thành công!");
                    hienThiDanhSach();
                    view.xoaRongForm();
                } else {
                    JOptionPane.showMessageDialog(view, "Thêm thất bại! Trùng mã nhân viên?");
                }
            }
        });

        view.getBtnXoa().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int hangChon = view.getTblNhanVien().getSelectedRow();
                if (hangChon == -1) {
                    JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên cần xóa!");
                    return;
                }
                String maNV = view.getBangDuLieu().getValueAt(hangChon, 0).toString();
                int xacNhan = JOptionPane.showConfirmDialog(view, "Bạn có chắc chắn muốn xóa nhân viên này?",
                        "Xác nhận", JOptionPane.YES_NO_OPTION);
                if (xacNhan == JOptionPane.YES_OPTION) {
                    if (dao.xoa(maNV)) {
                        JOptionPane.showMessageDialog(view, "Xóa thành công!");
                        hienThiDanhSach();
                        view.xoaRongForm();
                    } else {
                        JOptionPane.showMessageDialog(view, "Xóa thất bại!");
                    }
                }
            }
        });

        view.getBtnLuu().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                if (view.getTblNhanVien().getSelectedRow() == -1) {
                    JOptionPane.showMessageDialog(view, "Vui lòng chọn nhân viên cần sửa từ danh sách!");
                    return;
                }
                NhanVien nv = view.layThongTinTuForm();
                if (nv.getMaNV().isEmpty() || nv.getHoTen().isEmpty()) {
                    JOptionPane.showMessageDialog(view, "Vui lòng nhập đầy đủ mã và họ tên!");
                    return;
                }
                if (dao.capNhat(nv)) {
                    JOptionPane.showMessageDialog(view, "Cập nhật thành công!");
                    hienThiDanhSach();
                    view.xoaRongForm();
                } else {
                    JOptionPane.showMessageDialog(view, "Cập nhật thất bại!");
                }
            }
        });

        view.getBtnHuyBo().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                view.xoaRongForm();
                view.getTblNhanVien().clearSelection();
            }
        });

        view.getBtnTim().addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String maNV = view.getTxtTimMaNV().getText();
                String queQuan = view.getCbTimQueQuan().getSelectedItem().toString();
                List<NhanVien> ds = dao.timKiem(maNV, queQuan);
                hienThiDanhSach(ds);
            }
        });

        view.getTblNhanVien().addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                int hangChon = view.getTblNhanVien().getSelectedRow();
                if (hangChon != -1) {
                    String maNV = view.getBangDuLieu().getValueAt(hangChon, 0).toString();
                    String hoTen = view.getBangDuLieu().getValueAt(hangChon, 1).toString();
                    String queQuan = view.getBangDuLieu().getValueAt(hangChon, 2).toString();
                    String ngaySinhStr = view.getBangDuLieu().getValueAt(hangChon, 3).toString();
                    java.util.Date ngaySinh = null;
                    if (!ngaySinhStr.isEmpty()) {
                        try {
                            ngaySinh = new java.text.SimpleDateFormat("dd/MM/yyyy").parse(ngaySinhStr);
                        } catch (Exception ex) {
                        }
                    }
                    String gioiTinh = view.getBangDuLieu().getValueAt(hangChon, 4).toString();
                    String chucVu = view.getBangDuLieu().getValueAt(hangChon, 5).toString();
                    String phongBan = view.getBangDuLieu().getValueAt(hangChon, 6).toString();
                    double luong = Double.parseDouble(view.getBangDuLieu().getValueAt(hangChon, 7).toString());

                    NhanVien nv = new NhanVien(maNV, hoTen, queQuan, ngaySinh, gioiTinh, chucVu, phongBan, luong);
                    view.dienThongTinLenForm(nv);
                    view.getTxtMaNV().setEditable(false);
                }
            }
        });
    }
}
