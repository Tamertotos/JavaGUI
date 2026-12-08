import java.awt.*;
import java.awt.event.*;
import java.io.*;

public
    class MyFrame
    extends Frame {

    public static void main(String[] args) {
        new MyFrame();
    }

    private SocketCommunication socketCommunication;
    private int[] circles;
    private int circlesCount;

    public MyFrame() {
        this.circles = new int[1000];
        this.circlesCount = 0;

        try {
          this.socketCommunication = SocketCommunication.getInstance(32756);
          socketCommunication.begin();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        Panel drawPanel = new Panel(){
            public void paint(Graphics g){
                for(int i = 0; i < circles.length; i++){
                    int[] decoded = PositionAndColor.decode(
                        MyFrame.this.circles[i]
                    );
                    g.setColor(PositionAndColor.byteToColor(decoded[2]));
                    g.fillOval(decoded[0]-5, decoded[1]-5, 10, 10);
                }
            }
        };

        drawPanel.addMouseListener(
            new MouseAdapter() {
                public void mouseClicked(MouseEvent e) {
                    MyFrame.this.circles[circlesCount++] = PositionAndColor.encode(
                        e.getX(),
                        e.getY(),
                        new Color(
                            (int)(Math.random()*255),
                            (int)(Math.random()*255),
                            (int)(Math.random()*255)
                        )
                    );
                    drawPanel.repaint();

                    try {
                        socketCommunication.publishData(circles[circlesCount - 1]);
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
        );

        Panel actionPanel = new Panel();

        Button loadButton = new Button("Load");
        Button saveButton = new Button("Save");

        actionPanel.setLayout(
            new FlowLayout()
        );

        actionPanel.add(loadButton);
        actionPanel.add(saveButton);

        this.setLayout(new BorderLayout());
        this.add(actionPanel, BorderLayout.SOUTH);
        this.add(drawPanel, BorderLayout.CENTER);

        this.setSize(500, 500);
        this.setVisible(true);

        this.addWindowListener(
            new WindowAdapter() {
                @Override
                public void windowClosing(WindowEvent e) {
                    System.exit(0);
                }
            }
        );

        loadButton.addActionListener(
            new ActionListener() {
//TODO  loadButton actionPerformed implementation
                @Override
                public void actionPerformed(ActionEvent e) {
                    try (FileInputStream fis = new FileInputStream("test.txt"))
                    {
                        MyFrame.this.circlesCount = MyFrame.this.loadInt(fis);
                        for (int i = 0; i < MyFrame.this.circlesCount -1; i++){
                            MyFrame.this.circles[i] = MyFrame.this.loadInt(fis);
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                    drawPanel.repaint();
                }
            }
        );

        saveButton.addActionListener(
            new ActionListener() {
//TODO  saveButton actionPerformed implementation
                @Override
                public void actionPerformed(ActionEvent e) {
                    try (FileOutputStream fos = new FileOutputStream("test.txt"))
                    {
                        MyFrame.this.saveInt(fos, MyFrame.this.circlesCount);
                        for (int elem: MyFrame.this.circles){
                            MyFrame.this.saveInt(fos,elem);
                        }
                    } catch (IOException ex) {
                        throw new RuntimeException(ex);
                    }
                }
            }
        );
    }
//TODO saveInt method
    private void saveInt(OutputStream os, int value) throws IOException{
        os.write(value);
        os.write(value >> 8);
        os.write(value >> 16);
        os.write(value >> 24);
    }
//TODO loadInt method
    private int loadInt(InputStream is) throws IOException{
        int value = is.read();
        value = is.read() << 8 | value;
        value = is.read() << 16 | value;
        value = is.read() << 24 | value;

        return value;
    }
}
