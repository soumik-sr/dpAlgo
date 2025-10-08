import java.util.*;
public class bitmaskSubset {
    public static void main(String[] args) {
        int[] arr = {1,2,3,4};
        List<List<Integer>> ans = generateSubsets(arr);
        System.out.println(ans);
    }

    private static List<List<Integer>> generateSubsets(int[] arr){
        int n = arr.length;
        List<List<Integer>> result = new ArrayList<>();
        for(int i=0;i<=n;i++) result.add(new ArrayList<>());

        int subsets = 1<<n; //total no of subsets
        for(int mask = 0; mask<subsets; mask++){
            int sum = 0;
            int bits = 0;
            // System.out.println(mask);
            List<Integer> subset = new ArrayList<>();

            for(int i=0;i<n;i++){
                if(((mask & (1<<i)) != 0)){
                    //if ith bit is set?
                    subset.add(arr[i]);
                    sum+=arr[i];
                    bits++;
                }
            }
            System.out.println(subset);
            result.get(bits).add(sum);
            // System.out.println(result.get(bits));
        }

        return result;
    }
}
