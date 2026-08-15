public class Database {
    static void  main(){

        //numaeric OT- short,byte, int,long

        //byte DT
        byte num1=127;
        System.out.println(num1); // in the byte - when we enter the more then 127 it will show the error bacause the it as only upto 128.
        // short DT
        short num2=500;
        System.out.println(num2);//in the short - when we enter the more then 32767 it will show the error bacause the it as only upto 32766.
        // int DT
        int num3=50000;
        System.out.println(num3);//it as upto the more than 2cr
        // long DT
        long num4=329421370;
        System.out.println(num4);// it as upto the more than 2cr


        // floating DT
        float num5=3.34f;
        System.out.println("float:"+num5);//in the float- it is upto the 7 deciamal we can put.
        //double DT
        double num6=4.5647;
        System.out.println("double:"+num6);//in the double - it is upto the 15 deciaml we can put.
        // Boolean DT
        boolean eligibletovote = true;
        System.out.println("eligibletovote:"+eligibletovote);
        // char DT
        char firstcharacter ='a';
        System.out.println("firstchracter:"+firstcharacter);

        char afirstcharacter ='a';
        System.out.println("afirstchracter:"+(char)(afirstcharacter+2)); // This is the different form the above
    }
}
