import java.util.*; 
import javax.swing.*;
import javax.swing.table.*;
import java.awt.*; 
class viweStudentForm extends JFrame{
    private JTable tblStudentDetailes;
    private DefaultTableModel dtm;
    private JButton btnReload;
    viweStudentForm(){
		setSize(400,300);
		setTitle("Viwe Student Form");
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLocationRelativeTo(null);
		//-------------------------------------------------------------------------
		JLabel titleName = new JLabel("Viwe Student Form");
		titleName.setFont(new Font("",1,25));
		titleName.setHorizontalAlignment(JLabel.CENTER);
		add("North",titleName);

        String [] columns ={"Student Id","Name","Prf Marks","Dbms Marks"};
        dtm = new DefaultTableModel(columns,0);
        tblStudentDetailes = new JTable(dtm);
        tblStudentDetailes.setFont(new Font("",1,20));
        JScrollPane tablePane = new JScrollPane(tblStudentDetailes);
        add("Center",tablePane);

        JPanel southPanel = new JPanel(new FlowLayout());
        btnReload = new JButton("Reload");
        btnReload.setFont(new Font("",1,20));
        southPanel.add(btnReload);
        add("South",southPanel);
    }

}
public class Example7{
    public static void main(String args[]){ 
        new viweStudentForm().setVisible(true);
        }
}
