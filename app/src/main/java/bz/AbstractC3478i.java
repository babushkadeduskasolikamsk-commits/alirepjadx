package bz;

import bz.C3471b;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* renamed from: bz.i */
/* loaded from: classes.dex */
public abstract class AbstractC3478i {

    /* renamed from: bz.i$a */
    public static abstract class a {
        /* renamed from: a */
        public final a m15428a(String str, int i11) {
            mo15384e().put(str, String.valueOf(i11));
            return this;
        }

        /* renamed from: b */
        public final a m15429b(String str, long j11) {
            mo15384e().put(str, String.valueOf(j11));
            return this;
        }

        /* renamed from: c */
        public final a m15430c(String str, String str2) {
            mo15384e().put(str, str2);
            return this;
        }

        /* renamed from: d */
        public abstract AbstractC3478i mo15383d();

        /* renamed from: e */
        public abstract Map mo15384e();

        /* renamed from: f */
        public abstract a mo15385f(Map map);

        /* renamed from: g */
        public abstract a mo15386g(Integer num);

        /* renamed from: h */
        public abstract a mo15387h(C3477h c3477h);

        /* renamed from: i */
        public abstract a mo15388i(long j11);

        /* renamed from: j */
        public abstract a mo15389j(byte[] bArr);

        /* renamed from: k */
        public abstract a mo15390k(byte[] bArr);

        /* renamed from: l */
        public abstract a mo15391l(Integer num);

        /* renamed from: m */
        public abstract a mo15392m(String str);

        /* renamed from: n */
        public abstract a mo15393n(String str);

        /* renamed from: o */
        public abstract a mo15394o(long j11);
    }

    /* renamed from: a */
    public static a m15422a() {
        return new C3471b.b().mo15385f(new HashMap());
    }

    /* renamed from: b */
    public final String m15423b(String str) {
        String str2 = (String) mo15373c().get(str);
        return str2 == null ? "" : str2;
    }

    /* renamed from: c */
    public abstract Map mo15373c();

    /* renamed from: d */
    public abstract Integer mo15374d();

    /* renamed from: e */
    public abstract C3477h mo15375e();

    /* renamed from: f */
    public abstract long mo15376f();

    /* renamed from: g */
    public abstract byte[] mo15377g();

    /* renamed from: h */
    public abstract byte[] mo15378h();

    /* renamed from: i */
    public final int m15424i(String str) {
        String str2 = (String) mo15373c().get(str);
        if (str2 == null) {
            return 0;
        }
        return Integer.valueOf(str2).intValue();
    }

    /* renamed from: j */
    public final long m15425j(String str) {
        String str2 = (String) mo15373c().get(str);
        if (str2 == null) {
            return 0L;
        }
        return Long.valueOf(str2).longValue();
    }

    /* renamed from: k */
    public final Map m15426k() {
        return Collections.unmodifiableMap(mo15373c());
    }

    /* renamed from: l */
    public abstract Integer mo15379l();

    /* renamed from: m */
    public abstract String mo15380m();

    /* renamed from: n */
    public abstract String mo15381n();

    /* renamed from: o */
    public abstract long mo15382o();

    /* renamed from: p */
    public a m15427p() {
        return new C3471b.b().mo15393n(mo15381n()).mo15386g(mo15374d()).mo15391l(mo15379l()).mo15392m(mo15380m()).mo15389j(mo15377g()).mo15390k(mo15378h()).mo15387h(mo15375e()).mo15388i(mo15376f()).mo15394o(mo15382o()).mo15385f(new HashMap(mo15373c()));
    }
}
