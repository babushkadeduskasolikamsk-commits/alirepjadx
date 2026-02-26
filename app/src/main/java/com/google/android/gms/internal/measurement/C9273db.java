package com.google.android.gms.internal.measurement;

import java.nio.charset.Charset;

/* renamed from: com.google.android.gms.internal.measurement.db */
/* loaded from: classes5.dex */
public final class C9273db implements InterfaceC9609xb {

    /* renamed from: b */
    public static final InterfaceC9374jb f28994b = new C9239bb();

    /* renamed from: a */
    public final InterfaceC9374jb f28995a;

    public C9273db() {
        C9390ka c9390kaM35114c = C9390ka.m35114c();
        C9544tb c9544tb = C9544tb.f29327c;
        C9256cb c9256cb = new C9256cb(c9390kaM35114c, f28994b);
        Charset charset = AbstractC9576va.f29355a;
        this.f28995a = c9256cb;
    }

    @Override // com.google.android.gms.internal.measurement.InterfaceC9609xb
    /* renamed from: a */
    public final InterfaceC9593wb mo34871a(Class cls) {
        AbstractC9325gc abstractC9325gc = AbstractC9625yb.f29474a;
        if (!AbstractC9458oa.class.isAssignableFrom(cls)) {
            C9544tb c9544tb = C9544tb.f29327c;
        }
        InterfaceC9358ib interfaceC9358ibMo34786b = this.f28995a.mo34786b(cls);
        if (interfaceC9358ibMo34786b.zza()) {
            C9544tb c9544tb2 = C9544tb.f29327c;
            return C9476pb.m35407i(AbstractC9625yb.m36200a(), AbstractC9306fa.m34936a(), interfaceC9358ibMo34786b.zzb());
        }
        C9544tb c9544tb3 = C9544tb.f29327c;
        return C9459ob.m35344A(cls, interfaceC9358ibMo34786b, AbstractC9510rb.m35534a(), AbstractC9624ya.m36194a(), AbstractC9625yb.m36200a(), interfaceC9358ibMo34786b.mo35038c() + (-1) != 1 ? AbstractC9306fa.m34936a() : null, AbstractC9341hb.m35000a());
    }
}
