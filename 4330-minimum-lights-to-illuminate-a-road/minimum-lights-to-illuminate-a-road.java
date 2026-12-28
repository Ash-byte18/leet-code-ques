class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int[] diff = new int[n + 1];
        for (int i = 0; i < n; i++) {
            int v = lights[i];
            if (v > 0) {
                diff[Math.max(0, i - v)]++;
                diff[Math.min(n, i + v + 1)]--;
            }
        }
        diff[n]++;
        int sum = 0, count = 0, ans = 0;
        for (int i = 0; i <= n; i++) {
            sum += diff[i];
            if (sum > 0) {
                ans += (count + 2) / 3;
                count = 0;
            } else {
                count++;
            }
        }
        return ans;
    }
}
