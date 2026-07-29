//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
    Scanner scanner = new Scanner(System.in);
    int[][] sales = {{100, 150, 70}, {88, 92, 103}, {75, 45, 90}, {65, 95, 175}};
    String[] quarters = {"Q1", "Q2", "Q3", "Q4"};
    String[] shoeBrands = {"NIKE", "ADIDAS", "REEBOK"};


    System.out.println("****************************************************************");
    System.out.println("ULTIMATE SHOE SALES");
    System.out.println("****************************************************************");

    System.out.printf("%-18s", "");
    for (int shoeBrand = 0; shoeBrand < shoeBrands.length; shoeBrand++) {
        System.out.printf("%-8s", shoeBrands[shoeBrand]);

    }
    System.out.println();
    for (int quarter = 0; quarter < sales.length; quarter++) {
        System.out.printf("%-18s", quarters[quarter]);
        for (int shoeBrand = 0; shoeBrand < sales[quarter].length; shoeBrand++) {
            System.out.printf("%-8d", sales[quarter][shoeBrand]);
        }
        System.out.println();

    }
    System.out.println();
    System.out.println("****************************************************************");
    System.out.printf("%-18s", "ToTAL:");
    for (int shoeBrand = 0; shoeBrand < shoeBrands.length; shoeBrand++) {
        int total = 0;
        for (int quarter = 0; quarter < sales.length; quarter++) {
            total += sales[quarter][shoeBrand];
        }
        System.out.println();

    }
    System.out.printf("%-18s", "AVERAGE");
    for (int shoeBrand = 0; shoeBrand < shoeBrands.length; shoeBrand++) {
        int total = 0;
        for (int quarter = 0; quarter < sales.length; quarter++) {
            total += sales[quarter][shoeBrand];
        }
        double average = total / (double) sales.length;
        System.out.printf("%-8.1f", average);
    }
    System.out.println();

    System.out.printf("%-18s", "MIN");
    for (int shoeBrand = 0; shoeBrand < shoeBrands.length; shoeBrand++) {
        int minimum = sales[0][shoeBrand];
        for (int quarter = 0; quarter < sales.length; quarter++) {
            if (sales[quarter][shoeBrand] < minimum) {
                minimum = sales[quarter][shoeBrand];
            }
        }
        System.out.printf("%-8d", minimum);
    }
    System.out.println();

    System.out.printf("%-18s", "MAX");
    for (int shoeBrand = 0; shoeBrand < shoeBrands.length; shoeBrand++) {
        int maximum = sales[0][shoeBrand];
        for (int quarter = 0; quarter < sales.length; quarter++) {
            if (sales[quarter][shoeBrand] < maximum) {
                maximum = sales[quarter][shoeBrand];

            }

        }
        System.out.printf("%-8d", maximum);
    }
    System.out.println();
    System.out.println("****************************************************************");
}


