package tpo;

import structure.implementation.StaticLinkedListADT;
import structure.implementation.StaticPriorityQueueADT;

public class GestorPedidos {

    private final StaticPriorityQueueADT colaPriordad;
    private final StaticLinkedListADT historial;

    public GestorPedidos() {
        this.colaPriordad = new StaticPriorityQueueADT();
        this.historial = new StaticLinkedListADT();
    }
}
