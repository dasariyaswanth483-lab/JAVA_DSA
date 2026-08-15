public class Operator {
    static void main(){


       //arithmetic operatar

        int a=4;
        int b=3;

        int total =a+b;
        int Difference=a-b;
        int projected=a*b;
        int diVision =a/b;
        int remainder =a%b;


        System.out.println(total);
        System.out.println(Difference);
        System.out.println(projected);
        System.out.println(diVision);
        System.out.println(remainder);


        //relational operators

        int f = 50;
        int h=49;

        System.out.println(f==h);
        System.out.println(f!=h);
        System.out.println(f>h);
        System.out.println(f<h);
        System.out.println(f<=h);
        System.out.println(f>=h);

        //logical operators

        boolean w=true;                //we are use the boolean beacuse we need either ture or false.
        boolean v=false;

        System.out.println(w==v);
        System.out.println(w||v);
        System.out.println(w!=v);

    //assignment opertores
        int ratingpoints =100;

        ratingpoints+=20;//20+ratingponints
        System.out.println(ratingpoints); //100+20=120;

        ratingpoints -= 10;
        System.out.println(ratingpoints);//120-10=110

        ratingpoints *=2;
        System.out.println(ratingpoints);//110*2=220

        ratingpoints /=4;
        System.out.println(ratingpoints);//220/4=55

        ratingpoints %=30;
        System.out.println(ratingpoints);//55%30=25


        



    }
}
