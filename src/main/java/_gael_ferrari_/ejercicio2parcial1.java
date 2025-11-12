package _gael_ferrari_;

import structure.definition.QueueADT;
import structure.implementation.StaticQueueADT;
import util.QueueADTutil;

public class ejercicio2parcial1 {
    public static void main(String[] args) {
        QueueADT cola1 = new StaticQueueADT();
        QueueADT cola2 = new StaticQueueADT();

        cola1.add(1);
        cola1.add(2);
        cola1.add(3);
        cola1.add(4);
        cola1.add(5);

        cola2.add(5);
        cola2.add(7);
        cola2.add(8);
        cola2.add(9);
        cola2.add(10);

        QueueADT colaResultado = new StaticQueueADT();
        System.out.println("Interseccion de las colas: ");
        interseccionColas(cola1, cola2, colaResultado);

        mostrarCola(colaResultado);
    }

    public static void interseccionColas(QueueADT queue1, QueueADT queue2, QueueADT colaResultado) {
        QueueADT aux1 = new StaticQueueADT();
        QueueADTutil.copy(queue1, aux1);

        while(!aux1.isEmpty()){
            QueueADT aux2 = new StaticQueueADT();
            QueueADTutil.copy(queue2, aux2);

            while(!aux2.isEmpty()){
                if(aux1.getElement() == aux2.getElement()){
                    colaResultado.add(aux1.getElement());
                }
                aux2.remove();
            }
            aux1.remove();
        }
    }

    public static void mostrarCola (QueueADT cola) {
        QueueADT aux1 = new StaticQueueADT();
        QueueADTutil.copy(cola, aux1);

        while(!aux1.isEmpty()){
            System.out.println(aux1.getElement());
            aux1.remove();
        }
    }

}
