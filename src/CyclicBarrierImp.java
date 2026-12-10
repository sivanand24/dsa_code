import java.util.concurrent.CyclicBarrier;

public class CyclicBarrierImp {
    public static void main(String[] args){
        CyclicBarrier barrier = new CyclicBarrier(4);
        for(int i = 1; i <= 4; i++){
            int WorkerId = i;
            Thread t1 = new Thread( () -> {
                try{
                    System.out.println("worker " + WorkerId + " is working....");
                    Thread.sleep(3000);
                    System.out.println("worker " + WorkerId + " is reached barrier\n");
                    barrier.await();
                    System.out.println("worker " + WorkerId + " continues working\n");
                } catch (Exception e) {
                    throw new RuntimeException(e);
                }
            });
            t1.start();
        }
    }
}
