class Solution {
    public String kthDistinct(String[] arr, int k) {
         // Step 1: Create a HashMap to store frequency
        HashMap<String, Integer> map = new HashMap<>();

        // Step 2: Count frequency of each string
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }

        // Step 3: Find the kth distinct string
        for (String s : arr) {

            if (map.get(s) == 1) {
                k--;

                if (k == 0) {
                    return s;
                }
            }
        }

        // Step 4: If kth distinct string doesn't exist
        return "";
    
    }
}