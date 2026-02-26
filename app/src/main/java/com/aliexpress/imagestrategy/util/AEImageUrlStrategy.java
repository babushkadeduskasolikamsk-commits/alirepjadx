package com.aliexpress.imagestrategy.util;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.imagestrategy.util.AbstractC7962b;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import s30.C21415i;
import tr.C21919b;
import tr.C21920c;

/* loaded from: classes.dex */
public class AEImageUrlStrategy {

    /* renamed from: a */
    public int[] f24573a;

    /* renamed from: b */
    public int[] f24574b;

    /* renamed from: c */
    public int[] f24575c;

    /* renamed from: d */
    public int[] f24576d;

    /* renamed from: e */
    public int[] f24577e;

    /* renamed from: f */
    public int[] f24578f;

    /* renamed from: g */
    public HashMap f24579g;

    /* renamed from: h */
    public String[] f24580h;

    /* renamed from: i */
    public String[] f24581i;

    /* renamed from: j */
    public String[] f24582j;

    /* renamed from: k */
    public String f24583k;

    /* renamed from: l */
    public String f24584l;

    /* renamed from: m */
    public String[] f24585m;

    /* renamed from: n */
    public boolean f24586n;

    /* renamed from: o */
    public boolean f24587o;

    /* renamed from: p */
    public float f24588p;

    /* renamed from: q */
    public boolean f24589q;

    /* renamed from: r */
    public boolean f24590r;

    /* renamed from: s */
    public float f24591s;

    /* renamed from: t */
    public boolean f24592t;

    /* renamed from: u */
    public NetworkSpeed f24593u;

    /* renamed from: v */
    public long f24594v;

    /* renamed from: w */
    public static final int[] f24569w = {50, 80, 120, SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR, 200, 210, 220, 250, 350, 640, 960};

    /* renamed from: x */
    public static final int[] f24570x = new int[0];

    /* renamed from: y */
    public static final int[] f24571y = {220, 640, 960};

    /* renamed from: z */
    public static final int[] f24572z = {50, 80, 120, SecExceptionCode.SEC_ERROR_INIT_DELAY_REPORT_ERROR, 200, 210, 220, 250, 350, 640, 960};

    /* renamed from: A */
    public static final int[] f24562A = {120, 220, 350, 480, 640, 720, 960};

    /* renamed from: B */
    public static final int[] f24563B = new int[0];

    /* renamed from: C */
    public static final String[] f24564C = {"ilce.aliexpress.com"};

    /* renamed from: D */
    public static final String[] f24565D = {".i.aliimg.com", ".a.alicdn.com", ".s.alicdn.com", "ae01.alicdn.com", "ae02.alicdn.com", "ae03.alicdn.com", "ae04.alicdn.com", "img.alibaba.com"};

    /* renamed from: E */
    public static final String[] f24566E = {"img.alicdn.com", "gtms01.alicdn.com", "gtms02.alicdn.com", "gtms03.alicdn.com", "gtms04.alicdn.com", "atms01.alicdn.com", "atms02.alicdn.com", "gw.alicdn.com"};

    /* renamed from: F */
    public static final String[] f24567F = new String[0];

    /* renamed from: G */
    public static final String[] f24568G = {"q50", "q75", "q90"};

    /* loaded from: classes4.dex */
    public enum CutType {
        xz("xz"),
        non("");

        String mCutType;

        CutType(String str) {
            this.mCutType = str;
        }

        public String getCutType() {
            return this.mCutType;
        }
    }

    public enum ImageQuality {
        q90("q90"),
        q75("q75"),
        q60("q60"),
        q50("q50"),
        q30("q30"),
        non("");

        String mImageQuality;

        ImageQuality(String str) {
            this.mImageQuality = str;
        }

        public String getImageQuality() {
            return this.mImageQuality;
        }
    }

    public enum ImageSharpen {
        s100("s100"),
        s110("s110"),
        s120("s120"),
        s130("s130"),
        s140("s140"),
        s150("s150"),
        non("");

        String mImageSharpen;

        ImageSharpen(String str) {
            this.mImageSharpen = str;
        }

        public String getImageSharpen() {
            return this.mImageSharpen;
        }
    }

