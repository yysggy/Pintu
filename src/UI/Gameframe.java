package UI;
import javax.swing.*;
import javax.xml.xpath.XPath;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import java.util.Random;

public class Gameframe extends JFrame implements KeyListener, ActionListener {
    int [][] data=new int[4][4];
    int x,y=0;
    String basePath = System.getProperty("user.dir") + "/puzzlegame/image/";
    String Path=basePath + "footballplayer/footballplayer1/tile_";
    int[][]win={{1,2,3,4},
            {5,6,7,8},
            {9,10,11,12},
            {13,14,15,0},
    };
    int step=0;
    JMenu changeImage = new JMenu("更换图片");
    JMenuItem football = new JMenuItem("足球");
    JMenuItem animal = new JMenuItem("动物");
    JMenuItem sport = new JMenuItem("运动");
    JMenuItem replayItem = new JMenuItem("重新游戏");
    JMenuItem reLoginItem = new JMenuItem("重新登录");
    JMenuItem quitItem = new JMenuItem("关闭游戏");
    JMenuItem accountItem = new JMenuItem("图片提供");
    JMenuItem cheatItem = new JMenuItem("一键作弊");
    public Gameframe() {
        initJFrame();
        initJMenuBar();
        initdata();
        initImage();
        this.setVisible(true);
    }


    private void initdata() {
        int [] temparry={0,1,2,3,4,5,6,7,8,9,10,11,12,13,14,15};
        Random random=new Random();
        for (int i = 0; i < temparry.length; i++) {
            int randomIndex=random.nextInt(temparry.length);
            int temp=temparry[i];
            temparry[i]=temparry[randomIndex];
            temparry[randomIndex]=temp;
        }

        for (int i = 0; i < temparry.length; i++) {
            if(temparry[i]==0){
                x=i/4;
                y=i%4;
            }
            data[i/4][i%4]=temparry[i];
        }
    }

