package com.alibaba.aliexpress.painter.util;

import android.text.TextUtils;
import androidx.collection.C1401o;
import com.alibaba.wireless.security.SecExceptionCode;
import java.util.HashMap;
import java.util.Map;

/* renamed from: com.alibaba.aliexpress.painter.util.e */
/* loaded from: classes4.dex */
public abstract class AbstractC4100e {

    /* renamed from: a */
    public static final Map f14017a;

    /* renamed from: b */
    public static C1401o f14018b;

    /* renamed from: com.alibaba.aliexpress.painter.util.e$a */
    public static class a {

        /* renamed from: a */
        public int f14019a = 640;

        /* renamed from: b */
        public String f14020b;

        /* renamed from: c */
        public boolean f14021c;

        /* renamed from: d */
        public String f14022d;

        /* renamed from: e */
        public boolean f14023e;

        /* renamed from: f */
        public String f14024f;

        public a(String str) {
            this.f14022d = str;
        }

        /* renamed from: a */
        public boolean m17308a() {
            if (TextUtils.isEmpty(this.f14024f)) {
                return false;
            }
            return "jpg".equals(this.f14024f) || "png".equals(this.f14024f);
        }
    }

    /* renamed from: com.alibaba.aliexpress.painter.util.e$b */
    public static class b {

        /* renamed from: a */
        public int f14025a;

        /* renamed from: b */
        public String f14026b;

        public b(String str, int i11) {
            this.f14026b = str;
            this.f14025a = i11;
        }
    }

    static {
        HashMap map = new HashMap();
        f14017a = map;
        f14018b = new C1401o(100);
        ImageResizeEnum imageResizeEnum = ImageResizeEnum._50_50;
        map.put(imageResizeEnum.getValue(), new b(imageResizeEnum.getValue(), 50));
        ImageResizeEnum imageResizeEnum2 = ImageResizeEnum._80_80;
        map.put(imageResizeEnum2.getValue(), new b(imageResizeEnum2.getValue(), 80));
        ImageResizeEnum imageResizeEnum3 = ImageResizeEnum._100_100;
        map.put(imageResizeEnum3.getValue(), new b(imageResizeEnum3.getValue(), 100));
        ImageResizeEnum imageResizeEnum4 = ImageResizeEnum._120_120;
        map.put(imageResizeEnum4.getValue(), new b(imageResizeEnum4.getValue(), 120));
        ImageResizeEnum imageResizeEnum5 = ImageResizeEnum._140_140;
        map.put(imageResizeEnum5.getValue(), new b(imageResizeEnum5.getValue(), SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR));
        ImageResizeEnum imageResizeEnum6 = ImageResizeEnum._200_200;
        map.put(imageResizeEnum6.getValue(), new b(imageResizeEnum6.getValue(), 200));
        ImageResizeEnum imageResizeEnum7 = ImageResizeEnum._220_220;
        map.put(imageResizeEnum7.getValue(), new b(imageResizeEnum7.getValue(), 220));
        ImageResizeEnum imageResizeEnum8 = ImageResizeEnum._250_250;
        map.put(imageResizeEnum8.getValue(), new b(imageResizeEnum8.getValue(), 250));
        ImageResizeEnum imageResizeEnum9 = ImageResizeEnum._350_350;
        map.put(imageResizeEnum9.getValue(), new b(imageResizeEnum9.getValue(), 350));
        ImageResizeEnum imageResizeEnum10 = ImageResizeEnum._640_640;
        map.put(imageResizeEnum10.getValue(), new b(imageResizeEnum10.getValue(), 640));
        ImageResizeEnum imageResizeEnum11 = ImageResizeEnum._960_960;
        map.put(imageResizeEnum11.getValue(), new b(imageResizeEnum11.getValue(), 960));
    }

    /* renamed from: a */
    public static a m17306a(String str) {
        String strSubstring;
        int iIndexOf;
        a aVar = new a(str);
        if (str.endsWith("_.webp")) {
            aVar.f14021c = true;
        }
        if (aVar.f14021c) {
            str = str.replace("_.webp", "");
        }
        aVar.f14020b = str;
        int iLastIndexOf = str.lastIndexOf(95);
        if (iLastIndexOf > 0 && (iIndexOf = (strSubstring = str.substring(iLastIndexOf)).indexOf(".")) > 0) {
            aVar.f14024f = strSubstring.substring(iIndexOf + 1);
            String strSubstring2 = strSubstring.substring(0, iIndexOf);
            if (!TextUtils.isEmpty(strSubstring2)) {
                Map map = f14017a;
                if (map.containsKey(strSubstring2)) {
                    try {
                        aVar.f14019a = ((b) map.get(strSubstring2)).f14025a;
                    } catch (NumberFormatException e11) {
                        e11.printStackTrace();
                    }
                    aVar.f14020b = str.substring(0, iLastIndexOf);
                    aVar.f14023e = true;
                }
            }
        }
        return aVar;
    }

    /* renamed from: b */
    public static a m17307b(String str) {
        a aVar = (a) f14018b.get(str);
        if (aVar != null) {
            return aVar;
        }
        a aVarM17306a = m17306a(str);
        f14018b.put(str, aVarM17306a);
        return aVarM17306a;
    }
}
