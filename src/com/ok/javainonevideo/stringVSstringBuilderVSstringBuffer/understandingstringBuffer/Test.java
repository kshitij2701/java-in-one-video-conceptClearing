package com.ok.javainonevideo.stringVSstringBuilderVSstringBuffer.understandingstringBuffer;

// mutability and thread safety chaiye toh use stringBuffer
// mutability and performance chaiye toh stringBuilder
public class Test {

    public static void main(String[] args) throws InterruptedException {
        StringBuffer sb = new StringBuffer();

        Task t1 = new Task(sb);
        Task t2 = new Task(sb);

        t1.start();
        t2.start();

        t1.join();
        t2.join();

        System.out.println("Final length: " + sb.length());

    }

    static class Task extends Thread {

        private StringBuffer sb;

        public Task(StringBuffer sb) {
            this.sb = sb;
        }

        @Override
        public void run() {
            for (int i =0; i< 1000; i++){
                sb.append("a");
            }
        }
    }
}
