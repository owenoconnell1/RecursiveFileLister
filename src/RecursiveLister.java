import javax.swing.*;
import java.awt.*;
import java.io.File;

public class RecursiveLister extends JFrame {
    private JButton startButton = new JButton("Start");
    private JButton quitButton = new JButton("Quit");
    private JTextArea filesArea = new JTextArea();
    private JScrollPane scrollPane = new JScrollPane(filesArea);
    private JLabel title = new JLabel("Recursive Lister", SwingConstants.CENTER);
    public RecursiveLister() {
        super("Recursive Lister");
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setSize(1000,1000);
        setLayout(new BorderLayout());
        add(title, BorderLayout.NORTH);
        add(scrollPane, BorderLayout.CENTER);

        JPanel buttonPanel = new JPanel();
        buttonPanel.add(startButton);
        buttonPanel.add(quitButton);
        add(buttonPanel, BorderLayout.SOUTH);

        quitButton.addActionListener(e-> System.exit(0));
        startButton.addActionListener(e-> start());
        setVisible(true);
    }
    public void start() {
        JFileChooser chooser = new JFileChooser();
        chooser.setFileSelectionMode(JFileChooser.DIRECTORIES_ONLY);
        if(chooser.showOpenDialog(this) == JFileChooser.APPROVE_OPTION){
            File selectedFIle = chooser.getSelectedFile();
            filesArea.setText("");
            listFiles(selectedFIle);
        }
    }
    public void listFiles(File file) {
        if(file.isDirectory()){
            File[] files = file.listFiles();
            if(files != null){
                for(File each : files){
                    filesArea.append(each.getName() + "\n");
                    listFiles(each);
                }
            }
        }
        else if(file.isFile()){
            filesArea.append(file.getAbsolutePath() + "\n");
        }
    }
    public static void main(String[] args) {
        new RecursiveLister();
    }
}
