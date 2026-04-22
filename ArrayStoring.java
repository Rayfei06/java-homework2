public class ArrayStoring {
    
    public static void main(String[] args){
        int[] Array = new int[10];
        int counter;
        for(int i = 0 ; i < 10 ; i++){
            Array[i] =(int)(Math.random()* 10)+1;
        }
        //printing
        System.out.print("[ | ");
        for(int i = 0 ; i < 10 ; i++){
            System.out.print(Array[i] + " | ");
        }
        System.out.print(" ]");
        //endThePrinting

        do{
            counter = 0;
            for(int i = 0 ; i< 9 ; i++){
                if(Array[i]<Array[i+1]){
                    int temp = Array[i];
                    Array[i] = Array[i+1];
                    Array[i+1] = temp;
                    counter++;
                }
            }
        }while(counter > 0);

                //printing
        System.out.println("");
        System.out.print("[ | ");
        for(int i = 0 ; i < 10 ; i++){
            System.out.print(Array[i] + " | ");
        }
        System.out.print(" ]");
        //endThePrinting

    }
    
}
