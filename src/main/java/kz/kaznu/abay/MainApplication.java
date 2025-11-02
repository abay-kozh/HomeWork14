package kz.kaznu.abay;

public class MainApplication {
    public static void main(String[] args) throws Exception{
        MassiveCreation mc = new MassiveCreation();

        double[] doubles;
        doubles = MassiveCreation.create();
        int doublesLength = doubles.length;

        // Первый метод вычисления
        long startTime1 = System.currentTimeMillis(); //запускаем работу метода

        // Начинаем вычисления
        for (int i=0; i <doublesLength; i++){
            doubles[i] = 1.14 * Math.cos(i) * Math.sin(i * 0.2) * Math.cos(i / 1.2);
        }

        long endTime1 = System.currentTimeMillis(); //заканчиваем работу
        long elapsedTime1 = endTime1 - startTime1;
        System.out.println("Время выполнения стандартным методом : " + elapsedTime1 + " мс"); //выводим время выполнения стандартным способом

        //Использование многопоточности

        Thread t1 = new Thread(new Runnable() {
            @Override
            public void run() {
                double[] res1 = mc.calc(doubles, 0, doublesLength / 4);
            }
        });

        Thread t2 = new Thread(new Runnable() {
            @Override
            public void run() {
                double[] res2 = mc.calc(doubles, doublesLength / 4, (doublesLength / 4)*2);
            }
        });

        Thread t3 = new Thread(new Runnable() {
            @Override
            public void run() {
                double[] res3 = mc.calc(doubles, (doublesLength / 4)*2, (doublesLength / 4)*3);
            }
        });

        Thread t4 = new Thread(new Runnable() {
            @Override
            public void run() {
                double[] res4 = mc.calc(doubles, (doublesLength / 4)*3, doublesLength);
            }
        });

        long startTime2 = System.currentTimeMillis();
        t1.start();
        t2.start();
        t3.start();
        t4.start();

        t1.join();
        t2.join();
        t3.join();
        t4.join();
        long endTime2 = System.currentTimeMillis();
        long elapsedTime2 = endTime2 - startTime2;
        System.out.println("Время выполнения многопоточностью : " + elapsedTime2 + " мс");

    }
}
