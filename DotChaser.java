import java.util.Random;

public class DotChaser {
  //run the main function
  // new instance of dotchase dc
    public static void main(String[] args) {
        DotChaser dc = new DotChaser();
        Random rand = new Random(System.currentTimeMillis());
      //base rounds
        int N = 200;
        //need to have more than 0 arguments
        if (args.length != 0) {
            N = Integer.parseInt(args[0]);
        }
        //create count
        int count = 0;
        // creates a newthinglist of things to be added
        ThingList things = new ThingList();

        while (true) {
          // adds new type a, type b, and type c every round
            if (count % N == 0) {
                things.addThing(new TypeA());
                things.addThing(new TypeB());
                things.addThing(new TypeC()); // new ThingC
            }
            //prints all things
            things.printAll();
            //all things will move
            things.moveAll(rand);
            count++;
        }
    }
}
