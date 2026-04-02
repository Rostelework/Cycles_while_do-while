public class Main {
    public static void main(String[] args) {

        System.out.println();
        System.out.println("Задача 1");
        int firstFriday = 6;
        for (int day = firstFriday; day <= 31; day += 7) {
            System.out.println("Сегодня пятница, " + day + "-е число. Необходимо подготовить отчет.");
        }

        System.out.println();
        System.out.println("Задача 2");
        int totalDistance = 42195;
        int step = 500;
        int distanceCovered = 0; // пройденная дистанция
        int serialNumber = 1;

        System.out.println("Первая версия программы с использованием цикла: do-while");
        do {
            int remainingDistance_1 = totalDistance - distanceCovered;
            System.out.println(serialNumber + ". Держитесь! Осталось " + remainingDistance_1 + " метров");
            distanceCovered += step;
            serialNumber++;
        } while (distanceCovered < totalDistance);

        System.out.println();
        System.out.println("Вторая версия программы с использованием цикла: for");
        distanceCovered = 0;
        serialNumber = 0;
        for (; distanceCovered < totalDistance; distanceCovered += step) {
            int remainingDistance_2 = totalDistance - distanceCovered;
            serialNumber++;
            System.out.println(serialNumber + ". Держитесь! Осталось " + remainingDistance_2 + " метров");
        }

        System.out.println();
        System.out.println("Задача 3");
        int budget = 600;
        int dailyCost = 100;
        int day = 1;

        System.out.println("Первая версия программы с использованием цикла: while");
        while (budget >= dailyCost) {
            if (day % 5 == 0) {
                System.out.println("День " + day + ": Пятый день - парковка бесплатная. Остаток бюджета: " + budget + " Р");
                day++;
                continue;
            }
            budget -= dailyCost;
            System.out.println("День " + day + ": Оплачено " + dailyCost + ". Остаток бюджета: " + budget + " Р");
            day++;
        }

        System.out.println();
        System.out.println("Вторая версия программы с использованием цикла: for");
        budget = 600;
        day = 1;
        for (; budget >= dailyCost; day++) {
            if (day % 5 == 0) {
                System.out.println("День " + day + ": Пятый день - парковка бесплатная. Остаток бюджета: " + budget + " Р");
                continue;
            }
            budget -= dailyCost;
            System.out.println("День " + day + ": Оплачено " + dailyCost + ". Остаток бюджета: " + budget + " Р");
        }

        System.out.println();
        System.out.println("Задача 4");
        int targetSum = 12_000_000;
        int monthly = 15_000;
        double total = 0;
        double percent = 7D / 100;
        int month = 0;
        while (true) {
            month++;
            total += monthly;
            if (month % 6 == 0) {
                double interest = total * percent;
                total += interest;
            }
            System.out.printf("%5d | %,12.2f ₽%n", month, total);
            if (total >= targetSum) {
                break;
            }
        }

        System.out.println();
        System.out.println("Задача 5");
        int charge = 20;
        int minute = 0;
        int overheats = 0;
        while (charge < 100 && overheats < 3) {
            minute++;
            if (minute % 10 == 0) {
                overheats++;
                System.out.printf("%d мин: ПЕРЕГРЕВ #%d (заряд %d%%)%n", minute, overheats, charge);
                minute += 2;
                if (overheats >= 3) {
                    System.out.printf("Зарядка прекращена. Текущий заряд: %d%%%n", charge);
                    break;
                }
                continue;
            }
            charge += 2;
            if (charge > 100) charge = 100;
            if (charge == 100) {
                System.out.printf("%d мин: Заряд достиг 100%%!%n", minute);
            }
        }
        System.out.printf("Время зарядки составило %d минут%n", minute);
    }
}