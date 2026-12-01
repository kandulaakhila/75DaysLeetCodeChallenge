class Solution {
    public String minWindow(String s, String t) {
        //optimal solution
        int[] freq=new int[128];
        //count frequency of target characters
        for(int i=0;i<t.length();i++){
            freq[t.charAt(i)]++;
        }
        int left=0;
        int right=0;
        int missing=t.length();
        int minlen=Integer.MAX_VALUE;
        int start=0;
        while(right<s.length()){
            char ch=s.charAt(right);
            if(freq[ch]>0){
                missing--;
            }
            freq[ch]--;
            right++;
            //shrink window
            while(missing==0){
                //update minimum window
                if(right-left<minlen){
                    minlen=right-left;
                    start=left;
                }
                char leftchar=s.charAt(left);
                freq[leftchar]++;
                if(freq[leftchar]>0){
                    missing++;
                }
                left++;
            }
        }
        if(minlen==Integer.MAX_VALUE){
            return "";
        }
        return s.substring(start,start+minlen);
    }
}