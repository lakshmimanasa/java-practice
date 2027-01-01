class num{
    public static void main(String[] args){
        int num = 0;
        for(int i = 1; i<=10; i++) {
            if(i%2==0){
                num+=i;
            }
        }
        System.out.print(num);
    }
}