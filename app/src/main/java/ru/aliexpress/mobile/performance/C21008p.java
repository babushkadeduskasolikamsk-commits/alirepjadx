package ru.aliexpress.mobile.performance;

import com.aliexpress.aer.core.network.model.request.parts.MimeType;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import okhttp3.AbstractC19771z;
import okhttp3.C19767v;
import okio.InterfaceC19783f;
import qa0.InterfaceC20427l;
import va0.AbstractC22443a;

/* renamed from: ru.aliexpress.mobile.performance.p */
/* loaded from: classes3.dex */
public final class C21008p extends AbstractC19771z {

    /* renamed from: a */
    public final AbstractC22443a f62334a;

    /* renamed from: b */
    public final InterfaceC20427l f62335b;

    /* renamed from: c */
    public final Object f62336c;

    /* renamed from: d */
    public final Lazy f62337d;

    public C21008p(AbstractC22443a json, InterfaceC20427l serializer, Object obj) {
        Intrinsics.checkNotNullParameter(json, "json");
        Intrinsics.checkNotNullParameter(serializer, "serializer");
        this.f62334a = json;
        this.f62335b = serializer;
        this.f62336c = obj;
        this.f62337d = LazyKt.lazy(new Function0() { // from class: ru.aliexpress.mobile.performance.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21008p.m67320c(this.f62333a);
            }
        });
    }

    /* renamed from: c */
    public static final String m67320c(C21008p c21008p) {
        return c21008p.f62334a.mo65388b(c21008p.f62335b, c21008p.f62336c);
    }

    /* renamed from: b */
    public final String m67321b() {
        return (String) this.f62337d.getValue();
    }

    @Override // okhttp3.AbstractC19771z
    public long contentLength() {
        return m67321b().length();
    }

    @Override // okhttp3.AbstractC19771z
    public C19767v contentType() {
        return C19767v.f58299g.m63552a(MimeType.JSON);
    }

    @Override // okhttp3.AbstractC19771z
    public void writeTo(InterfaceC19783f sink) {
        Intrinsics.checkNotNullParameter(sink, "sink");
        sink.mo63841z1(m67321b(), Charsets.UTF_8);
    }
}
