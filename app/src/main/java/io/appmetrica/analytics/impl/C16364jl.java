package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreutils.internal.services.SafePackageManager;
import io.appmetrica.analytics.networktasks.internal.BaseRequestConfig;
import java.util.Map;

/* renamed from: io.appmetrica.analytics.impl.jl */
/* loaded from: classes6.dex */
public final class C16364jl extends AbstractC15859P5 {

    /* renamed from: b */
    public final C16096Z3 f48021b;

    public C16364jl(@NonNull Context context, @NonNull String str) {
        this(context, str, new SafePackageManager(), C16278ga.m54855h().m54860d());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // io.appmetrica.analytics.impl.AbstractC15859P5, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader, io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.RequestConfigLoader
    @NonNull
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final C16389kl load(@NonNull C15835O5 c15835o5) {
        C16389kl c16389kl = (C16389kl) super.load(c15835o5);
        C16539ql c16539ql = c15835o5.f46628a;
        c16389kl.f48062d = c16539ql.f48421f;
        c16389kl.f48063e = c16539ql.f48422g;
        C16339il c16339il = (C16339il) c15835o5.componentArguments;
        String str = c16339il.f47928a;
        if (str != null) {
            c16389kl.f48064f = str;
            c16389kl.f48065g = c16339il.f47929b;
        }
        Map<String, String> map = c16339il.f47930c;
        c16389kl.f48066h = map;
        c16389kl.f48067i = (C15904R3) this.f48021b.m54005a(new C15904R3(map, EnumC15861P7.f46652c));
        C16339il c16339il2 = (C16339il) c15835o5.componentArguments;
        c16389kl.f48069k = c16339il2.f47931d;
        c16389kl.f48068j = c16339il2.f47932e;
        C16539ql c16539ql2 = c15835o5.f46628a;
        c16389kl.f48070l = c16539ql2.f48431p;
        c16389kl.f48071m = c16539ql2.f48433r;
        long j11 = c16539ql2.f48437v;
        if (c16389kl.f48072n == 0) {
            c16389kl.f48072n = j11;
        }
        return c16389kl;
    }

    @Override // io.appmetrica.analytics.networktasks.internal.BaseRequestConfig.ComponentLoader
    @NonNull
    public final BaseRequestConfig createBlankConfig() {
        return new C16389kl();
    }

    public C16364jl(@NonNull Context context, @NonNull String str, @NonNull SafePackageManager safePackageManager, @NonNull C16096Z3 c16096z3) {
        super(context, str, safePackageManager);
        this.f48021b = c16096z3;
    }

    @NonNull
    /* renamed from: a */
    public final C16389kl m55032a() {
        return new C16389kl();
    }
}
