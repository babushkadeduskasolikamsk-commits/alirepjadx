package vg;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.AbstractC19771z;
import okhttp3.C19687a0;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: vg.a */
/* loaded from: classes4.dex */
public final class C22498a extends AerInterceptor {

    /* renamed from: a */
    public final Function1 f66822a;

    public C22498a(Function1 onIntercept) {
        Intrinsics.checkNotNullParameter(onIntercept, "onIntercept");
        this.f66822a = onIntercept;
    }

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        C19770y c19770yMo57731b = chain.mo57731b();
        AbstractC19771z abstractC19771zM63655a = c19770yMo57731b.m63655a();
        String strValueOf = String.valueOf(abstractC19771zM63655a != null ? abstractC19771zM63655a.contentType() : null);
        this.f66822a.invoke(StringsKt.trimIndent("\n            OkHttp:\n            url: " + c19770yMo57731b.m63666l() + "\n            headers: " + c19770yMo57731b.m63660f() + "\n            method: " + c19770yMo57731b.m63662h() + "\n            body: " + c19770yMo57731b.m63655a() + "\n            mime: " + strValueOf + "\n            "));
        return chain.mo57730a(c19770yMo57731b);
    }
}
