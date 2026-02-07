
public class decimaltobinary {

    static int decimaltoBinary(int num){
        int binary = 0;
        int pow =1;
        while(num>0){
            int lastbit = num % 2;
            binary = binary + lastbit * pow;
            pow = pow * 10;
            num = num / 2;
        }
        return binary;
    }

    public static void main(String[] args) {
        int num = 10;
        int binary = decimaltoBinary(num);
        System.out.println("Binary of "+ num + " is: " + binary);
    }
    
}
