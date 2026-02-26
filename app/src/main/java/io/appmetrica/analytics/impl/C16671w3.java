package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.w3 */
/* loaded from: classes6.dex */
public final class C16671w3 extends AbstractC16110Zh {
    public C16671w3(@NonNull Context context, @NonNull String str) {
        super(context, str, "bool");
    }

    @Override // io.appmetrica.analytics.impl.AbstractC16110Zh
    @Nullable
    /* renamed from: a */
    public final Object mo54541a(int i11) {
        return Boolean.valueOf(this.f47259a.getResources().getBoolean(i11));
    }

    @Nullable
    /* renamed from: b */
    public final Boolean m55533b(int i11) {
        return Boolean.valueOf(this.f47259a.getResources().getBoolean(i11));
    }
}
