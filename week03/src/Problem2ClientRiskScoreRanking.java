import java.util.*;

class Client {
    String name;
    int riskScore;
    double accountBalance;

    public Client(String name, int riskScore, double accountBalance) {
        this.name = name;
        this.riskScore = riskScore;
        this.accountBalance = accountBalance;
    }

    public String toString() {
        return name + ":" + riskScore;
    }
}

public class Problem2ClientRiskScoreRanking {

    // 🔵 Bubble Sort (Ascending)
    public static void bubbleSort(Client[] arr) {
        int n = arr.length;
        int swaps = 0;

        System.out.println("Bubble Sort (Ascending):");

        for (int i = 0; i < n - 1; i++) {
            boolean swapped = false;

            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j].riskScore > arr[j + 1].riskScore) {

                    // swap
                    Client temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;

                    swaps++;

                    System.out.print("Swap: ");
                    printArray(arr);

                    swapped = true;
                }
            }

            if (!swapped) break;
        }

        System.out.println("Sorted (Ascending):");
        printArray(arr);
        System.out.println("Total Swaps: " + swaps);
    }

    // 🟢 Insertion Sort (Descending)
    public static void insertionSort(Client[] arr) {
        for (int i = 1; i < arr.length; i++) {
            Client key = arr[i];
            int j = i - 1;

            while (j >= 0 && compare(arr[j], key) < 0) {
                arr[j + 1] = arr[j];
                j--;
            }

            arr[j + 1] = key;
        }

        System.out.println("\nInsertion Sort (Descending):");
        printArray(arr);
    }

    // Comparator
    public static int compare(Client c1, Client c2) {
        if (c1.riskScore != c2.riskScore) {
            return Integer.compare(c1.riskScore, c2.riskScore);
        }
        return Double.compare(c1.accountBalance, c2.accountBalance);
    }

    // 🔴 Top N Clients
    public static void topRiskClients(Client[] arr, int n) {
        System.out.println("\nTop " + n + " High Risk Clients:");
        for (int i = 0; i < Math.min(n, arr.length); i++) {
            System.out.println(arr[i].name + " (" + arr[i].riskScore + ")");
        }
    }

    // Print helper
    public static void printArray(Client[] arr) {
        for (Client c : arr) {
            System.out.print("[" + c + "] ");
        }
        System.out.println();
    }

    public static void main(String[] args) {

        Client[] clients = {
                new Client("clientC", 80, 5000),
                new Client("clientA", 20, 2000),
                new Client("clientB", 50, 3000)
        };

        Client[] bubbleArr = clients.clone();
        Client[] insertionArr = clients.clone();

        bubbleSort(bubbleArr);
        insertionSort(insertionArr);
        topRiskClients(insertionArr, 3);
    }
}