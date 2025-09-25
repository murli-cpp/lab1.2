public class Func {
    public static long trim(long i, Arg arg) {
        return fillHighBits(i & arg.mask, arg);
    }

    public static long fillHighBits(long i, Arg arg) {
        if ((i & arg.singMask) == 0)
            return i;
        return i | ~arg.mask;
    }

    public static long mul(long a, long b, Arg arg) {
        return divInternal(a * b, 1L << arg.B, arg);
    }

    public static long div(long a, long b, Arg arg) {
        return divInternal(a << arg.B, b, arg);
    }

    private static long divInternal(long a, long b, Arg arg) {
        long intg = a / b;
        long rem = Math.abs(a) % Math.abs(b);
        if (rem == 0) {
            return intg;
        }
        var isPositive = intg == 0 ? a > 0 && b > 0 || a < 0 && b < 0 : intg > 0;
        return switch (arg.rounding) {
            case TOWARD_ZERO -> intg;
            case TOWARD_POS_INFINITY -> isPositive ? intg + 1 : intg;
            case TOWARD_NEG_INFINITY -> isPositive ? intg : intg - 1;
            case TOWARD_NEAREST_EVEN -> {
                if (rem * 2 == Math.abs(b)) {
                    if (intg % 2 == 0) {
                        yield intg;
                    } else {
                        yield isPositive ? intg + 1 : intg - 1;
                    }
                } else if (rem * 2 < Math.abs(b)) {
                    yield intg;
                } else {
                    yield isPositive ? intg + 1 : intg - 1;
                }
            }
        };
    }
    public static String toString(long i, Arg arg) {
        var isPositive = i >= 0;
        var abs = Math.abs(i);
        var intg = abs >> arg.B;
        var flt = Math.abs(Func.divInternal((isPositive ? 1000 : -1000) * (abs & arg.maskB), (1L << (arg.B)), arg));
        return String.format("%s%d.%03d%n", isPositive ? "" : "-", intg, flt);
    }
}
