public class B0_BasicLoop extends World {


    public void go() {
//        int colorsq;
//        colorsq = plane.random(0,255)
        int gradient;
        gradient = 50;
        plane.pausetime = 1;
        plane.isTrail = true;
        plane.trailWidth = 2;
        for (int y=0; y < 300; y=y+100) {
            for (int x = 1; x < 6; x = x + 1) {
                //  plane.setColor(133,x ,230);
                plane.setColor(gradient * x, 0, gradient);
                plane.teleport(300 + x * 100, y);
                System.out.println("x: " + x);
                plane.square(100);
                plane.move(100);
                plane.teleport(401+100*x,y);


            }
        }
    }
}
//todo make three rows of squares. Change the y value
//I got help from a friend