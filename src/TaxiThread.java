import java.util.Random;
import java.util.concurrent.TimeUnit;

public class TaxiThread implements Runnable {
    private TaxiPool taxiPool;
    public TaxiThread(TaxiPool taxiPool) {
        this.taxiPool = taxiPool;
    }
    @Override
    public void run() {
        takeATaxi();
    }
    private void takeATaxi() {
        try {
            System.out.println("New Client " + Thread.currentThread().getName());
            Taxi taxi = taxiPool.getTaxi();
            TimeUnit.MICROSECONDS.sleep(randInt(1000, 1500));
            System.out.println("Served the client :" + Thread.currentThread().getName());
            taxiPool.release(taxi);
        } catch (InterruptedException | TaxiNotFoundException e) {
            System.out.println(">>>Rejected the clien" + Thread.currentThread().getName());
        }
    }

    private int randInt(int min, int max) {
        return new Random().nextInt((max - min) + 1) + min;
    }

}
