import javax.swing.JOptionPane;
import utils.*;

public class QOTDClient extends Client {
    public QOTDClient(String pServerIP) {
        super(pServerIP, 17);
    }

    public void processMessage(String pMessage) {
        JOptionPane.showMessageDialog(null,"Server sendet:\n" + pMessage);
    }
}