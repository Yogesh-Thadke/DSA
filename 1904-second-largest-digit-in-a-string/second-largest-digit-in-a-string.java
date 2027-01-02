class Solution {
    public int secondHighest(String s) {
        Set<Character> seen = new TreeSet<>();
        StringBuilder result = new StringBuilder();

        for(char c : s.toCharArray()){
            if(Character.isDigit(c)){
                seen.add(c);
            }
        }
        
        for(char c : seen){
            result.append(c);
        }
        if(result.length() > 1){
            return (result.charAt(result.length()-2)) - '0';
        }

        return -1;
    }
}