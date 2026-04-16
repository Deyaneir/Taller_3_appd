package entidades;

import java.net.DatagramPacket;
import java.net.DatagramSocket;
import java.net.InetAddress;

public class Cliente {
    public String enviar(String IP, int puerto, double n1, double n2, String operacion) throws Exception {
        //crear el datagrama
        DatagramSocket socket = new DatagramSocket();
        InetAddress direccion = InetAddress.getByName(IP);

        //enviar la peticion
        String datos = operacion + "," + n1 + "," + n2;

        //Enviar la peticion
        byte[] bufferS = String.valueOf(datos).getBytes();
        DatagramPacket salida = new DatagramPacket(bufferS, bufferS.length, direccion, puerto);
        socket.send(salida);

        //Recibir respuesta
        byte[] bufferE = new byte[124];
        DatagramPacket entrada = new DatagramPacket(bufferE, bufferE.length);

        // 🔥 evitar que se quede cargando para siempre
        socket.setSoTimeout(3000);

        try {
            socket.receive(entrada);
        } catch (Exception e) {
            socket.close();
            return "Error: servidor no responde";
        }

        String respuesta = new String(entrada.getData(), 0, entrada.getLength());
        System.out.println("Resultado (" + operacion + "): " + respuesta);

        socket.close();

        return respuesta; // ✅ AQUÍ ESTÁ LA CORRECCIÓN
    }
}