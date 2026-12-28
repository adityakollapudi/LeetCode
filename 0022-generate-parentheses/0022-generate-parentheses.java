class Solution {
    public List<String> generateParenthesis(int n) {
        List<String> result=new ArrayList<>();
        backTrack(result,"",0,0,n);
        return result;
    }
    public void backTrack(List<String> par,String curr,int open,int close,int n){
        if(curr.length()==2*n){
            par.add(curr);
            return;
        }
        if(open<n){
            backTrack(par,curr+"(",open+1,close,n);
        }
        if(close<open){
            backTrack(par,curr+")",open,close+1,n);
        }
    }

}

 

