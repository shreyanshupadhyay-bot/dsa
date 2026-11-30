class Solution {
    public boolean isIsomorphic(String s, String t) {
        HashMap<Character,Character> s1 = new HashMap<>();
                HashMap<Character,Character> s2 = new HashMap<>();
                for(int i=0;i<s.length();i++){
                    char ch = s.charAt(i);
                    char ch2 = t.charAt(i);
                    if(s1.containsKey(ch)&& s1.get(ch)!=ch2){
                        return false;
                    }
                    if(s2.containsKey(ch2)&& s2.get(ch2)!=ch){
                        return false;
                    }
                    s1.put(ch,ch2);
                    s2.put(ch2,ch);
                }
                return true;

    }
}