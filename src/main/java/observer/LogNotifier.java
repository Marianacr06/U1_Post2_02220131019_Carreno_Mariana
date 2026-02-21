/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

import java.time.LocalDateTime;

/**
 *
 * @author marianacarrenorangel
 */
public class LogNotifier implements OrderObserver {

    @Override
    public void update(String orderId, String oldStatus, String newStatus) {
        System.out.println("[LOG - " + LocalDateTime.now() + "] " +"Pedido " + orderId +" cambió de " + oldStatus +" a " + newStatus);
    }
}