package io.appmetrica.analytics.networktasks.impl;

import android.net.Uri;
import com.taobao.orange.OConstant;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: io.appmetrica.analytics.networktasks.impl.c */
/* loaded from: classes6.dex */
public final class C16809c {

    /* renamed from: a */
    public final String f49068a;

    public C16809c(String str) {
        this.f49068a = m55677a(str);
    }

    /* renamed from: a */
    public static String m55677a(String str) {
        if (str == null || str.length() == 0) {
            return str;
        }
        Uri uri = Uri.parse(str);
        return Intrinsics.areEqual(OConstant.HTTP, uri.getScheme()) ? uri.buildUpon().scheme("https").build().toString() : str;
    }
}
