/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Main;

import javax.swing.JLabel;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.swing.SwingUtilities;

public class JamRealtimeThread extends Thread {
    private JLabel labelJam;

    public JamRealtimeThread(JLabel labelJam) {
        this.labelJam = labelJam;
    }

    @Override
    public void run() {
        try {
            while (true) {
                SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");
                String waktuTerkini = sdf.format(new Date());
                
                SwingUtilities.invokeLater(() -> {
                    labelJam.setText("Waktu: " + waktuTerkini);
                });
                
                Thread.sleep(1000); 
            }
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }
}
