class Solution {
    public int minLights(int[] lights) {
        int n = lights.length;
        int result = 0;
        int[] diff = new int[n + 1];

        for (int i = 0; i < n; i++) {
            if (lights[i] != 0) {
                int start = Math.max(0, i - lights[i]);
                int end = Math.min(n - 1, i + lights[i]);
                diff[start] += 1;
                if (end + 1 < n) {
                    diff[end + 1] -= 1;
                }
            }
        }

        boolean[] marker = new boolean[n];
        int sum = 0;
        for (int i = 0; i < n; i++) {
            sum += diff[i];
            marker[i] = (sum > 0);
        }


        int start = 0;
        while(start < n) {
            if (!marker[start]) {
                int pBulbs = start + 1;
                int max = Math.max(0, pBulbs - 1);
                int min = Math.min(n - 1, pBulbs + 1);;
                result++;
                start = min + 1;
            } else {
                start++;
            }
        }

        return result;
    }
}