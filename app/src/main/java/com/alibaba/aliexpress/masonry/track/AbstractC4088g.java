package com.alibaba.aliexpress.masonry.track;

import android.net.Uri;
import java.util.Set;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.alibaba.aliexpress.masonry.track.g */
/* loaded from: classes3.dex */
public abstract class AbstractC4088g {
    /* renamed from: a */
    public static final Set m17175a(Uri uri) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(uri.getQueryParameterNames());
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (Set) objM74317constructorimpl;
    }

    /* renamed from: b */
    public static final String m17176b(Uri uri, String key) {
        Object objM74317constructorimpl;
        Intrinsics.checkNotNullParameter(uri, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(uri.getQueryParameter(key));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            objM74317constructorimpl = null;
        }
        return (String) objM74317constructorimpl;
    }
}
