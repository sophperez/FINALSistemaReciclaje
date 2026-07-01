package modelo;

public abstract class Usuario {
    private String nombreCompleto, cedula, correo, telefono, direccion,  nombreUsuario, contrasena;

    public Usuario(String nombreCompleto, String cedula, String correo, String telefono, String direccion,
                   String nombreUsuario, String contrasena){
        this.nombreCompleto = nombreCompleto;
        this.cedula = cedula;
        this.nombreUsuario = nombreUsuario;
        setCorreo(correo);
        setTelefono(telefono);
        setDireccion(direccion);
        setContrasena(contrasena);
    }

    // ======= MÉTODOS ESTÁTICOS DE VALIDACIÓN =======

    public static boolean esNombreValido(String nombre){
        boolean valido = true;
        if(nombre == null || nombre.isBlank()){
            valido = false;
        } else {
            for(int i = 0; i < nombre.length(); i++){
                char c = nombre.charAt(i);
                if(!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') ||
                        c == ' ' || c == 'á' || c == 'é' || c == 'í' ||
                        c == 'ó' || c == 'ú' || c == 'Á' || c == 'É' ||
                        c == 'Í' || c == 'Ó' || c == 'Ú' || c == 'ñ' ||
                        c == 'Ñ')){
                    valido = false;
                    break;
                }
            }
        }
        return valido;
    }

    public static boolean esCedulaValida(String cedula){
        if(cedula == null || cedula.isBlank()) return false;
        if(cedula.length() != 10) return false;

        // solo dígitos
        for(int i = 0; i < cedula.length(); i++){
            if(!(cedula.charAt(i) >= '0' && cedula.charAt(i) <= '9')){
                return false;
            }
        }

        // provincia entre 01 y 24
        int provincia = Integer.parseInt(cedula.substring(0, 2));
        if(provincia < 1 || provincia > 24){
            return false;
        }

        // tercer dígito entre 0 y 5
        int tercerDigito = cedula.charAt(2) - '0';
        if(tercerDigito > 5){
            return false;
        }

        // dígito verificador
        int suma = 0;
        for(int i = 0; i < 9; i++){
            int digito = cedula.charAt(i) - '0';
            if(i % 2 == 0){
                // posiciones impares (índice par: 0,2,4,6,8) multiplicar por 2
                digito = digito * 2;
                if(digito >= 10){
                    digito = digito - 9;
                }
            }
            suma += digito;
        }

        int digitoVerificador;
        if(suma % 10 == 0){
            digitoVerificador = 0;
        } else {
            digitoVerificador = 10 - (suma % 10);
        }

        int ultimoDigito = cedula.charAt(9) - '0';
        return digitoVerificador == ultimoDigito;
    }

    public static String mensajeErrorCedula(String cedula){
        if(cedula == null || cedula.length() != 10)
            return "Error: La cédula debe tener exactamente 10 dígitos.";
        for(int i = 0; i < cedula.length(); i++)
            if(!(cedula.charAt(i) >= '0' && cedula.charAt(i) <= '9'))
                return "Error: La cédula solo debe contener números, sin letras ni caracteres especiales.";
        return "Error: Ingrese una cédula ecuatoriana válida.";
    }


    public static boolean esCorreoValido(String correo){
        boolean valido = true;
        if(correo == null || correo.isBlank()){
            valido = false;
        } else {
            boolean tieneArroba = false;
            boolean tienePunto = false;
            for(int i = 0; i < correo.length(); i++){
                if(correo.charAt(i) == '@') tieneArroba = true;
                if(correo.charAt(i) == '.') tienePunto = true;
            }
            if(!tieneArroba || !tienePunto){
                valido = false;
            }
        }
        return valido;
    }

    public static boolean esTelefonoValido(String telefono){
        boolean valido = true;
        if(telefono == null || telefono.isBlank()){
            valido = false;
        } else {
            for(int i = 0; i < telefono.length(); i++){
                char c = telefono.charAt(i);
                if(!(c >= '0' && c <= '9')){
                    valido = false;
                    break;
                }
            }
            if(telefono.length() != 10){
                valido = false;
            }
        }
        return valido;
    }

    public static boolean esDireccionValida(String direccion){
        boolean valido = true;
        if(direccion == null || direccion.isBlank()){
            valido = false;
        } else {
            for(int i = 0; i < direccion.length(); i++){
                char c = direccion.charAt(i);
                if(!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z') ||
                        (c >= '0' && c <= '9') || c == ' ' || c == '-' ||
                        c == '.' || c == 'á' || c == 'é' || c == 'í' ||
                        c == 'ó' || c == 'ú' || c == 'Á' || c == 'É' ||
                        c == 'Í' || c == 'Ó' || c == 'Ú' || c == 'ñ' ||
                        c == 'Ñ')){
                    valido = false;
                    break;
                }
            }
        }
        return valido;
    }

    public static boolean esNombreUsuarioValido(String nombreUsuario){
        return nombreUsuario != null && !nombreUsuario.isBlank();
    }

    public static boolean esContrasenaValida(String contrasena){
        return contrasena != null && !contrasena.isBlank() && contrasena.length() >= 4;
    }

    // ======= GETTERS =======

    public String getNombreCompleto(){ return nombreCompleto; }
    public String getCedula(){ return cedula; }
    public String getCorreo(){ return correo; }
    public String getTelefono(){ return telefono; }
    public String getDireccion(){ return direccion; }
    public String getNombreUsuario(){ return nombreUsuario; }
    public String getContrasena(){ return contrasena; }

    // ======= SETTERS — solo los que pueden cambiar =======

    public void setCorreo(String correo){
        if(esCorreoValido(correo)){
            this.correo = correo;
        }
    }

    public void setTelefono(String telefono){
        if(esTelefonoValido(telefono)){
            this.telefono = telefono;
        }
    }

    public void setDireccion(String direccion){
        if(esDireccionValida(direccion)){
            this.direccion = direccion;
        }
    }

    public void setContrasena(String contrasena){
        if(esContrasenaValida(contrasena)){
            this.contrasena = contrasena;
        }
    }

    public boolean iniciarSesion(String nombreUsuario, String contrasena){
        if(nombreUsuario == null || contrasena == null){
            return false;
        }
        return this.nombreUsuario.equals(nombreUsuario) &&
                this.contrasena.equals(contrasena);
    }

    @Override
    public String toString(){
        return "Nombre Completo: " + nombreCompleto +
                "\nCédula: " + cedula +
                "\nCorreo: " + correo +
                "\nTeléfono: " + telefono +
                "\nDirección: " + direccion +
                "\nNombre de usuario: " + nombreUsuario;
    }
}
