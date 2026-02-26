package com.aliexpress.aer.core.mixer.experimental.data.datasource;

import android.content.Context;
import android.os.Bundle;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.service.app.AbstractC8160a;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import p364kf.C17759a;
import se.AbstractC21523e;

/* renamed from: com.aliexpress.aer.core.mixer.experimental.data.datasource.a */
/* loaded from: classes.dex */
public final class C4959a extends AbstractC21523e {

    /* renamed from: d */
    public static final C4959a f17548d = new C4959a();

    /* JADX WARN: Illegal instructions before constructor call */
    public C4959a() {
        Context contextM30717b = AbstractC8160a.m30717b();
        Intrinsics.checkNotNullExpressionValue(contextM30717b, "getContext(...)");
        super(contextM30717b, "mixerArgs");
    }

    @Override // se.AbstractC21523e
    /* renamed from: h */
    public boolean mo20540h() {
        return C17759a.m57846i0();
    }

    /* renamed from: m */
    public final MixerArgs m20541m(Bundle bundle, String str) {
        try {
            Result.Companion companion = Result.INSTANCE;
            String strM69067f = f17548d.m69067f(str);
            if (strM69067f == null) {
                return null;
            }
            return MixerArgs.INSTANCE.m20741e(strM69067f);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            Object objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
            return (MixerArgs) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
        }
    }

    /* renamed from: n */
    public final MixerArgs m20542n(Bundle bundle) {
        MixerArgs mixerArgsM20541m;
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("mixer_args_id");
        if (string == null || (mixerArgsM20541m = f17548d.m20541m(bundle, string)) == null) {
            mixerArgsM20541m = (MixerArgs) bundle.getParcelable("mixerArgs");
        }
        boolean z11 = string == null || mixerArgsM20541m != null;
        if (!z11) {
            AbstractC4960b.m20547d();
        }
        return z11 ? mixerArgsM20541m : MixerArgs.INSTANCE.m20739c();
    }

    /* renamed from: o */
    public final void m20543o(Bundle bundle, MixerArgs mixerArgs) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        Intrinsics.checkNotNullParameter(mixerArgs, "mixerArgs");
        String strM69069j = f17548d.m69069j(mixerArgs.toJsonString());
        if (strM69069j == null) {
            bundle.putParcelable("mixerArgs", mixerArgs);
        } else {
            bundle.putString("mixer_args_id", strM69069j);
        }
    }
}
