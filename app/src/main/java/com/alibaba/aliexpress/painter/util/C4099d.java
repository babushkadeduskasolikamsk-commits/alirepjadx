package com.alibaba.aliexpress.painter.util;

import android.content.Context;
import android.util.DisplayMetrics;
import android.util.SparseIntArray;
import com.alibaba.aliexpress.painter.util.AbstractC4100e;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.accs.AccsClientConfig;
import com.taobao.orange.OConstant;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
import p670v7.C22424e;

/* renamed from: com.alibaba.aliexpress.painter.util.d */
/* loaded from: classes.dex */
public class C4099d {

    /* renamed from: d */
    public static SparseIntArray f13973d = new SparseIntArray();

    /* renamed from: e */
    public static boolean f13974e = false;

    /* renamed from: f */
    public static boolean f13975f = false;

    /* renamed from: g */
    public static boolean f13976g = true;

    /* renamed from: h */
    public static final Map f13977h = new HashMap();

    /* renamed from: a */
    public NetworkSpeed f13978a = NetworkSpeed.NORMAL;

    /* renamed from: b */
    public int f13979b;

    /* renamed from: c */
    public Context f13980c;

    /* renamed from: com.alibaba.aliexpress.painter.util.d$a */
    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f13981a;

        static {
            int[] iArr = new int[NetworkSpeed.values().length];
            f13981a = iArr;
            try {
                iArr[NetworkSpeed.LOW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f13981a[NetworkSpeed.NORMAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f13981a[NetworkSpeed.GOOD.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: com.alibaba.aliexpress.painter.util.d$b */
    /* loaded from: classes4.dex */
    public static class b {

        /* renamed from: a */
        public String f14015a;

        /* renamed from: b */
        public int f14016b;

        /* renamed from: c */
        public static final b f13991c = new b("searchSmall", 0);

        /* renamed from: d */
        public static final b f13992d = new b("searchGrid", 1);

        /* renamed from: e */
        public static final b f13993e = new b("searchBig", 2);

        /* renamed from: f */
        public static final b f13994f = new b("detail", 2);

        /* renamed from: g */
        public static final b f13995g = new b("wishList", 0);

        /* renamed from: h */
        public static final b f13996h = new b("qp", 1);

        /* renamed from: i */
        public static final b f13997i = new b("picView", 2);

        /* renamed from: j */
        public static final b f13998j = new b("superDeals", 1);

        /* renamed from: k */
        public static final b f13999k = new b("floor", -1);

        /* renamed from: l */
        public static final b f14000l = new b("skuPicView", 2);

        /* renamed from: m */
        public static final b f14001m = new b("sku", 0);

        /* renamed from: n */
        public static final b f14002n = new b("shopCart", 0);

        /* renamed from: o */
        public static final b f14003o = new b("conversationList", 0);

        /* renamed from: p */
        public static final b f14004p = new b("conversationDetail", -1);

        /* renamed from: q */
        public static final b f14005q = new b("conversationOrderList", 0);

        /* renamed from: r */
        public static final b f14006r = new b("conversationOrderDetail", -1);

        /* renamed from: s */
        public static final b f14007s = new b("FeedbackAvatar", 0);

        /* renamed from: t */
        public static final b f14008t = new b("FeedbackSmall", 0);

        /* renamed from: u */
        public static final b f14009u = new b("FeedbackFull", 2);

        /* renamed from: v */
        public static final b f14010v = new b("OwnerAvatar", 0);

        /* renamed from: w */
        public static final b f14011w = new b("categoryLv1Big", 2);

        /* renamed from: x */
        public static final b f14012x = new b("categoryLv1w4h3", 1);

        /* renamed from: y */
        public static final b f14013y = new b("categoryLvN", 0);

        /* renamed from: z */
        public static final b f14014z = new b("flashDeals", 0);

        /* renamed from: A */
        public static final b f13982A = new b("storeRecommend", 2);

        /* renamed from: B */
        public static final b f13983B = new b("sellerStoreFloor", -1);

        /* renamed from: C */
        public static final b f13984C = new b("sellerStoreFloorTitle", -1);

        /* renamed from: D */
        public static final b f13985D = new b("sellerStoreSign", -1);

        /* renamed from: E */
        public static final b f13986E = new b("sellerStoreSign", -1);

        /* renamed from: F */
        public static final b f13987F = new b("disputeDetailEvidences", -1);

        /* renamed from: G */
        public static final b f13988G = new b("disputeHistoryEvidences", -1);

        /* renamed from: H */
        public static final b f13989H = new b("ugc", -1);

        /* renamed from: I */
        public static final b f13990I = new b(AccsClientConfig.DEFAULT_CONFIGTAG, -1);

        public b(String str, int i11) {
            this.f14015a = str;
            this.f14016b = i11;
        }

        /* renamed from: a */
        public String m17305a() {
            return this.f14015a;
        }
    }

    public C4099d(Context context) {
        int iMin;
        int iMax;
        this.f13980c = context;
        m17304k(NetWorkUtil.m17278d());
        Context context2 = this.f13980c;
        if (context2 == null || context2.getResources() == null || this.f13980c.getResources().getDisplayMetrics() == null) {
            iMin = 1080;
            iMax = 1080;
        } else {
            DisplayMetrics displayMetrics = this.f13980c.getResources().getDisplayMetrics();
            iMin = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
            iMax = Math.max(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        f13973d.put(0, iMin / 3);
        f13973d.put(1, iMin / 2);
        f13973d.put(-1, 0);
        f13973d.put(2, Math.min(iMax, 1000));
        Map map = f13977h;
        map.put("i00.i.aliimg.com", "ae01.alicdn.com");
        map.put("i01.i.aliimg.com", "ae01.alicdn.com");
        map.put("i02.i.aliimg.com", "ae01.alicdn.com");
        map.put("i03.i.aliimg.com", "ae01.alicdn.com");
        map.put("i04.i.aliimg.com", "ae01.alicdn.com");
        map.put("i05.i.aliimg.com", "ae01.alicdn.com");
        map.put("g01.a.alicdn.com", "ae01.alicdn.com");
        map.put("g02.a.alicdn.com", "ae01.alicdn.com");
        map.put("g03.a.alicdn.com", "ae01.alicdn.com");
        map.put("g04.a.alicdn.com", "ae01.alicdn.com");
        map.put("g04.a.alicdn.com", "ae01.alicdn.com");
        map.put("g01.s.alicdn.com", "ae01.alicdn.com");
        map.put("g02.s.alicdn.com", "ae01.alicdn.com");
        map.put("g03.s.alicdn.com", "ae01.alicdn.com");
        map.put("g04.s.alicdn.com", "ae01.alicdn.com");
        map.put("ae02.alicdn.com", "ae01.alicdn.com");
        map.put("ae03.alicdn.com", "ae01.alicdn.com");
        map.put("ae04.alicdn.com", "ae01.alicdn.com");
        map.put("kfdown.s.aliimg.com", "ae01.alicdn.com");
        map.put("kfdown.a.aliimg.com", "ae01.alicdn.com");
        map.put("img.alibaba.com", "ae01.alicdn.com");
        map.put("img.alicdn.com", "ae01.alicdn.com/aetfs");
        map.put("gtms01.alicdn.com", "ae01.alicdn.com/aetfs");
        map.put("gtms02.alicdn.com", "ae01.alicdn.com/aetfs");
        map.put("gtms03.alicdn.com", "ae01.alicdn.com/aetfs");
        map.put("gtms04.alicdn.com", "ae01.alicdn.com/aetfs");
        map.put("atms01.alicdn.com", "ae01.alicdn.com/aetfs");
        map.put("atms02.alicdn.com", "ae01.alicdn.com/aetfs");
        map.put("gw.alicdn.com", "ae01.alicdn.com/aetfs");
    }

    /* renamed from: i */
    public static void m17294i(boolean z11) {
        f13976g = z11;
    }

    /* renamed from: j */
    public static void m17295j(boolean z11) {
        f13974e = z11;
    }

    /* renamed from: a */
    public final String m17296a(String str) {
        if (str.endsWith(".jpg")) {
            str = str + "_.webp";
        }
        return !str.startsWith("https://") ? str.replace("http://", "https://") : str;
    }

    /* renamed from: b */
    public final String m17297b(String str) {
        if (!C22424e.m71564s().m71592z()) {
            return str;
        }
        if (str.contains("ae01.alicdn.com")) {
            return m17296a(str);
        }
        try {
            URL url = new URL(str);
            if (url.getProtocol() == null) {
                return str;
            }
            if (!OConstant.HTTP.equals(url.getProtocol()) && !"https".equals(url.getProtocol())) {
                return str;
            }
            String host = url.getHost();
            Map map = f13977h;
            return map.containsKey(host) ? m17296a(str.replaceFirst(host, (String) map.get(host))) : str;
        } catch (MalformedURLException e11) {
            e11.printStackTrace();
            return str;
        }
    }

    /* renamed from: c */
    public String m17298c(String str, b bVar) {
        if (str == null) {
            return null;
        }
        if (!str.startsWith(OConstant.HTTP) && !str.startsWith("https")) {
            return str;
        }
        if (bVar != b.f13991c && bVar != b.f13992d && bVar != b.f13993e && (bVar.f14016b < 0 || !f13974e)) {
            return m17299d(str);
        }
        NetworkSpeed networkSpeed = this.f13978a;
        if (networkSpeed != null) {
            int i11 = a.f13981a[networkSpeed.ordinal()];
            if (i11 == 1) {
                return m17299d(m17302g(str, bVar.f14016b));
            }
            if (i11 == 2) {
                return m17299d(m17303h(str, bVar.f14016b));
            }
            if (i11 == 3) {
                return m17299d(m17301f(str, bVar.f14016b));
            }
            m17299d(m17303h(str, bVar.f14016b));
        }
        return m17299d(str);
    }

    /* renamed from: d */
    public String m17299d(String str) {
        int iM71588v = C22424e.m71564s().m71588v();
        String strM17297b = m17297b(str);
        if (iM71588v < 2 && strM17297b.endsWith("_.webp")) {
            return strM17297b.substring(0, strM17297b.length() - 6);
        }
        if (iM71588v >= 2 && iM71588v < 4 && strM17297b.endsWith("_.webp") && strM17297b.contains(".png")) {
            return strM17297b.substring(0, strM17297b.length() - 6);
        }
        if (!f13976g || iM71588v < 4 || !strM17297b.endsWith(".png")) {
            return strM17297b;
        }
        if (!strM17297b.contains("ae01.alicdn.com") && !strM17297b.contains("i00.i.aliimg.com")) {
            return strM17297b;
        }
        return strM17297b + "_.webp";
    }

    /* renamed from: e */
    public final int m17300e() {
        if (this.f13979b == 0) {
            DisplayMetrics displayMetrics = this.f13980c.getResources().getDisplayMetrics();
            this.f13979b = Math.min(displayMetrics.widthPixels, displayMetrics.heightPixels);
        }
        return this.f13979b;
    }

    /* renamed from: f */
    public final String m17301f(String str, int i11) {
        AbstractC8190i.m30867e("ImageLoader.ImageUrlStrategy", "handleGoodMode", new Object[0]);
        AbstractC4100e.a aVarM17307b = AbstractC4100e.m17307b(str);
        if (!aVarM17307b.f14023e) {
            return str;
        }
        String str2 = null;
        if (m17300e() <= 1080) {
            if (i11 == 0) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._220_220.getValue() + "." + aVarM17307b.f14024f;
            } else if (i11 == 1) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._350_350.getValue() + "." + aVarM17307b.f14024f;
            } else if (i11 == 2) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._640_640.getValue() + "." + aVarM17307b.f14024f;
            }
        } else if (i11 == 0) {
            str2 = aVarM17307b.f14020b + ImageResizeEnum._220_220.getValue() + "." + aVarM17307b.f14024f;
        } else if (i11 == 1) {
            str2 = aVarM17307b.f14020b + ImageResizeEnum._350_350.getValue() + "." + aVarM17307b.f14024f;
        } else if (i11 == 2) {
            str2 = aVarM17307b.f14020b + ImageResizeEnum._960_960.getValue() + "." + aVarM17307b.f14024f;
        }
        if (!aVarM17307b.f14021c && !f13975f) {
            return str2;
        }
        return str2 + "_.webp";
    }

    /* renamed from: g */
    public final String m17302g(String str, int i11) {
        AbstractC8190i.m30867e("ImageLoader.ImageUrlStrategy", "handleLowMode", new Object[0]);
        AbstractC4100e.a aVarM17307b = AbstractC4100e.m17307b(str);
        if (!aVarM17307b.f14023e) {
            return str;
        }
        int iM17300e = m17300e();
        String str2 = null;
        if (iM17300e <= 480) {
            if (i11 == 0 || i11 == 1) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._120_120.getValue() + "." + aVarM17307b.f14024f;
            } else if (i11 == 2) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._220_220.getValue() + "." + aVarM17307b.f14024f;
            }
        } else if (iM17300e <= 1080) {
            if (i11 == 0) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._120_120.getValue() + "." + aVarM17307b.f14024f;
            } else if (i11 == 1) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._220_220.getValue() + "." + aVarM17307b.f14024f;
            } else if (i11 == 2) {
                str2 = aVarM17307b.f14020b + ImageResizeEnum._350_350.getValue() + "." + aVarM17307b.f14024f;
            }
        } else if (i11 == 0) {
            str2 = aVarM17307b.f14020b + ImageResizeEnum._120_120.getValue() + "." + aVarM17307b.f14024f;
        } else if (i11 == 1) {
            str2 = aVarM17307b.f14020b + ImageResizeEnum._220_220.getValue() + "." + aVarM17307b.f14024f;
        } else if (i11 == 2) {
            str2 = aVarM17307b.f14020b + ImageResizeEnum._350_350.getValue() + "." + aVarM17307b.f14024f;
        }
        if (!aVarM17307b.f14021c && !f13975f) {
            return str2;
        }
        return str2 + "_.webp";
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0088  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String m17303h(java.lang.String r7, int r8) {
        /*
            Method dump skipped, instructions count: 377
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.alibaba.aliexpress.painter.util.C4099d.m17303h(java.lang.String, int):java.lang.String");
    }

    /* renamed from: k */
    public void m17304k(NetworkSpeed networkSpeed) {
        this.f13978a = networkSpeed;
    }
}
