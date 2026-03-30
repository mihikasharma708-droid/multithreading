package locks;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class bankAccout {

      private final Lock lock=new ReentrantLock();
    private int balance=100;
    public   void withdraw(int amount){
        System.out.println(Thread.currentThread().getName()+" attempting to withraw "+amount);
        try{if(lock.tryLock(1000, TimeUnit.MILLISECONDS)){if(balance>=amount){
            System.out.println(Thread.currentThread().getName()+" proceeding with withrawal");
            try {
                Thread.sleep(3000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }finally {
                lock.unlock();
            }
            balance-=amount;
        }else{
            System.out.println(Thread.currentThread().getName()+" insufficient balance ");
        }

        }else{
            System.out.println(Thread.currentThread().getName()+" could'nt acquire the lock will try again later");
        }
        } catch (Exception e) {

        }

    }

}
