package p270hh;

import p005a1.AbstractC0051k;

/* renamed from: hh.d */
/* loaded from: classes.dex */
public interface InterfaceC15129d {

    /* renamed from: hh.d$a */
    public static final class a implements InterfaceC15129d {

        /* renamed from: a */
        public final int f44774a;

        /* renamed from: b */
        public final long f44775b;

        public a(int i11, long j11) {
            this.f44774a = i11;
            this.f44775b = j11;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            return this.f44774a == aVar.f44774a && this.f44775b == aVar.f44775b;
        }

        public int hashCode() {
            return (this.f44774a * 31) + AbstractC0051k.m126a(this.f44775b);
        }

        public String toString() {
            return "RetryStarted(attempt=" + this.f44774a + ", delay=" + this.f44775b + ")";
        }
    }

    /* renamed from: hh.d$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC15129d {

        /* renamed from: a */
        public static final b f44776a = new b();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof b);
        }

        public int hashCode() {
            return -1256137747;
        }

        public String toString() {
            return "Skipped";
        }
    }
}
