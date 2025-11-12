package util;

import algorithm.pasarCola;
import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;


public class QueueADTutil {
    public static void copy(QueueADT original,QueueADT copia) {
        QueueADT aux = new StaticQueueADT();
        pasarCola.pasar(original, aux);

        while (!aux.isEmpty()) {
            original.add(aux.getElement());
            copia.add(aux.getElement());
            aux.remove();
        }
    }

    public static void print(QueueADT original) {
        QueueADT aux = new StaticQueueADT();
        copy(original,aux);
        while (!aux.isEmpty()) {
            System.out.println(aux.getElement());
            aux.remove();

        }
    }
}
