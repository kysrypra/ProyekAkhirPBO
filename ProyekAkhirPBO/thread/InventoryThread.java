/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package thread;

/**
 *
 * @author ASUS
 */
public class InventoryThread extends Thread {

    @Override
    public void run() {

        while(true){

            System.out.println(
                    "Monitoring stok thrift shop..."
            );

            try{
                Thread.sleep(10000);
            }catch(Exception e){
                e.printStackTrace();
            }

        }

    }

}
