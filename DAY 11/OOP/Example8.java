import javax.swing.*;
import java.awt.*;
import java.awt.event.*; 
class MyFram extends JFrame{
    private JButton btnExit;
    MyFram(){
		setSize(200,200);
		setTitle("Viwe Student Form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
        setLayout(new FlowLayout());
		//-------------------------------------------------------------------------
		
        btnExit = new JButton("Exit");
        btnExit.setFont(new Font("",1,20));
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt){
                //
                //
                System.out.println("Exited....");
                System.exit(0);
            }
        });
        add(btnExit);
        
    }

}
public class Example8{
    public static void main(String args[]){ 
        new MyFram().setVisible(true);
        }
}

