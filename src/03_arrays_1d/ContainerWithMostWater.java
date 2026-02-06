/**
 * Problem: Container With Most Water (LeetCode 11) — Brute Force & Two-Pointer Optimized.
 * Fix Note: Changed 'breadth = j - 1' to 'breadth = j - i' in optimizeContainerWithMostWaterFilled.
 * Time Complexity: O(n) optimized, O(n^2) brute force | Space Complexity: O(1)
 */
public class ContainerWithMostWater {

    static int containerWithMostWaterFilled(int[] height) {
        int length = 0;
        int breadth = 0;
        int maxArea = 0;

        for (int i = 0; i < height.length; i++) {
            for (int j = i + 1; j < height.length; j++) {
                length = Math.min(height[i], height[j]);
                breadth = j - i;
                int currentArea = length * breadth;

                if (currentArea > maxArea) {
                    maxArea = currentArea;
                }
            }
        }

        return maxArea;
    }

    static int optimizeContainerWithMostWaterFilled(int[] height) {
        int length = 0;
        int breadth = 0;
        int maxArea = 0;

        int i = 0;
        int j = height.length - 1;

        while (i < j) {
            length = Math.min(height[i], height[j]);
            breadth = j - i;

            int currentArea = length * breadth;

            if (currentArea > maxArea) {
                maxArea = currentArea;
            }

            if (height[i] < height[j]) {
                i++;
            } else {
                j--;
            }
        }

        return maxArea;
    }

    public static void main(String[] args) {
        int height[] = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        System.out.println("Brute Force: " + containerWithMostWaterFilled(height));
        System.out.println("Optimized Two-Pointer: " + optimizeContainerWithMostWaterFilled(height));
    }
}
