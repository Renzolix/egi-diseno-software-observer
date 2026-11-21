public class Main {
    public static void main(String[] args) {
        System.out.println("=== SISTEMA DE RIEGO AUTOMATIZADO - FINCA VITIVINÍCOLA (PATRÓN OBSERVER) ===");

        // 1. Creación del Sujeto Observable (Parcela de Malbec con 45% de humedad inicial)
        SensorHumedadParcela sensorMalbec = new SensorHumedadParcela("Cuartel 4 - Malbec", 45.0);

        // 2. Creación de los Observadores Concretos independientes
        ValvulaGoteo valvulaSectorA = new ValvulaGoteo("VLV-04A", 30.0, 55.0);
        AlertaCapatazSMS smsEncargado = new AlertaCapatazSMS("Ing. Carlos Gómez", "+54 9 261 555-0148", 20.0);
        RegistroAgronomico registroHistorial = new RegistroAgronomico();

        // 3. Suscripción dinámica al sensor
        sensorMalbec.suscribir(valvulaSectorA);
        sensorMalbec.suscribir(smsEncargado);
        sensorMalbec.suscribir(registroHistorial);

        // 4. Simulación de cambios de estado en el suelo
        // Baja la humedad al 28%: dispara apertura de válvula y registro en bitácora (no SMS)
        sensorMalbec.registrarNuevaLectura(28.0);

        // Baja a nivel crítico (18%): dispara alerta SMS al capataz y mantiene válvula abierta
        sensorMalbec.registrarNuevaLectura(18.0);

        // El riego hace efecto y la humedad sube al 58%: dispara cierre automático de válvula
        sensorMalbec.registrarNuevaLectura(58.0);

        // 5. Desuscripción dinámica (por ejemplo, mantenimiento del módulo SMS)
        System.out.println("\n[SISTEMA] Desuscribiendo módulo de alertas SMS por mantenimiento...");
        sensorMalbec.desuscribir(smsEncargado);

        // Nueva caída crítica: ya no se envía SMS, pero válvula y bitácora siguen operando
        sensorMalbec.registrarNuevaLectura(19.0);

        // 6. Consulta final del historial acumulado por el observador de bitácora
        System.out.println("\n=== RESUMEN DE BITÁCORA AGRONÓMICA ===");
        registroHistorial.obtenerHistorial().forEach(System.out::println);
    }
}