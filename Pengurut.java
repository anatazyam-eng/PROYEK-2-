public class Pengurut {

    public static void urutGabung(int[] a, int[] kunci) {
        if (a.length < 2) {
            return;
        }
        int[] sementara = new int[a.length];
        urut(a, sementara, 0, a.length - 1, kunci);
    }

    private static void urut(int[] a, int[] sementara, int kiri, int kanan, int[] kunci) {
        if (kiri >= kanan) {
            return;
        }
        int tengah = (kiri + kanan) / 2;
        urut(a, sementara, kiri, tengah, kunci);
        urut(a, sementara, tengah + 1, kanan, kunci);

        int i = kiri;
        int j = tengah + 1;
        int k = kiri;
        while (i <= tengah && j <= kanan) {
            if (kunci[a[i]] <= kunci[a[j]]) {    
                sementara[k] = a[i];
                i++;
            } else {
                sementara[k] = a[j];
                j++;
            }
            k++;
        }
        while (i <= tengah) {
            sementara[k] = a[i];
            i++;
            k++;
        }
        while (j <= kanan) {
            sementara[k] = a[j];
            j++;
            k++;
        }
        for (k = kiri; k <= kanan; k++) {
            a[k] = sementara[k];
        }
    }
}