    /* loaded from: classes4.dex */
    public static class ImageUrlStrategyException extends Exception {
        public ImageUrlStrategyException(String str) {
            super(str);
        }
    }

    public static class ServiceImageSwitch {

        /* renamed from: a */
        public String f24596a;

        /* renamed from: b */
        public boolean f24597b = true;

        /* renamed from: c */
        public String f24598c = ImageQuality.q75.getImageQuality();

        /* renamed from: d */
        public String f24599d = ImageQuality.q90.getImageQuality();

        /* renamed from: e */
        public String f24600e;

        /* renamed from: f */
        public String f24601f;

        /* renamed from: g */
        public double f24602g;

        /* renamed from: h */
        public double f24603h;

        /* renamed from: i */
        public double f24604i;

        /* loaded from: classes4.dex */
        public static class ServiceImageSwitchException extends Exception {
            public ServiceImageSwitchException(String str) {
                super(str);
            }
        }

        public ServiceImageSwitch() {
            ImageSharpen imageSharpen = ImageSharpen.non;
            this.f24600e = imageSharpen.getImageSharpen();
            this.f24601f = imageSharpen.getImageSharpen();
            this.f24602g = 1.0d;
            this.f24603h = 1.0d;
            this.f24604i = 1.0d;
        }

        /* renamed from: a */
        public String m30037a() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used getHighNetQ method"));
            return this.f24599d;
        }

