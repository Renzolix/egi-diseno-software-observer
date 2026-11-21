public interface SujetoRiego {
    void suscribir(ObservadorRiego observador);
    void desuscribir(ObservadorRiego observador);
    void notificarObservadores();
}