package My_runnable;

class My_runnable implements Runnable {
       public void run() {
        System.out.println("Thread is running: " + Thread.currentThread());
       }

      public static void main(String[] args) {
        Thread t1 = new Thread(new My_runnable());
        t1.start();
      }
    
}