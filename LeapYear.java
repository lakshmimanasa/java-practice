class LeapYear{
    public static void main(String[] args){
        int year = 2027;
        if(((year%4 == 0) && (year%100 != 0)) || (year%400 == 0)) {
            System.out.print("Leap year");
        }
        else{
            System.out.print("not a leap year");
        }
    }
}