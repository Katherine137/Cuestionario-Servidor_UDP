package entidades;

public class Modelo {
    private String[] preguntas = {
            "¿Qué es JAVA? \n A. Sistema operativo \n B. Lenguaje de programación \n C. Navegador",
            "¿Qué es una variable? \n A. Espacio para almacenar datos \n B. Un valor fijo \n C. Un método",
            "¿Qué es un objeto? \n A. Un Servidor \n B. Un compilador \n C. Instancia de una clase",
            "¿Qué es encapsulamiento? \n A. Mostrar datos \n B. Ocultar datos y protegerlos \n C. Borrar datos",
            "¿Qué es herencia? \n A. Copiar código \n B. Eliminar clases \n C. Crear clases basadas en otras",
            "¿Qué es polimorfismo? \n A. Un método con diferentes comportamientos \n B. Un error \n C. Una variable"
    };
    private String[] respuestas = {
            "B",
            "A",
            "C",
            "B",
            "C",
            "A"
    };

    public String getP(int i){
        return preguntas[i];
    }
    public String getR(int r) {
        return respuestas[r];
    }
    public int size(){
        return preguntas.length;
    }
}
