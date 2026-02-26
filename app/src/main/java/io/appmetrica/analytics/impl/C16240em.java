package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.adjust.sdk.Constants;
import java.io.UnsupportedEncodingException;

/* renamed from: io.appmetrica.analytics.impl.em */
/* loaded from: classes6.dex */
public final class C16240em extends AbstractC16196d3 {
    public C16240em(int i11, @NonNull String str) {
        this(i11, str, AbstractC15793Mb.m54011a());
    }

    @VisibleForTesting
    /* renamed from: b */
    public final int m54772b() {
        return this.f47507a;
    }

    public C16240em(int i11, @NonNull String str, @NonNull C16408lf c16408lf) {
        super(i11, str, c16408lf);
    }

    @Override // io.appmetrica.analytics.impl.InterfaceC15756Km
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final String mo53957a(@Nullable String str) throws UnsupportedEncodingException {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        try {
            byte[] bytes = str.getBytes(Constants.ENCODING);
            int length = bytes.length;
            int i11 = this.f47507a;
            if (length <= i11) {
                return str;
            }
            String str2 = new String(bytes, 0, i11, Constants.ENCODING);
            try {
                if (this.f47509c.f46585b) {
                    this.f47509c.m54081a(5, "\"%s\" %s exceeded limit of %d bytes", this.f47508b, str, Integer.valueOf(this.f47507a));
                }
            } catch (UnsupportedEncodingException unused) {
            }
            return str2;
        } catch (UnsupportedEncodingException unused2) {
            return str;
        }
    }

    @NonNull
    @VisibleForTesting
    /* renamed from: a */
    public final String m54770a() {
        return this.f47508b;
    }
}
