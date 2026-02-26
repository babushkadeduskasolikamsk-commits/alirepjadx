package com.aliexpress.imagestrategy.util;

import android.text.TextUtils;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import tr.AbstractC21922e;

/* renamed from: com.aliexpress.imagestrategy.util.b */
/* loaded from: classes4.dex */
public abstract class AbstractC7962b {

    /* renamed from: a */
    public static Pattern f24609a;

    /* renamed from: com.aliexpress.imagestrategy.util.b$a */
    public static class a {

        /* renamed from: a */
        public String f24610a;

        /* renamed from: b */
        public String f24611b;

        /* renamed from: c */
        public int f24612c;

        /* renamed from: d */
        public int f24613d;

        /* renamed from: e */
        public String f24614e;

        /* renamed from: f */
        public String f24615f = "";
    }

    /* renamed from: a */
    public static a m30054a(String str) {
        int iGroupCount;
        a aVar = new a();
        int iLastIndexOf = str.lastIndexOf(46);
        if (iLastIndexOf < 0) {
            return null;
        }
        aVar.f24610a = str.substring(iLastIndexOf);
        if (f24609a == null) {
            f24609a = Pattern.compile("_(?:(?:\\.webp)|((?:(?:(\\d+)x(\\d+)(?:xz)?)|(?:q\\d{2})|(?:s\\d{3})){1,3}(?:\\.(png|jpg|jpeg))?(?:_\\.webp)?))$");
        }
        Matcher matcher = f24609a.matcher(str);
        int iLastIndexOf2 = str.lastIndexOf(47);
        if (iLastIndexOf2 < 0) {
            iLastIndexOf2 = 0;
        }
        if (!matcher.find(iLastIndexOf2) || (iGroupCount = matcher.groupCount()) < 3) {
            return null;
        }
        try {
            String strGroup = matcher.group(2);
            String strGroup2 = matcher.group(3);
            if (iGroupCount >= 4 && !TextUtils.isEmpty(matcher.group(4))) {
                aVar.f24611b = "." + matcher.group(4);
            }
            if (!TextUtils.isEmpty(strGroup)) {
                aVar.f24612c = Integer.parseInt(strGroup);
            }
            if (!TextUtils.isEmpty(strGroup2)) {
                aVar.f24613d = Integer.parseInt(strGroup2);
            }
        } catch (NumberFormatException e11) {
            e11.printStackTrace();
            AbstractC21922e.m70002a("STRATEGY.ALL", "ImageStrategyExtra parseImageUrl convert number error:%s", e11.getMessage());
        }
        aVar.f24614e = matcher.replaceFirst("");
        return aVar;
    }
}
