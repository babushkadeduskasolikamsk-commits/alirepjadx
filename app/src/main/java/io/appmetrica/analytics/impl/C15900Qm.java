package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Qm */
/* loaded from: classes6.dex */
public final class C15900Qm implements ProtobufConverter {

    /* renamed from: a */
    public final C15607Em f46748a;

    /* renamed from: b */
    public final C16044X f46749b;

    /* renamed from: c */
    public final C16374k6 f46750c;

    /* renamed from: d */
    public final C15754Kk f46751d;

    /* renamed from: e */
    public final C16182ce f46752e;

    /* renamed from: f */
    public final C16207de f46753f;

    public C15900Qm() {
        this(new C15607Em(), new C16044X(new C16740ym()), new C16374k6(), new C15754Kk(), new C16182ce(), new C16207de());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16098Z5 fromModel(@NonNull C15876Pm c15876Pm) {
        C16098Z5 c16098z5 = new C16098Z5();
        C15632Fm c15632Fm = c15876Pm.f46693a;
        if (c15632Fm != null) {
            c16098z5.f47206a = this.f46748a.fromModel(c15632Fm);
        }
        C16020W c16020w = c15876Pm.f46694b;
        if (c16020w != null) {
            c16098z5.f47207b = this.f46749b.fromModel(c16020w);
        }
        List<C15802Mk> list = c15876Pm.f46695c;
        if (list != null) {
            c16098z5.f47210e = this.f46751d.fromModel(list);
        }
        String str = c15876Pm.f46699g;
        if (str != null) {
            c16098z5.f47208c = str;
        }
        c16098z5.f47209d = this.f46750c.m53924a(c15876Pm.f46700h);
        if (!TextUtils.isEmpty(c15876Pm.f46696d)) {
            c16098z5.f47213h = this.f46752e.fromModel(c15876Pm.f46696d);
        }
        if (!TextUtils.isEmpty(c15876Pm.f46697e)) {
            c16098z5.f47214i = c15876Pm.f46697e.getBytes();
        }
        if (!AbstractC16391kn.m55075a(c15876Pm.f46698f)) {
            c16098z5.f47215j = this.f46753f.fromModel(c15876Pm.f46698f);
        }
        return c16098z5;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C15900Qm(C15607Em c15607Em, C16044X c16044x, C16374k6 c16374k6, C15754Kk c15754Kk, C16182ce c16182ce, C16207de c16207de) {
        this.f46749b = c16044x;
        this.f46748a = c15607Em;
        this.f46750c = c16374k6;
        this.f46751d = c15754Kk;
        this.f46752e = c16182ce;
        this.f46753f = c16207de;
    }

    @NonNull
    /* renamed from: a */
    public final C15876Pm m54164a(@NonNull C16098Z5 c16098z5) {
        throw new UnsupportedOperationException();
    }
}
