class Palindrome{
    public static void main(String[] args){
        int num = 55055;
        int original = 55055;
        int reverse = 0;

        while(num>0){
            int digit = num%10;
            reverse = reverse*10 + digit;
            num=num/10;
        }

        if(original == reverse){
            System.out.print("num is a palindrome");
        }
        else{
            System.out.print("num is not a palindrome");
        }
    }
}