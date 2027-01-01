class Greatest{
    public static void main(String[] args){
        int x = 19;
        int y = 9;
        int z = 15;

        if(x>y && x>z) {
            System.out.print("x is greatest");
        }
        else if(y>x && y>z){
            System.out.print("y is greatest");
        }
        else{
            System.out.print("z is greatest");
        }
    }
}