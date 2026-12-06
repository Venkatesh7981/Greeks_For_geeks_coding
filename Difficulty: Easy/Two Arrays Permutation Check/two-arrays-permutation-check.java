class Solution {
    public boolean checkPermutation(int[] a, int[] b) {
        // code here
        HashSet<Integer> set=new HashSet<>();
        
        Arrays.sort(a);
        Arrays.sort(b);
        return Arrays.equals(a,b);
        
    }
}