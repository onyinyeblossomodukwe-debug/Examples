package My_runnable;

class MyThred extends Thread {

    @Override
    public void run() {
        System.out.println("Thread is running");
    }


    public static void main(String[] args) {
        MyThred t1 = new MyThred();
        t1.start(); // Starts the thread
    }
    
}
