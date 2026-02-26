package com.aliexpress.aer.core.utils;

import android.net.Uri;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.utils.h */
/* loaded from: classes.dex */
public final class C5296h {

    /* renamed from: a */
    public final Uri.Builder f18347a;

    public C5296h(String originalUrl) {
        Intrinsics.checkNotNullParameter(originalUrl, "originalUrl");
        this.f18347a = Uri.parse(originalUrl).buildUpon();
    }

    /* renamed from: b */
    public static /* synthetic */ C5296h m21563b(C5296h c5296h, String str, String str2, boolean z11, int i11, Object obj) {
        if ((i11 & 4) != 0) {
            z11 = false;
        }
        return c5296h.m21564a(str, str2, z11);
    }

    /* renamed from: a */
    public final C5296h m21564a(String paramKey, String paramValue, boolean z11) {
        Intrinsics.checkNotNullParameter(paramKey, "paramKey");
        Intrinsics.checkNotNullParameter(paramValue, "paramValue");
        Uri uriBuild = this.f18347a.build();
        if (uriBuild.getQueryParameter(paramKey) == null) {
            this.f18347a.appendQueryParameter(paramKey, paramValue);
            return this;
        }
        if (z11) {
            this.f18347a.clearQuery();
            Set<String> queryParameterNames = uriBuild.getQueryParameterNames();
            Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
            for (String str : queryParameterNames) {
                if (Intrinsics.areEqual(str, paramKey)) {
                    this.f18347a.appendQueryParameter(str, paramValue);
                } else {
                    this.f18347a.appendQueryParameter(str, uriBuild.getQueryParameter(str));
                }
            }
        }
        return this;
    }

    /* renamed from: c */
    public final String m21565c() {
        String string = this.f18347a.build().toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
