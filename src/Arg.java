import java.util.Scanner;

public class Arg {
    /**
     * Первое число
     */
    public long a;
    public long b;
    public long A;
    public long B;
    public long W;
    public long mask;
    public long maskB;
    public long singMask;
    public Operation operation = Operation.NONE;
    public Rounding rounding;


    public static Arg Parse(String in) {
        Scanner scanner = new Scanner(in);
        scanner.useDelimiter("[.\\s]+");
        var arg = new Arg();
        arg.A = scanner.nextLong();
        arg.B = scanner.nextLong();
        arg.W = arg.A + arg.B;
        arg.mask = (1L << arg.W) - 1;
        arg.maskB = (1L << arg.B) - 1;
        arg.singMask = (1L << (arg.W - 1));
        arg.rounding = Rounding.values()[scanner.nextInt()];
        String unknown = scanner.next().toLowerCase();
        if (unknown.startsWith("0x")) {
            arg.a = Func.fillHighBits(Func.trim(Integer.parseInt(unknown.substring(2), 16), arg), arg);
        } else {
            arg.operation = Operation.fromString(unknown);
            arg.a = Func.fillHighBits(Func.trim(Integer.parseInt(scanner.next().substring(2), 16), arg), arg);
            arg.b = Func.fillHighBits(Func.trim(Integer.parseInt(scanner.next().substring(2), 16), arg), arg);

        }
        return arg;
    }
}



