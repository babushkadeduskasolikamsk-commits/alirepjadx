package com.aliexpress.app.init;

import android.content.Context;
import com.aliexpress.aer.core.network.model.request.AerInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.auth.AntiAttackInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.fresh.auth.C5218a;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.service.utils.AbstractC8192k;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;
import p461oh.C19670f;

/* renamed from: com.aliexpress.app.init.i */
/* loaded from: classes4.dex */
public final class C7717i {

    /* renamed from: a */
    public static final C7717i f23790a = new C7717i();

    /* renamed from: com.aliexpress.app.init.i$a */
    public static final class a extends AerInterceptor {

        /* renamed from: a */
        public static final a f23791a = new a();

        @Override // com.aliexpress.aer.core.network.model.request.AerInterceptor, okhttp3.InterfaceC19766u
        public C19687a0 intercept(InterfaceC19766u.a chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            return chain.mo57730a(chain.mo57731b());
        }
    }

    /* renamed from: a */
    public static final void m29170a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i11 = 1;
        C19670f.m62795d(AbstractC8192k.m30876c(context) ? a.f23791a : new C5218a(0 == true ? 1 : 0, C5753d.m23203f(), i11, 0 == true ? 1 : 0), AbstractC8192k.m30876c(context) ? a.f23791a : new AntiAttackInterceptor(null, C5753d.m23199a(), i11, 0 == true ? 1 : 0));
    }
}
