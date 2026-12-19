import javax.swing.*;
import java.awt.*;
import java.awt.event.*; 
class StudentMainForm extends JFrame{
    private JButton btnAddStudentForm;
    private JButton btnAddSearchStudentForm;
    private JButton btnUpdateStudentForm;
    private JButton btnDeleteStudentForm;
    private JButton btnReportsStudentForm; 
    private JButton btnExitStudentForm;
    StudentMainForm(){
		setSize(400,300);
		setTitle("Student main form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
        setLayout(new FlowLayout());
		//-------------------------------------------------------------------------
		
        btnAddStudentForm = new JButton("Add New Student");
        btnAddStudentForm.setFont(new Font("",1,20));
        btnAddStudentForm.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt){
                new AddStudentForm().setVisible(true);
            }
        });
        

        btnAddSearchStudentForm = new JButton("Search Student");
        btnAddSearchStudentForm.setFont(new Font("",1,20));

        btnUpdateStudentForm = new JButton("Update Student");
        btnUpdateStudentForm.setFont(new Font("",1,20));

        btnDeleteStudentForm = new JButton("Delete Student");
        btnDeleteStudentForm.setFont(new Font("",1,20));

        btnReportsStudentForm = new JButton("Report Student");
        btnReportsStudentForm.setFont(new Font("",1,20));

        btnExitStudentForm = new JButton("Exit Student");
        btnExitStudentForm.setFont(new Font("",1,20));

        JPanel buttoPanel= new JPanel(new GridLayout(6,1));
        buttoPanel.add(btnAddStudentForm);
        buttoPanel.add(btnAddSearchStudentForm);
        buttoPanel.add(btnUpdateStudentForm);
        buttoPanel.add(btnDeleteStudentForm);
        buttoPanel.add(btnReportsStudentForm);
        buttoPanel.add(btnExitStudentForm);

        add("Center",buttoPanel);

        /*btnExit.setFont(new Font("",1,20));
        btnExit.addActionListener(new ActionListener() {
            public void actionPerformed(ActionEvent evt){
                //
                //
                System.out.println("Exited....");
                System.exit(0);
            }
        });
        add(btnExit);
        */
    }

}
public class Example9{
    public static void main(String args[]){ 
        new StudentMainForm().setVisible(true);
        }
}
