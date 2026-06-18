import java.util.Scanner;

public class Solution {
    public static void solve(Scanner sc) {
        int n = sc.nextInt();
        int[] a = new int[n];
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }

        int mx = 0;
        int ans = 0;

        for (int i = 0; i < n; i++) {
            if (a[i] >= mx) {
                ans++;
            }
            mx = Math.max(mx, a[i]);
        }

        System.out.println(ans);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            solve(sc);
        }

        sc.close();
    }
}