    private void initImage() {
        this.getContentPane().removeAll();
        if(isWin()){
            JLabel winJlabel = new JLabel(new ImageIcon(basePath + "win/win_icon_197x73_final.png"));
            winJlabel.setBounds(203, 283, 197, 73);
            this.getContentPane().add(winJlabel);
        }
        JLabel stepJLabel = new JLabel("步数：" + step);
        stepJLabel.setBounds(40, 20, 100, 20);
        this.getContentPane().add(stepJLabel);
        int tileSize = 105;


        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                int number = data[row][col];
                // 只加载非零的图片
                if (number != 0) {
                    String path = Path + number + ".jpg";
                    ImageIcon icon = new ImageIcon(path);
                    JLabel jLabel = new JLabel(icon);
                    jLabel.setBounds(col * tileSize+83, row * tileSize+134, tileSize, tileSize);
                    this.getContentPane().add(jLabel);

                    // 添加鼠标点击事件
                    final int clickRow = row;
                    final int clickCol = col;
                    jLabel.addMouseListener(new MouseAdapter() {
                        @Override
                        public void mouseClicked(MouseEvent e) {
                            if (isWin()) {
                                return;
                            }
                            // 检查点击的拼图块是否与空格相邻
                            if (isAdjacent(clickRow, clickCol, x, y)) {
                                // 交换拼图块和空格
                                data[x][y] = data[clickRow][clickCol];
                                data[clickRow][clickCol] = 0;
                                x = clickRow;
                                y = clickCol;
                                step++;
                                initImage();
                            }
                        }
                    });
                }
            }
        }
        JLabel backgroundLabel = new JLabel(new ImageIcon(basePath + "background/puzzle_background_resized_508x560.png"));
        backgroundLabel.setBounds(40, 40, 508, 560);
        this.getContentPane().add(backgroundLabel);

        this.getContentPane().repaint();
    }

    // 检查两个位置是否相邻
    private boolean isAdjacent(int row1, int col1, int row2, int col2) {
        int rowDiff = Math.abs(row1 - row2);
        int colDiff = Math.abs(col1 - col2);
        return (rowDiff == 1 && colDiff == 0) || (rowDiff == 0 && colDiff == 1);
    }


    private void initJMenuBar() {
        JMenuBar jmenuBar = new JMenuBar();
        JMenu functionjmenu = new JMenu("功能");
        JMenu aboutjmenu1 = new JMenu("关于我们");
        changeImage.add(football);
        changeImage.add(animal);
        changeImage.add(sport);
        functionjmenu.add(changeImage);
        functionjmenu.add(replayItem);
        functionjmenu.add(reLoginItem);
        functionjmenu.add(cheatItem);
        functionjmenu.add(quitItem);
        aboutjmenu1.add(accountItem);
        replayItem.addActionListener(this);
        reLoginItem.addActionListener(this);
        cheatItem.addActionListener(this);
        quitItem.addActionListener(this);
        accountItem.addActionListener(this);
        football.addActionListener(this);
        animal.addActionListener(this);
        sport.addActionListener(this);
        jmenuBar.add(functionjmenu);
        jmenuBar.add(aboutjmenu1);
        this.setJMenuBar(jmenuBar);
    }

    private void initJFrame() {
        this.setSize(603,680);
        this.setTitle("拼图游戏单机版 V1.0");
        this.setAlwaysOnTop(true);
        this.setLocationRelativeTo(null);
        this.setLayout(null);
        this.setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        this.addKeyListener(this);
    }

    @Override
    public void keyTyped(KeyEvent e) {

    }

    @Override
    public void keyPressed(KeyEvent e) {

        int keyCode = e.getKeyCode();
        if (keyCode == 65) {
            this.getContentPane().removeAll();
            String fullImagePath;

            // 根据Path判断当前使用的是哪种图片
            if (Path.contains("footballplayer")) {
                String folderPath = Path.substring(0, Path.lastIndexOf("/"));
                String folderName = folderPath.substring(folderPath.lastIndexOf("/") + 1);
                fullImagePath = folderPath + "/tile_" + folderName + ".jpg";
            } else if (Path.contains("animal") || Path.contains("sport")) {
                String folderPath = Path.substring(0, Path.length() - 1);
                fullImagePath = folderPath + "/all.jpg";
            } else {
                fullImagePath = basePath + "footballplayer/footballplayer1/tile_footballplayer1.jpg";
            }

            JLabel all = new JLabel(new ImageIcon(fullImagePath));
            all.setBounds(83, 134, 420, 420);
            this.getContentPane().add(all);
            JLabel backgroundLabel = new JLabel(new ImageIcon(basePath + "background/puzzle_background_resized_508x560.png"));
            backgroundLabel.setBounds(40, 40, 508, 560);
            this.getContentPane().add(backgroundLabel);
            this.getContentPane().repaint();
        }

    }

    @Override
    public void keyReleased(KeyEvent e) {

        if(isWin()){
            return;
        }
        int keyCode = e.getKeyCode();
        if (keyCode == 37) {
            System.out.println("向左移动");
            if (y == 0) {
                return;
            }
            data[x][y] = data[x][y - 1];
            data[x][y - 1] = 0;
            y--;
            step++;
            initImage();
        }
        if (keyCode == 38) {
            System.out.println("向上移动");
            if (x == 0) {
                return;
            }
            data[x][y] = data[x - 1][y];
            data[x - 1][y] = 0;
            x--;
            step++;
            initImage();
        }
        if (keyCode == 39) {
            System.out.println("向右移动");
            if (y == 3) {
                return;
            }
            data[x][y] = data[x][y + 1];
            data[x][y + 1] = 0;
            y++;
            step++;
            initImage();
        }
        if (keyCode == 40) {
            System.out.println("向下移动");
            if (x == 3) {
                return;
            }
            data[x][y] = data[x + 1][y];
            data[x + 1][y] = 0;
            x++;
            step++;
            initImage();
        }
        if (keyCode == 65) {
            initImage();
        }

    }
    public boolean isWin(){
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                if (data[row][col] != win[row][col]) {
                    return false;
                }
            }
        }
        return true;
    }

    // 一键作弊方法：直接将拼图设置为胜利状态
    private void cheat() {
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 4; col++) {
                data[row][col] = win[row][col];
            }
        }
        // 更新空格位置
        x = 3;
        y = 3;
        initImage();
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        Object obj = e.getSource();
        if (obj == football) {
            System.out.println("切换为足球图片");

            int randomIndex = 1;
            Path = basePath + "footballplayer/footballplayer" + randomIndex + "/tile_";
            step = 0;
            initdata();
            initImage();
        }

        if (obj == animal) {
            System.out.println("切换为动物图片");

            int randomIndex = new Random().nextInt(8) + 1; // [1,8]
            Path = basePath + "animal/animal" + randomIndex + "/";
            step = 0;
            initdata();
            initImage();
        }

        if (obj == sport) {
            System.out.println("切换为运动图片");

            int randomIndex = new Random().nextInt(10) + 1; // [1,10]
            Path = basePath + "sport/sport" + randomIndex + "/";
            step = 0;
            initdata();
            initImage();
        }


        if (obj == replayItem) {
            System.out.println("重新游戏");
            step=0;
            initdata();
            initImage();

        }
        if (obj == cheatItem) {
            System.out.println("一键作弊");
            cheat();
        }
        if (obj == reLoginItem) {
            System.out.println("重新登录");
            this.setVisible(false);
            new Loginframe();
        }
        if (obj == quitItem) {
            System.out.println("关闭游戏");
            System.exit(0);
        }
        if (obj == accountItem) {
            System.out.println("图片提供");
            JDialog dialog = new JDialog();
            JLabel jlabel = new JLabel(new ImageIcon(basePath + "111/qr_code_258x258.png"));
            jlabel.setBounds(0, 0, 258, 258);
            dialog.getContentPane().add(jlabel);
            dialog.setSize(344, 344);
            dialog.setAlwaysOnTop(true);
            dialog.setLocationRelativeTo(null);
            dialog.setVisible(true);
        }
    }
}
