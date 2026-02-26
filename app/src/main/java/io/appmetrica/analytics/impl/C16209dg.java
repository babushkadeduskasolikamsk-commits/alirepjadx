package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import io.appmetrica.analytics.coreutils.internal.WrapUtils;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.dg */
/* loaded from: classes6.dex */
public final class C16209dg implements ProtobufConverter {

    /* renamed from: a */
    public final C15607Em f47538a;

    /* renamed from: b */
    public final C16044X f47539b;

    /* renamed from: c */
    public final C16374k6 f47540c;

    /* renamed from: d */
    public final C15754Kk f47541d;

    /* renamed from: e */
    public final C16182ce f47542e;

    /* renamed from: f */
    public final C16207de f47543f;

    public C16209dg() {
        this(new C15607Em(), new C16044X(new C16740ym()), new C16374k6(), new C15754Kk(), new C16182ce(), new C16207de());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16149b6 fromModel(@NonNull C16184cg c16184cg) {
        C16149b6 c16149b6 = new C16149b6();
        c16149b6.f47374f = (String) WrapUtils.getOrDefault(c16184cg.f47479a, c16149b6.f47374f);
        C15876Pm c15876Pm = c16184cg.f47480b;
        if (c15876Pm != null) {
            C15632Fm c15632Fm = c15876Pm.f46693a;
            if (c15632Fm != null) {
                c16149b6.f47369a = this.f47538a.fromModel(c15632Fm);
            }
            C16020W c16020w = c15876Pm.f46694b;
            if (c16020w != null) {
                c16149b6.f47370b = this.f47539b.fromModel(c16020w);
            }
            List<C15802Mk> list = c15876Pm.f46695c;
            if (list != null) {
                c16149b6.f47373e = this.f47541d.fromModel(list);
            }
            c16149b6.f47371c = (String) WrapUtils.getOrDefault(c15876Pm.f46699g, c16149b6.f47371c);
            c16149b6.f47372d = this.f47540c.m53924a(c15876Pm.f46700h);
            if (!TextUtils.isEmpty(c15876Pm.f46696d)) {
                c16149b6.f47377i = this.f47542e.fromModel(c15876Pm.f46696d);
            }
            if (!TextUtils.isEmpty(c15876Pm.f46697e)) {
                c16149b6.f47378j = c15876Pm.f46697e.getBytes();
            }
            if (!AbstractC16391kn.m55075a(c15876Pm.f46698f)) {
                c16149b6.f47379k = this.f47543f.fromModel(c15876Pm.f46698f);
            }
        }
        return c16149b6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16209dg(C15607Em c15607Em, C16044X c16044x, C16374k6 c16374k6, C15754Kk c15754Kk, C16182ce c16182ce, C16207de c16207de) {
        this.f47538a = c15607Em;
        this.f47539b = c16044x;
        this.f47540c = c16374k6;
        this.f47541d = c15754Kk;
        this.f47542e = c16182ce;
        this.f47543f = c16207de;
    }

    @NonNull
    /* renamed from: a */
    public final C16184cg m54720a(@NonNull C16149b6 c16149b6) {
        throw new UnsupportedOperationException();
    }
}
