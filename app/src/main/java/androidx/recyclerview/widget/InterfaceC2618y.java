package androidx.recyclerview.widget;

import androidx.collection.C1399m;

/* renamed from: androidx.recyclerview.widget.y */
/* loaded from: classes3.dex */
public interface InterfaceC2618y {

    /* renamed from: androidx.recyclerview.widget.y$a */
    public static class a implements InterfaceC2618y {

        /* renamed from: a */
        public long f9552a = 0;

        /* renamed from: androidx.recyclerview.widget.y$a$a, reason: collision with other inner class name */
        public class C23509a implements d {

            /* renamed from: a */
            public final C1399m f9553a = new C1399m();

            public C23509a() {
            }

            @Override // androidx.recyclerview.widget.InterfaceC2618y.d
            /* renamed from: a */
            public long mo12512a(long j11) {
                Long lValueOf = (Long) this.f9553a.m5562f(j11);
                if (lValueOf == null) {
                    lValueOf = Long.valueOf(a.this.m12511b());
                    this.f9553a.mo5566m(j11, lValueOf);
                }
                return lValueOf.longValue();
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC2618y
        /* renamed from: a */
        public d mo12510a() {
            return new C23509a();
        }

        /* renamed from: b */
        public long m12511b() {
            long j11 = this.f9552a;
            this.f9552a = 1 + j11;
            return j11;
        }
    }

    /* renamed from: androidx.recyclerview.widget.y$b */
    public static class b implements InterfaceC2618y {

        /* renamed from: a */
        public final d f9555a = new a();

        /* renamed from: androidx.recyclerview.widget.y$b$a */
        public class a implements d {
            public a() {
            }

            @Override // androidx.recyclerview.widget.InterfaceC2618y.d
            /* renamed from: a */
            public long mo12512a(long j11) {
                return -1L;
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC2618y
        /* renamed from: a */
        public d mo12510a() {
            return this.f9555a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.y$c */
    public static class c implements InterfaceC2618y {

        /* renamed from: a */
        public final d f9557a = new a();

        /* renamed from: androidx.recyclerview.widget.y$c$a */
        public class a implements d {
            public a() {
            }

            @Override // androidx.recyclerview.widget.InterfaceC2618y.d
            /* renamed from: a */
            public long mo12512a(long j11) {
                return j11;
            }
        }

        @Override // androidx.recyclerview.widget.InterfaceC2618y
        /* renamed from: a */
        public d mo12510a() {
            return this.f9557a;
        }
    }

    /* renamed from: androidx.recyclerview.widget.y$d */
    public interface d {
        /* renamed from: a */
        long mo12512a(long j11);
    }

    /* renamed from: a */
    d mo12510a();
}
