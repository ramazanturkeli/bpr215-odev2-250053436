public class SearchTools {
    public static int inspectedCount = 0;

    // Temel durum (base case): index dizinin sonuna ulastiginda (index >= runners.length) 0 doner.
    // Kuculme adimi: Her cagrida index 1 artirilarak kalan dizi boyutu 1 azaltilir.
    public static long totalSeconds(Runner[] runners, int index) {
        if (index >= runners.length) {
            return 0;
        }
        return runners[index].getFinishSeconds() + totalSeconds(runners, index + 1);
    }

    // Temel durum (base case): Dizinin son elemanina (index == runners.length - 1) ulasildiginda o kosucu doner.
    // Kuculme adimi: index 1 artirilarak kalan elemanlarin en hizlisi bulunur ve mevcut kosucuyla kiyaslanir.
    public static Runner fastest(Runner[] runners, int index) {
        if (index == runners.length - 1) {
            return runners[index];
        }
        Runner bestRest = fastest(runners, index + 1);
        if (runners[index].compareTo(bestRest) <= 0) {
            return runners[index];
        }
        return bestRest;
    }

    // Temel durum (base case): index dizinin sonunu gectiginde (index >= runners.length) 0 doner.
    // Kuculme adimi: Mevcut kosucunun sehri eslesiyorsa 1 eklenir ve index + 1 ile problem kucultulur.
    public static int countByCity(Runner[] runners, int index, String city) {
        if (index >= runners.length) {
            return 0;
        }
        int match = runners[index].getCity().equals(city) ? 1 : 0;
        return match + countByCity(runners, index + 1, city);
    }

    // Temel durum (base case): low > high oldugunda aranan eleman yok demektir (-1 doner); ortadaki eslesirse middle doner.
    // Kuculme adimi: Ortadaki gogus numarasina gore arama araligi sol (middle - 1) veya sag (middle + 1) yariya indirilir.
    public static int binarySearchByBib(Runner[] sortedByBib, int bib, int low, int high) {
        if (low > high) {
            return -1;
        }
        int middle = low + (high - low) / 2;
        inspectedCount++;
        int currentBib = sortedByBib[middle].getBibNumber();

        if (currentBib == bib) {
            return middle;
        } else if (bib < currentBib) {
            return binarySearchByBib(sortedByBib, bib, low, middle - 1);
        } else {
            return binarySearchByBib(sortedByBib, bib, middle + 1, high);
        }
    }

    public static int linearSearchByName(Runner[] runners, String name) {
        for (int i = 0; i < runners.length; i++) {
            inspectedCount++;
            if (runners[i].getName().equals(name)) {
                return i;
            }
        }
        return -1;
    }
}
