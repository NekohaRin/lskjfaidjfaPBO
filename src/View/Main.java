package View;
import Connector.Connector;
import java.sql.Connection;

public class Main {
    public static void main(String[] args) {   
    FrameLogin v = new FrameLogin();
    v.setVisible(true);
        Connection conn = Connector.konek();
    }
}
