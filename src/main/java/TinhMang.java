public class TinhMang {
    public int TongMang(int[] ds){
        int tong =0;
        for(int i : ds){
            if(i<0 || i>1000){
                throw new IllegalArgumentException("Phai trong khoang 1-1000");
            }
            tong+=i;
        }
        return tong;
    }
}
