package p384l6;

import android.graphics.Bitmap;
import coil.memory.MemoryCache;
import coil.util.AbstractC3817a;
import java.util.Map;

/* renamed from: l6.a */
/* loaded from: classes3.dex */
public final class C18873a implements InterfaceC18879g {

    /* renamed from: a */
    public final InterfaceC18880h f55050a;

    public C18873a(InterfaceC18880h interfaceC18880h) {
        this.f55050a = interfaceC18880h;
    }

    @Override // p384l6.InterfaceC18879g
    /* renamed from: b */
    public MemoryCache.C3783b mo60681b(MemoryCache.Key key) {
        return null;
    }

    @Override // p384l6.InterfaceC18879g
    /* renamed from: c */
    public void mo60682c(MemoryCache.Key key, Bitmap bitmap, Map map) {
        this.f55050a.mo60685c(key, bitmap, map, AbstractC3817a.m16506a(bitmap));
    }

    @Override // p384l6.InterfaceC18879g
    /* renamed from: a */
    public void mo60680a(int i11) {
    }
}
