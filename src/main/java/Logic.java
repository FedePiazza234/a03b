public interface Logic {

    /**
     * Gestisce il click su una cella.
     *
     * @return true se la cella è stata selezionata validamente, false
     * altrimenti.
     */
    boolean hit(Position pos);

    /**
     * Verifica se una cella fa parte del rettangolo finale da disabilitare.
     */
    boolean isDisabled(Position pos);

    /**
     * Indica se si è arrivati a 4 celle selezionate.
     */
    boolean isOver();
}
