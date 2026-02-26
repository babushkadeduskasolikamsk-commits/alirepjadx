package dagger.internal;

import f90.InterfaceC14459a;

/* renamed from: dagger.internal.d */
/* loaded from: classes4.dex */
public final class C13998d implements InterfaceC13997c, InterfaceC14459a {

    /* renamed from: b */
    public static final C13998d f41504b = new C13998d(null);

    /* renamed from: a */
    public final Object f41505a;

    public C13998d(Object obj) {
        this.f41505a = obj;
    }

    /* renamed from: a */
    public static InterfaceC13997c m49562a(Object obj) {
        return new C13998d(AbstractC13999e.m49567c(obj, "instance cannot be null"));
    }

    /* renamed from: b */
    public static InterfaceC13997c m49563b(Object obj) {
        return obj == null ? m49564c() : new C13998d(obj);
    }

    /* renamed from: c */
    public static C13998d m49564c() {
        return f41504b;
    }

    @Override // ia0.InterfaceC15348a
    public Object get() {
        return this.f41505a;
    }
}
