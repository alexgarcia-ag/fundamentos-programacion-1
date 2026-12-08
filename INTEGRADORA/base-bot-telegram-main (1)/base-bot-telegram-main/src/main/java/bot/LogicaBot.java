package bot;

// ============================================================
//  LogicaBot.java  ->  ESTE ES EL ARCHIVO DEL ALUMNO
//  Aquí va la lógica de tu bot. Por ahora hace lo más simple:
//  recibe un mensaje y responde con ese mismo mensaje.
//  En clase vamos a crecerlo desde aquí.
// ============================================================

public class LogicaBot {

    // 1. Arreglos paralelos de tamaño 30 y contador global
    String[] nombres = new String[30];
    double[] precios = new double[30];
    int[] existencias = new int[30];
    int totalProductos = 0;

    // 2. Variable de estado/paso para recordar dónde va la conversación
    String estado = "INICIO";
    String tempNombre = "";
    double tempPrecio = 0;
    int tempIndice = -1;

    // --- METODO PRINCIPAL DEL BOT ---
    public String responder(String mensaje) {
        String texto = mensaje.trim();

        // Si el bot está en INICIO, no hace caso hasta que escriban "hola" o "menu"
        if (estado.equals("INICIO")) {
            if (texto.equalsIgnoreCase("hola") || texto.equalsIgnoreCase("menu") || texto.equalsIgnoreCase("menú")) {
                estado = "MENU";
                return obtenerMenu();
            }
            return "";
        }

        // Si en cualquier momento escriben "menu", regresa al menú principal
        if (texto.equalsIgnoreCase("menu") || texto.equalsIgnoreCase("menú")) {
            estado = "MENU";
            return obtenerMenu();
        }

        // Delegar la respuesta al metodo correspondiente según el estado
        if (estado.equals("MENU")) {
            return seleccionarOpcionMenu(texto);
        }
        if (estado.startsWith("AGREGAR")) {
            return agregarProducto(texto);
        }
        if (estado.equals("BUSCAR")) {
            return buscarProducto(texto);
        }
        if (estado.startsWith("VENDER")) {
            return venderProducto(texto);
        }

        return "";
    }

    // --- GESTIÓN DEL MENÚ ---
    private String seleccionarOpcionMenu(String opcion) {
        switch (opcion) {
            case "1":
                if (totalProductos >= 30) {
                    return "El inventario ya está lleno (30 productos). Ya no caben más.\n\n" + obtenerMenu();
                }
                estado = "AGREGAR_NOMBRE";
                return "Ingresa el nombre del producto:";

            case "2":
                return mostrarInventario() + "\n\n" + obtenerMenu();

            case "3":
                if (totalProductos == 0) {
                    return "El inventario está vacío.\n\n" + obtenerMenu();
                }
                estado = "BUSCAR";
                return "Ingresa el nombre del producto a buscar:";

            case "4":
                if (totalProductos == 0) {
                    return "El inventario está vacío.\n\n" + obtenerMenu();
                }
                estado = "VENDER_NOMBRE";
                return "Ingresa el nombre del producto a vender:";

            case "5":
                return generarReporte() + "\n\n" + obtenerMenu();

            case "6":
                estado = "INICIO"; // Se apaga e ignora, hasta volver a escribir "hola"
                return "¡Hasta luego! Escribe 'hola' cuando me necesites de nuevo.";

            default:
                return "Opción no válida. Elige un número del 1 al 6.\n\n" + obtenerMenu();
        }
    }

    // --- 1. AGREGAR PRODUCTO ---
    private String agregarProducto(String texto) {
        if (estado.equals("AGREGAR_NOMBRE")) {
            if (texto.isEmpty()) {
                return "Error: El nombre no puede estar vacío. Ingresa el nombre del producto:";
            }
            tempNombre = texto;
            estado = "AGREGAR_PRECIO";
            return "Ingresa el precio de " + tempNombre + ":";
        }

        if (estado.equals("AGREGAR_PRECIO")) {
            if (!esDecimalValido(texto) || Double.parseDouble(texto) <= 0) {
                return "Error: El precio debe ser mayor que 0. Ingresa el precio de nuevo:";
            }
            tempPrecio = Double.parseDouble(texto);
            estado = "AGREGAR_EXISTENCIA";
            return "Ingresa la existencia inicial:";
        }

        if (estado.equals("AGREGAR_EXISTENCIA")) {
            if (!esEnteroValido(texto) || Integer.parseInt(texto) < 0) {
                return "Error: La existencia no puede ser negativa. Ingresa la existencia de nuevo:";
            }
            int existencia = Integer.parseInt(texto);

            nombres[totalProductos] = tempNombre;
            precios[totalProductos] = tempPrecio;
            existencias[totalProductos] = existencia;
            totalProductos++;

            estado = "MENU";
            return "Producto '" + tempNombre + "' agregado correctamente.\n\n" + obtenerMenu();
        }

        return "";
    }

