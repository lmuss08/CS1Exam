public class Cafe {
    public String name;
    public boolean isOpen;
    public int numberOfPasteries;
    public int randomNum;
    public Coffee blairCoffee;
    public Coffee myCoffee;

    public static void main(String[] args) {
        Cafe cafe = new Cafe();
    }
    public Cafe(){
        System.out.println("Hello World! Good luck on your exams!");
        name="Coding Cafe";
        isOpen=false;
        numberOfPasteries=43;
        System.out.println("Welcome to " + name +"! It is " + isOpen+" that we are open. We have " + numberOfPasteries+" pasteries!");
        numberOfPasteries=60;
        System.out.println("Welcome to " + name +"! It is " + isOpen+" that we are open. We have " + numberOfPasteries+" pasteries!");
        randomBakeBatch();
        flavorOfTheDay("caramel");
        countBeans();
        baristaChoice();
        blairCoffee= new Coffee(203,"chocolate",false);
        blairCoffee.printInfo();
        myCoffee = new Coffee(1,"chocolate",true);
        myCoffee.printInfo();
        starTriangle(3);
        perimeterTriangle(3);
    }
    public void randomBakeBatch(){
        int randomInt;
        randomInt=(int)(Math.random()*15+12);
        System.out.println("We are baking " +randomInt+ " pasteries today!");
    }
    public void flavorOfTheDay(String flavor){
        System.out.println("Today's special syrup flavor is "+ flavor+".");
    }
    public void countBeans(){
        for(int i = 10;i<19;i+=2){
            System.out.println(i);
        }
        for(int x = 30;x<151;x+=30){
            System.out.println(x);
        }
        for(int a = 6;a>0;a--){
            System.out.print(a+",");
        }
        /*for(int k =6;k>0;k--){
            if(k>1) {
                System.out.print(k+",");
            }else{                                  //This is how I would do the comma one without the end comma
                System.out.print(k);
            }
        }*/
    }
    public void baristaChoice(){

        randomNum=(int)(Math.random()*101);
        if(randomNum<25){
            System.out.println("The barista recommends a caramel flavor latte");
        }
        if(randomNum>25&&randomNum<50){
            System.out.println("The barista recommends a vanilla flavor latte");
        }
        if(randomNum>50&&randomNum<75){
            System.out.println("The barista recommends a hazelnut flavor latte");
        }
        if(randomNum>75){
            System.out.println("The barista recommends a pumpkin flavor latte");
        }
    }
    public void starTriangle(int size) {
        for (int j = 1; j <=size; j++) {
            for(int i = 1;i<=j;i++){
                System.out.print("* ");
            }
            System.out.println();
        }
    }
    public void perimeterTriangle(int size){
/*
    Brainstorm:
        - Have separate loops for the bottom line of -
        - Have star loop from last problem
        - Use star loop for the - on this problem (the start maybe)
        - Figure out some way to insert the stars in when they should be (maybe if statement?)
 */
            for (int j = 1; j <= size; j++) {
                for (int i = 1; i <= j; i++) {
                    if(j>=3&&j<size&&i>=2){
                        for (int k = size; k <=size; k++) {
                            for(int o = size;o<=k;o++){
                                System.out.print("* ");
                            }
                            //System.out.println();
                        }
                    }
                    System.out.print("- ");
                }
                System.out.println();
            }

//           for(int j=0;j<size;j++){
//
//            System.out.print("- ");
//        }
    }
}
