import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Создаём переменную firstFriday типа int, которая хранит дату первой пятницы месяца
        // Значение должно быть в диапазоне от 1 до 7
        int firstFriday = 3; // Пример: первая пятница — 3‑е число

        // Задание 1
        for (int day = 1; day <= 31; day++) {
            // Проверяем, является ли текущий день пятницей:
            // разница между текущим днём и первой пятницей должна делиться на 7 без остатка,
            // а также текущий день должен быть не раньше первой пятницы
            if ((day - firstFriday) % 7 == 0 && day >= firstFriday) {
                // Выводим напоминание для каждой найденной пятницы в требуемом формате
                System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет");
            }
        }

        // Задание 2 — версия do-while
        int FullDistance = 42195; // Общая дистанция марафона (Указан в метрах)
        int CheckPoint = 500;  // Интервал контрольных точек  (Указан в метрах)

        int DistanceTraveled = 0; // Пройденная дистанция (инициализация)

        // сначала выполняем тело цикла, затем проверяем условие
        do {
            int remainingDistance = FullDistance - DistanceTraveled;
            System.out.println("Держитесь! Осталось " + remainingDistance + " метров");
            DistanceTraveled += CheckPoint; // Увеличиваем пройденную дистанцию на 500 м
        } while (DistanceTraveled < FullDistance);

        // Задание 2 — версия for
        int FullDistanceFor = 42195; // Общая дистанция марафона в метрах
        int CheckPointFor = 500;  // Интервал контрольных точек в метрах

        // Цикл for: инициализация, условие, инкремент
        for (int distanceCoveredFor = 0; distanceCoveredFor < FullDistanceFor; distanceCoveredFor += CheckPointFor) {
            int remainingDistanceFor = FullDistanceFor - distanceCoveredFor;
            System.out.println("Держитесь! Осталось " + remainingDistanceFor + " метров");
        }

        // Создаём один Scanner для всего ввода
        Scanner scanner = new Scanner(System.in);

        // Задание 3 — версия while
        System.out.print("Введите сумму для оплаты парковки (в рублях): ");
        int budget = scanner.nextInt();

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
        }
        System.out.println("На введённую сумму вы можете оставить автомобиль на " + daysCount + " дней.");

        // Задание 3 — Версия for (используем тот же Scanner)
        System.out.print("Введите сумму для оплаты парковки (в рублях): ");
        int budgetFor = scanner.nextInt();
        int dayFor = 0;  // Количество дней, на которые хватит бюджета
        int SpentFor = 0;      // Потраченная сумма

        // Цикл по дням — теоретически может быть много дней, пока не исчерпаем бюджет
        for (int day = 1; ; day++) {
            // Пятый день бесплатный — пропускаем вычет
            if (day % 5 == 0) {
                dayFor++;
                continue;
            }

            // Проверяем, хватает ли денег на ещё один платный день
            if (SpentFor + 100 <= budgetFor) {
                SpentFor += 100;
                dayFor++;
            } else {
                break;  // Если не хватает, выходим из цикла
            }
        }
        System.out.println("На введённую сумму вы можете оставить автомобиль на " + dayFor + " дней.");

        // Задание 4
        int month = 0;
        double total = 0;  // используем double для корректного расчёта процентов

        do {
            month++;  // увеличиваем номер месяца (исправлено: было month = month++)
            total = total + 15000;  // добавляем ежемесячные накопления

            // Каждые 6 месяцев начисляем 7% на текущую сумму
            if (month % 6 == 0) {
                total = total * 1.07;  // начисляем 7%
            }

            System.out.println("Месяц = " + month + ", Сумма накоплений на текущий месяц = " + total);

            // Завершаем цикл, когда сумма достигает или превышает 12000000
            if (total >= 12000000) {
                break;
            }
        } while (true);  // бесконечный цикл с выходом через break


        System.out.println("Поздравляю, вы достигли 12000000 рублей!");

        // Задание 5
        int charge = 20; // текущий уровень заряда (начинается с 20%)
        int minute = 0;  // счетчик времени зарядки
        int overhets = 0; // Количество перегревов

        while (charge < 100 && overhets < 3) { // зарядка продолжается, пока заряд < 100% и перегревов < 3
            minute++; // увеличиваем счётчик времени на 1 минуту

            // Проверяем, наступил ли 10‑минутный интервал (перегрев)
            if (minute % 10 == 0) {
                overhets++; // подсчёт перегревов
                System.out.println("Перегрев на минуте " + minute + ". Зарядка приостановлена на 2 минуты.");
                minute += 2; // добавляем 2 минуты к общему времени из‑за перегрева
                continue; // при перегреве не увеличиваем заряд, переходим к следующей итерации
            }

            // В остальных случаях прибавляем к заряду 2%
            charge += 2;

            // Ограничиваем заряд 100%, чтобы не превысить максимум
            if (charge > 100) {
                charge = 100;
            }
        }

        // После завершения цикла выводим итоговое сообщение
        if (overhets >= 3) {
            System.out.println("Зарядка прекращена. Текущий заряд: " + charge + "%");
        } else {
            System.out.println("Зарядка завершена успешно. Финальный заряд: " + charge + "%");
        }
        System.out.println("Времени понадобилось " + minute + " минут.");

        // Закрываем Scanner только один раз — в конце программы
        scanner.close();
    }
   }

