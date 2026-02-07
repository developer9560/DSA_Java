package Exceptions;

public class tryCatchblock {

    public static void main(String[] args){

        System.out.println("hello suraj");
        int[] arr = new int[4];
        try{
            System.out.println("before error");
            System.out.println(arr[5]);
            System.out.println("after one error ");
            System.out.println(10/0);
        }catch(Exception e){
            System.out.println(" inside the catch block " + e);
//            System.out.println(e.getMessage());
//            System.out.println(e.getStackTrace());
//            System.out.println(e.getClass());
//            System.out.println(e.getCause());
        }finally{
            System.out.println("finally keywords : it will run always");
        }

        System.out.println("after the error");
    }
}
