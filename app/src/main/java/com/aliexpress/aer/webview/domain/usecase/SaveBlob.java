package com.aliexpress.aer.webview.domain.usecase;

import android.util.Base64;
import java.io.File;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kotlinx.coroutines.AbstractC18380h;
import kotlinx.coroutines.C18527z0;
import p248go.C14936a;

/* loaded from: classes4.dex */
public final class SaveBlob {

    /* renamed from: a */
    public final C14936a f23387a;

    public SaveBlob(C14936a analyticsService) {
        Intrinsics.checkNotNullParameter(analyticsService, "analyticsService");
        this.f23387a = analyticsService;
    }

    /* renamed from: b */
    public final Object m28552b(String str, String str2, String str3, Continuation continuation) {
        return AbstractC18380h.m58946g(C18527z0.m59437b(), new SaveBlob$invoke$2(new File(str), Base64.decode(StringsKt.replaceFirst$default(str2, "data:" + str3 + ";base64,", "", false, 4, (Object) null), 0), this, null), continuation);
    }
}
