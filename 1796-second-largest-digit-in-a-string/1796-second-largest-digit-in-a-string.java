class Solution {
    public int secondHighest(String s) {
        List<Integer> list = new ArrayList<>();
        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch) && !list.contains(ch - '0'))
                list.add(ch - '0');
        }
        Collections.sort(list, Collections.reverseOrder());
        return list.size() >= 2 ? list.get(1) : -1;
    }
}