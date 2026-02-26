package pg;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: pg.c */
/* loaded from: classes.dex */
public final class C20184c implements InterfaceC20182a {

    /* renamed from: a */
    public final InterfaceC20182a f59152a;

    /* renamed from: b */
    public a f59153b;

    /* renamed from: pg.c$a */
    public static final class a {

        /* renamed from: a */
        public final Object f59154a;

        public a(Object obj) {
            this.f59154a = obj;
        }

        /* renamed from: a */
        public final Object m64658a() {
            return this.f59154a;
        }
    }

    public C20184c(InterfaceC20182a delegate) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        this.f59152a = delegate;
    }

    @Override // pg.InterfaceC20182a
    /* renamed from: a */
    public synchronized void mo64655a(String id2) {
        try {
            Intrinsics.checkNotNullParameter(id2, "id");
            a aVar = this.f59153b;
            if (Intrinsics.areEqual(id2, aVar != null ? (String) aVar.m64658a() : null)) {
                return;
            }
            this.f59153b = m64657c(id2);
            this.f59152a.mo64655a(id2);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // pg.InterfaceC20182a
    /* renamed from: b */
    public synchronized String mo64656b() {
        a aVar;
        try {
            if (this.f59153b == null) {
                this.f59153b = m64657c(this.f59152a.mo64656b());
            }
            aVar = this.f59153b;
        } catch (Throwable th2) {
            throw th2;
        }
        return aVar != null ? (String) aVar.m64658a() : null;
    }

    /* renamed from: c */
    public final a m64657c(String str) {
        return new a(str);
    }
}
