class Solution {
    public int maxDepth(String s) {
        int depth=0;
        int dep=0;
        for(char ch: s.toCharArray()){
            if(ch=='('){
                depth++;
            }
            if(ch==')'){
                depth--;
            }
            dep=Math.max(dep,depth);
        }
        return dep;
    }
}