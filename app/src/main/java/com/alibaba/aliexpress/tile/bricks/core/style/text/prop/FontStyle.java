package com.alibaba.aliexpress.tile.bricks.core.style.text.prop;

import android.text.TextUtils;
import com.adjust.sdk.Constants;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public enum FontStyle {
    NORMAL(Constants.NORMAL),
    ITALIC("italic");

    public static String TAG = "font-style";
    private static final Map<String, FontStyle> sMap = new HashMap();
    private String desc;

    static {
        for (FontStyle fontStyle : (FontStyle[]) FontStyle.class.getEnumConstants()) {
            sMap.put(fontStyle.desc, fontStyle);
        }
    }

    FontStyle(String str) {
        this.desc = str;
    }

    public static FontStyle fromDesc(String str) {
        if (TextUtils.isEmpty(str)) {
            return NORMAL;
        }
        Map<String, FontStyle> map = sMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        String str2 = TAG;
        FontStyle fontStyle = NORMAL;
        AbstractC8190i.m30865c(str2, String.format("There is no value [%s] of attribute %s, Tile will use default value [%s]!", str, str2, fontStyle.desc), new Object[0]);
        return fontStyle;
    }
}
