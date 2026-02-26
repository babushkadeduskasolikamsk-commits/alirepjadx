package androidx.datastore.preferences.core;

import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: androidx.datastore.preferences.core.b */
/* loaded from: classes.dex */
public final class C1793b {

    /* renamed from: a */
    public final AtomicBoolean f6625a;

    public C1793b(boolean z11) {
        this.f6625a = new AtomicBoolean(z11);
    }

    /* renamed from: a */
    public final boolean m8105a() {
        return this.f6625a.get();
    }

    /* renamed from: b */
    public final void m8106b(boolean z11) {
        this.f6625a.set(z11);
    }
}
