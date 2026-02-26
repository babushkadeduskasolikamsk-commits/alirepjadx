package p384l6;

import coil.memory.MemoryCache;
import coil.util.AbstractC3819c;

/* renamed from: l6.d */
/* loaded from: classes3.dex */
public final class C18876d implements MemoryCache {

    /* renamed from: a */
    public final InterfaceC18879g f55054a;

    /* renamed from: b */
    public final InterfaceC18880h f55055b;

    public C18876d(InterfaceC18879g interfaceC18879g, InterfaceC18880h interfaceC18880h) {
        this.f55054a = interfaceC18879g;
        this.f55055b = interfaceC18880h;
    }

    @Override // coil.memory.MemoryCache
    /* renamed from: a */
    public void mo16309a(int i11) {
        this.f55054a.mo60680a(i11);
        this.f55055b.mo60683a(i11);
    }

    @Override // coil.memory.MemoryCache
    /* renamed from: b */
    public MemoryCache.C3783b mo16310b(MemoryCache.Key key) {
        MemoryCache.C3783b c3783bMo60681b = this.f55054a.mo60681b(key);
        return c3783bMo60681b == null ? this.f55055b.mo60684b(key) : c3783bMo60681b;
    }

    @Override // coil.memory.MemoryCache
    /* renamed from: c */
    public void mo16311c(MemoryCache.Key key, MemoryCache.C3783b c3783b) {
        this.f55054a.mo60682c(MemoryCache.Key.m16312b(key, null, AbstractC3819c.m16513b(key.getExtras()), 1, null), c3783b.m16318a(), AbstractC3819c.m16513b(c3783b.m16319b()));
    }
}
