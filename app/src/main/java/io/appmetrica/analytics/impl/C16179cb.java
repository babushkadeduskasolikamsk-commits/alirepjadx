package io.appmetrica.analytics.impl;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import io.appmetrica.analytics.coreapi.internal.backport.Consumer;
import io.appmetrica.analytics.coreapi.internal.backport.Function;
import java.io.File;
import java.io.IOException;

/* renamed from: io.appmetrica.analytics.impl.cb */
/* loaded from: classes6.dex */
public final class C16179cb implements Function, Consumer {
    @Override // io.appmetrica.analytics.coreapi.internal.backport.Function
    @Nullable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16128ab apply(@NonNull File file) throws IOException {
        String strM53707a = AbstractC15545Ca.m53707a(file);
        if (TextUtils.isEmpty(strM53707a)) {
            return null;
        }
        try {
            return new C16128ab(strM53707a);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // io.appmetrica.analytics.coreapi.internal.backport.Consumer
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public final void consume(@NonNull File file) {
        try {
            file.delete();
        } catch (Throwable unused) {
        }
    }
}
