class Solution {
    public String reverseWords(String s) {
        int i = s.length() -1 ;
        StringBuilder result = new StringBuilder() ;

        while(i >=  0){
            //skip spaces
            while(i >= 0 && s.charAt(i) == ' '){
                i--;
            }
            if(i<0){
                break ;
            }
            int j = i ;
            while(j >= 0 && s.charAt(j) != ' '){
                j-- ;
            }
            //append result
            if(result.length() > 0){
                //append word to result
                result.append(' ');
            }
            result.append(s , j+1 , i+1);
            i = j;
        }
        return result.toString();
        
    }
}