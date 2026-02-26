package io.appmetrica.analytics.impl;

import android.content.Context;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.Zh */
/* loaded from: classes6.dex */
public abstract class AbstractC16110Zh {

    /* renamed from: a */
    @NonNull
    protected final Context f47259a;

    /* renamed from: b */
    public final String f47260b;

    /* renamed from: c */
    public final String f47261c;

    public AbstractC16110Zh(Context context, String str, String str2) {
        this.f47259a = context;
        this.f47260b = str;
        this.f47261c = str2;
    }

    @Nullable
    /* renamed from: a */
    public final Object m54540a() {
        int identifier = this.f47259a.getResources().getIdentifier(this.f47260b, this.f47261c, this.f47259a.getPackageName());
        if (identifier == 0) {
            return null;
        }
        try {
            return mo54541a(identifier);
        } catch (Throwable unused) {
            return null;
        }
    }

    /* renamed from: a */
    public abstract Object mo54541a(int i11);
}
