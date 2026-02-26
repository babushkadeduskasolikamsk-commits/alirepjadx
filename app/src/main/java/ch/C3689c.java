package ch;

import com.aliexpress.aer.core.network.model.request.Request;
import java.util.Iterator;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19769x;
import okhttp3.InterfaceC19766u;
import p519qh.AbstractC20479b;

/* renamed from: ch.c */
/* loaded from: classes.dex */
public final class C3689c {

    /* renamed from: a */
    public final Set f12579a;

    public C3689c(Set systemInterceptors) {
        Intrinsics.checkNotNullParameter(systemInterceptors, "systemInterceptors");
        this.f12579a = systemInterceptors;
    }

    /* renamed from: a */
    public final C19769x.a m15951a(C19769x.a aVar, Request request) {
        Iterator<T> it = request.getInterceptors().iterator();
        while (it.hasNext()) {
            aVar.m63627a((InterfaceC19766u) it.next());
        }
        Iterator<T> it2 = request.getConfiguration().getInterceptors().iterator();
        while (it2.hasNext()) {
            aVar.m63627a((InterfaceC19766u) it2.next());
        }
        Iterator it3 = this.f12579a.iterator();
        while (it3.hasNext()) {
            aVar.m63627a((InterfaceC19766u) it3.next());
        }
        return aVar;
    }

    /* renamed from: b */
    public final C19769x.a m15952b(C19769x c19769x, Request request) {
        if (request.getConfiguration().getTimeout() == request.getTimeout() && request.getInterceptors().isEmpty() && request.getOptions().isEmpty()) {
            return c19769x.m63573C();
        }
        C19769x.a aVarM63573C = c19769x.m63573C();
        AbstractC20479b.m65480h(aVarM63573C, request.getTimeout());
        if (!request.getOptions().isEmpty()) {
            AbstractC20479b.m65479g(aVarM63573C, request.getOptions());
        }
        return aVarM63573C;
    }

    /* renamed from: c */
    public final C19769x m15953c(C19769x configurationProcessor, Request request) {
        Intrinsics.checkNotNullParameter(configurationProcessor, "configurationProcessor");
        Intrinsics.checkNotNullParameter(request, "request");
        return m15951a(m15952b(configurationProcessor, request), request).m63630d();
    }
}
