package com.aliexpress.aer.core.utils;

import android.os.Bundle;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.aliexpress.aer.core.utils.a */
/* loaded from: classes.dex */
public abstract class AbstractC5289a {
    /* renamed from: a */
    public static final Map m21514a(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            Object objM21514a = bundle.get(str);
            if (objM21514a instanceof Bundle) {
                objM21514a = m21514a((Bundle) objM21514a);
            }
            linkedHashMap.put(str, objM21514a);
        }
        return linkedHashMap;
    }

    /* renamed from: b */
    public static final Map m21515b(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "<this>");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Set<String> setKeySet = bundle.keySet();
        Intrinsics.checkNotNullExpressionValue(setKeySet, "keySet(...)");
        for (String str : setKeySet) {
            Object obj = bundle.get(str);
            if (obj instanceof Number) {
                linkedHashMap.put(str, obj);
            } else if (obj instanceof Boolean) {
                linkedHashMap.put(str, obj);
            } else if (obj instanceof Character) {
                linkedHashMap.put(str, obj);
            } else if (obj instanceof String) {
                linkedHashMap.put(str, obj);
            } else if (obj instanceof Bundle) {
                linkedHashMap.put(str, m21515b((Bundle) obj));
            }
        }
        return linkedHashMap;
    }
}
