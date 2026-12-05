import java.time.LocalDate;
class Solution {
    public String dayOfTheWeek(int day, int month, int year) {
        LocalDate date = LocalDate.of(year, month, day);
        String str = date.getDayOfWeek().toString();

        return str.substring(0,1)+str.substring(1).toLowerCase();
    }
}