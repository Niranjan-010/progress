 import javax.swing.*;
public class showDetails extends JFrame
{
    JLabel lbl;
    JTextField txt;
    JButton send_btn, reset_btn;
    
    showDetails()
    {
        setSize(400,400);
        setTitle("Details");
        setVisible(true);
        setLayout(null);
        
        lbl = new JLabel("enter your name");
        lbl.setBounds(20,10,200,30);
        add(lbl);
        
        txt = new JTextField();
        txt.setBounds(20,50,250,30);
        add(txt);
        
        send_btn  = new JButton();
        send_btn.setBounds(20,90,100,30);
        add(send_btn);
        
        reset_btn = new JButton();
        reset_btn.setBounds(140,90,100,30);
        add(reset_btn);
    }
    public static void main(String[] args) {
        new showDetails();
    }
}
