import java.util.concurrent.locks.ReentrantLock;

public class Main {
    public static void main(String[] args) {
        //  two resources
        ReentrantLock pen = new ReentrantLock();
        ReentrantLock paper = new ReentrantLock();
        // Thread 1: Alice (pen -> paper)
        Thread alice = new Thread(() -> {
            while (true) {
                if (pen.tryLock()) {
                    try {
                        System.out.println("Alice:Holding the pen");
                        // Try to get the paper
                        if (paper.tryLock()) {
                            try {
                                System.out.println("Alice: Got paper. Success!");
                                break;
                            } finally {
                                paper.unlock();
                            }
                        } else {
                            System.out.println("Alice: Can't get paper .So, drops the pen.");
                        }
                    } finally {
                        pen.unlock();
                    }
                }
            }
        });
        // Thread 2: Bob  (Paper -> Pen)
        Thread bob = new Thread(() -> {
            while (true) {
                if (paper.tryLock()) {
                    try {
                        System.out.println("Bob: Holding the paper");
                        if (pen.tryLock()) {
                            try {
                                System.out.println("Bob: Got pen. Writing");
                                break;
                            } finally {
                                pen.unlock();
                            }
                        } else {
                            System.out.println("Bob: Can't get pen, dropping paper to avoid deadlock.");
                        }
                    } finally {
                        paper.unlock();
                    }
                }
                try {
                    Thread.sleep(50);
                } catch (InterruptedException e) {
                    System.out.println("Interrupted Exception");
                }
            }
        });
        alice.start();
        bob.start();
    }
}