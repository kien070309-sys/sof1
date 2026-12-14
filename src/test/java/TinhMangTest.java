import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class TinhMangTest {
    private TinhMang tinhMang ;
    @BeforeEach
    public void Setup(){
        tinhMang = new TinhMang();
    }
    @Test
    public void HL_1(){
        int thucTe = tinhMang.TongMang(new int[]{1});
        int mongMuon = 1;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_2(){
        int thucTe = tinhMang.TongMang(new int[]{2});
        int mongMuon = 2;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_999(){
        int thucTe = tinhMang.TongMang(new int[]{999});
        int mongMuon = 999;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void HL_1000(){
        int thucTe = tinhMang.TongMang(new int[]{1000});
        int mongMuon = 1000;
        assertEquals(mongMuon,thucTe);
    }
    @Test
    public void kHL_1001(){
        assertThrows(IllegalArgumentException.class, ()-> tinhMang.TongMang(new int[]{1001}));
    }
}