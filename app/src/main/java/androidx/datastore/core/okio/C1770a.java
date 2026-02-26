package androidx.datastore.core.okio;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.datastore.core.okio.a */
/* loaded from: classes.dex */
public final class C1770a {

    /* renamed from: a */
    public final AtomicBoolean f6595a;

    public C1770a(boolean z11) {
        this.f6595a = new AtomicBoolean(z11);
    }

    /* renamed from: a */
    public final boolean m8026a() {
        return this.f6595a.get();
    }

    /* renamed from: b */
    public final void m8027b(boolean z11) {
        this.f6595a.set(z11);
    }
}
