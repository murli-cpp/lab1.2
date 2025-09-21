public class FixPoint {
    /**
     *  <A.B> <округление> <число>
     *  <A.B> <округление> <операция> <число1> <число2>
     */
    public static void main(String[] args) {

        var arg = Arg.Parse(String.join(" ", args));
        System.out.println(Long.toHexString(arg.a) + " / " + Long.toBinaryString(arg.a) + " / " + Func.toString(Func.trim(arg.a, arg), arg));
        System.out.println(arg.operation);
        System.out.println(Long.toHexString(arg.b) + " / " + Long.toBinaryString(arg.b) + " / " + Func.toString(Func.trim(arg.b, arg), arg));
        System.out.println("=");
        long result = switch (arg.operation) {
            case NONE -> arg.a;
            case SUM -> arg.a + arg.b;
            case SUB -> arg.a - arg.b;
            case MUL -> Func.mul(arg.a, arg.b, arg);
            case DIV -> {
                if (arg.b == 0) {
                    System.out.print("div_by_zero");
                    System.exit(0);
                }
                yield Func.div(arg.a, arg.b, arg);
            }
        };
        System.out.println(Long.toHexString(result) + " / " + Long.toBinaryString(result) + " / " + Func.toString(Func.trim(result, arg), arg));
        System.out.println(Func.toString(Func.trim(result, arg), arg));
    }
}

