
class Main {
    public static void main(String[] args) {

        int n = 101001;
        int octal = 0;
        int place = 1;

        while (n > 0) {
            int r = n % 1000;
            int sum = 0;

            for (int i = 0; i < 3; i++) {
                int k = r % 10;
                int h = (int)Math.pow(2, i);

                sum = sum + k * h;
                r = r / 10;
            }

            octal = octal + sum * place;
            place = place * 10;

            n = n / 1000;
        }

        System.out.println("Octal: " + octal);
    }
}
