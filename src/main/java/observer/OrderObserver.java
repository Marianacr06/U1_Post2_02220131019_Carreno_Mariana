/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package observer;

/**
 *
 * @author marianacarrenorangel
 */
public interface OrderObserver {
    void update(String orderId, String oldStatus, String newStatus);
}
