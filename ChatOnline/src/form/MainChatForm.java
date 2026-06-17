package form;

import dao.FriendRequestDAO;
import dao.GroupDAO;
import dao.MessageDAO;
import dao.UserDAO;
import java.util.List;
import javax.swing.DefaultListModel;
import javax.swing.JOptionPane;
import models.Group;
import models.Message;
import models.User;

public class MainChatForm extends javax.swing.JFrame {
    private String currentUserID;
    private String selectedUserID;
    private String selectedUsername;
    private String selectedFriendID;
    private String currentUsername;
    
    private static final java.util.logging.Logger logger = java.util.logging.Logger.getLogger(MainChatForm.class.getName());

    public MainChatForm(String currentUserID, String currentUsername) {
        initComponents();
        this.currentUserID = currentUserID;
        this.currentUsername = currentUsername;
        lblUser.setText("Xin chào, " + currentUsername);
        loadFriends();
    }   

    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        jPanel2 = new javax.swing.JPanel();
        btnLogout = new javax.swing.JButton();
        lblUser = new javax.swing.JLabel();
        jScrollPane2 = new javax.swing.JScrollPane();
        txtChatArea = new javax.swing.JTextArea();
        lblChatWith = new javax.swing.JLabel();
        txtMessage = new javax.swing.JTextField();
        btnSend = new javax.swing.JButton();
        btnFile = new javax.swing.JButton();
        lblFriends = new javax.swing.JLabel();
        jScrollPane1 = new javax.swing.JScrollPane();
        lstFriends = new javax.swing.JList<>();
        btnAddFriend = new javax.swing.JButton();
        btnCreateGroup = new javax.swing.JButton();

        setDefaultCloseOperation(javax.swing.WindowConstants.EXIT_ON_CLOSE);

        jPanel2.setBorder(javax.swing.BorderFactory.createLineBorder(new java.awt.Color(0, 0, 0)));

