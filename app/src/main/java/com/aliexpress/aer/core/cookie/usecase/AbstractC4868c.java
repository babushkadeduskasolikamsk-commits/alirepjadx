package com.aliexpress.aer.core.cookie.usecase;

import android.util.Log;
import com.aliexpress.service.utils.concurrent.FixedSizeBlockingDeque;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import s30.C21415i;

/* renamed from: com.aliexpress.aer.core.cookie.usecase.c */
/* loaded from: classes4.dex */
public abstract class AbstractC4868c {
    /* renamed from: a */
    public static final Map m20285a(String str) {
        if (str == null || str.length() == 0) {
            return MapsKt.emptyMap();
        }
        List<String> listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{FixedSizeBlockingDeque.SEPERATOR_1}, false, 0, 6, (Object) null);
        HashMap map = new HashMap(listSplit$default.size());
        for (String str2 : listSplit$default) {
            if (StringsKt.split$default((CharSequence) str2, new String[]{"="}, false, 0, 6, (Object) null).size() >= 2) {
                int iIndexOf$default = StringsKt.indexOf$default((CharSequence) str2, "=", 0, false, 6, (Object) null);
                String strSubstring = str2.substring(0, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String string = StringsKt.trim((CharSequence) strSubstring).toString();
                String strSubstring2 = str2.substring(iIndexOf$default + 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                map.put(string, StringsKt.trim((CharSequence) strSubstring2).toString());
            } else {
                String str3 = "Failed parse cookie from string: " + str2;
                Log.e("AerCookies", str3);
                C21415i.m68740b().m68743e(new AerParseCookieFailedException(str3));
            }
        }
        return map;
    }
}
