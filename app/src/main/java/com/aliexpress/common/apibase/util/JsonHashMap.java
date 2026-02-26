package com.aliexpress.common.apibase.util;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public class JsonHashMap<T, T1> extends HashMap<T, T1> {
    public String hashMapToJson(HashMap<?, ?> map) {
        String str = "{";
        for (Map.Entry<?, ?> entry : map.entrySet()) {
            str = (str + entry.getKey() + StringUtils.PROCESS_POSTFIX_DELIMITER) + entry.getValue() + ",";
        }
        return str.substring(0, str.lastIndexOf(",")) + "}";
    }

    @Override // java.util.AbstractMap
    public String toString() {
        return hashMapToJson(this);
    }
}
