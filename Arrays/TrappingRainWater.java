public class TrappingRainWater {
    public static void main(String[] args) {
        int arr[] = { 4, 2, 0, 6, 3, 2, 5 };
        int n = arr.length;

        int leftBoundary[] = new int[n];
        int rightBoundary[] = new int[n];

        leftBoundary[0] = arr[0];
        rightBoundary[n - 1] = arr[n - 1];

        for (int i = 1; i < n; i++) {
            leftBoundary[i] = Math.max(leftBoundary[i-1],arr[i]);  // the most tallest bar among the left side
        }
        for (int i = n - 2 ; i >= 0; i--) {
            rightBoundary[i] = Math.max(rightBoundary[i+1],arr[i]);
        }

        int sum = 0;

        for (int i = 0; i < n; i++) {
            int waterLevel = Math.min(leftBoundary[i], rightBoundary[i]);
            int trappedWater = Math.abs(waterLevel - arr[i]);
            sum += trappedWater;
        }
        System.out.println(sum);
    }
}
