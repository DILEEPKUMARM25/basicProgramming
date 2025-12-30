package company;

public class Cube {
	public static int maxPathSum(int[][][] cube) {
        int n = cube.length;
        int[][][] dp = new int[n][n][n];

        dp[0][0][0] = cube[0][0][0];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                for (int k = 0; k < n; k++) {
                    int max = Integer.MIN_VALUE;
                    if (i > 0) max = Math.max(max, dp[i - 1][j][k]);
                    if (j > 0) max = Math.max(max, dp[i][j - 1][k]);
                    if (k > 0) max = Math.max(max, dp[i][j][k - 1]);

                    if (!(i == 0 && j == 0 && k == 0)) {
                        dp[i][j][k] = cube[i][j][k] + max;
                    }
                }
            }
        }

        return dp[n - 1][n - 1][n - 1];
    }

    public static void main(String[] args) {
        int[][][] cube = {
            {
                {1, 2,3},
                {4, 5,6},
                {7,8,9}
            },
            {
                {10, 11,12},
                {13, 14,15},
                {16,17,18}
            },
            {
            	{19,20,21},
            	{22,23,24},
            	{25,26,27}
            }
        };

        int result = maxPathSum(cube);
        System.out.println("Maximum Path Sum: " + result);
    }
}


