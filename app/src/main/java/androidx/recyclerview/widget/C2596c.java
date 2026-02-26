package androidx.recyclerview.widget;

import androidx.recyclerview.widget.AbstractC2602i;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;

/* renamed from: androidx.recyclerview.widget.c */
/* loaded from: classes3.dex */
public final class C2596c {

    /* renamed from: a */
    public final Executor f9332a;

    /* renamed from: b */
    public final Executor f9333b;

    /* renamed from: c */
    public final AbstractC2602i.f f9334c;

    /* renamed from: androidx.recyclerview.widget.c$a */
    public static final class a {

        /* renamed from: d */
        public static final Object f9335d = new Object();

        /* renamed from: e */
        public static Executor f9336e;

        /* renamed from: a */
        public Executor f9337a;

        /* renamed from: b */
        public Executor f9338b;

        /* renamed from: c */
        public final AbstractC2602i.f f9339c;

        public a(AbstractC2602i.f fVar) {
            this.f9339c = fVar;
        }

        /* renamed from: a */
        public C2596c m12272a() {
            if (this.f9338b == null) {
                synchronized (f9335d) {
                    try {
                        if (f9336e == null) {
                            f9336e = Executors.newFixedThreadPool(2);
                        }
                    } catch (Throwable th2) {
                        throw th2;
                    }
                }
                this.f9338b = f9336e;
            }
            return new C2596c(this.f9337a, this.f9338b, this.f9339c);
        }
    }

    public C2596c(Executor executor, Executor executor2, AbstractC2602i.f fVar) {
        this.f9332a = executor;
        this.f9333b = executor2;
        this.f9334c = fVar;
    }

    /* renamed from: a */
    public Executor m12269a() {
        return this.f9333b;
    }

    /* renamed from: b */
    public AbstractC2602i.f m12270b() {
        return this.f9334c;
    }

    /* renamed from: c */
    public Executor m12271c() {
        return this.f9332a;
    }
}
