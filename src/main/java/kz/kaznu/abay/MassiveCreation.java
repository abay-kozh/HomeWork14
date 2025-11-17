package kz.kaznu.abay;

public class MassiveCreation {

    //Создание метода по созданию массива размеров 100 000 000
    public static double[] create(){
        double[] Arr = new double[100_000_000];
        int len = Arr.length;
        for (int i = 0; i<len; i++){
            Arr[i] = i;
        }

        return Arr;
    }

    public double[] calc(double[] arr,int initial, int end){
        for (int i=initial; i <end; i++){
            arr[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
        }
        return arr;
    }

}
