public class Usuario {

    String nombre;
    String telefono;
    String estado;
    String fotoPerfil;

    void enviarMensaje() {
        System.out.println(nombre + ": Mensaje enviado.");
    }

    void realizarLlamada() {
        System.out.println(nombre + ": Llamada realizada.");
    }

    void cambiarEstado() {
        System.out.println(nombre + " cambió su estado.");
    }

    void cambiarFoto() {
        System.out.println(nombre + " cambió su foto de perfil.");
    }

}