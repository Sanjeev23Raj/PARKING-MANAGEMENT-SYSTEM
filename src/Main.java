import controllers.ParkingController;
import services.ParkingService;
import views.MainDashboard;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        // Initialize 10 Small, 10 Medium, 10 Large slots
        ParkingService service = new ParkingService(10, 10, 10);
        ParkingController controller = new ParkingController(service);

        SwingUtilities.invokeLater(() -> {
            MainDashboard dashboard = new MainDashboard(controller);
            dashboard.setVisible(true);
        });
    }
}
