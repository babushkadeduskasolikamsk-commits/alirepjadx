package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.Converter;
import java.util.Collection;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.Se */
/* loaded from: classes6.dex */
public final class C15939Se implements Converter {

    /* renamed from: a */
    public final C16068Y f46853a;

    /* renamed from: b */
    public final C15963Te f46854b;

    public C15939Se() {
        this(new C16068Y(), new C15963Te(30));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16135ai fromModel(@NonNull C15987Ue c15987Ue) {
        int bytesTruncated;
        C16376k8 c16376k8 = new C16376k8();
        C16135ai c16135aiFromModel = this.f46853a.fromModel(c15987Ue.f46931a);
        c16376k8.f48040a = (C16125a8) c16135aiFromModel.f47327a;
        C15780Lm c15780LmMo54208a = this.f46854b.mo54208a(c15987Ue.f46932b);
        if (AbstractC16391kn.m55074a((Collection) c15780LmMo54208a.f46474a)) {
            bytesTruncated = 0;
        } else {
            c16376k8.f48041b = new C16125a8[((List) c15780LmMo54208a.f46474a).size()];
            bytesTruncated = 0;
            for (int i11 = 0; i11 < ((List) c15780LmMo54208a.f46474a).size(); i11++) {
                C16135ai c16135aiFromModel2 = this.f46853a.fromModel((C16092Z) ((List) c15780LmMo54208a.f46474a).get(i11));
                c16376k8.f48041b[i11] = (C16125a8) c16135aiFromModel2.f47327a;
                bytesTruncated += c16135aiFromModel2.f47328b.getBytesTruncated();
            }
        }
        return new C16135ai(c16376k8, new C15488A3(C15488A3.m53622b(c16135aiFromModel, c15780LmMo54208a, new C15488A3(bytesTruncated))));
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C15939Se(C16068Y c16068y, C15963Te c15963Te) {
        this.f46853a = c16068y;
        this.f46854b = c15963Te;
    }

    @NonNull
    /* renamed from: a */
    public final C15987Ue m54233a(@NonNull C16135ai c16135ai) {
        throw new UnsupportedOperationException();
    }
}
