class Solution {
    public int characterReplacement(String s, int k) {
     //optimal solution
     int n=s.length();
     int[] freq=new int[26];
     int left=0;
     int maxfreq=0;
     int maxlen=0;
     for(int right=0;right<n;right++){
        int index=s.charAt(right)-'A';
        freq[index]++;
        maxfreq=Math.max(maxfreq,freq[index]);
        int windowsize=right-left+1;
        if(windowsize-maxfreq>k){
        freq[s.charAt(left)-'A']--;
        left++;
     }
     maxlen=Math.max(maxlen,right-left+1);
    }
    return maxlen;
}
}