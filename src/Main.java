import java.util.Arrays;

public class Main {
    private static final long STUDENT_SEED = 250053436L;

    public static void main(String[] args) {
        // 1. Baslik satiri
        System.out.println("BPR215 Ödev 2 | Ramazan Faruk Türkeli | 250053436");
        System.out.println();

        // 2. 1000 kosucu uretimi ve ozyinelemeli metotlar
        Runner[] runners = RunnerGenerator.generate(1000, STUDENT_SEED);
        System.out.println("--- Ilk 5 Kosucu ---");
        for (int i = 0; i < 5; i++) {
            System.out.println(runners[i]);
        }

        long totalSec = SearchTools.totalSeconds(runners, 0);
        long avgSec = totalSec / runners.length;
        Runner fastestRunner = SearchTools.fastest(runners, 0);
        int alanyaCount = SearchTools.countByCity(runners, 0, "Alanya");

        System.out.println("\n--- Ozyinelemeli Analiz Sonuclari ---");
        System.out.println("Toplam sure (sn): " + totalSec);
        System.out.println("Ortalama sure (sn): " + avgSec);
        System.out.println("En hizli kosucu: " + fastestRunner);
        System.out.println("Alanya'dan katilan kosucu sayisi: " + alanyaCount);

        // 3. Arama deneyleri
        System.out.println("\n--- Arama Deneyleri ---");
        int existingBib = 1520;
        SearchTools.inspectedCount = 0;
        int foundBibIndex = SearchTools.binarySearchByBib(runners, existingBib, 0, runners.length - 1);
        System.out.println("Gogus No " + existingBib + " -> Indeks: " + foundBibIndex
                + ", Bakilan eleman: " + SearchTools.inspectedCount);

        int missingBib = 9999;
        SearchTools.inspectedCount = 0;
        int missingBibIndex = SearchTools.binarySearchByBib(runners, missingBib, 0, runners.length - 1);
        System.out.println("Gogus No " + missingBib + " -> Indeks: " + missingBibIndex
                + ", Bakilan eleman: " + SearchTools.inspectedCount);

        String lastRunnerName = runners[runners.length - 1].getName();
        SearchTools.inspectedCount = 0;
        int foundNameIndex = SearchTools.linearSearchByName(runners, lastRunnerName);
        System.out.println("Son kosucu adi (" + lastRunnerName + ") -> Indeks: " + foundNameIndex
                + ", Bakilan eleman: " + SearchTools.inspectedCount);

        String missingName = "Ali Veli";
        SearchTools.inspectedCount = 0;
        int missingNameIndex = SearchTools.linearSearchByName(runners, missingName);
        System.out.println("Olmayan ad (" + missingName + ") -> Indeks: " + missingNameIndex
                + ", Bakilan eleman: " + SearchTools.inspectedCount);

        // 4. Siralama deneyi (100, 1000, 10000)
        System.out.println("\n--- Siralama Deneyi ---");
        System.out.println("Boyut\tAlgoritma\tKarsilastirma\tSure (ms)\tDogrulama");
        int[] sizes = {100, 1000, 10000};

        for (int size : sizes) {
            Runner[] baseData = RunnerGenerator.generate(size, STUDENT_SEED);
            Runner[] expectedSorted = baseData.clone();
            Arrays.sort(expectedSorted);

            // Selection Sort
            Runner[] selCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long startSel = System.nanoTime();
            Sorter.selectionSort(selCopy);
            double selMs = (System.nanoTime() - startSel) / 1_000_000.0;
            long selComp = Sorter.comparisonCount;
            String selValid = verifySortedTimes(selCopy, expectedSorted) ? "doğru" : "hatalı";
            System.out.printf("%d\tSelection Sort\t%d\t%.3f\t%s%n", size, selComp, selMs, selValid);

            // Insertion Sort
            Runner[] insCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long startIns = System.nanoTime();
            Sorter.insertionSort(insCopy);
            double insMs = (System.nanoTime() - startIns) / 1_000_000.0;
            long insComp = Sorter.comparisonCount;
            String insValid = verifySortedTimes(insCopy, expectedSorted) ? "doğru" : "hatalı";
            System.out.printf("%d\tInsertion Sort\t%d\t%.3f\t%s%n", size, insComp, insMs, insValid);

            // Merge Sort
            Runner[] mrgCopy = baseData.clone();
            Sorter.comparisonCount = 0;
            long startMrg = System.nanoTime();
            Runner[] mrgResult = Sorter.mergeSort(mrgCopy);
            double mrgMs = (System.nanoTime() - startMrg) / 1_000_000.0;
            long mrgComp = Sorter.comparisonCount;
            String mrgValid = verifySortedTimes(mrgResult, expectedSorted) ? "doğru" : "hatalı";
            System.out.printf("%d\tMerge Sort\t%d\t%.3f\t%s%n", size, mrgComp, mrgMs, mrgValid);
        }

        // 5. Kararlilik deneyi
        System.out.println("\n--- Kararlilik Deneyi ---");
        Runner[] stabilityList = {
                new Runner(1001, "Ali", "Alanya", 12000),
                new Runner(1002, "Banu", "Konya", 11000),
                new Runner(1003, "Cem", "Alanya", 12000),
                new Runner(1004, "Duru", "İzmir", 10500),
                new Runner(1005, "Eda", "Antalya", 11000),
                new Runner(1006, "Fatih", "Ankara", 12000),
                new Runner(1007, "Gül", "Manavgat", 10500),
                new Runner(1008, "Hakan", "Alanya", 11000)
        };

        Runner[] selStability = stabilityList.clone();
        Sorter.selectionSort(selStability);
        System.out.println("Selection Sort Sonucu:");
        for (Runner r : selStability) {
            System.out.println(r);
        }

        Runner[] insStability = stabilityList.clone();
        Sorter.insertionSort(insStability);
        System.out.println("\nInsertion Sort Sonucu:");
        for (Runner r : insStability) {
            System.out.println(r);
        }

        // Rapor 2. Soru Denemesi (Ciktisini aldiktan sonra yorum satirina alindi)
        // Runner[] stackTest = RunnerGenerator.generate(100000, STUDENT_SEED);
        // System.out.println("100.000 toplam: " + SearchTools.totalSeconds(stackTest, 0));
    }

    private static boolean verifySortedTimes(Runner[] actual, Runner[] expected) {
        if (actual.length != expected.length) {
            return false;
        }
        for (int i = 0; i < actual.length; i++) {
            if (actual[i].getFinishSeconds() != expected[i].getFinishSeconds()) {
                return false;
            }
        }
        return true;
    }
}
