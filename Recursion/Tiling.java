import java.util.*;
public class Tiling {
    public static int tillingProb(int n) {
        if (n == 1 || n == 0) {
            return 1;
        }
        // virtical tile
        int vir=tillingProb(n-1);
        int hori=tillingProb(n-2);
        int totalway= vir+hori;
        return totalway;
    }

    public static void main(String[] args) {
        int n=8;
        System.out.println(tillingProb(n));
    }
}
