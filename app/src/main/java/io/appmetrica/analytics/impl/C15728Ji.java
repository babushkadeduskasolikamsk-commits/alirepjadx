package io.appmetrica.analytics.impl;

import android.content.Context;

/* renamed from: io.appmetrica.analytics.impl.Ji */
/* loaded from: classes6.dex */
public final class C15728Ji {

    /* renamed from: a */
    public final String f46350a;

    /* renamed from: b */
    public final Context f46351b;

    /* renamed from: c */
    public final EnumC15906R5 f46352c;

    /* renamed from: d */
    public final C15800Mi f46353d;

    public C15728Ji(String str, Context context, EnumC15906R5 enumC15906R5, C15800Mi c15800Mi) {
        this.f46350a = str;
        this.f46351b = context;
        int iOrdinal = enumC15906R5.ordinal();
        if (iOrdinal == 0) {
            this.f46352c = EnumC15906R5.f46767f;
        } else if (iOrdinal != 1) {
            this.f46352c = null;
        } else {
            this.f46352c = EnumC15906R5.f46768g;
        }
        this.f46353d = c15800Mi;
    }
}
