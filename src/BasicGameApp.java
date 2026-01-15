import javax.swing.*;
import java.awt.*;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.image.BufferStrategy;
//^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
public class BasicGameApp implements Runnable, KeyListener {

    //Sets the width and height of the program window
    final int WIDTH = 1000;
    final int HEIGHT = 700;

    //Variable Definition Section
    Basketball basketball;
    Ant ant;
    Kawhi kawhi;
    Joel joel;
    Lebron lebron;
    Image background;
    Rectangle hitbox;
    Boolean youWin = false;

    // 800, 325, 1.5,1.5,150, 150
    // Initialize your variables and construct your program objects here.
    public BasicGameApp() { // BasicGameApp constructor
        setUpGraphics();

        //variable and objects // 1.7 1.4
        basketball = new Basketball(500, 350, 2, 1.7, 50, 50);
        basketball.name = "Basketball Basketball";
        ant = new Ant(300, 200, 2, 2, 100, 100);
        kawhi = new Kawhi(800, 325, 2, 1.5, 100, 150);
        joel = new Joel(500, 200, 2, 1.5, 120, 120);
        lebron = new Lebron(50, 120, 3, 1.5, 100, 75);
        // pictures of characters
        basketball.aliveImage = Toolkit.getDefaultToolkit().getImage("basketball.jpeg");
        basketball.deadImage = Toolkit.getDefaultToolkit().getImage("loss.jpg"); // image of basketball and ant together when they hit
        ant.image = Toolkit.getDefaultToolkit().getImage("Ant.jpg");
        hitbox = new Rectangle(760, 320, 60, 40);
        kawhi.image = Toolkit.getDefaultToolkit().getImage("Kawhi.jpeg"); // kawhi image
        background = Toolkit.getDefaultToolkit().getImage("court.jpg");
        joel.image = Toolkit.getDefaultToolkit().getImage("joel.jpg");
        lebron.image = Toolkit.getDefaultToolkit().getImage("lebron.jpg");
    }
    // end BasicGameApp constructor

    public void moveThings() {

        if (basketball.isAlive == false) {
            return;
        }
        basketball.move();
        ant.move();
        kawhi.move();
        joel.move();
        lebron.move();
    }

    public void checkCollision() {
        //System.out.print(basketball.hitbox);
        //System.out.print(ant.hitbox);

        if (basketball.hitbox.intersects(hitbox)) {
            youWin = true;
            return;
        }
        if (basketball.hitbox.intersects(ant.hitbox)) {
            basketball.isAlive = false;
            return;
        }
        if (basketball.hitbox.intersects(kawhi.hitbox)) {
            basketball.isAlive = false;
            return;
        }
        if (basketball.hitbox.intersects(joel.hitbox)) {
            basketball.isAlive = false;
            return;
        }
        if (basketball.hitbox.intersects(lebron.hitbox)) {
            basketball.isAlive = false;
            return;
        }
        if (basketball.hitbox.intersects(ant.hitbox)) { // text displays when basketball and ant hit
            basketball.isAlive = false;
            System.out.print("LOSE YOU");
            if (basketball.hitbox.intersects(ant.hitbox)) { // text displays when basketball and ant hit
                basketball.isAlive = false;
                System.out.print("LOSE YOU");

            }
            if (basketball.dx < 0 && ant.dx > 0) {
                basketball.dx = -basketball.dx;
                ant.dx = -ant.dx;

            } else if (basketball.dx > 0 && basketball.dx < 0) {
                basketball.dx = -basketball.dx;
                ant.dx = -ant.dx;

                if (basketball.dy < 0 && basketball.dy > 0) {
                    basketball.dy = -basketball.dy;
                    ant.dy = -ant.dy;

                } else if (basketball.dy > 0 && ant.dy < 0) {
                    basketball.dy = -basketball.dy;
                    ant.dy = -ant.dy;
                }
            }
        } else {
            basketball.isAlive = true;
        }
        if (kawhi.hitbox.intersects(basketball.hitbox)) { // kawhi bounces off basketball dx
            if (kawhi.dx < 0 && basketball.dx > 0) {
                kawhi.dx = -kawhi.dx;
                basketball.dx = -basketball.dx;
            } else if (kawhi.dx > 0 && basketball.dx < 0) {
                kawhi.dx = -kawhi.dx;
                basketball.dx = -basketball.dx;
                if (kawhi.dy < 0 && basketball.dy > 0) { // kawhi bounces off basketball dyy
                    kawhi.dy = -kawhi.dy;
                    basketball.dy = -basketball.dy;
                } else if (kawhi.dy > 0 && basketball.dy < 0) {
                    kawhi.dy = -kawhi.dy;
                    basketball.dy = -basketball.dy;
                }
            }
        }
        if (kawhi.hitbox.intersects(ant.hitbox)) { // kawhi bounces of ant
            if (kawhi.dx < 0 && ant.dx > 0) {
                kawhi.dx = -kawhi.dx;
                ant.dx = -ant.dx;
            } else if (kawhi.dx > 0 && ant.dx < 0) {
                kawhi.dx = -kawhi.dx;
                ant.dx = -ant.dx;
                if (kawhi.dy < 0 && ant.dy > 0) {
                    kawhi.dy = -kawhi.dy;
                    ant.dy = -ant.dy;
                } else if (kawhi.dy > 0 && ant.dy < 0) {
                    kawhi.dy = -kawhi.dy;
                    ant.dy = -ant.dy;
                }
            }
        }
    }


