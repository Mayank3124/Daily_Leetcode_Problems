class Solution {
    public int dayOfYear(String date) {
        String[] str = date.split("-");

        int month = Integer.parseInt(str[1]);
        int day = Integer.parseInt(str[2]);
        int year = Integer.parseInt(str[0]);



        for(int i = 1; i < month; i++){
            day += 30;
            if(i == 2) day -= 2;
            else if(i == 1 || i == 3 || i == 5 || i == 7 || i == 8 || i == 10 || i== 12) day += 1;
        }
        if( month > 2){
            if(year % 400 == 0){
                day++;
            }
            else if(year % 4 == 0 && year % 100 != 0){
                day++;
            }

        }

        return day;
    }
}