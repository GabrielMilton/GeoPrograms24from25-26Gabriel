public class ProjectDueNov extends World {
    public int red;
    public int blue;
    public int green;
    public int crazy;
    public int tel;

    public void go() {
// the code below is a nested loop and a if stament, what they do is make part the picture red. and Also move and center it.
        plane.loadBackGround("Spiderverse.png");
        //  plane.showBackGround();
        for (int y = 1; y < 432; y = y + 1) {
            for (int x = 1; x < 1000; x = x + 1) {
                plane.teleport(x, y);
                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();
                plane.teleport(x, y + 100);
                plane.setPixelColor(red, green, blue);
                if (red > 20 && red < 50 && green > 60 && green < 80 && blue > 90 && blue < 180) {
                    // if ( red < 50  && green < 80 && blue < 180) {
                    plane.setPixelColor(x / 4, 0, 0);
                }

            }

        }

// this code is used to make the word spider apear in the middle of the picture
        plane.setColor(252,50,50);
        plane.teleport(300,273);
        S(10);
        plane.trailWidth = 15;
        plane.teleport(359,348);
        p();
        plane.teleport(482,371);
        i();
        plane.setColor(252,50,252);
        plane.teleport(589,303);
        d();
        plane.teleport(667,362);
        e();
        plane.teleport(736,472);
        r();
        // This is the last part of the code that is run, it loops: it draws the word spider in random spots on the picture, also a random color
        for (int x=3; x<40; x=x+2);{
            crazy = plane.random(0,255);
            tel = plane.random(22,600);
            plane.trailWidth = 12;
            plane.teleport (crazy,crazy);
            plane.setColor(plane.random(0,255),plane.random(0,255),plane.random(0,255));
            plane.trailWidth=crazy;
            S(100);
            plane.teleport(tel,tel);
            p();
            plane.teleport(tel,tel);
            i();
            plane.teleport(tel,tel);
            d();
            plane.teleport(tel,tel);
            e();
            plane.teleport(tel,tel);
            r();






        }








        }





        public void Spider(){

            plane.move(130);
            plane.turn(90);
            plane.move(185);
            p();







        }
    public void Bulding() {
        plane.pausetime = 3;
        plane.isTrail = true;
        plane.trailWidth = 10;
        plane.move(150);
        plane.turn(90);
        plane.move(80);
        plane.turn(90);
        plane.move(150);
        plane.turn(90);
        plane.move(80);
        plane.setColor(50, 10, 240);
        plane.turn(180);
        plane.move(10);
        plane.turn(-90);
        plane.move(140);
        plane.turn(90);
        plane.move(60);
        plane.turn(90);
        plane.move(130);
        plane.turn(90);
        plane.move(60);
    }

    public void S(int size) {
        plane.pausetime = 1;
        plane.isTrail = true;
        plane.trailWidth= size;
        plane.turn(134);
        plane.startingAngle(135);
        plane.move(100);
        plane.startingAngle(45);
        plane.move(100);
        plane.startingAngle(135);
        plane.move(100);

    }

    public void p() {
        plane.pausetime = 1;
        plane.isTrail = true;
        plane.trailWidth= 20;
        plane.startingAngle(0);
        plane.square(50);
        plane.startingAngle(90);
        plane.move(100);

    }

    public void i() {
        plane.pausetime = 1;
        plane.isTrail = true;
       plane.startingAngle(90);
       plane.move(150);


    }

    public void d() {
        plane.pausetime = 3;
        plane.isTrail = true;
        plane.startingAngle(90);
        plane.move(100);
        plane.turn(-90);
        plane.square(50);


    }

    public void e() {
        plane.pausetime = 1;
        plane.isTrail = true;
        plane.square(50);
        plane.startingAngle(-180);
        plane.move(50);
        plane.turn(90);
        plane.move(100);
        plane.turn(90);
        plane.move(50);
    }

    public void r() {
        plane.pausetime = 3;
        plane.isTrail = true;
        plane.startingAngle(-90);
        plane.move(100);
        plane.turn(-90);
        plane.move(50);
        plane.turn(-90);
        plane.move(30);


    }

}







