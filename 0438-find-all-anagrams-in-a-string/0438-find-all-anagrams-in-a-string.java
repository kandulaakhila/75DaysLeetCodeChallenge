class Solution {
    public List<Integer> findAnagrams(String s, String p) {
        //optimal soluiton
       List<Integer>result=new ArrayList<>();
       int m=p.length();
       int n=s.length();
       if(m>n){
        return result;
       }
       int[] pfreq=new int[26];
       int[] windowfreq=new int[26];
       
       //count characters of p
       for(int i=0;i<m;i++){
        pfreq[p.charAt(i)-'a']++;
       }
       //count characters in first window
       for(int i=0;i<m;i++){
        windowfreq[s.charAt(i)-'a']++;
       }
       //check first window
       if(Arrays.equals(pfreq,windowfreq)){
        result.add(0);
       }
       //slide the window
       for(int i=m;i<n;i++){
        //add new character
        windowfreq[s.charAt(i)-'a']++;
        windowfreq[s.charAt(i-m)-'a']--;
        //compare frequencies
        if(Arrays.equals(pfreq,windowfreq)){
            result.add(i-m+1);
        }
       }
       return result;
    }
}