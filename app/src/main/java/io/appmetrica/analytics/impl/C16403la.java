package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

/* renamed from: io.appmetrica.analytics.impl.la */
/* loaded from: classes6.dex */
public final class C16403la extends AbstractC15927S2 {
    public C16403la(int i11) {
        super(i11);
    }

    @Override // io.appmetrica.analytics.impl.AbstractC15927S2, io.appmetrica.analytics.impl.InterfaceC16428ma
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15780Lm mo54208a(@Nullable String str) {
        int length = 0;
        if (str != null) {
            int length2 = str.length();
            int i11 = this.f46792a;
            if (length2 > i11) {
                String strSubstring = str.substring(0, i11);
                length = str.getBytes().length - strSubstring.getBytes().length;
                str = strSubstring;
            }
        }
        return new C15780Lm(str, new C15488A3(length));
    }
}
