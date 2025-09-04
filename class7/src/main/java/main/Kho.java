package main;

public class Kho {
    private String tenHang;
    private int soLuong;
    private double donGia;
    private double triGia;
    private double thue;
    private double cuocChuyenTro;
    private double cong;

    public Kho(String tenHang, int soLuong, double donGia) {
        this.tenHang = tenHang;
        this.soLuong = soLuong;
        this.donGia = donGia;
        tinhTriGia();
        tinhThue();
        tinhCuocChuyenTro();
        tinhCong();
    }

    private void tinhTriGia() {
        this.triGia = soLuong * donGia;
    }

    private void tinhThue() {
        this.thue = triGia * 0.05; // 5%
    }

    private void tinhCuocChuyenTro() {
        this.cuocChuyenTro = soLuong * 1500;
    }

    private void tinhCong() {
        this.cong = triGia + thue + cuocChuyenTro;
    }

    public void setTenHang(String tenHang) {
        this.tenHang = tenHang;
        tinhTriGia();
        tinhThue();
        tinhCuocChuyenTro();
        tinhCong();
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
        tinhTriGia();
        tinhThue();
        tinhCuocChuyenTro();
        tinhCong();
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public String getTenHang() {
        return tenHang;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public double getDonGia() {
        return donGia;
    }

    public double getTriGia() {
        return triGia;
    }

    public double getThue() {
        return thue;
    }

    public double getCuocChuyenTro() {
        return cuocChuyenTro;
    }

    public double getCong() {
        return cong;
    }

    @Override
    public String toString() {
        return "Kho{" +
                "tenHang='" + tenHang + '\'' +
                ", soLuong=" + soLuong +
                ", donGia=" + donGia +
                ", triGia=" + triGia +
                ", thue=" + thue +
                ", cuocChuyenTro=" + cuocChuyenTro +
                ", cong=" + cong +
                '}';
    }
}
