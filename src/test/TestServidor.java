package test;

import entidades.Servidor;

public class TestServidor {
    public static void main(String[] args) throws Exception {
        Servidor servidor = new Servidor();
        servidor.start(5000);
    }
}
