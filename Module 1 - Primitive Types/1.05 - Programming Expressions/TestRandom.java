public class TestRandom {
    public static void main(String[] args) {
        System.out.println("Running 20 sample outputs:");
        System.out.println("============================");
        
        for (int test = 0; test < 20; test++) {
            int m = (int)(Math.random() * 5) + 1;
            double n = Math.random() * 5 + 1;
            double result = (int)((m * n) * 100) / 100.0;
            System.out.println(result);
        }
        
        System.out.println("\n\nNow checking specific values:");
        System.out.println("============================");
        
        // Run many iterations to find specific values
        boolean found7 = false;
        boolean found7_27 = false;
        boolean found27 = false;
        boolean found30_25 = false;
        
        double minFound = Double.MAX_VALUE;
        double maxFound = Double.MIN_VALUE;
        
        for (int i = 0; i < 1000000; i++) {
            int m = (int)(Math.random() * 5) + 1;
            double n = Math.random() * 5 + 1;
            double result = (int)((m * n) * 100) / 100.0;
            
            if (result < minFound) minFound = result;
            if (result > maxFound) maxFound = result;
            
            if (result == 7.0) found7 = true;
            if (result == 7.27) found7_27 = true;
            if (result == 27.0) found27 = true;
            if (result == 30.25) found30_25 = true;
        }
        
        System.out.println("After 1,000,000 iterations:");
        System.out.println("Minimum value found: " + minFound);
        System.out.println("Maximum value found: " + maxFound);
        System.out.println();
        System.out.println("Found 7.0? " + found7);
        System.out.println("Found 7.27? " + found7_27);
        System.out.println("Found 27.0? " + found27);
        System.out.println("Found 30.25? " + found30_25);
        
        System.out.println("\n\nNote about output format:");
        System.out.println("============================");
        System.out.println("7.0 displays as: " + (7.0));
        System.out.println("7.27 displays as: " + (7.27));
        System.out.println("27.0 displays as: " + (27.0));
    }
}