    // --- 2. MOSTRAR INVENTARIO ---
    private String mostrarInventario() {
        if (totalProductos == 0) {
            return "El inventario está vacío.";
        }
        String lista = "--- INVENTARIO ACTUAL ---\n";
        for (int i = 0; i < totalProductos; i++) {
            lista += (i + 1) + ". " + nombres[i] +
                    " | Precio: $" + precios[i] +
                    " | Existencia: " + existencias[i] + "\n";
        }
        return lista.trim();
    }

    // --- 3. BUSCAR PRODUCTO ---
    private String buscarProducto(String nombreBuscado) {
        estado = "MENU";
        int indice = buscarIndice(nombreBuscado);

        if (indice == -1) {
            return "Ese producto no está registrado.\n\n" + obtenerMenu();
        }
        return "Producto encontrado -> " + nombres[indice] +
                " | Precio: $" + precios[indice] +
                " | Existencia: " + existencias[indice] + "\n\n" + obtenerMenu();
    }

    // --- 4. VENDER PRODUCTO ---
    private String venderProducto(String texto) {
        if (estado.equals("VENDER_NOMBRE")) {
            tempIndice = buscarIndice(texto);
            if (tempIndice == -1) {
                estado = "MENU";
                return "Ese producto no está registrado.\n\n" + obtenerMenu();
            }
            estado = "VENDER_CANTIDAD";
            return "¿Cuántas piezas de " + nombres[tempIndice] + " se venden?";
        }

        if (estado.equals("VENDER_CANTIDAD")) {
            if (!esEnteroValido(texto) || Integer.parseInt(texto) <= 0) {
                return "Error: Ingresa una cantidad entera mayor que 0. ¿Cuántas piezas se venden?";
            }
            int cantidad = Integer.parseInt(texto);

            if (cantidad > existencias[tempIndice]) {
                estado = "MENU";
                return "No alcanza la existencia. Solo quedan " + existencias[tempIndice] + " piezas.\n\n" + obtenerMenu();
            }

            existencias[tempIndice] -= cantidad;
            double totalVenta = cantidad * precios[tempIndice];
            estado = "MENU";
            return "Venta realizada por $" + totalVenta + ". Quedan " + existencias[tempIndice] + " piezas.\n\n" + obtenerMenu();
        }

        return "";
    }

    // --- 5. REPORTE ---
    private String generarReporte() {
        if (totalProductos == 0) {
            return "El inventario está vacío.";
        }
        double valorTotal = 0;
        int indiceMasCaro = 0;

        for (int i = 0; i < totalProductos; i++) {
            valorTotal += precios[i] * existencias[i];

            if (precios[i] > precios[indiceMasCaro]) {
                indiceMasCaro = i;
            }
        }
        return "--- REPORTE DE INVENTARIO ---\n" +
                "Valor total del inventario: $" + valorTotal + "\n" +
                "Producto más caro: " + nombres[indiceMasCaro] + " ($" + precios[indiceMasCaro] + ")";
    }

    // --- MÉTODOS AUXILIARES ---
    private String obtenerMenu() {
        return "--- MENÚ ---\n" +
                "1. Agregar producto\n" +
                "2. Mostrar inventario\n" +
                "3. Buscar producto\n" +
                "4. Vender\n" +
                "5. Reporte\n" +
                "6. Salir\n" +
                "Elige una opción:";
    }

    private int buscarIndice(String nombreBuscado) {
        for (int i = 0; i < totalProductos; i++) {
            if (nombres[i].equalsIgnoreCase(nombreBuscado)) {
                return i;
            }
        }
        return -1;
    }

    // --- MÉTODOS DE VALIDACIÓN NUMÉRICA ---
    private boolean esEnteroValido(String texto) {
        if (texto.isEmpty()) {
            return false;
        }
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }

    private boolean esDecimalValido(String texto) {
        if (texto.isEmpty()) {
            return false;
        }
        int puntos = 0;
        for (int i = 0; i < texto.length(); i++) {
            char c = texto.charAt(i);
            if (c == '.') {
                puntos++;
                if (puntos > 1) return false;
            } else if (c < '0' || c > '9') {
                return false;
            }
        }
        return true;
    }
}