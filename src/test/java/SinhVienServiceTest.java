import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class SinhVienServiceTest {
    private SinhVienService service = new SinhVienService();
    @BeforeEach
    public void Setup(){
        service = new SinhVienService();
        service.addSV(new SinhVien("SV001","QUang",10,10,1,"CNTT"));
    }
    @Test
    public void HL_1(){
        SinhVien sv = new SinhVien("SV001","QUang",10,1,1,"CNTT");
        assertTrue(service.suaSV(sv));
    }
    @Test
    public void HL_1_1(){
        SinhVien sv = new SinhVien("SV001","QUang",10,1.1f,1,"CNTT");
        assertTrue(service.suaSV(sv));
    }
    @Test
    public void HL_9_9(){
        SinhVien sv = new SinhVien("SV001","QUang",10,9.9f,1,"CNTT");
        assertTrue(service.suaSV(sv));
    }
    @Test
    public void HL_10(){
        SinhVien sv = new SinhVien("SV001","QUang",10,10,1,"CNTT");
        assertTrue(service.suaSV(sv));
    }
    @Test
    public void KHL_10_1(){
        SinhVien sv = new SinhVien("SV001","Quang",10,10.1f,1,"CNTT");
        assertThrows(IllegalArgumentException.class, ()-> service.suaSV(sv));
    }

}