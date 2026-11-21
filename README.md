# Evaluación Global Integradora (EGI) – Diseño de Software

* **Institución:** Instituto Tecnológico Universitario (ITU) – UNCUYO (Sede Este)
* **Carrera:** Tecnicatura Universitaria en Desarrollo de Software
* **Materia:** Diseño de Software (2.º año – 3.er semestre)
* **Estudiante:** Renzo Gonzalez
* **Patrón implementado:** Observer
* **Lenguaje:** Java (JDK 17+)

## Descripción del Proyecto
Sistema de control de riego automatizado para una finca vitivinícola. Ante variaciones en la humedad del suelo detectadas por un sensor de parcela (`SensorHumedadParcela`), múltiples subsistemas independientes reaccionan de forma automática y desacoplada:
* **`ValvulaGoteo`:** Abre o cierra el riego según los umbrales de humedad configurados.
* **`AlertaCapatazSMS`:** Envía una notificación de emergencia si la humedad cae a niveles críticos.
* **`RegistroAgronomico`:** Registra cronológicamente todas las mediciones para auditoría.

## Estructura del Repositorio
* `src/SujetoRiego.java`: Interfaz del sujeto observable (`suscribir`, `desuscribir`, `notificarObservadores`).
* `src/ObservadorRiego.java`: Interfaz común para todos los dispositivos/módulos oyentes.
* `src/SensorHumedadParcela.java`: Sujeto concreto que gestiona el estado de humedad y notifica cambios.
* `src/ValvulaGoteo.java`: Observador concreto encargado del control hidráulico.
* `src/AlertaCapatazSMS.java`: Observador concreto para alertas críticas al encargado.
* `src/RegistroAgronomico.java`: Observador concreto para el historial de mediciones.
* `src/Main.java`: Clase principal de prueba con simulación de lecturas, suscripción y desuscripción dinámica.

## Cómo compilar y ejecutar
Desde la terminal, ubicado en la raíz del repositorio:

```bash
cd src
javac *.java
java Main