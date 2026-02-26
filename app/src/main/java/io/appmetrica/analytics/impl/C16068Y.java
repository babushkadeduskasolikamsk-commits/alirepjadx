package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import io.appmetrica.analytics.coreutils.internal.StringUtils;

/* renamed from: io.appmetrica.analytics.impl.Y */
/* loaded from: classes6.dex */
public final class C16068Y implements Converter {

    /* renamed from: a */
    public final C16675w7 f47115a;

    /* renamed from: b */
    public final C16403la f47116b;

    public C16068Y() {
        this(new C16675w7(), new C16403la(20));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull C16092Z c16092z) {
        C16125a8 c16125a8 = new C16125a8();
        c16125a8.f47290b = this.f47115a.fromModel(c16092z.f47156a);
        C15780Lm c15780LmMo54208a = this.f47116b.mo54208a(c16092z.f47157b);
        c16125a8.f47289a = StringUtils.getUTF8Bytes((String) c15780LmMo54208a.f46474a);
        return new C16135ai(c16125a8, new C15488A3(C15488A3.m53622b(c15780LmMo54208a)));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16068Y(C16675w7 c16675w7, C16403la c16403la) {
        this.f47115a = c16675w7;
        this.f47116b = c16403la;
    }

    @NonNull
    /* renamed from: a */
    public final C16092Z m54477a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