        /* renamed from: b */
        public double m30038b() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used getHighNetScale method"));
            return this.f24604i;
        }

        /* renamed from: c */
        public String m30039c() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used getHighNetSharpen method"));
            return this.f24601f;
        }

        /* renamed from: d */
        public String m30040d() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used getLowNetQ method"));
            return this.f24598c;
        }

        /* renamed from: e */
        public double m30041e() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used getLowNetScale method"));
            return this.f24602g;
        }

        /* renamed from: f */
        public String m30042f() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used getLowNetSharpen method"));
            return this.f24600e;
        }

        /* renamed from: g */
        public double m30043g() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used getNormalNetScale method"));
            return this.f24603h;
        }

        /* renamed from: h */
        public boolean m30044h() {
            AbstractC4882b.m20316d(C21415i.m68740b(), new ServiceImageSwitchException("Used isUseWebp method"));
            return this.f24597b;
        }

        /* renamed from: i */
        public void m30045i(String str) {
            this.f24596a = str;
        }

        /* renamed from: j */
        public void m30046j(String str) {
            if (str == null || str.equals("")) {
                str = ImageQuality.q90.getImageQuality();
            }
            this.f24599d = str;
        }

        /* renamed from: k */
        public void m30047k(double d11) {
            if (d11 <= 0.0d) {
                d11 = this.f24604i;
            }
            this.f24604i = d11;
        }

        /* renamed from: l */
        public void m30048l(String str) {
            if (TextUtils.isEmpty(str)) {
                str = this.f24601f;
            }
            this.f24601f = str;
        }

        /* renamed from: m */
        public void m30049m(String str) {
            if (str == null || str.equals("")) {
                str = ImageQuality.q75.getImageQuality();
            }
            this.f24598c = str;
        }

        /* renamed from: n */
        public void m30050n(double d11) {
            if (d11 <= 0.0d) {
                d11 = this.f24602g;
            }
            this.f24602g = d11;
        }

        /* renamed from: o */
        public void m30051o(String str) {
            if (TextUtils.isEmpty(str)) {
                str = this.f24600e;
            }
            this.f24600e = str;
        }

        /* renamed from: p */
        public void m30052p(double d11) {
            if (d11 <= 0.0d) {
                d11 = this.f24603h;
            }
            this.f24603h = d11;
        }

        /* renamed from: q */
        public void m30053q(boolean z11) {
            this.f24597b = z11;
        }

        public String toString() {
            return "mAreaName =" + this.f24596a + " mUseWebp =" + this.f24597b + " mLowNetQ =" + this.f24598c + " mHighNetQ =" + this.f24599d + " mLowNetSharpen =" + this.f24600e + " mHighNetSharpen =" + this.f24601f + "mLowNetScale =" + this.f24602g + "mNormalNetScale =" + this.f24603h + " mHighNetScale =" + this.f24604i;
        }
    }

    /* renamed from: com.aliexpress.imagestrategy.util.AEImageUrlStrategy$a */
    /* loaded from: classes4.dex */
    public class C7959a {

        /* renamed from: a */
        public int f24605a;

        /* renamed from: b */
        public int f24606b;

        public C7959a(int i11, int i12) {
            this.f24605a = i11;
            this.f24606b = i12;
        }
    }

    /* renamed from: com.aliexpress.imagestrategy.util.AEImageUrlStrategy$b */
    public static class C7960b {

        /* renamed from: a */
        public static final AEImageUrlStrategy f24608a = new AEImageUrlStrategy();
    }

    /* renamed from: p */
    public static AEImageUrlStrategy m29994p() {
        return C7960b.f24608a;
    }

    /* renamed from: A */
    public AEImageUrlStrategy m29995A(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            this.f24580h = strArr;
        }
        return this;
    }

    /* renamed from: B */
    public AEImageUrlStrategy m29996B(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.f24574b = f24571y;
            return this;
        }
        this.f24574b = iArr;
        return this;
    }

    /* renamed from: C */
    public AEImageUrlStrategy m29997C(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.f24573a = f24570x;
            return this;
        }
        this.f24573a = iArr;
        return this;
    }

    /* renamed from: D */
    public AEImageUrlStrategy m29998D(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.f24575c = f24569w;
            return this;
        }
        this.f24575c = iArr;
        return this;
    }

    /* renamed from: E */
    public AEImageUrlStrategy m29999E(String str) {
        if (TextUtils.isEmpty(str)) {
            this.f24583k = "ae01.alicdn.com";
            return this;
        }
        this.f24583k = str;
        return this;
    }

    /* renamed from: F */
    public AEImageUrlStrategy m30000F(String[] strArr) {
        if (strArr == null || strArr.length <= 0) {
            this.f24582j = f24564C;
            return this;
        }
        this.f24582j = strArr;
        return this;
    }

    /* renamed from: G */
    public AEImageUrlStrategy m30001G(String[] strArr) {
        if (strArr != null && strArr.length > 0) {
            this.f24585m = strArr;
        }
        return this;
    }

    /* renamed from: H */
    public AEImageUrlStrategy m30002H(int[] iArr) {
        if (m30034x(iArr)) {
            this.f24577e = iArr;
        }
        return this;
    }

    /* renamed from: I */
    public AEImageUrlStrategy m30003I(int[] iArr) {
        if (m30034x(iArr)) {
            this.f24578f = iArr;
        }
        return this;
    }

    /* renamed from: J */
    public AEImageUrlStrategy m30004J(String str) {
        try {
            this.f24591s = Float.parseFloat(str);
        } catch (Exception unused) {
        }
        float f11 = this.f24591s;
        if (f11 < 0.0f || f11 > 1.0f) {
            this.f24591s = 0.15f;
        }
        return this;
    }

    /* renamed from: K */
    public AEImageUrlStrategy m30005K(HashMap map) {
        this.f24579g = map;
        return this;
    }

    /* renamed from: L */
    public void m30006L(boolean z11) {
        this.f24592t = z11;
    }

    /* renamed from: M */
    public AEImageUrlStrategy m30007M(int[] iArr) {
        if (iArr == null || iArr.length <= 0) {
            this.f24576d = f24572z;
            return this;
        }
        this.f24576d = iArr;
        return this;
    }

    /* renamed from: N */
    public int m30008N(int i11, boolean z11, boolean z12) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used taoXZCDN method"));
        if (z12) {
            int[] iArr = this.f24578f;
            return m30024m(iArr, iArr.length / 2, i11);
        }
        int[] iArr2 = this.f24576d;
        return iArr2[m30012a(iArr2, i11, z11)];
    }

    /* renamed from: O */
    public int m30009O(int i11, boolean z11) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used taobaoCDN10000Height method"));
        return this.f24574b[m30012a(this.f24574b, i11, z11)];
    }

    /* renamed from: P */
    public int m30010P(int i11, boolean z11) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used taobaoCDN10000Width method"));
        return this.f24573a[m30012a(this.f24573a, i11, z11)];
    }

    /* renamed from: Q */
    public int m30011Q(int i11, boolean z11, boolean z12) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used taobaoCDNPatten method"));
        if (z12) {
            int[] iArr = this.f24577e;
            return m30024m(iArr, iArr.length / 2, i11);
        }
        int[] iArr2 = this.f24575c;
        return iArr2[m30012a(iArr2, i11, z11)];
    }

    /* renamed from: a */
    public final int m30012a(int[] iArr, int i11, boolean z11) {
        int i12;
        int length = iArr.length - 1;
        int i13 = 0;
        while (i13 <= length) {
            int i14 = (i13 + length) / 2;
            int i15 = iArr[i14];
            if (i11 == i15) {
                return i14;
            }
            if (i11 < i15) {
                length = i14 - 1;
            } else {
                i13 = i14 + 1;
            }
        }
        if (length < 0) {
            return 0;
        }
        return (!z11 || (i12 = length + 1) > iArr.length + (-1)) ? length : i12;
    }

    /* renamed from: b */
    public final String m30013b(String str) {
        if (str == null) {
            return null;
        }
        int iIndexOf = str.indexOf(SecExceptionCode.SEC_ERROR_INIT_LOW_VERSION_DATA);
        if (iIndexOf > 0) {
            str = str.substring(0, iIndexOf);
        }
        return str.replace(" ", "");
    }

    /* renamed from: c */
    public boolean m30014c() {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used checkContentType method"));
        if (C21919b.m69977b() != null) {
            return C21919b.m69977b().m69980c().mo29872c();
        }
        return true;
    }

    /* renamed from: d */
    public String m30015d(String str) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used convergenceUrl method"));
        if (!TextUtils.isEmpty(this.f24583k) && str != null) {
            String[] strArr = this.f24585m;
            int length = strArr != null ? strArr.length : 0;
            String[] strArr2 = this.f24580h;
            int length2 = strArr2 != null ? strArr2.length : 0;
            String[] strArr3 = this.f24581i;
            int length3 = strArr3 != null ? strArr3.length : 0;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    int i12 = 0;
                    while (true) {
                        if (i12 < length2) {
                            int iIndexOf = str.indexOf(this.f24580h[i12]);
                            if (iIndexOf >= 0) {
                                int iLastIndexOf = str.lastIndexOf("/", iIndexOf);
                                StringBuilder sb2 = new StringBuilder(str.length() + 10);
                                sb2.append(iLastIndexOf >= 0 ? str.substring(0, iLastIndexOf + 1) : "");
                                sb2.append(this.f24583k);
                                sb2.append(str.substring(iIndexOf + this.f24580h[i12].length()));
                                return sb2.toString();
                            }
                            i12++;
                        } else {
                            for (int i13 = 0; i13 < length3; i13++) {
                                int iIndexOf2 = str.indexOf(this.f24581i[i13]);
                                if (iIndexOf2 >= 0) {
                                    int iLastIndexOf2 = str.lastIndexOf("/", iIndexOf2);
                                    StringBuilder sb3 = new StringBuilder(str.length() + 10);
                                    sb3.append(iLastIndexOf2 >= 0 ? str.substring(0, iLastIndexOf2 + 1) : "");
                                    sb3.append(this.f24584l);
                                    sb3.append(str.substring(iIndexOf2 + this.f24581i[i13].length()));
                                    return sb3.toString();
                                }
                            }
                        }
                    }
                } else {
                    if (str.indexOf(this.f24585m[i11]) >= 0) {
                        break;
                    }
                    i11++;
                }
            }
        }
        return str;
    }

    /* JADX WARN: Removed duplicated region for block: B:59:0x0122  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m30016e(java.lang.String r29, int r30, java.lang.String r31, com.aliexpress.imagestrategy.util.AEImageUrlStrategy.CutType r32, int r33, int r34, boolean r35, boolean r36, boolean r37) {
        /*
            Method dump skipped, instructions count: 513
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.imagestrategy.util.AEImageUrlStrategy.m30016e(java.lang.String, int, java.lang.String, com.aliexpress.imagestrategy.util.AEImageUrlStrategy$CutType, int, int, boolean, boolean, boolean):java.lang.String");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a1  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01ae  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01b3  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01d0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0107  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0125  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public java.lang.String m30017f(java.lang.String r22, int r23, tr.C21920c r24) {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.imagestrategy.util.AEImageUrlStrategy.m30017f(java.lang.String, int, tr.c):java.lang.String");
    }

    /* renamed from: g */
    public final void m30018g(StringBuffer stringBuffer, String str, String str2) {
        NetworkSpeed networkSpeedM30036z = m30036z();
        if (networkSpeedM30036z == NetworkSpeed.LOW || networkSpeedM30036z == NetworkSpeed.NORMAL) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(str2);
        }
    }

    /* renamed from: h */
    public final void m30019h(StringBuffer stringBuffer, String str, String str2) {
        NetworkSpeed networkSpeedM30036z = m30036z();
        if (networkSpeedM30036z == NetworkSpeed.LOW || networkSpeedM30036z == NetworkSpeed.NORMAL) {
            stringBuffer.append(str);
        } else {
            stringBuffer.append(str2);
        }
    }

    /* renamed from: i */
    public final void m30020i(StringBuffer stringBuffer, String str) {
        if (TextUtils.isEmpty(str)) {
            str = ".jpg";
        }
        stringBuffer.append(str);
    }

    /* renamed from: j */
    public final int m30021j(StringBuffer stringBuffer, AbstractC7962b.a aVar, int i11, int i12, double d11, double d12, double d13, int i13, CutType cutType, boolean z11) {
        int i14;
        int i15;
        int i16;
        NetworkSpeed networkSpeedM30036z = m30036z();
        if (networkSpeedM30036z == NetworkSpeed.LOW) {
            i14 = (int) ((i13 * d11) + 0.5d);
        } else {
            i14 = (int) ((networkSpeedM30036z == NetworkSpeed.NORMAL ? i13 * d12 : i13 * d13) + 0.5d);
        }
        if (i11 >= 0 && i12 >= 0) {
            C7959a c7959aM30035y = m30035y(i11, i12, i14, z11);
            stringBuffer.append(c7959aM30035y.f24605a);
            stringBuffer.append('x');
            stringBuffer.append(c7959aM30035y.f24606b);
            return i14;
        }
        if (aVar != null && (i15 = aVar.f24612c) > 0 && (i16 = aVar.f24613d) > 0) {
            C7959a c7959aM30035y2 = m30035y(i15, i16, i14, z11);
            stringBuffer.append(c7959aM30035y2.f24605a);
            stringBuffer.append('x');
            stringBuffer.append(c7959aM30035y2.f24606b);
            return i14;
        }
        if (cutType != CutType.non) {
            int iM30008N = m30008N((int) (i14 * this.f24588p), true, z11);
            stringBuffer.append(iM30008N);
            stringBuffer.append('x');
            stringBuffer.append(iM30008N);
            return i14;
        }
        int iM30011Q = m30011Q((int) (i14 * this.f24588p), true, z11);
        stringBuffer.append(iM30011Q);
        stringBuffer.append('x');
        stringBuffer.append(iM30011Q);
        return i14;
    }

    /* renamed from: k */
    public final int m30022k(StringBuffer stringBuffer, AbstractC7962b.a aVar, C21920c c21920c, double d11, double d12, double d13, int i11) {
        return m30021j(stringBuffer, aVar, c21920c.m69992d(), c21920c.m69990b(), d11, d12, d13, i11, c21920c.m69989a(), c21920c.m69994f() == null || c21920c.m69994f().booleanValue());
    }

    /* renamed from: l */
    public final void m30023l(StringBuffer stringBuffer, boolean z11, String str) {
        if (z11 && this.f24589q) {
            int iM30028r = m30028r();
            if (".png".equals(str)) {
                if (iM30028r >= 4) {
                    stringBuffer.append("_.webp");
                }
            } else if (iM30028r >= 2) {
                stringBuffer.append("_.webp");
            }
        }
    }

    /* renamed from: m */
    public final int m30024m(int[] iArr, int i11, int i12) {
        int length = iArr.length;
        char c11 = 65535;
        while (i11 >= 0 && i11 < length) {
            int i13 = iArr[i11];
            if (i12 > i13) {
                if (c11 >= 0) {
                    if (c11 == 2) {
                        break;
                    }
                } else {
                    c11 = 1;
                }
                i11++;
            } else {
                if (i12 >= i13) {
                    break;
                }
                if (c11 >= 0) {
                    if (c11 == 1) {
                        break;
                    }
                } else {
                    c11 = 2;
                }
                i11--;
            }
        }
        if (i11 < 0) {
            i11 = 0;
        } else if (i11 >= length) {
            i11 = length - 1;
        } else if (c11 == 1 && i12 <= (iArr[i11 - 1] + iArr[i11]) / 2) {
            i11--;
        } else if (c11 == 2) {
            int i14 = i11 + 1;
            if (i12 > (iArr[i14] + iArr[i11]) / 2) {
                i11 = i14;
            }
        }
        return iArr[i11];
    }

    /* renamed from: n */
    public List m30025n(String str) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used getAlternateUrls method"));
        AbstractC7962b.a aVarM30054a = AbstractC7962b.m30054a(str);
        if (aVarM30054a == null) {
            return null;
        }
        int length = str.length() + 10;
        ArrayList arrayList = new ArrayList();
        int i11 = aVarM30054a.f24612c;
        if (i11 == aVarM30054a.f24613d && i11 > 0) {
            for (int i12 : this.f24577e) {
                int i13 = aVarM30054a.f24612c;
                if (i12 == i13) {
                    boolean z11 = false;
                    for (String str2 : f24568G) {
                        if (z11) {
                            String strM30027q = m30027q(length, aVarM30054a, i12, str2);
                            if (!TextUtils.isEmpty(strM30027q)) {
                                arrayList.add(strM30027q);
                            }
                        }
                        if (str.contains(str2)) {
                            z11 = true;
                        }
                    }
                } else if (i12 > i13) {
                    for (String str3 : f24568G) {
                        String strM30027q2 = m30027q(length, aVarM30054a, i12, str3);
                        if (!TextUtils.isEmpty(strM30027q2)) {
                            arrayList.add(strM30027q2);
                        }
                    }
                }
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public float m30026o() {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used getDip method"));
        return this.f24588p;
    }

    /* renamed from: q */
    public final String m30027q(int i11, AbstractC7962b.a aVar, int i12, String str) {
        if (aVar == null) {
            return null;
        }
        StringBuffer stringBuffer = new StringBuffer(i11);
        stringBuffer.append(aVar.f24614e);
        stringBuffer.append("_");
        stringBuffer.append(i12);
        stringBuffer.append("x");
        if (aVar.f24613d == 10000) {
            stringBuffer.append(10000);
        } else {
            stringBuffer.append(i12);
        }
        String str2 = aVar.f24611b;
        if (str2 != null && (str2.contains("jpg") || aVar.f24611b.contains("jpeg"))) {
            stringBuffer.append(str);
        }
        String str3 = aVar.f24611b;
        if (str3 != null) {
            stringBuffer.append(str3);
        }
        if (aVar.f24610a != null) {
            stringBuffer.append("_");
            stringBuffer.append(aVar.f24610a);
        }
        return stringBuffer.toString();
    }

    /* renamed from: r */
    public final int m30028r() {
        if (C21919b.m69977b() != null) {
            return C21919b.m69977b().m69980c().mo29870a();
        }
        return -1;
    }

    /* renamed from: s */
    public void m30029s(Context context) {
        if (context == null) {
            return;
        }
        DisplayMetrics displayMetrics = new DisplayMetrics();
        ((WindowManager) context.getSystemService("window")).getDefaultDisplay().getMetrics(displayMetrics);
        float f11 = displayMetrics.density;
        this.f24588p = f11;
        this.f24590r = f11 > 2.0f;
    }

    /* renamed from: t */
    public synchronized void m30030t(int[] iArr, int[] iArr2, int[] iArr3, int[] iArr4, int[] iArr5, int[] iArr6, HashMap map, String str, String[] strArr, String[] strArr2, String[] strArr3, String[] strArr4, boolean z11, boolean z12, String str2, boolean z13) {
        this.f24589q = z13;
        this.f24586n = z11;
        if (z11) {
            m29995A(strArr2);
            m29998D(iArr);
            m29997C(iArr2);
            m29996B(iArr3);
            m30007M(iArr4);
            m30002H(iArr5);
            m30003I(iArr6);
            m30004J(str2);
            m30005K(map);
            m29999E(str);
            this.f24587o = z12;
            m30000F(strArr3);
            m30001G(strArr);
        }
    }

    /* renamed from: u */
    public boolean m30031u(String str) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used isCdnImage method"));
        if (!TextUtils.isEmpty(str) && !m30032v(str)) {
            int i11 = 0;
            while (true) {
                String[] strArr = this.f24580h;
                if (i11 >= strArr.length) {
                    int i12 = 0;
                    while (true) {
                        String[] strArr2 = this.f24581i;
                        if (i12 >= strArr2.length) {
                            break;
                        }
                        if (str.indexOf(strArr2[i12]) >= 0) {
                            return true;
                        }
                        i12++;
                    }
                } else {
                    if (str.indexOf(strArr[i11]) >= 0) {
                        return true;
                    }
                    i11++;
                }
            }
        }
        return false;
    }

    /* renamed from: v */
    public boolean m30032v(String str) {
        AbstractC4882b.m20316d(C21415i.m68740b(), new ImageUrlStrategyException("Used isExcludeUrl method"));
        if (str == null) {
            return true;
        }
        String[] strArr = this.f24582j;
        int length = strArr != null ? strArr.length : 0;
        if (length > 0) {
            Uri uri = Uri.parse(str);
            for (int i11 = 0; i11 < length; i11++) {
                String str2 = this.f24582j[i11];
                if (str2 != null && str2.equals(uri.getHost())) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: w */
    public boolean m30033w() {
        return this.f24592t;
    }

    /* renamed from: x */
    public final boolean m30034x(int[] iArr) {
        if (iArr == null || iArr.length == 0) {
            return false;
        }
        int length = iArr.length;
        int i11 = 0;
        int i12 = 0;
        while (i11 < length) {
            int i13 = iArr[i11];
            if (i12 >= i13) {
                return false;
            }
            i11++;
            i12 = i13;
        }
        return true;
    }

    /* renamed from: y */
    public final C7959a m30035y(int i11, int i12, int i13, boolean z11) {
        int i14 = 10000;
        if ((i11 == 10000 && i12 == 10000) || ((i11 == 0 && i12 == 0) || (i11 != 10000 && i12 != 10000 && i13 > 0))) {
            int iM30011Q = m30011Q((int) (i13 * this.f24588p), true, z11);
            return new C7959a(iM30011Q, iM30011Q);
        }
        if (i12 == 10000) {
            i11 = m30009O((int) (i13 * this.f24588p), true);
            i12 = 10000;
        }
        if (i11 == 10000) {
            i12 = m30010P((int) (i13 * this.f24588p), true);
        } else {
            i14 = i11;
        }
        return new C7959a(i14, i12);
    }

    /* renamed from: z */
    public final NetworkSpeed m30036z() {
        long jNanoTime = System.nanoTime();
        if (jNanoTime - this.f24594v > 2000000000) {
            if (C21919b.m69977b() != null && C21919b.m69977b().m69980c().mo29873d() != null) {
                this.f24593u = C21919b.m69977b().m69980c().mo29873d();
            }
            this.f24594v = jNanoTime;
        }
        return this.f24593u;
    }

    public AEImageUrlStrategy() {
        this.f24573a = f24570x;
        this.f24574b = f24571y;
        this.f24575c = f24569w;
        this.f24576d = f24572z;
        this.f24577e = f24562A;
        this.f24578f = f24563B;
        this.f24580h = f24565D;
        this.f24581i = f24566E;
        this.f24582j = f24564C;
        this.f24583k = "ae01.alicdn.com";
        this.f24584l = "ae01.alicdn.com/aetfs";
        this.f24585m = f24567F;
        this.f24586n = true;
        this.f24587o = true;
        this.f24588p = 1.0f;
        this.f24589q = true;
        this.f24590r = false;
        this.f24591s = 0.15f;
        this.f24592t = true;
        this.f24593u = NetworkSpeed.GOOD;
    }
}
