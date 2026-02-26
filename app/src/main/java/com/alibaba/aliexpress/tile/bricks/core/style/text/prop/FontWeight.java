package com.alibaba.aliexpress.tile.bricks.core.style.text.prop;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import java.util.HashMap;
import java.util.Map;
import p261h8.AbstractC15061f;

/* loaded from: classes4.dex */
public enum FontWeight {
    NORMAL(Constants.NORMAL),
    BOLD("bold");

    public static final String TAG = "font-weight";
    private static final Map<String, FontWeight> sMap = new HashMap();
    private String desc;

    static {
        for (FontWeight fontWeight : (FontWeight[]) FontWeight.class.getEnumConstants()) {
            sMap.put(fontWeight.desc, fontWeight);
        }
    }

    FontWeight(String str) {
        this.desc = str;
    }

    public static FontWeight fromDesc(String str) {
        if (TextUtils.isEmpty(str)) {
            return NORMAL;
        }
        Map<String, FontWeight> map = sMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        FontWeight fontWeight = NORMAL;
        AbstractC15061f.m52608a(TAG, String.format("There is no value [%s] of attribute %s, Tile will use default value [%s]!", str, TAG, fontWeight.desc), new Object[0]);
        return fontWeight;
    }
}
