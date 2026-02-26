package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;

/* renamed from: io.appmetrica.analytics.impl.gm */
/* loaded from: classes6.dex */
public final class C16290gm extends AbstractC16196d3 {
    public C16290gm(int i11, @NonNull String str) {
        this(i11, str, C16408lf.m55088c());
    }

    @VisibleForTesting
    /* renamed from: b */
    public final int m54899b() {
        return this.f47507a;
    }

    public C16290gm(int i11, @NonNull String str, @NonNull C16408lf c16408lf) {
        super(i11, str, c16408lf);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15756Km
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String mo53957a(@Nullable String str) {
        if (str != null) {
            int length = str.length();
            int i11 = this.f47507a;
            if (length > i11) {
                String strSubstring = str.substring(0, i11);
                if (this.f47509c.f46585b) {
                    this.f47509c.m54081a(5, "\"%s\" %s size exceeded limit of %d characters", this.f47508b, str, Integer.valueOf(this.f47507a));
                }
                return strSubstring;
            }
        }
        return str;
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final String m54897a() {
        return this.f47508b;
    }
}
