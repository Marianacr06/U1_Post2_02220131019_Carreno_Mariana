/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer;

/**
 *
 * @author marianacarrenorangel
 */
public class SMSNotifier implements OrderObserver {

    @Override
    public void update(String orderId, String oldStatus, String newStatus) {
        System.out.println(
                "[SMS] Pedido " + orderId
                + " actualizado: " + newStatus
                + ". Notificación enviada por SMS."
        );
    }
}
