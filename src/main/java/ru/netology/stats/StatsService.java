package ru.netology.stats;

public class StatsService {
    public int sumAllSales(long[] sales) {
        int sumAllSales = 0; // сумма всех продаж за все месяцы
        for (long s : sales) {
            sumAllSales += s;
        }
        return sumAllSales;
    }

    public int averageAllSales(long[] sales) {
        int averageAllSales = (int) sales[0];// средняя сумма всех продаж за все месяцы
        int sumAllSales = sumAllSales(sales);
        for (long s : sales) {
            averageAllSales = (int) (sumAllSales / sales.length);
        }
        return averageAllSales;
    }

    public int minSales(long[] sales) {
        int minMonth = 0; // номер месяца с мин продажами среди просмотренных ранее
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) { // значит, в рассматриваемом i-том месяце продаж меньше
                minMonth = i; // запомним его, как минимальный
            }
        }
        return minMonth + 1; // месяц нумеруется с 1, а индексы массива с 0,нужно сдвинуть ответ на 1
    }

    public int maxSales(long[] sales) {
        int maxMonth = 0; // номер месяца с макс продажами среди просмотренных ранее
        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) { // значит, в рассматриваемом i-том месяце продаж больше
                maxMonth = i; // запомним его, как максимальный
            }
        }
        return maxMonth + 1; // месяц нумеруется с 1, а индексы массива с 0,нужно сдвинуть ответ на 1
    }

    public int underAverageSales(long[] sales) {
        int underAverage = 0;// количество месяцев, где средняя сумма продаж ниже среднего за 12 мес
        int averageAllSales = averageAllSales(sales);
        for (long s : sales) {
            if (s < averageAllSales) {
                underAverage++;
            }
        }

        return underAverage;
    }

    public int overAverageSales(long[] sales) {
        int overAverage = 0;// количество месяцев, где средняя сумма продаж выше среднего за 12 мес
        int averageAllSales = averageAllSales(sales);
        for (long s : sales) {
            if (s > averageAllSales) {
                overAverage++;
            }
        }

        return overAverage;
    }

}