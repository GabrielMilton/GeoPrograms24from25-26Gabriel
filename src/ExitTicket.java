public class ExitTicket extends World {
//todo write a for loop that runs 4 times


    public void go() {
        plane.teleport(508,200);
        for (int x = 1; x < 300; x = x + 1); {
            plane.pausetime = 1;
            plane.isTrail = true;
            int distance;
            distance = plane.random(1, 100);
            plane.move(distance);
            plane.turn(90);
        }
    }
}
//boolean is ture or false. Use it to determine what type of interger is run