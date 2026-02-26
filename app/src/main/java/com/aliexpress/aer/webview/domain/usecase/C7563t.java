package com.aliexpress.aer.webview.domain.usecase;

import android.webkit.WebResourceRequest;
import fo.AbstractC14523e;
import fo.InterfaceC14529k;
import io.InterfaceC16835k;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import p194eo.AbstractC14282g;

/* renamed from: com.aliexpress.aer.webview.domain.usecase.t */
/* loaded from: classes4.dex */
public final class C7563t {

    /* renamed from: a */
    public final List f23438a;

    /* renamed from: b */
    public final C7564u f23439b;

    public C7563t(List interceptors, C7564u updateAbTestIdCookie) {
        Intrinsics.checkNotNullParameter(interceptors, "interceptors");
        Intrinsics.checkNotNullParameter(updateAbTestIdCookie, "updateAbTestIdCookie");
        this.f23438a = interceptors;
        this.f23439b = updateAbTestIdCookie;
    }

    /* renamed from: a */
    public final boolean m28627a(WebResourceRequest request, String str, InterfaceC16835k interfaceC16835k) {
        Intrinsics.checkNotNullParameter(request, "request");
        String string = request.getUrl().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        if (Intrinsics.areEqual(string, str)) {
            return false;
        }
        Iterator it = this.f23438a.iterator();
        while (it.hasNext()) {
            AbstractC14523e abstractC14523eMo51089a = ((InterfaceC14529k) it.next()).mo51089a(request);
            if (abstractC14523eMo51089a instanceof AbstractC14523e.c) {
                break;
            }
            if (abstractC14523eMo51089a instanceof AbstractC14523e.b) {
                return true;
            }
            if (abstractC14523eMo51089a instanceof AbstractC14523e.e) {
                if (interfaceC16835k != null) {
                    AbstractC14523e.e eVar = (AbstractC14523e.e) abstractC14523eMo51089a;
                    interfaceC16835k.mo28760v0(new AbstractC14282g.a(eVar.m51093a()), eVar.m51094b());
                }
                return true;
            }
            if (abstractC14523eMo51089a instanceof AbstractC14523e.f) {
                if (interfaceC16835k != null) {
                    interfaceC16835k.mo28760v0(AbstractC14282g.b.f42194a, ((AbstractC14523e.f) abstractC14523eMo51089a).m51095a());
                }
                return true;
            }
            if (abstractC14523eMo51089a instanceof AbstractC14523e.a) {
                if (interfaceC16835k != null) {
                    AbstractC14523e.a aVar = (AbstractC14523e.a) abstractC14523eMo51089a;
                    interfaceC16835k.mo28724F1(aVar.m51092b(), aVar.m51091a());
                }
                return true;
            }
            if (!(abstractC14523eMo51089a instanceof AbstractC14523e.d)) {
                throw new NoWhenBranchMatchedException();
            }
        }
        this.f23439b.m28628a(string);
        return false;
    }
}
