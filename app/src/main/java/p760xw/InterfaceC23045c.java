package p760xw;

/* renamed from: xw.c */
/* loaded from: classes.dex */
public interface InterfaceC23045c {

    /* renamed from: xw.c$a */
    public static final class a implements InterfaceC23045c {

        /* renamed from: a */
        public static final a f68411a = new a();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof a);
        }

        public int hashCode() {
            return -1596035529;
        }

        public String toString() {
            return "Fill";
        }
    }

    /* renamed from: xw.c$b */
    public static final class b implements InterfaceC23045c {

        /* renamed from: a */
        public final int f68412a;

        public b(int i11) {
            this.f68412a = i11;
        }

        /* renamed from: a */
        public final int m72978a() {
            return this.f68412a;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof b) && this.f68412a == ((b) obj).f68412a;
        }

        public int hashCode() {
            return this.f68412a;
        }

        public String toString() {
            return "Fixed(value=" + this.f68412a + ")";
        }
    }

    /* renamed from: xw.c$c */
    public static final class c implements InterfaceC23045c {

        /* renamed from: a */
        public static final c f68413a = new c();

        public boolean equals(Object obj) {
            return this == obj || (obj instanceof c);
        }

        public int hashCode() {
            return -1865578363;
        }

        public String toString() {
            return "Original";
        }
    }
}
