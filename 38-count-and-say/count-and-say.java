class Solution {
    public String countAndSay(int n) {
        String s[] = new String[n];
        s[0] = "1";
        if(n>1)
        s[1] = "11";
        for(int i = 2;i<n;i++)
            s[i] = f(s[i-1]);
        return s[n-1];
    }
    public String f(String s){
        int c = 1;
        String ss = "";
        for(int i = 1;i<s.length();i++){
            if(s.charAt(i)==s.charAt(i-1)){
                c++;
            }
            else{
                ss = ss + String.valueOf(c) + s.charAt(i-1);
                c = 1;
            }
            if(i==s.length()-1){
                ss = ss + String.valueOf(c) + s.charAt(i);
            }
        }
        return ss;
    }
}