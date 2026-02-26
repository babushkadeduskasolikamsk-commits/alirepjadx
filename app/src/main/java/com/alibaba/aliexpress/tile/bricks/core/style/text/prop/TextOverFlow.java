package com.alibaba.aliexpress.tile.bricks.core.style.text.prop;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import p261h8.AbstractC15061f;

/* loaded from: classes4.dex */
public enum TextOverFlow {
    CLIP("clip"),
    ELLIPSIS("ellipsis");

    public static final String TAG = "text-overflow";
    private static final Map<String, TextOverFlow> sMap = new HashMap();
    private String desc;

    static {
        for (TextOverFlow textOverFlow : (TextOverFlow[]) TextOverFlow.class.getEnumConstants()) {
            sMap.put(textOverFlow.desc, textOverFlow);
        }
    }

    TextOverFlow(String str) {
        this.desc = str;
    }

    public static TextOverFlow fromDesc(String str) {
        if (TextUtils.isEmpty(str)) {
            return ELLIPSIS;
        }
        Map<String, TextOverFlow> map = sMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        TextOverFlow textOverFlow = ELLIPSIS;
        AbstractC15061f.m52608a(TAG, String.format("There is no value [%s] of attribute %s, Tile will use default value [%s]!", str, TAG, textOverFlow.desc), new Object[0]);
        return textOverFlow;
    }
}
