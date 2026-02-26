package p315j$.util.stream;

import java.util.Collections;
import java.util.EnumSet;
import java.util.List;
import java.util.Set;
import p315j$.time.C16944d;

/* loaded from: classes2.dex */
public final class Collectors {

    /* renamed from: a */
    public static final Set f49916a;

    static {
        EnumC17260g enumC17260g = EnumC17260g.CONCURRENT;
        EnumC17260g enumC17260g2 = EnumC17260g.UNORDERED;
        EnumC17260g enumC17260g3 = EnumC17260g.IDENTITY_FINISH;
        Collections.unmodifiableSet(EnumSet.of(enumC17260g, enumC17260g2, enumC17260g3));
        Collections.unmodifiableSet(EnumSet.of(enumC17260g, enumC17260g2));
        f49916a = Collections.unmodifiableSet(EnumSet.of(enumC17260g3));
        Collections.unmodifiableSet(EnumSet.of(enumC17260g2, enumC17260g3));
        Set set = Collections.EMPTY_SET;
        Collections.unmodifiableSet(EnumSet.of(enumC17260g2));
    }

    public static <T> Collector<T, ?, List<T>> toList() {
        return new C17275j(new C16944d(14), new C16944d(15), new C16944d(18), f49916a);
    }

    /* renamed from: a */
    public static void m56359a(double[] dArr, double d11) {
        double d12 = d11 - dArr[1];
        double d13 = dArr[0];
        double d14 = d13 + d12;
        dArr[1] = (d14 - d13) - d12;
        dArr[0] = d14;
    }
}
