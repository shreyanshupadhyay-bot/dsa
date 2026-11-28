class Solution {
    public int romanToInt(String s) {
        HashMap<Character ,Integer> ss = new HashMap<>();
        ss.put('I',1);
        ss.put('V',5);
        ss.put('X',10);
        ss.put('L',50);
        ss.put('C',100);
        ss.put('D',500);
        ss.put('M',1000);
        int ans=0;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(i+1<s.length()&& ss.get(ch) < ss.get(s.charAt(i+1))){
                ans-=ss.get(ch);
            }
            else{
                ans+=ss.get(ch);
            }
        }
        return ans;
    }
}