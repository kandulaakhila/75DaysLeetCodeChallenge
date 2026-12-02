class Solution {
    public boolean checkInclusion(String s1, String s2) {
       //better solution
        int m = s1.length();
        int n = s2.length();

        if (m > n) {
            return false;
        }

        char[] arr1 = s1.toCharArray();
        Arrays.sort(arr1);

        String target = new String(arr1);

        for (int i = 0; i <= n - m; i++) {

            String window = s2.substring(i, i + m);

            char[] arr2 = window.toCharArray();
            Arrays.sort(arr2);

            if (target.equals(new String(arr2))) {
                return true;
            }
        }

        return false;
    }
}
       