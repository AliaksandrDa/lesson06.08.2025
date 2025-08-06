//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.

import javax.jws.soap.SOAPBinding;
import java.util.ArrayList;
import java.util.Date;

/**
 * КОЛЛЕКЦИИ
 *
 */
public class Main {

    public static void main(String[] args) {

        // 1. ArrayList
        ArrayList<Integer> aList = new ArrayList<>();
        aList.add(10);  // метод добавления в конец
        aList.add(20);
        aList.add(30);
        System.out.println(aList);
        aList.remove(1);  // метод удаления по индексу
        aList.remove(new Integer(10)); // метод удаления объекта
        System.out.println(aList);

        ArrayList<Integer> addList = new ArrayList<>();
        addList.add(40);
        addList.add(50);
        addList.add(60);
        aList.addAll(addList);      // метод добавления другой коллекции в коллекцию (по умолчанию в конец)
        System.out.println(aList);
        aList.addAll(3, addList); // метод добавления в определенное место коллекции (по индексу, а остальные смещает вправо)
        System.out.println(aList);
        int v = aList.get(4);              // метод просмотра элемента коллекции
        System.out.println(v);
        for (int i = 0; i < aList.size(); i++) {        // or Integer
            int i1 = aList.get(i);
        }
        for (Integer i : aList) {           // or int
        }
        aList.set(1, 15);                           // метод замены элемента в коллекции
        System.out.println(aList);
        aList.add(0,100);           // метод добавления элемента в средину коллекции
        System.out.println(aList);

        System.out.println(aList.contains(100));

        int i = aList.indexOf(150);             // поиск индекса элемента, если -1 - такого элемента нет

        int i1 = aList.indexOf(60);            // находит позицию первого по ходу элемента 60
        int i2 = aList.lastIndexOf(60);     // находит первый элемент 60 с конца
        System.out.println(i);
        System.out.println(i1);
        System.out.println(i2);


        System.out.println();
        ArrayList<Float> aList2 = new ArrayList<>();
        aList2.add(10.1f);
        aList2.add(20.2f);
        aList2.add(30.3f);
        System.out.println(aList2);
        aList2.remove(10.1f);
        System.out.println(aList2);
        aList2.ensureCapacity(10);

        // после удаления элемента элементы справа смещаются в образовавшуюся пустоту,
        // но освободившаяся память после удаления не сокращается




        System.out.println("************");
        // проверка скорости добавления элементов в разные места коллекции

        // add to begin
        ArrayList<Integer> b1 = new ArrayList<>();
        Date now = new Date();
        addToBegin(b1);
        System.out.printf("add to begin: %d ms\n", new Date().getTime() - now.getTime());

        // add to middle
        ArrayList<Integer> b2 = new ArrayList<>();
        Date now1 = new Date();
        addToMiddle(b2);
        System.out.printf("add to middle: %d ms\n", new Date().getTime() - now1.getTime());

        // add to end
        ArrayList<Integer> b3 = new ArrayList<>();
        Date now2 = new Date();
        addToEnd(b3);
        System.out.printf("add to end: %d ms\n", new Date().getTime() - now2.getTime());

    }

    public static void addToBegin(ArrayList<Integer> list) {
        for (int i = 0; i < 300000; i++) {
            list.add(0, i);
        }
    }

    public static void addToMiddle(ArrayList<Integer> list) {
        for (int i = 0; i < 300000; i++) {
            list.add(list.size() / 2, i);
        }
    }

    public static void addToEnd(ArrayList<Integer> list) {
        for (int i = 0; i < 300000; i++) {
            list.add(i);
        }
    }
}