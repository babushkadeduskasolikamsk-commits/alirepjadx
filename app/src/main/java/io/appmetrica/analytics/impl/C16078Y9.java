package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;

/* renamed from: io.appmetrica.analytics.impl.Y9 */
/* loaded from: classes6.dex */
public final class C16078Y9 implements ProtobufConverter {

    /* renamed from: a */
    public final AbstractC15723Jd f47136a;

    public C16078Y9() {
        this(new C16164bl());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15581Dl fromModel(@NonNull C15539C4 c15539c4) {
        C15581Dl c15581Dl = new C15581Dl();
        c15581Dl.f46029b = c15539c4.f45953b;
        c15581Dl.f46028a = c15539c4.f45952a;
        c15581Dl.f46030c = c15539c4.f45954c;
        c15581Dl.f46031d = c15539c4.f45955d;
        c15581Dl.f46032e = c15539c4.f45956e;
        c15581Dl.f46033f = this.f47136a.m53924a(c15539c4.f45957f);
        return c15581Dl;
    }

    public C16078Y9(C16164bl c16164bl) {
        this.f47136a = c16164bl;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15539C4 toModel(@NonNull C15581Dl c15581Dl) {
        C15489A4 c15489a4 = new C15489A4();
        c15489a4.f45867d = c15581Dl.f46031d;
        c15489a4.f45866c = c15581Dl.f46030c;
        c15489a4.f45865b = c15581Dl.f46029b;
        c15489a4.f45864a = c15581Dl.f46028a;
        c15489a4.f45868e = c15581Dl.f46032e;
        c15489a4.f45869f = this.f47136a.m53925a(c15581Dl.f46033f);
        return new C15539C4(c15489a4);
    }
}
