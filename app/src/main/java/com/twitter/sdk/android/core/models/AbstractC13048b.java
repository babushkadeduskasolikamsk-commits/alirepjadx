package com.twitter.sdk.android.core.models;

import java.util.Collections;
import java.util.List;
import java.util.Map;

/* renamed from: com.twitter.sdk.android.core.models.b */
/* loaded from: classes5.dex */
public abstract class AbstractC13048b {
    /* renamed from: a */
    public static List m46771a(List list) {
        return list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
    }

    /* renamed from: b */
    public static Map m46772b(Map map) {
        return map == null ? Collections.EMPTY_MAP : Collections.unmodifiableMap(map);
    }
}
