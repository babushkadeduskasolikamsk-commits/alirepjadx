package androidx.datastore.core;

/* renamed from: androidx.datastore.core.d */
/* loaded from: classes.dex */
public final class C1755d extends AbstractC1780v {

    /* renamed from: b */
    public final Object f6568b;

    /* renamed from: c */
    public final int f6569c;

    public C1755d(Object obj, int i11, int i12) {
        super(i12, null);
        this.f6568b = obj;
        this.f6569c = i11;
    }

    /* renamed from: b */
    public final void m7997b() {
        Object obj = this.f6568b;
        if ((obj != null ? obj.hashCode() : 0) != this.f6569c) {
            throw new IllegalStateException("Data in DataStore was mutated but DataStore is only compatible with Immutable types.");
        }
    }

    /* renamed from: c */
    public final Object m7998c() {
        return this.f6568b;
    }
}
