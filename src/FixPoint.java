public class FixPoint {
    /**
     *  <A.B> <округление> <число>
     *  <A.B> <округление> <операция> <число1> <число2>
     */
    public static void main(String[] args) {

        var arg = Arg.Parse(String.join(" ", args));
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
        System.out.println(Func.toString(Func.trim(result, arg), arg));
    }
}

