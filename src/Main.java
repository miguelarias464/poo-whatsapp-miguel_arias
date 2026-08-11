public class Main {

    public static void main(String[] args) {

        // Objetos Usuario
        Usuario juan = new Usuario();
        juan.nombre = "Juan";

        Usuario maria = new Usuario();
        maria.nombre = "Maria";

        // Objeto Grupo
        Grupo grupo = new Grupo();
        grupo.nombreGrupo = "Backend 1";

        // Objeto Mensaje
        Mensaje mensaje = new Mensaje();
        mensaje.contenido = "Hola equipo";

        // Resultado esperado
        juan.enviarMensaje();
        maria.realizarLlamada();
        grupo.agregarParticipante();
        mensaje.enviar();

        // Desafío 1
        Llamada llamada = new Llamada();
        llamada.tipo = "Voz";
        llamada.duracion = 5;

        llamada.iniciar();
        llamada.silenciar();
        llamada.finalizar();

        // Desafío 2
        juan.cambiarFoto();

        // Desafío 3

        // Nuevo Usuario
        Usuario pedro = new Usuario();
        pedro.nombre = "Pedro";
        pedro.enviarMensaje();
        pedro.realizarLlamada();
        pedro.cambiarEstado();
        pedro.cambiarFoto();

        // Nuevo Mensaje
        Mensaje mensaje2 = new Mensaje();
        mensaje2.contenido = "Buenos días";
        mensaje2.enviar();
        mensaje2.eliminar();

        // Nuevo Grupo
        Grupo grupo2 = new Grupo();
        grupo2.nombreGrupo = "Frontend";
        grupo2.agregarParticipante();
        grupo2.eliminarParticipante();

        // Nueva Llamada
        Llamada llamada2 = new Llamada();
        llamada2.tipo = "Video";
        llamada2.duracion = 10;
        llamada2.iniciar();
        llamada2.silenciar();
        llamada2.finalizar();
    }
}