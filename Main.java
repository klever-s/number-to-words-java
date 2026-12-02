public class Main {
    public static void main(String[] args) {
        if (args.length == 0) {
            System.out.println("Введите число от 0 до 999");
            return;
        }
        String p = args[0];
        String word = "";
        if (!p.matches("\\d+")) {
            System.out.println("Введите целое положительное число");
            return;
        }
        int k = chislo(p);
        if (k > 999) {
            System.out.println("Число должно быть от 0 до 999");
            return;
        }
        String[] sto = {"", "сто ", "двести ", "триста ", "четыреста ", "пятьсот ", "шестьсот ", "семьсот ", "восемьсот ", "девятьсот "};
        String[] des = {"", "", "двадцать ", "тридцать ", "сорок ", "пятьдесят ", "шестьдесят ", "семьдесят ", "восемьдесят ", "девяносто "};
        String[] edin = {"", "один", "два", "три", "четыре", "пять", "шесть", "семь", "восемь", "девять"};
        int stot = k / 100;
        int dest = k % 100 / 10;
        int edint = k % 10;
        if(k % 100 >= 10 && k % 100 <= 19){
            word = sto[stot] + priziv(k % 100);
        }
            else if(k==0){
                word = "ноль";
        }
                else {
                    word = sto[stot] + des[dest] + edin[edint];
        }
        System.out.println(word);
    }
    static int chislo(String p) {
        char c;
        int k;
        int z = 0;
        for (int i = 0; i < p.length(); i++) {
            c = p.charAt(i);
            if (c >= '0' && c <= '9') {
                k = (int) Math.pow(10, p.length() - 1 - i);
                if (k == 0) {
                    k = 1;
                }
                z += k * (c - '0');
            }
        }
        return z;
    }
    static String priziv(int k) {
        switch (k) {
            case 10:
                return "десять ";
            case 11:
                return "одиннадцать ";
            case 12:
                return "двенадцать ";
            case 13:
                return "тринадцать ";
            case 14:
                return "четырнадцать ";
            case 15:
                return "пятнадцать ";
            case 16:
                return "шестнадцать ";
            case 17:
                return "семнадцать ";
            case 18:
                return "восемнадцать ";
            case 19:
                return "девятнадцать ";
            default:
                return "";
        }
    }
}