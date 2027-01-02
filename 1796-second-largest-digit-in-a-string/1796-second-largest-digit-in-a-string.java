class Solution {
    public int secondHighest(String s) {
        int first=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        for(char c:s.toCharArray()){
            int val=c-'0';
            if(val<10){
                if(val>first){
                    second=first;
                    first=val;
                }else if(val<first && val>second){
                    second=val;
                }
            }
        }

        return second!=Integer.MIN_VALUE?second:-1;
    }
}