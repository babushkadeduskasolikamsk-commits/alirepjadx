package we0;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: we0.b */
/* loaded from: classes3.dex */
public final class C22740b {

    /* renamed from: a */
    public final Map f67585a = new LinkedHashMap();

    /* renamed from: we0.b$a */
    public static final class a {

        /* renamed from: a */
        public final String f67586a;

        /* renamed from: b */
        public final List f67587b;

        /* renamed from: c */
        public double f67588c;

        /* renamed from: d */
        public long f67589d;

        /* renamed from: e */
        public double f67590e;

        /* renamed from: f */
        public double f67591f;

        public a(String name, List labels) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(labels, "labels");
            this.f67586a = name;
            this.f67587b = labels;
            this.f67590e = Double.MAX_VALUE;
            this.f67591f = Double.MIN_VALUE;
        }

        /* renamed from: a */
        public final Double m72363a() {
            double d11 = this.f67588c;
            if (d11 == 0.0d) {
                return null;
            }
            long j11 = this.f67589d;
            if (j11 == 0) {
                return null;
            }
            return Double.valueOf(d11 / j11);
        }

        /* renamed from: b */
        public final List m72364b() {
            return this.f67587b;
        }

        /* renamed from: c */
        public final Double m72365c() {
            Double dValueOf = Double.valueOf(this.f67591f);
            if (dValueOf.doubleValue() == Double.MIN_VALUE) {
                return null;
            }
            return dValueOf;
        }

        /* renamed from: d */
        public final Double m72366d() {
            Double dValueOf = Double.valueOf(this.f67590e);
            if (dValueOf.doubleValue() == Double.MAX_VALUE) {
                return null;
            }
            return dValueOf;
        }

        /* renamed from: e */
        public final String m72367e() {
            return this.f67586a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return Intrinsics.areEqual(this.f67586a, aVar.f67586a) && Intrinsics.areEqual(this.f67587b, aVar.f67587b);
        }

        /* renamed from: f */
        public final void m72368f(double d11) {
            this.f67590e = Math.min(this.f67590e, d11);
            this.f67591f = Math.max(this.f67591f, d11);
            this.f67588c += d11;
            this.f67589d++;
        }

        public int hashCode() {
            return (this.f67586a.hashCode() * 31) + this.f67587b.hashCode();
        }

        public String toString() {
            return "Data(name=" + this.f67586a + ", labels=" + this.f67587b + ")";
        }
    }

    /* renamed from: a */
    public final void m72361a(String name, List labels, double d11) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(labels, "labels");
        Map map = this.f67585a;
        String str = name + CollectionsKt.joinToString$default(labels, null, null, null, 0, null, null, 63, null);
        Object aVar = map.get(str);
        if (aVar == null) {
            aVar = new a(name, labels);
            map.put(str, aVar);
        }
        ((a) aVar).m72368f(d11);
    }

    /* renamed from: b */
    public final List m72362b() {
        List list = CollectionsKt.toList(this.f67585a.values());
        this.f67585a.clear();
        return list;
    }
}
