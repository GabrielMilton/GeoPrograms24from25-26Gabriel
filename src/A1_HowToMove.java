public class A1_HowToMove extends World {

    int width;
    int redcolor;
    int bluecolor;
    int greencolor;
   public boolean sqare=true;
public boolean ejfwiejfh = true;
    public void square(int size){

        redcolor = plane.random(0,255);
        bluecolor = plane. random(0,255);
        greencolor = plane. random(0,225);
        plane.setColor(redcolor,greencolor, bluecolor);
        plane.isTrail = true;
        plane.pausetime = 4;
        plane.trailWidth = 10;
        plane.move(size);
        plane.turn(90);
        plane.move(size);
        plane.turn(90);
        plane.move(size);
        plane.turn(90);
        plane.move(size);
        plane.turn(90);


    }
    public void triangle(int size){
        plane.isTrail = true;
        plane.turn (-270);
        plane.move(size);
        plane.turn(120);
        plane.trailWidth = width;
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(120);
        plane.move(size);
        plane.turn(180);


    }

    // preamaters are special types of varible that exist inside the prentheses and used in methods only exist in the method


    public void go() {
        plane.pausetime = 2;
        width = plane.random(1,20);
        plane.trailWidth = width;
        triangle(100);
        triangle(200);
        triangle(300);
        width=10;
        square(100);
        square(200);
        square(300);








    }

}
// comment = using // to get rid of somthing
// class: A progroam where stuff lives. Use it to create diffrent files
// parameter:
//boolean: if you want to create a new bollean useput bolean in front of whatever ypou want to create also the same for intergers
//varible: type nameofvarilbe - value
// for for loops dont use a colon