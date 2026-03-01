package qlns.main;

import javax.swing.SwingUtilities;
import javax.swing.UIManager;
import qlns.controller.QuanLyNhanSuController;
import qlns.dao.NhanVienDAO;
import qlns.view.QuanLyNhanSuView;

public class Main {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception e) {
        }

        SwingUtilities.invokeLater(() -> {
            QuanLyNhanSuView view = new QuanLyNhanSuView();
            NhanVienDAO dao = new NhanVienDAO();
            new QuanLyNhanSuController(view, dao);
            view.setVisible(true);
        });
    }
}
