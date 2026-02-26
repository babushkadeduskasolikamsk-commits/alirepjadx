package androidx.webkit;

import java.util.concurrent.Executor;

/* renamed from: androidx.webkit.a */
/* loaded from: classes3.dex */
public final class C2875a {

    /* renamed from: a */
    public final Executor f10429a;

    /* renamed from: b */
    public final boolean f10430b;

    /* renamed from: androidx.webkit.a$b */
    public static final class b {

        /* renamed from: a */
        public final Executor f10431a;

        /* renamed from: b */
        public boolean f10432b = true;

        public b(Executor executor) {
            this.f10431a = executor;
        }

        /* renamed from: a */
        public C2875a m13570a() {
            return new C2875a(this.f10431a, this.f10432b);
        }
    }

    /* renamed from: a */
    public Executor m13568a() {
        return this.f10429a;
    }

    /* renamed from: b */
    public boolean m13569b() {
        return this.f10430b;
    }

    public C2875a(Executor executor, boolean z11) {
        this.f10429a = executor;
        this.f10430b = z11;
    }
}
