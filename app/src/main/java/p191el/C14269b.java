package p191el;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p005a1.AbstractC0051k;

/* renamed from: el.b */
/* loaded from: classes4.dex */
public final class C14269b {

    /* renamed from: a */
    public static final C14269b f42110a = new C14269b();

    /* renamed from: b */
    public static final Map f42111b = new LinkedHashMap();

    /* renamed from: el.b$a */
    public static final class a {

        /* renamed from: a */
        public final long f42112a;

        /* renamed from: b */
        public final long f42113b;

        public a(long j11, long j12) {
            this.f42112a = j11;
            this.f42113b = j12;
        }

        /* renamed from: a */
        public final long m50359a() {
            return this.f42113b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f42112a == aVar.f42112a && this.f42113b == aVar.f42113b;
        }

        public int hashCode() {
            return (AbstractC0051k.m126a(this.f42112a) * 31) + AbstractC0051k.m126a(this.f42113b);
        }

        public String toString() {
            return "Timer(start=" + this.f42112a + ", end=" + this.f42113b + ")";
        }
    }

    /* renamed from: a */
    public final long m50356a(String credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        a aVar = (a) f42111b.get(credential);
        if (aVar != null) {
            return aVar.m50359a();
        }
        return 0L;
    }

    /* renamed from: b */
    public final boolean m50357b(String credential) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        a aVar = (a) f42111b.get(credential);
        return aVar != null && System.currentTimeMillis() < aVar.m50359a();
    }

    /* renamed from: c */
    public final void m50358c(String credential, int i11) {
        Intrinsics.checkNotNullParameter(credential, "credential");
        long jCurrentTimeMillis = System.currentTimeMillis();
        f42111b.put(credential, new a(jCurrentTimeMillis, (i11 * 1000) + jCurrentTimeMillis));
    }
}
