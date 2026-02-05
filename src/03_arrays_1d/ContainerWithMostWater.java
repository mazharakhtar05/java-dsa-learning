public class ContainerWithMostWater {
    static int containerWithMostWaterFilled(int[] height) {
        int maxArea = 0;
        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                int length = Math.min(height[i], height[j]);
                int breadth = j - i;
                int currentArea = length * breadth;
                if (currentArea > maxArea) {
                    maxArea = currentArea;
                }
            }
        }
        return maxArea;
    }

    public static void main(String[] args) {
        int height[] = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Brute Force: " + containerWithMostWaterFilled(height));
    }
}
