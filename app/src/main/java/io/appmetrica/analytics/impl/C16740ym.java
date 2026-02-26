package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: io.appmetrica.analytics.impl.ym */
/* loaded from: classes6.dex */
public final class C16740ym implements ProtobufConverter {

    /* renamed from: a */
    public final C15754Kk f48914a;

    public C16740ym() {
        this(new C15754Kk());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16224e6 fromModel(@NonNull C16715xm c16715xm) {
        C16224e6 c16224e6 = new C16224e6();
        Integer num = c16715xm.f48877e;
        c16224e6.f47563e = num == null ? -1 : num.intValue();
        c16224e6.f47562d = c16715xm.f48876d;
        c16224e6.f47560b = c16715xm.f48874b;
        c16224e6.f47559a = c16715xm.f48873a;
        c16224e6.f47561c = c16715xm.f48875c;
        C15754Kk c15754Kk = this.f48914a;
        List list = c16715xm.f48878f;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(new C15802Mk((StackTraceElement) it.next()));
        }
        c16224e6.f47564f = c15754Kk.fromModel(arrayList);
        return c16224e6;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    public final Object toModel(@NonNull Object obj) {
        throw new UnsupportedOperationException();
    }

    public C16740ym(C15754Kk c15754Kk) {
        this.f48914a = c15754Kk;
    }

    @NonNull
    /* renamed from: a */
    public final C16715xm m55594a(@NonNull C16224e6 c16224e6) {
        throw new UnsupportedOperationException();
    }
}
