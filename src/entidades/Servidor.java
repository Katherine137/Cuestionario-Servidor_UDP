package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Servidor {

    private Modelo modelo = new Modelo();
    private int p = 0;

    public void start(int puerto) throws Exception {
        DatagramSocket socket = new DatagramSocket(puerto);
        System.out.println("Servidor corriendo en el puerto: " + puerto);

        while (true) {
            byte[] buffer = new byte[1024];
            DatagramPacket ingreso = new DatagramPacket(buffer, buffer.length);
            socket.receive(ingreso);

            String mCliente = new String(ingreso.getData(), 0, ingreso.getLength());

            InetAddress IP = ingreso.getAddress();
            int port = ingreso.getPort();

            String rCliente;

            if (mCliente.equalsIgnoreCase("Iniciar")) {
                rCliente = modelo.getP(p);
            } else {
                if (mCliente.equalsIgnoreCase(modelo.getR(p))) {
                    rCliente = "La respuesta es correcta \n";
                } else {
                    rCliente = "La respuesta correcta es: " + modelo.getR(p) + "\n";
                }

                p = (p + 1) % modelo.size();

                rCliente += modelo.getP(p);
            }
            byte[] buffer2 = rCliente.getBytes();
            DatagramPacket salida = new DatagramPacket(buffer2, buffer2.length, IP, port);

            socket.send(salida);
        }
    }
}