import java.util.*;

public class trackingDecendingpath {
    public static void main(String[] args) {
        int[][] arr = {
            {9, 6, 5, 2},
            {8, 7, 6, 5},
            {7, 3, 1, 4},
            {6, 1, 1, 2}
        };

        int n = arr.length;;
        int m = arr[0].length;

        List<List<Integer>> paths = new ArrayList<>();
        Integer[][] dp = new Integer[n][m];
        int[][] nextColl = new int[n][m]; // To track the next column in the path
        int ans = f(0,0,n,m,arr,dp,nextColl);

        System.out.println(ans);
        // System.out.println(paths);

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(nextColl[i][j] + " ");
            }
            System.out.println();
        }

        // Reconstruct the path starting from the column that gives the minimum sum in the first row
        List<List<Integer>> path = reconstructPath(0, nextColl);
        System.out.println(path);


    }

    public static int f(int i,int j, int n, int m, int[][] arr, List<List<Integer>> paths){
        //base cases
        if(j<0 || j>=m) return Integer.MAX_VALUE;
        paths.add(Arrays.asList(i,j));
        if(i == n -1) return arr[i][j];

        List<List<Integer>> leftPath = new ArrayList<>(paths);
        List<List<Integer>> downPath = new ArrayList<>(paths);  
        List<List<Integer>> rightPath = new ArrayList<>(paths);


        int left = f(i+1,j-1,n,m,arr,leftPath);
        int down = f(i+1,j,n,m,arr,downPath);
        int right = f(i+1,j+1,n,m,arr,rightPath);
        
        int min = Math.min(left, Math.min(down, right));

        // Update path to match chosen direction
        paths.clear();

        if (min == left) paths.addAll(leftPath);
        else if (min == down) paths.addAll(downPath);
        else paths.addAll(rightPath);

        return arr[i][j] + min;


    }
    public static int f(int i, int j, int n, int m, int[][] arr, Integer[][] dp, int[][] nextColl) {
        if(j<0 || j>=m) return Integer.MAX_VALUE;   
        if(i == n -1) return arr[i][j];
        if(dp[i][j] != null) return dp[i][j];

        int minSum = Integer.MAX_VALUE;
        int chosenCol = -1;
        for(int dj = -1; dj <= 1; dj++){
            int nextCol = j + dj;
            int sum = f(i+1, nextCol, n, m, arr, dp,nextColl);
            if(sum < minSum){
                minSum = sum;
                chosenCol = nextCol;
            }
        }

        nextColl[i][j] = chosenCol; // Store the chosen column for path reconstruction
        return dp[i][j] = arr[i][j] + minSum;
    }

    private static List<List<Integer>> reconstructPath(int startCol, int[][] nextColl) {
        List<List<Integer>> path = new ArrayList<>();
        int col = startCol;
        for (int i = 0; i < nextColl.length; i++) {
            path.add(Arrays.asList(i, col));
            col = nextColl[i][col];
            if (col == -1) break; // No further path
        }
        return path;
    }
}