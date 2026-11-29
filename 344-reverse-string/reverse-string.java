class Solution {
    public void reverseString(char[] s) {
        int k = s.length-1;
        for(int i=0;i<s.length/2;i++){
            char ch = s[i];
            s[i]=s[k];
            s[k]=ch;
            k--;
        }
        System.out.println(Arrays.toString(s));
    }
}