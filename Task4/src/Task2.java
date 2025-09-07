/*Напишите хеш-таблицу государственных праздников stateHolidays, которая будет содержать месяцы и

Подсказки
1 Импортируйте классы HashMap и ArrayList.

2 Ключи хеш-таблицы stateHolidays должны быть строкового типа — String,
а значения — списки из целых чисел ArrayList<Integer>.

3 Создайте для каждого месяца свой список: january, february, march, may, june, november.
праздничные даты:
Январь — 1, 7;
Февраль — 23;
Март — 8;
Май — 1, 9;
Июнь — 12;
Ноябрь — 4.

4 Добавьте в списки элементы с помощью метода add().
5 Добавьте элементы в хеш-таблицу с помощью метода put().*/

import java.util.ArrayList;
import java.util.HashMap;

public class Task2 {
    public static void main(String[] args){

        ArrayList<Integer> january = new ArrayList<Integer>();
        january.add(1);
        january.add(7);

        ArrayList<Integer> february = new ArrayList<Integer>();
        february.add(23);

        ArrayList<Integer> march = new ArrayList<Integer>();
        march.add(8);

        ArrayList<Integer> may = new ArrayList<Integer>();
        may.add(1);
        may.add(9);

        ArrayList<Integer> june = new ArrayList<Integer>();
        june.add(12);

        ArrayList<Integer> november = new ArrayList<Integer>();
        november.add(4);

        HashMap<String, ArrayList<Integer>> stateHolidays = new HashMap<String, ArrayList<Integer>>();
        stateHolidays.put("Январь", january);
        stateHolidays.put("Февраль", february);
        stateHolidays.put("Март", march);
        stateHolidays.put("Май", may);
        stateHolidays.put("Июнь", june);
        stateHolidays.put("Ноябрь", november);

        System.out.println("\t" + "Государственные праздники ");
        for (String month : stateHolidays.keySet()) {
            System.out.println(month + " - " +stateHolidays.get(month)+ ";");
        }

    }
}
