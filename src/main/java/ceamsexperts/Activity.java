package ceamsexperts;

import java.awt.event.MouseAdapter;
import java.awt.event.MouseEvent;
import javax.swing.DefaultListModel;

public class Activity extends javax.swing.JFrame {

    Object lrid;
    ExpertsCeamsDb obdb;
    StringBuilder concatenateactivities;

    public Activity(Object lrid) {
        initComponents();
        this.lrid = lrid;
        obdb = new ExpertsCeamsDb();
        concatenateactivities = new StringBuilder();

        loadActivities(myList);
    }

    private void loadActivities(javax.swing.JList<String> myList) {
        try {
            String s = "SELECT Activities FROM activities WHERE Status=0";
            obdb.rs = obdb.stm.executeQuery(s);

            DefaultListModel<String> model = new DefaultListModel<>();

            while (obdb.rs.next()) {
                String activity = obdb.rs.getString("Activities");
                model.addElement(activity); // Add activity to the model
            }

            myList.setModel(model);

        } catch (Exception e) {
            e.printStackTrace();
        }

        myList.addMouseListener(new MouseAdapter() {
            public void mousePressed(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON3) { // Right-click
                    jPopupMenu1.show(myList, e.getX(), e.getY());
                    actfun();
                }
            }

            public void mouseReleased(MouseEvent e) {
                if (e.getButton() == MouseEvent.BUTTON3) { // Right-click
                    jPopupMenu1.show(myList, e.getX(), e.getY());
                    actfun();
                }
            }
        });
    }


    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPopupMenu1 = new javax.swing.JPopupMenu();
        jMenuItem2 = new javax.swing.JMenuItem();
        jScrollPane1 = new javax.swing.JScrollPane();
        myList = new javax.swing.JList<>();
        jTextField1 = new javax.swing.JTextField();

        jMenuItem2.setText("Done");
        jMenuItem2.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                jMenuItem2ActionPerformed(evt);
            }
        });
        jPopupMenu1.add(jMenuItem2);

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jScrollPane1.setViewportView(myList);

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(184, 184, 184)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                    .addComponent(jTextField1)
                    .addComponent(jScrollPane1, javax.swing.GroupLayout.DEFAULT_SIZE, 283, Short.MAX_VALUE))
                .addContainerGap(153, Short.MAX_VALUE))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addGap(28, 28, 28)
                .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 352, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, 55, Short.MAX_VALUE)
                .addComponent(jTextField1, javax.swing.GroupLayout.PREFERRED_SIZE, 38, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addGap(36, 36, 36))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void jMenuItem2ActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_jMenuItem2ActionPerformed

        String s = "update landprofile set Activities = '" + concatenateactivities.toString() + "' where LRID = " + lrid;
       
        try {
            obdb.stm.executeUpdate(s);
            System.out.println("Selected Activity updated sucessfuly-------->>>>");
        } catch (Exception e) {
            System.out.println(e);
        }

    }//GEN-LAST:event_jMenuItem2ActionPerformed

    public void actfun() {
        // Initialize a static or persistent StringBuilder outside the method to maintain concatenation
        if (concatenateactivities == null) {
            concatenateactivities = new StringBuilder();
        }

        // Get the selected item
        int index = myList.getSelectedIndex();
        if (index != -1) { // Ensure an item is selected
            String selectedItem = myList.getModel().getElementAt(index);

            // Avoid adding duplicates
            if (concatenateactivities.indexOf(selectedItem) == -1) {
                concatenateactivities.append(selectedItem).append(" ");
            }
            jTextField1.setText(concatenateactivities.toString());
        }
    }

    public static void main(String args[]) {
        /* Set the Nimbus look and feel */
        //<editor-fold defaultstate="collapsed" desc=" Look and feel setting code (optional) ">
        /* If Nimbus (introduced in Java SE 6) is not available, stay with the default look and feel.
         * For details see http://download.oracle.com/javase/tutorial/uiswing/lookandfeel/plaf.html 
         */
        try {
            for (javax.swing.UIManager.LookAndFeelInfo info : javax.swing.UIManager.getInstalledLookAndFeels()) {
                if ("Nimbus".equals(info.getName())) {
                    javax.swing.UIManager.setLookAndFeel(info.getClassName());
                    break;
                }
            }
        } catch (ClassNotFoundException ex) {
            java.util.logging.Logger.getLogger(Activity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (InstantiationException ex) {
            java.util.logging.Logger.getLogger(Activity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (IllegalAccessException ex) {
            java.util.logging.Logger.getLogger(Activity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        } catch (javax.swing.UnsupportedLookAndFeelException ex) {
            java.util.logging.Logger.getLogger(Activity.class.getName()).log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
        java.awt.EventQueue.invokeLater(new Runnable() {
            public void run() {
                new Activity(null).setVisible(true);
            }
        });
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JMenuItem jMenuItem2;
    private javax.swing.JPopupMenu jPopupMenu1;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JTextField jTextField1;
    private javax.swing.JList<String> myList;
    // End of variables declaration//GEN-END:variables
}
