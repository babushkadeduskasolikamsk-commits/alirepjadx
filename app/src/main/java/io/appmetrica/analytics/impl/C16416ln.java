package io.appmetrica.analytics.impl;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.internal.IdentifiersResult;

/* renamed from: io.appmetrica.analytics.impl.ln */
/* loaded from: classes6.dex */
public final class C16416ln implements InterfaceC15570Da {
    @Override // io.appmetrica.analytics.impl.InterfaceC15570Da
    @Nullable
    /* renamed from: a */
    public final String mo53735a(@NonNull Context context) {
        IdentifiersResult identifiersResultM55350p = new C16557re(C16099Z6.m54513a(context.getApplicationContext()).m54515a()).m55350p();
        if (TextUtils.isEmpty(identifiersResultM55350p.f48947id)) {
            return null;
        }
        return identifiersResultM55350p.f48947id;
    }
}
