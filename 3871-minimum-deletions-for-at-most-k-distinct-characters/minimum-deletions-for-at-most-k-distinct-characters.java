class Solution {
    public int minDeletion(String s, int k) {
        Map<Character, Integer> map = new HashMap<>();
        for(char st : s.toCharArray()){
            map.put(st, map.getOrDefault(st,0) +1);
        }
        List<Integer> freq = new ArrayList<>(map.values());
        Collections.sort(freq);

        int d = map.size()-k;
        if(d <= 0) return 0;

        int sum = 0;
        for(int i=0; i<d; i++){
            sum += freq.get(i);
        }

        return sum;
    }
}