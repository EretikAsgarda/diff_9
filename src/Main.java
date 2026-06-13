import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Создаём переменную firstFriday типа int, которая хранит дату первой пятницы месяца
        // Значение должно быть в диапазоне от 1 до 7
        int firstFriday = 3; // Пример: первая пятница — 3‑е число

        //Задание- 1
        for (int day = 1; day <= 31; day++) {
            // Проверяем, является ли текущий день пятницей:
            // разница между текущим днём и первой пятницей должна делиться на 7 без остатка,
            // а также текущий день должен быть не раньше первой пятницы
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                // Выводим напоминание для каждой найденной пятницы в требуемом формате
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
            }
        }


        //Задание 2 - версия do-while
        int FullDistance = 42195; // Общая дистанция марафона (Указан в метрах)
        int CheckPoint = 500;  // Интервал контрольных точек  (Указан в метрах)

        int DistanceTraveled = 0; // Пройденная дистанция (инициализация)

        // сначала выполняем тело цикла, затем проверяем условие
        do {
            int remainingDistance = FullDistance - DistanceTraveled;
            System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
            DistanceTraveled += CheckPoint; // Увеличиваем пройденную дистанцию на 500 м
        } while (DistanceTraveled < FullDistance);


        //Задание 2 - версия for
        int FullDistanceFor = 42195; // Общая дистанция марафона в метрах
        int CheckPointFor = 500;  // Интервал контрольных точек в метрах

        // Цикл for: инициализация, условие, инкремент
        for (int distanceCoveredFor = 0; distanceCoveredFor < FullDistanceFor; distanceCoveredFor += CheckPointFor) {
            int remainingDistanceFor = FullDistanceFor - distanceCoveredFor;
            System.out.println("Держитесь! Осталось " + remainingDistanceFor + " метров");
        }


        //Задание 3 - Версия Do-while
        Scanner scanner1 = new Scanner(System.in);

        System.out.print("Введите сумму для оплаты парковки (в рублях): ");
        int budget = scanner1.nextInt();

        int Day = 0;      // Счет дней
        int daysCount = 0;     // Количество дней, на которые хватит бюджета

        while (budget >= 100 || (Day % 5 == 0 && budget > 0)) {
            Day++;
            // Если день пятый (кратен 5), то парковка бесплатная — пропускаем итерацию
            if (Day % 5 == 0) {
                daysCount++;
                continue;  // Пропускаем вычет стоимости, переходим к следующему дню
            }
            // В остальные дни вычитаем 100 руб. из бюджета
            if (budget >= 100) {
                budget -= 100;
                daysCount++;
            } else {
                // Если денег не хватает на полный день, выходим из цикла
                break;
            }

            System.out.println("На введённую сумму вы можете оставить автомобиль на " + daysCount + " дней.");


            //Задание 3 - Версия for
            Scanner scanner2 = new Scanner(System.in);

            System.out.print("Введите сумму для оплаты парковки (в рублях): ");
            int budgetFor = scanner2.nextInt();

            int dayFor = 0;  // Количество дней, на которые хватит бюджета
            int Spent = 0;      // Потраченная сумма

            // Цикл по дням — теоретически может быть много дней, пока не исчерпаем бюджет
            for (int day = 1; ; day++) {
                // Пятый день бесплатный — пропускаем вычет
                if (day % 5 == 0) {
                    dayFor++;
                    continue;
                }

                // Проверяем, хватает ли денег на ещё один платный день
                if (Spent + 100 <= budgetFor) {
                    Spent += 100;
                    dayFor++;
                } else {
                    break;  // Если не хватает, выходим из цикла
                }
            }
            System.out.println("На введённую сумму вы можете оставить автомобиль на " + dayFor + " дней.");
            scanner2.close();


            //Задание 4

            int month = 0;
            int total = 0;

            do {
                if (total == 12000000) {
                    break;
                }
                month = month++;
                total = total + 15000;
                System.out.println("Месяц = " + month + "Сумма накоплений на текущий месяц= " + total);
            } while (month % 6 == 0);
            {
                float procent = (total / 7) * 100;
                System.out.println("Поздравляю вы достигли 120000");
            }


            //Задание 5

            int charge = 20; // текущий уровень заряда (начинается с 20%);
            int minute = 0;  // счетчик времени зарядки
            int overhets = 0; // Колличество перегревов


            while (charge < 100) { //Условие при котором процесс зарядки продолжается
                minute = minute + 1; // отчет времени
                charge = charge + 2; //проценты зарядки
                if (minute % 10 == 0) //
                {
                    overhets++; //подсчет перегревов
                    minute = minute + 2; //Добавление 2х минут при перегреве к общему времени
                    System.out.println("Процесс зарядки остановлен на 2 минуты");
                    continue;
                } else if (overhets == 3) {
                    System.out.println("Зарядка прекращена. Текущий заряд:" + charge + "%");
                    System.out.println("Времени понадобилось " + minute);
                    break;
                }
            }
        }
    }
}