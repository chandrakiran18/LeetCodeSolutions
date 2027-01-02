class Solution {
    public int secondHighest(String s) {
        int fir=-1;
        int sec=-1;
        for(char c:s.toCharArray()){
            if(Character.isDigit(c)){
                int ch=c-'0';
                if(ch>fir){
                    sec=fir;
                    fir=ch;
                }else if(ch>sec && ch!=fir){
                    sec=ch;
                }
            }
        }
        return sec;
    }
}