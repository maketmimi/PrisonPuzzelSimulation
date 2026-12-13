package prisonpuzzelsimulation;

import GUI.JMainWindow;
import com.formdev.flatlaf.FlatLightLaf;

public class PrisonPuzzelSimulation {

    public static void main(String[] args) {

        FlatLightLaf.setup();
        
        new JMainWindow().setVisible(true);

    }

}
