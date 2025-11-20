package baG.display;

import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;

//to listen if users press the keyboard keys
public class PlayerListener implements KeyListener{
    //set left,right,fire,pause
    private boolean left;
    private boolean right;
    private boolean fire;
    private boolean pause;

    private boolean up;

    private boolean down;

    //Determines whether to press a specific key
    public boolean isPressingLeft() {
        return left;
    }

    public boolean isPressingRight() {
        return right;
    }

    public boolean hasPressedFire() {
        return fire;
    }

    public boolean hasPressedPause() {
        return pause;
    }

    public boolean isPressingUp(){
        return up;
    }

    public boolean isPressingDown(){
        return down;
    }

    public void resetPause(){
        pause=false;
    }

    public void resetFire() {
        fire = false;
    }

    //Triggered when the character key in the keyboard is pressed
    // to check whether the 'P' or 'p' key is pressed to pause the game
    @Override
    public void keyTyped(KeyEvent e) {
        if (e.getKeyChar() == 'P' || e.getKeyChar() == 'p') {
            pause = true;
        }
    }
    //Triggered when a key is pressed on the keyboard
    // records the pressed status of the left and right arrow keys and the space bar
    @Override
    public void keyPressed(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            left = true; // press left
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            right = true; // press right
        } else if (e.getKeyCode() == KeyEvent.VK_SPACE) {
            fire = true; // press space(fire)
        } else if (e.getKeyCode() == KeyEvent.VK_UP) {
            up = true;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            down = true;
        }
    }

    //Triggered when releasing keys on the keyboard
    // records the release status of the left and right arrow keys
    @Override
    public void keyReleased(KeyEvent e) {
        if (e.getKeyCode() == KeyEvent.VK_LEFT) {
            left = false;
        } else if (e.getKeyCode() == KeyEvent.VK_RIGHT) {
            right = false;
        } else if (e.getKeyCode() == KeyEvent.VK_UP) {
            up = false;
        } else if (e.getKeyCode() == KeyEvent.VK_DOWN) {
            down = false;
        }
    }

}
