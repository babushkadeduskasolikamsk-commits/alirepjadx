package com.aliexpress.aer.core.mixer.experimental.presentation;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2169q0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import kotlin.jvm.internal.Intrinsics;
import p219fg.C14483b;
import p483p3.AbstractC20042a;
import ru.aliexpress.mixer.data.C20900a;
import ru.aliexpress.mixer.experimental.MetaTemplateFetcher;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.presentation.e */
/* loaded from: classes.dex */
public class C4969e implements C2169q0.b {

    /* renamed from: a */
    public final MixerArgs f17586a;

    public C4969e(MixerArgs mixerArgs) {
        this.f17586a = mixerArgs;
    }

    /* renamed from: a */
    public C20900a mo20573a() {
        MixerArgs mixerArgs = this.f17586a;
        if (mixerArgs != null) {
            return AbstractC4971g.m20577c(mixerArgs);
        }
        throw new IllegalArgumentException("Required value was null.");
    }

    /* renamed from: b */
    public NewAerMixerViewModel mo20574b(C20900a requestInterceptor, MetaTemplateFetcher metaTemplateFetcher) {
        Intrinsics.checkNotNullParameter(requestInterceptor, "requestInterceptor");
        return new NewAerMixerViewModel(null, requestInterceptor, metaTemplateFetcher, 1, null);
    }

    @Override // androidx.view.C2169q0.b
    public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
        return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
    }

    @Override // androidx.view.C2169q0.b
    public final AbstractC2165o0 create(Class modelClass) {
        Intrinsics.checkNotNullParameter(modelClass, "modelClass");
        if (!NewAerMixerViewModel.class.isAssignableFrom(modelClass)) {
            throw new IllegalArgumentException("Failed requirement.");
        }
        C20900a c20900aMo20573a = mo20573a();
        NewAerMixerViewModel newAerMixerViewModelMo20574b = mo20574b(c20900aMo20573a, C14483b.f42840a.m50982b(c20900aMo20573a));
        Intrinsics.checkNotNull(newAerMixerViewModelMo20574b, "null cannot be cast to non-null type T of com.aliexpress.aer.core.mixer.experimental.presentation.NewAerMixerViewModelFactory.create");
        return newAerMixerViewModelMo20574b;
    }
}
