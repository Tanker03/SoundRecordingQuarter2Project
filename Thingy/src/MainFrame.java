import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.*;
public class MainFrame extends JFrame{
    final private Font mainFont = new Font("Segoe print",  Font.BOLD,  18);
    public Sound sound = new Sound();
    // Initializes the main frame and its components
public void initialize()
    {
        // Button slot 1
        JButton btnPrompt1 = new JButton("Play Sound One");
        btnPrompt1.setFont(mainFont);
        btnPrompt1.addActionListener(new ActionListener()
        {
            
            @Override
            public void actionPerformed(ActionEvent e) {
                 // TODO Auto-generated method stub
                sound.playSound(1);
            }

        });
        JButton btnRecording1 = new JButton("Record Sound One");
        btnRecording1.setFont(mainFont);
        btnRecording1.addActionListener(new ActionListener()
        {
            
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                sound.record(1);
            }
        });
        // Button slot 2
        JButton btnPrompt2 = new JButton("Play Sound Two");
        btnPrompt2.setFont(mainFont);
        btnPrompt2.addActionListener(new ActionListener()
        {

            @Override
            public void actionPerformed(ActionEvent e) {
                 // TODO Auto-generated method stub
                sound.playSound(2);
            }

        });
        JButton btnRecording2 = new JButton("Record Sound Two");
        btnRecording2.setFont(mainFont);
        btnRecording2.addActionListener(new ActionListener()
        {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                sound.record(2);
            }
        });
        // Button slot 3
        JButton btnPrompt3 = new JButton("Play Sound Three");
        btnPrompt3.setFont(mainFont);
        btnPrompt3.addActionListener(new ActionListener()
        {
            
            @Override
            public void actionPerformed(ActionEvent e) {
                 // TODO Auto-generated method stub
                sound.playSound(3);
            }

        });
        JButton btnRecording3 = new JButton("Record Sound Three");
        btnRecording3.setFont(mainFont);
        btnRecording3.addActionListener(new ActionListener()
        {
            
            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                sound.record(3);
            }
        });
        // Button slot 4
        JButton btnPrompt4 = new JButton("Play Sound Four");
        btnPrompt4.setFont(mainFont);
        btnPrompt4.addActionListener(new ActionListener()
        {

            @Override
            public void actionPerformed(ActionEvent e) {
                 // TODO Auto-generated method stub
                sound.playSound(4);
            }

        });
        JButton btnRecording4 = new JButton("Record Sound Four");
        btnRecording4.setFont(mainFont);
        btnRecording4.addActionListener(new ActionListener()
        {

            @Override
            public void actionPerformed(ActionEvent e) {
                // TODO Auto-generated method stub
                sound.record(4);
            }
        });
        //Adds all buttons to the Jframe panel
        JPanel buttonsPanel = new JPanel();
        buttonsPanel.setLayout(new GridLayout(4,2,5,5));
        buttonsPanel.add(btnPrompt1);
        buttonsPanel.add(btnRecording1);
        buttonsPanel.add(btnPrompt2);
        buttonsPanel.add(btnRecording2);
        buttonsPanel.add(btnPrompt3);
        buttonsPanel.add(btnRecording3);
        buttonsPanel.add(btnPrompt4);
        buttonsPanel.add(btnRecording4);
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BorderLayout());
        mainPanel.setBackground(new Color(128, 128, 255));
        mainPanel.add(buttonsPanel, BorderLayout.NORTH);
        setTitle("Audio Player");
        setSize(500,600);
        setMinimumSize(new Dimension(300,400));
        setDefaultCloseOperation(WindowConstants.EXIT_ON_CLOSE);
        setVisible(true);
        add(mainPanel);
        
    }
}
public void main(String[] args) throws Exception {
        MainFrame myFrame = new MainFrame();
        myFrame.initialize();
        
    }