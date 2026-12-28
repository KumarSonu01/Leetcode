class Solution {
    public int minLights(int[] lights) {
        int count = 0;
        int n = lights.length;
        int[] diff = new int[n + 2];

        // Step 1: record each existing bulb's range in O(1) using a difference array
        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int leftlength = Math.max(0, i - lights[i]);
                int rightlength = Math.min(n - 1, i + lights[i]);
                diff[leftlength]++;
                diff[rightlength + 1]--;
            }
        }

        // Step 2: sweep left to right, tracking how many bulbs cover the current position
        int cover = 0;
        for (int p = 0; p < n; p++) {
            cover += diff[p];
            if (cover == 0) {
                // p is dark: install a bulb at p+1 (or n-1 at the end)
                count++;
                int j = Math.min(p + 1, n - 1);
                int r = Math.min(n - 1, j + 1);
                cover++;            // the new bulb lights p
                diff[r + 1]--;      // and stops lighting after r
            }
        }

        return count;
    }
}