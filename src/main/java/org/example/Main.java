import java.util.Random;
import java.util.concurrent.*;

package org.example;


public class Main {
    public static void main(String[] args) {
        int domainAmount = (int) (Math.random()*(7-3) +3);
        int fileAmount = (int) (Math.random()*(7-3) + 3);
        int [] [] array = new int [domainAmount] [fileAmount+domainAmount];


        // also make the threads at the same time but immediately hits a barrier
        //rows domains and are int i while j is files & domainSwitches
        //nothing = 0, read = 1, write = 2, RW = 3,
        //N/A = 4, DoNothing = 5, Switch = 6
        for (int i = 0; i < domainAmount; i++){
            for (int j = 0; j < fileAmount + domainAmount; j++){
                if (j <fileAmount){
                    array [i] [j] = (int) (Math.random()*4);
                }
                else if (j == i+fileAmount){
                    array[i] [j] = 4;
                }
                else{
                    array[i] [j] = (int) (Math.random()*2 +5);

                }
            }
            testThread test = new testThread(i);
            test.start();
        }
    }



    public class testThread extends Thread{
        int Name;

        public void testThread(int i){
            this.Name =  i;

        }



        public void run(){
            System.out.println("test");
        }
    }
    public void fillMatrix( int [] [] array){

    }
}
