package com.alibaba.aliexpress.tile.bricks.core.style.text.prop;

import android.text.TextUtils;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.HashMap;
import java.util.Map;

/* loaded from: classes4.dex */
public enum FontFamily {
    THIN("sans-serif-thin"),
    LIGHT("sans-serif-light"),
    REGULAR("sans-serif"),
    MEDIUM("sans-serif-medium"),
    BLACK("sans-serif-black");

    private String desc;
    public static String TAG = "font-family";
    private static final Map<String, FontFamily> sMap = new HashMap();

    static {
        for (FontFamily fontFamily : (FontFamily[]) FontFamily.class.getEnumConstants()) {
            sMap.put(fontFamily.desc, fontFamily);
        }
    }

    FontFamily(String str) {
        this.desc = str;
    }

    public static FontFamily fromDesc(String str) {
        if (TextUtils.isEmpty(str)) {
            return REGULAR;
        }
        Map<String, FontFamily> map = sMap;
        if (map.containsKey(str)) {
            return map.get(str);
        }
        String str2 = TAG;
        FontFamily fontFamily = REGULAR;
        AbstractC8190i.m30865c(str2, String.format("There is no value [%s] of attribute %s, Tile will use default value [%s]!", str, str2, fontFamily.desc), new Object[0]);
        return fontFamily;
    }
}
