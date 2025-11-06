public class B3_HalfTheRed extends World {
    public int red;
    public int blue;
    public int green;
    public int dinosuor;

    public void go() {
        plane.loadBackGround("Colombia.jpg");
        // plane.showBackGround();
        for (int y = 1; y < 562; y = y + 1) {
            for (int x = 1; x < 1000; x = x + 1) {
                plane.teleport(x, y);
                red = plane.howMuchRed();
                green = plane.howMuchGreen();
                blue = plane.howMuchBlue();
                plane.teleport(x, y);
                plane.setPixelColor(red, 0, x / 4);
                if (red > 240 && red < 255 && green > 220 && green < 250 && blue > 70 && blue < 90)
                    plane.setPixelColor(x / 4, blue, green);
                {
                }


            }
       /*/ plane.pausetime=0;
        plane.teleport(500, 400);
        dinosuor = plane.random(0, 2);
        //= assignment - giving a value to a variable Ex: int c  c=0;
        // == question - does the values of the varilbes match Ex: if (x==2)
        if (dinosuor == 0) {
            plane.house(100);
        }
        else{ plane.circle(100);
/*/

        }
    }
}













//      plane.teleport(x, y);
//                red = plane.howMuchRed();
//                green = plane.howMuchGreen();
//                blue = plane.howMuchBlue();
//              plane.teleport(x, 100 + y);
//                if (red > 240 && red < 260 && green > 180 && green < 200 && blue > 70 && blue < 100) {
//                    plane.setPixelColor(x / 6, blue, green);
//                } else {
//                    plane.setPixelColor(red/x, 0, 20);
//                }
//            }

// todo make the picture gradinet
//todo change something else to fliter using if staments
// todo change the color of the dog
// else - if nothing is not true
// conditonal stament - an agreement, a if stament, if it is done somthing happens, if it is not done something will happen
// How to do a gradient with a picture - plane.setPixelColor(x / 4, red, 0);

/*/  How to zoom in and do diffrent filiters. Do telport four times and betqween each one a plane.set color
plane.teleport(x*2,y*2);

                plane.setPixelColor(red, 0, x/4);
              //  if (red > 240 && red < 260 && green > 170 && green < 200 && blue > 70 && blue < 90) {
                   //plane.setPixelColor(x / 4, blue, green);
                //else {
               //     plane.setPixelColor(0, 0, 0);
                plane.teleport(x*2+1, y*2+1);
                plane.setPixelColor(y/4, blue, 200);
                plane.teleport(x*2+1, y*2);
                plane.setPixelColor(0, x/4, red);
                plane.teleport(x*2, y*2+1);
                plane.setPixelColor(red,green,blue);
                plane.teleport(x*2, y*2);
/*/