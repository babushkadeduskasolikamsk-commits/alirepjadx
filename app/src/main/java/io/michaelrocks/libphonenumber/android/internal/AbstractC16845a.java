package io.michaelrocks.libphonenumber.android.internal;

import io.michaelrocks.libphonenumber.android.AbstractC16841a;
import java.util.List;

/* renamed from: io.michaelrocks.libphonenumber.android.internal.a */
/* loaded from: classes6.dex */
public abstract class AbstractC16845a {
    /* renamed from: a */
    public static boolean m55777a(int i11) {
        List list = (List) AbstractC16841a.m55772a().get(Integer.valueOf(i11));
        return (list == null || list.contains("001")) ? false : true;
    }

    /* renamed from: b */
    public static boolean m55778b(String str) {
        return !str.equals("001");
    }
}
