public class A2_Thickness extends World {

    public void go() {

        System.out.println("This message will be printed to the window below.");
        System.out.println("A2 Thickness");
        plane.setColor(200,14,149);
        S();

    }


    public void S(){
        plane.pausetime = 2;
        plane.isTrail = true;
        plane.turn(134);
        plane.startingAngle(135);
        plane.move(100);
        plane.startingAngle(45);
        plane.move(100);
        plane.startingAngle(135);
        plane.move(100);

    }
    public void p(){
        plane.pausetime = 2;
        plane.isTrail = true;
        plane.startingAngle(0);
        plane.square(100);
        plane.startingAngle(90);
        plane.move(200);

    }

    public void i(){
        plane.pausetime = 2;
        plane.isTrail = true;
        plane.turn(90);
        plane.move(100);
        plane.trailWidth=25;
        plane.move(10);
        plane.turn(90);
        plane.move(10);
        plane.turn(90);
        plane.move(10);
        plane.turn(90);
        plane.move(10);
        plane.turn(90);


    }
    public void d(){
        plane.pausetime = 3;
        plane.isTrail = true;
        plane.startingAngle(90);
        plane.move(100);
        plane.turn(-90);
        plane.square(50);


    }

    public void e(){
        plane.pausetime = 3;
        plane.isTrail = true;
        plane.trailWidth = 10;
       plane.square(50);
        plane.move(100);
        plane.turn(90);
        plane.move(50);
    }

    public void r(){
        plane.pausetime = 3;
        plane.isTrail = true;
        plane.turn(-180);
        plane.move(150);
        plane.turn(-90);
        plane.move(100);
        plane.turn(-90);
        plane.move(30);




    }

}