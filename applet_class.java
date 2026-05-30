import java.applet.*;
import java.awt.*;

public class applet_class 
{
    public void paint(Graphics g)
    {
        String nm = getParameter("nm");
        String enrollmentno = getParameter("enrollmentno");
        g.setColor(Color.red);
        Font f = new Font("calibri",Font.BOLD | Font.ITALIC,28);
        g.setFont(f);

        g.drawString("NAME is : "+nm, 70 , 50);
        g.drawString("Enrollment no. :"+enrollmentno,70,100);

    }
}
/*
<applet code="string_using_paramiter" height=600 width=600> <param name="nm"
value="ComputerPathsala">
</param>
<param name="enrollmentno" value="123456"> </param> </applet>
*/
