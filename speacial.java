class speacial{
    public static void main(String[] args){
        int num = 9067;
        int sum = 0;
        while(num>0){
            int digit = num%10;
            sum+=digit;
            num=num/10;
        }
        if(sum%2==0){
            System.out.print("num is speacial");
        }
        else{
            System.out.print("num is not speacial");
        }
    }
}