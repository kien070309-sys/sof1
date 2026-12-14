import java.util.ArrayList;
import java.util.List;

public class SinhVienService {
    private List<SinhVien> ds = new ArrayList<>();
    public void Validate(SinhVien sv){
        if(sv == null){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if(sv.getMaSV() == null || sv.getMaSV().trim().isEmpty()||
        sv.getTen() == null || sv.getTen().trim().isEmpty()||
        sv.getChuyenNganh() == null || sv.getChuyenNganh().trim().isEmpty()){
            throw new IllegalArgumentException("Khong duoc de trong");
        }
        if(sv.getDiemTB()<0 || sv.getDiemTB()>10){
            throw new IllegalArgumentException("Diem khong hop le");
        }
    }
    public boolean addSV(SinhVien sv){
        Validate(sv);
        for(SinhVien sinhVien : ds){
            if(sinhVien.getMaSV().equals(sv.getMaSV())){
                throw new IllegalArgumentException("Da co ma sinh vien nay");
            }
        }
        return ds.add(sv);
    }
    public boolean suaSV(SinhVien sv){
        Validate(sv);
        for(SinhVien svv : ds){
            if(svv.getMaSV().equals(sv.getMaSV())){
                svv.setTen(sv.getTen());
                svv.setChuyenNganh(sv.getChuyenNganh());
                svv.setDiemTB(sv.getDiemTB());
                svv.setTuoi(sv.getTuoi());
                svv.setKyHoc(sv.getKyHoc());
            } else {
                throw new IllegalArgumentException("Khong co masv nay");
            };
        }
        return true;
    }
}
