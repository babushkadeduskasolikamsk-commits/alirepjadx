package com.aliexpress.aer.core.network.shared.interceptors.fresh;

import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.common.C5206e;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.C19729s;
import okhttp3.C19770y;
import okhttp3.InterfaceC19766u;

/* renamed from: com.aliexpress.aer.core.network.shared.interceptors.fresh.c */
/* loaded from: classes.dex */
public final class C5220c extends AerInterceptor {

    /* renamed from: a */
    public static final C5220c f18101a = new C5220c();

    /* renamed from: a */
    public final C19770y m21303a(C19770y c19770y) {
        C19770y.a aVarM63663i = c19770y.m63663i();
        C19729s.a aVarM63266k = c19770y.m63660f().m63266k();
        for (Map.Entry entry : C5206e.f18077a.m21245e().entrySet()) {
            aVarM63266k.m63275f((String) entry.getKey(), (String) entry.getValue());
        }
        return aVarM63663i.m63672f(aVarM63266k.m63276g()).m63668b();
    }

    @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
    public C19687a0 intercept(InterfaceC19766u.a chain) {
        Intrinsics.checkNotNullParameter(chain, "chain");
        return chain.mo57730a(m21303a(chain.mo57731b()));
    }
}
