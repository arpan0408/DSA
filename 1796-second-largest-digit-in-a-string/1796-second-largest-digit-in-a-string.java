class Solution {
    public int secondHighest(String s) {
        int highest = -1, second_high = -1;

        for(char ch : s.toCharArray()){
            if(Character.isDigit(ch)){
                int num = ch - '0';
                if(highest < num){
                    second_high = highest;
                    highest = num;
                }else if(num > second_high && highest > num){
                    second_high = num;
                }
            }
        }
        return second_high;
    }
}