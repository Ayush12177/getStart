class Solution {
    public int firstMatchingIndex(String s) {
      int first=0;
      int end=s.length()-1;

      while(first <= end){
        if(s.charAt(first) == s.charAt(end)){
            return first;
        }
        first++;
        end--;
      }
      return -1;
        
    }
}