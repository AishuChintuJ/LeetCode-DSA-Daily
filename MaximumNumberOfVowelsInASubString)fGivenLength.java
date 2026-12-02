class Solution {
    public int maxVowels(String s, int k) {
        int count = 0;
        int maxCount = 0;
        for(int i = 0; i < k; i++){
            char ch = s.charAt(i);
            if(ch == 'a' || ch == 'e' || ch == 'i' || ch == 'o' || ch == 'u'){
                count++;
            }
        }
        maxCount = count;
        for(int i = k; i< s.length(); i++){
            char incoming = s.charAt(i);
            if(incoming == 'a' || incoming == 'e' || incoming == 'i' || incoming == 'o' || incoming == 'u'){
                count++;
            }
            char outgoing = s.charAt(i - k);
            if(outgoing == 'a' || outgoing == 'e' ||
                outgoing == 'i' || outgoing == 'o' ||
                outgoing == 'u'){
                    count--;
                }
                maxCount = Math.max(maxCount, count);
                if(maxCount == k){
                    return maxCount;
                }
        
        }return maxCount;
    }
}
