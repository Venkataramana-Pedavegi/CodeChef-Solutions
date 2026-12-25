import java.util.*;

class Codechef {
    public static void main(String[] args) throws java.lang.Exception {
        Scanner sc = new Scanner(System.in);
        if (!sc.hasNextInt()) return;
        
        int T = sc.nextInt();
        while (T-- > 0) {
            int n = sc.nextInt();
            int[] arr = new int[n];
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }
            
            int left = 0;
            int right = n - 1;
            boolean isRainbow = true;
            
            // Check numbers 1 through 6 symmetrically
            for (int num = 1; num <= 6; num++) {
                int countLeft = 0;
                while (left <= right && arr[left] == num) {
                    countLeft++;
                    left++;
                }
                
                int countRight = 0;
                while (left <= right && arr[right] == num) {
                    countRight++;
                    right--;
                }
                
                // Must appear at least once and match on both sides
                if (countLeft == 0 || countLeft != countRight) {
                    isRainbow = false;
                    break;
                }
            }
            
            // Remaining middle elements must exist and all be 7
            if (isRainbow) {
                if (left > right) {
                    isRainbow = false;
                } else {
                    while (left <= right) {
                        if (arr[left] != 7) {
                            isRainbow = false;
                            break;
                        }
                        left++;
                    }
                }
            }
            
            System.out.println(isRainbow ? "yes" : "no");
        }
        sc.close();
    }
}