    private void render() {
        Graphics2D g = (Graphics2D) bufferStrategy.getDrawGraphics();
        g.clearRect(0, 0, WIDTH, HEIGHT);
        g.drawImage(background, 0, 0, WIDTH, HEIGHT, null);

// draws basketball
        if (basketball.isAlive) {
            g.drawImage(basketball.aliveImage, basketball.xpos, basketball.ypos, basketball.width, basketball.height, null);
        } else {
            g.drawImage(basketball.deadImage, basketball.xpos, basketball.ypos, basketball.width, basketball.height, null);
        }
// draws ant and kawhi
        g.drawImage(ant.image, ant.xpos, ant.ypos, ant.width, ant.height, null);
        g.drawImage(kawhi.image, kawhi.xpos, kawhi.ypos, kawhi.width, kawhi.height, null);
        g.drawImage(joel.image, joel.xpos, joel.ypos, joel.width, joel.height, null);
        g.drawImage(lebron.image, lebron.xpos, lebron.ypos, lebron.width, lebron.height, null);

        if (basketball.isAlive == false) {
            g.setFont(new Font("Arial", Font.BOLD, 100));
            g.setColor(Color.green);
            g.drawString("GAME OVER", 250, 400);
            g.drawString("restart game", 200, 500);

        }
        if (youWin) {
            g.setFont(new Font("Arial", Font.BOLD, 100));
            g.setColor(Color.red);
            g.drawString("YOU WIN", 250, 400);
            g.drawString("2",510,120);
        }
        g.dispose();
        bufferStrategy.show();
    }

    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
    //vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv DON'T CHANGE! vvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvvv
    public JFrame frame;
    public Canvas canvas;
    public JPanel panel;
    public BufferStrategy bufferStrategy;

    public static void main(String[] args) {
        BasicGameApp ex = new BasicGameApp();
        new Thread(ex).start();
    }

    public void run() {
        while (true) {
            moveThings();
            checkCollision();
            render();
            pause(10);
        }
    }

    public void pause(int time) {
        try {
            Thread.sleep(time);
        } catch (InterruptedException e) {
        }
    }

    private Image getImage(String filename) {
        return Toolkit.getDefaultToolkit().getImage(filename);
    }

    private void setUpGraphics() {
        frame = new JFrame("Application Template");

        panel = (JPanel) frame.getContentPane();
        panel.setPreferredSize(new Dimension(WIDTH, HEIGHT));
        panel.setLayout(null);

        canvas = new Canvas();
        canvas.setBounds(0, 0, WIDTH, HEIGHT);
        canvas.setIgnoreRepaint(true);
        canvas.addKeyListener(this);

        panel.add(canvas);

        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setResizable(false);
        frame.setVisible(true);

        canvas.createBufferStrategy(2);
        bufferStrategy = canvas.getBufferStrategy();
        canvas.requestFocus();
        System.out.println("DONE graphic setup");
    }

    @Override
    public void keyTyped(KeyEvent e) {
        // we won't use this
    }

    // exam notes on random, double = number with decimals
    //public static void main(String[] args) {
    //double randomNumber = Math.random();
    //if (randomNumber<0.5){
     //   System.out.println("Heads");
    // }
    // else{
    // System.out.println("Tails"};


    //}

    @Override
    public void keyPressed(KeyEvent e) {
        System.out.println(e.getKeyCode());
        int key = e.getKeyCode();

        if (key == 65) { //a is pressed
            basketball.left = true;
        }

        if (key == 68) {
            basketball.right = true;

        }
        if (key == 87) { // w is pressed
            basketball.up = true;
        }
        if (key == 83) {
            basketball.down = true;
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {
        System.out.println(e.getKeyCode());
        int key = e.getKeyCode();
        if (key == 65) { //a is pressed
            basketball.left = false;
        }
        if (key == 68) {
            basketball.right = false;

        }
        if (key == 83) { // s is pressed
            basketball.down = false;
        }
        if (key == 87) {
            basketball.up = false;
        }
// hii

    }
    //^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^^
    //XXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXXX
}