        btnLogout.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnLogout.setText("Đăng xuất");
        btnLogout.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnLogoutActionPerformed(evt);
            }
        });

        lblUser.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N

        javax.swing.GroupLayout jPanel2Layout = new javax.swing.GroupLayout(jPanel2);
        jPanel2.setLayout(jPanel2Layout);
        jPanel2Layout.setHorizontalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(javax.swing.GroupLayout.Alignment.TRAILING, jPanel2Layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(lblUser, javax.swing.GroupLayout.PREFERRED_SIZE, 90, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                .addComponent(btnLogout)
                .addGap(14, 14, 14))
        );
        jPanel2Layout.setVerticalGroup(
            jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(jPanel2Layout.createSequentialGroup()
                .addGap(16, 16, 16)
                .addGroup(jPanel2Layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(btnLogout, javax.swing.GroupLayout.PREFERRED_SIZE, 34, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(lblUser))
                .addContainerGap(17, Short.MAX_VALUE))
        );

        txtChatArea.setColumns(20);
        txtChatArea.setRows(5);
        jScrollPane2.setViewportView(txtChatArea);

        lblChatWith.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblChatWith.setText("NỘI DUNG CHAT");

        txtMessage.setActionCommand("");
        txtMessage.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                txtMessageActionPerformed(evt);
            }
        });

        btnSend.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnSend.setText("Gửi");
        btnSend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnSendActionPerformed(evt);
            }
        });

        btnFile.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnFile.setText("File");

        lblFriends.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        lblFriends.setText("DANH SÁCH BẠN BÈ");

        lstFriends.addListSelectionListener(new javax.swing.event.ListSelectionListener() {
            public void valueChanged(javax.swing.event.ListSelectionEvent evt) {
                lstFriendsValueChanged(evt);
            }
        });
        jScrollPane1.setViewportView(lstFriends);

        btnAddFriend.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnAddFriend.setText("Thêm bạn");
        btnAddFriend.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnAddFriendActionPerformed(evt);
            }
        });

        btnCreateGroup.setFont(new java.awt.Font("Segoe UI", 1, 12)); // NOI18N
        btnCreateGroup.setText("Tạo nhóm");
        btnCreateGroup.addActionListener(new java.awt.event.ActionListener() {
            public void actionPerformed(java.awt.event.ActionEvent evt) {
                btnCreateGroupActionPerformed(evt);
            }
        });

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(getContentPane());
        getContentPane().setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addGap(6, 6, 6)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                            .addGroup(layout.createSequentialGroup()
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                                    .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(btnAddFriend, javax.swing.GroupLayout.PREFERRED_SIZE, 89, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                                        .addComponent(btnCreateGroup)))
                                .addGap(33, 33, 33)
                                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING, false)
                                    .addGroup(layout.createSequentialGroup()
                                        .addComponent(txtMessage, javax.swing.GroupLayout.PREFERRED_SIZE, 180, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                                        .addComponent(btnSend, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE)
                                        .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                                        .addComponent(btnFile, javax.swing.GroupLayout.PREFERRED_SIZE, 56, javax.swing.GroupLayout.PREFERRED_SIZE))
                                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 451, javax.swing.GroupLayout.PREFERRED_SIZE)))
                            .addGroup(layout.createSequentialGroup()
                                .addComponent(lblFriends, javax.swing.GroupLayout.PREFERRED_SIZE, 146, javax.swing.GroupLayout.PREFERRED_SIZE)
                                .addGap(250, 250, 250)
                                .addComponent(lblChatWith)))
                        .addGap(0, 11, Short.MAX_VALUE))
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jPanel2, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, Short.MAX_VALUE)
                        .addContainerGap())))
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGroup(layout.createSequentialGroup()
                .addContainerGap()
                .addComponent(jPanel2, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.RELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(lblChatWith)
                    .addComponent(lblFriends))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
                    .addGroup(layout.createSequentialGroup()
                        .addComponent(jScrollPane1, javax.swing.GroupLayout.PREFERRED_SIZE, 156, javax.swing.GroupLayout.PREFERRED_SIZE)
                        .addGap(18, 18, 18)
                        .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                            .addComponent(btnAddFriend)
                            .addComponent(btnCreateGroup)))
                    .addComponent(jScrollPane2, javax.swing.GroupLayout.PREFERRED_SIZE, 215, javax.swing.GroupLayout.PREFERRED_SIZE))
                .addPreferredGap(javax.swing.LayoutStyle.ComponentPlacement.UNRELATED)
                .addGroup(layout.createParallelGroup(javax.swing.GroupLayout.Alignment.BASELINE)
                    .addComponent(txtMessage, javax.swing.GroupLayout.PREFERRED_SIZE, javax.swing.GroupLayout.DEFAULT_SIZE, javax.swing.GroupLayout.PREFERRED_SIZE)
                    .addComponent(btnSend)
                    .addComponent(btnFile))
                .addContainerGap(37, Short.MAX_VALUE))
        );

        pack();
    }// </editor-fold>//GEN-END:initComponents

    private void txtMessageActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_txtMessageActionPerformed
        // TODO add your handling code here:
    }//GEN-LAST:event_txtMessageActionPerformed

    private void btnLogoutActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnLogoutActionPerformed
        LoginForm login = new LoginForm();
        login.setVisible(true);
        this.dispose();
    }//GEN-LAST:event_btnLogoutActionPerformed

    private void btnAddFriendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnAddFriendActionPerformed
        String friendID = javax.swing.JOptionPane.showInputDialog(
                this,
                "Nhập UserID của người muốn kết bạn:"
        );    
        if (friendID == null || friendID.trim().isEmpty()) {
            return;
        }
        friendID = friendID.trim();
        // Không cho kết bạn với chính mình
        if (friendID.equals(currentUserID)) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Không thể kết bạn với chính mình!"
            );
            return;
        }
        FriendRequestDAO dao = new FriendRequestDAO();
        boolean result = dao.sendRequest(
                currentUserID,
                friendID
        );
        if (result) {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                "   Đã gửi lời mời kết bạn!"
            );
        } else {
            javax.swing.JOptionPane.showMessageDialog(
                    this,
                    "Gửi lời mời thất bại!"
            );
        }
    }//GEN-LAST:event_btnAddFriendActionPerformed

    private void btnSendActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnSendActionPerformed
        if(selectedUserID == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "Vui lòng chọn người nhận!"
            );

            return;
        }

        String content = txtMessage.getText().trim();

        if(content.isEmpty()) {
            return;
        }

        Message msg = new Message();

        msg.setMessageID(
                "MSG" + System.currentTimeMillis()
        );

        msg.setSenderID(currentUserID);
        msg.setReceiverID(selectedUserID);
        msg.setContent(content);

        MessageDAO dao = new MessageDAO();

        if(dao.sendMessage(msg)) {

            txtMessage.setText("");

            loadMessages();
        }
    }//GEN-LAST:event_btnSendActionPerformed

    private void btnCreateGroupActionPerformed(java.awt.event.ActionEvent evt) {//GEN-FIRST:event_btnCreateGroupActionPerformed
        // TODO add your handling code here:
        String groupName = JOptionPane.showInputDialog(
                this,
                "Nhập tên nhóm:"
        );
        if(groupName == null || groupName.trim().isEmpty()){
            return;
        }
        GroupDAO dao = new GroupDAO();
        if(dao.createGroup(groupName, currentUserID)){
            JOptionPane.showMessageDialog(
                    this,
                    "Tạo nhóm thành công!"
            );
            loadFriends(); // tải lại JList
        }
    }//GEN-LAST:event_btnCreateGroupActionPerformed

    private void lstFriendsValueChanged(javax.swing.event.ListSelectionEvent evt) {//GEN-FIRST:event_lstFriendsValueChanged
        // TODO add your handling code here:
        if (evt.getValueIsAdjusting()) {
            return;
        }
        String selected = lstFriends.getSelectedValue();
        if (selected == null) {
            return;
        }
        // Chọn người dùng
        if (selected.startsWith("👤")) {
            String username =
                    selected.replace("👤", "").trim();

            UserDAO dao = new UserDAO();
            User user =
                    dao.getUserByUsername(username);
            if (user != null) {
                selectedUserID = user.getUserID();
                selectedUsername = user.getUsername();
                System.out.println(
                        "Đang chat với: "
                        + user.getUsername()
                );
                loadMessages();
            }
        }
    }//GEN-LAST:event_lstFriendsValueChanged

    /**
     * @param args the command line arguments
     */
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
        } catch (ReflectiveOperationException | javax.swing.UnsupportedLookAndFeelException ex) {
            logger.log(java.util.logging.Level.SEVERE, null, ex);
        }
        //</editor-fold>

        /* Create and display the form */
    }

    // Variables declaration - do not modify//GEN-BEGIN:variables
    private javax.swing.JButton btnAddFriend;
    private javax.swing.JButton btnCreateGroup;
    private javax.swing.JButton btnFile;
    private javax.swing.JButton btnLogout;
    private javax.swing.JButton btnSend;
    private javax.swing.JPanel jPanel2;
    private javax.swing.JScrollPane jScrollPane1;
    private javax.swing.JScrollPane jScrollPane2;
    private javax.swing.JLabel lblChatWith;
    private javax.swing.JLabel lblFriends;
    private javax.swing.JLabel lblUser;
    private javax.swing.JList<String> lstFriends;
    private javax.swing.JTextArea txtChatArea;
    private javax.swing.JTextField txtMessage;
    // End of variables declaration//GEN-END:variables

    private void loadFriends() {
        DefaultListModel<String> model =
                new DefaultListModel<>();
        // Danh sách người dùng
        UserDAO userDAO = new UserDAO();
        for (User user : userDAO.getAllUsers()) {
            // Không hiển thị chính mình
            if (!user.getUserID().equals(currentUserID)) {

                model.addElement(
                        "👤 " + user.getUsername()
                );
            }
        }
        // Danh sách nhóm
        GroupDAO groupDAO = new GroupDAO();
        for (Group group :
                groupDAO.getGroupsByUser(currentUserID)) {
            model.addElement(
                    "👥 " + group.getGroupName()
            );
        }
        lstFriends.setModel(model);
    }
    
    private void loadMessages() {
        txtChatArea.setText("");
        MessageDAO dao = new MessageDAO();
        List<Message> list =
                dao.getMessagesBetweenUsers(
                        currentUserID,
                        selectedUserID
                );
        for(Message m : list) {
            if(m.getSenderID()
                    .equals(currentUserID)) {
                txtChatArea.append(
                        "Bạn: "
                        + m.getContent()
                        + "\n"
                );
            } else {
                txtChatArea.append(
                        selectedUsername + ": "
                        + m.getContent()
                        + "\n"
                );
            }
        }
    }
}
