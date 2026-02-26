package tn;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tn.b */
/* loaded from: classes4.dex */
public abstract class AbstractC21906b {
    /* renamed from: a */
    public static final String m69960a(Map map, String key) {
        Intrinsics.checkNotNullParameter(map, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Object obj = map.get(key);
        if (obj instanceof String) {
            return (String) obj;
        }
        return null;
    }
}
