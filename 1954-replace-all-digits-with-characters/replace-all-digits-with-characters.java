class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i=1; i<s.length(); i+=2){
            char a = (char)(s.charAt(i-1) + (s.charAt(i)-'0'));
            sb.setCharAt(i, a);
        }
        return sb.toString();
    }
}