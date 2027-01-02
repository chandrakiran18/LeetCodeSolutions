class Solution {
    public String removeDigit(String number, char digit) {
        String fin="";
        int n=number.length();
        for(int i=0;i<n;i++){
            if(number.charAt(i)==digit){
                String pres=number.substring(0,i) + number.substring(i+1,n);
                if(pres.compareTo(fin)>0){
                    fin=pres;
                }
            }
        }
        return fin;
    }
}