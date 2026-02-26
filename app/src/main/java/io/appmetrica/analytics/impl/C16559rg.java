package io.appmetrica.analytics.impl;

import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import java.util.HashMap;
import java.util.Set;

/* renamed from: io.appmetrica.analytics.impl.rg */
/* loaded from: classes6.dex */
public final class C16559rg implements Consumer {

    /* renamed from: a */
    public final /* synthetic */ C16659vg f48500a;

    public C16559rg(C16659vg c16659vg) {
        this.f48500a = c16659vg;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    public final void consume(Object obj) {
        C16128ab c16128ab = (C16128ab) obj;
        C16659vg c16659vg = this.f48500a;
        String str = c16128ab.f47302h;
        String str2 = c16128ab.f47299e;
        Integer num = c16128ab.f47300f;
        String str3 = c16128ab.f47301g;
        C16422m4 c16422m4 = new C16422m4(str, str2, num, str3, c16128ab.f47303i);
        String str4 = c16128ab.f47296b;
        byte[] bArr = c16128ab.f47295a;
        int i11 = c16128ab.f47297c;
        HashMap map = c16128ab.f47298d;
        String str5 = c16128ab.f47304j;
        C16408lf c16408lfM54012a = AbstractC15793Mb.m54012a(str);
        Set set = AbstractC16577s9.f48544a;
        EnumC15935Sa enumC15935Sa = EnumC15935Sa.EVENT_TYPE_UNDEFINED;
        C16347j4 c16347j4 = new C16347j4(bArr, str4, 5889, c16408lfM54012a);
        c16347j4.f47946q = map;
        c16347j4.f46873g = i11;
        c16347j4.f46869c = str5;
        C15639G4 c15639g4 = new C15639G4(new C16339il(), new C15614F4(), null);
        c16659vg.f48784c.m55466a(c16422m4, c15639g4).mo53831a(c16347j4, c15639g4);
        c16659vg.f48784c.m55467a(num.intValue(), str2, str3);
    }
}
