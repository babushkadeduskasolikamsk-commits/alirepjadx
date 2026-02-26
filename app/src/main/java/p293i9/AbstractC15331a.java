package p293i9;

import android.content.Context;
import android.text.TextUtils;
import com.alibaba.analytics.core.model.LogField;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import p013a9.C0153a;
import p151d9.C13991f;
import p244g9.C14788f;
import p244g9.C14789g;
import p326j9.AbstractC17449a;
import p326j9.AbstractC17450a0;
import p326j9.AbstractC17452b0;
import p326j9.AbstractC17455e;
import p326j9.AbstractC17456f;
import p326j9.AbstractC17461k;
import p326j9.AbstractC17469s;
import p326j9.AbstractC17476z;
import p359k9.C17707a;
import p773y8.C23156d;

/* renamed from: i9.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15331a {

    /* renamed from: a */
    public static final C14789g f45350a = new C14789g();

    /* renamed from: b */
    public static String f45351b = null;

    /* renamed from: c */
    public static String f45352c = null;

    /* renamed from: d */
    public static long f45353d = 0;

    /* renamed from: e */
    public static boolean f45354e = false;

    /* renamed from: f */
    public static Class f45355f = null;

    /* renamed from: g */
    public static int f45356g = 0;

    /* renamed from: h */
    public static final String f45357h = String.valueOf((char) 1);

    /* renamed from: i */
    public static GZIPOutputStream f45358i = null;

    /* renamed from: j */
    public static ByteArrayOutputStream f45359j = null;

    /* renamed from: a */
    public static void m53325a() throws IOException {
        m53326b(f45358i);
        m53326b(f45359j);
    }

    /* renamed from: b */
    public static void m53326b(OutputStream outputStream) throws IOException {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
    }

    /* renamed from: c */
    public static String m53327c() {
        String str;
        String strM56989a = AbstractC17449a.m56989a();
        Context contextM73373k = C23156d.m73331o().m73373k();
        String strM73365g = C23156d.m73331o().m73365g();
        if (strM73365g == null) {
            strM73365g = "";
        }
        Map mapM57112b = AbstractC17476z.m57112b(contextM73373k);
        if (mapM57112b == null || (str = (String) mapM57112b.get(LogField.APPVERSION.toString())) == null) {
            str = "";
        }
        String strM56990b = AbstractC17449a.m56990b();
        if (strM56990b == null) {
            strM56990b = "";
        }
        String str2 = mapM57112b != null ? (String) mapM57112b.get(LogField.UTDID.toString()) : "";
        String strM57664a = C17707a.m57663b().m57664a();
        String str3 = C13991f.m49541b().m49544d() ? "1" : "0";
        StringBuilder sb2 = new StringBuilder(C23156d.m73331o().m73342L() ? String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s&ipv6=%s&dk=%s", strM56989a, strM73365g, str, strM56990b, str2, strM57664a, str3, C23156d.m73331o().m73377m()) : String.format("ak=%s&av=%s&avsys=%s&c=%s&d=%s&sv=%s&ipv6=%s", strM56989a, strM73365g, str, strM56990b, str2, strM57664a, str3));
        if (C23156d.m73331o().m73340I()) {
            if (f45356g == 0) {
                f45352c = AbstractC17450a0.m56997a();
            }
            int i11 = f45356g + 1;
            f45356g = i11;
            if (i11 > 50) {
                f45356g = 0;
            }
        } else {
            AbstractC15337g.m53371s();
        }
        if (!TextUtils.isEmpty(f45352c)) {
            sb2.append("&");
            sb2.append("wua=");
            sb2.append(f45352c);
        }
        sb2.append("&");
        sb2.append("_");
        sb2.append("ut_sample");
        sb2.append("=");
        sb2.append(C0153a.m487c().m488b("ut_sample"));
        sb2.append("&");
        sb2.append("_");
        sb2.append("utap_system");
        sb2.append("=");
        sb2.append(C0153a.m487c().m488b("utap_system"));
        sb2.append("&");
        sb2.append("_");
        sb2.append("ap_stat");
        sb2.append("=");
        sb2.append(C0153a.m487c().m488b("ap_stat"));
        sb2.append("&");
        sb2.append("_");
        sb2.append("ap_alarm");
        sb2.append("=");
        sb2.append(C0153a.m487c().m488b("ap_alarm"));
        sb2.append("&");
        sb2.append("_");
        sb2.append("ap_counter");
        sb2.append("=");
        sb2.append(C0153a.m487c().m488b("ap_counter"));
        sb2.append("&");
        sb2.append("_");
        sb2.append("ut_bussiness");
        sb2.append("=");
        sb2.append(C0153a.m487c().m488b("ut_bussiness"));
        sb2.append("&");
        sb2.append("_");
        sb2.append("ut_realtime");
        sb2.append("=");
        sb2.append(C0153a.m487c().m488b("ut_realtime"));
        String string = sb2.toString();
        AbstractC17461k.m57056m("PostData", "send url :" + string);
        return string;
    }

    /* renamed from: d */
    public static byte[] m53328d(Map map) {
        return m53329e(map, 1);
    }

    /* renamed from: e */
    public static byte[] m53329e(Map map, int i11) throws Throwable {
        byte[] bArrM57036a;
        int i12;
        int i13 = 1;
        if (C23156d.m73331o().m73339H() || C23156d.m73331o().m73340I()) {
            bArrM57036a = AbstractC17456f.m57036a(m53331g(map));
            i12 = 1;
        } else {
            AbstractC15337g.m53370r();
            GZIPOutputStream gZIPOutputStream = f45358i;
            if (gZIPOutputStream != null) {
                gZIPOutputStream.write(m53332h(map));
                f45358i.flush();
                bArrM57036a = f45359j.toByteArray();
                f45359j.reset();
                i13 = 2;
            } else {
                bArrM57036a = AbstractC17456f.m57036a(m53332h(map));
            }
            i12 = i13;
            i13 = 2;
        }
        if (bArrM57036a == null) {
            return null;
        }
        if (bArrM57036a.length >= 16777216) {
            if (C23156d.m73331o().m73344N()) {
                f45350a.onEvent(C14788f.m51964a(C14788f.f43728r, String.valueOf(bArrM57036a.length), Double.valueOf(1.0d)));
            }
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(i13);
        byteArrayOutputStream.write(AbstractC17455e.m57033e(bArrM57036a.length));
        byteArrayOutputStream.write(i11);
        byte b11 = (byte) (i12 | 8);
        if (C23156d.m73331o().m73342L()) {
            b11 = (byte) (b11 | 16);
        }
        byteArrayOutputStream.write((byte) (b11 | 32));
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(0);
        byteArrayOutputStream.write(bArrM57036a);
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
            return byteArray;
        } catch (IOException e11) {
            AbstractC17461k.m57051h(null, e11, new Object[0]);
            return byteArray;
        }
    }

    /* renamed from: f */
    public static byte[] m53330f(Map map) {
        return m53329e(map, 2);
    }

    /* renamed from: g */
    public static byte[] m53331g(Map map) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        String strM53327c = m53327c();
        if (strM53327c == null || strM53327c.length() <= 0) {
            byteArrayOutputStream.write(AbstractC17455e.m57032d(0));
        } else {
            byteArrayOutputStream.write(AbstractC17455e.m57032d(strM53327c.getBytes().length));
            byteArrayOutputStream.write(strM53327c.getBytes());
        }
        if (map != null && map.size() > 0) {
            for (String str : map.keySet()) {
                try {
                    try {
                        byteArrayOutputStream.write(AbstractC17455e.m57034f(Integer.valueOf(str).intValue()));
                        String str2 = (String) map.get(str);
                        if (str2 != null) {
                            byteArrayOutputStream.write(AbstractC17455e.m57034f(str2.getBytes().length));
                            byteArrayOutputStream.write(str2.getBytes());
                        } else {
                            byteArrayOutputStream.write(AbstractC17455e.m57034f(0));
                        }
                    } catch (Throwable unused) {
                    }
                } catch (Exception unused2) {
                    AbstractC17461k.m57056m("BizRequest", "EventId NumberFormatException. eventId", str, ",eventLogs", (String) map.get(str));
                }
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e11) {
            e11.printStackTrace();
        }
        return byteArray;
    }

    /* renamed from: h */
    public static byte[] m53332h(Map map) throws IOException {
        String[] strArrM53333i;
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byteArrayOutputStream.write(AbstractC17452b0.m57009e(m53327c()));
        if (map != null && map.size() > 0) {
            ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
            for (String str : map.keySet()) {
                try {
                    try {
                        byteArrayOutputStream.write(AbstractC17452b0.m57010f(Integer.valueOf(str).intValue()));
                        String str2 = (String) map.get(str);
                        if (str2 != null) {
                            for (String str3 : str2.split(f45357h)) {
                                if (!TextUtils.isEmpty(str3) && (strArrM53333i = m53333i(str3)) != null && 34 == strArrM53333i.length) {
                                    for (String str4 : strArrM53333i) {
                                        byteArrayOutputStream2.write(AbstractC17452b0.m57007c(str4));
                                    }
                                    byteArrayOutputStream2.write(0);
                                }
                            }
                            byteArrayOutputStream.write(AbstractC17452b0.m57010f(byteArrayOutputStream2.size()));
                            byteArrayOutputStream.write(byteArrayOutputStream2.toByteArray());
                            byteArrayOutputStream2.reset();
                        } else {
                            byteArrayOutputStream.write(0);
                        }
                    } catch (Exception unused) {
                        AbstractC17461k.m57056m("BizRequest", "EventId NumberFormatException. eventId", str, ",eventLogs", (String) map.get(str));
                    }
                } catch (Throwable unused2) {
                }
            }
            try {
                byteArrayOutputStream2.close();
            } catch (IOException e11) {
                e11.printStackTrace();
            }
        }
        byte[] byteArray = byteArrayOutputStream.toByteArray();
        try {
            byteArrayOutputStream.close();
        } catch (IOException e12) {
            e12.printStackTrace();
        }
        return byteArray;
    }

    /* renamed from: i */
    public static String[] m53333i(String str) {
        String[] strArr = new String[34];
        int i11 = 0;
        int i12 = 0;
        while (true) {
            if (i11 >= 33) {
                break;
            }
            int iIndexOf = str.indexOf("||", i12);
            if (iIndexOf == -1) {
                strArr[i11] = str.substring(i12);
                break;
            }
            strArr[i11] = str.substring(i12, iIndexOf);
            i12 = iIndexOf + 2;
            i11++;
        }
        strArr[33] = str.substring(i12);
        return strArr;
    }

    /* renamed from: j */
    public static void m53334j() throws IOException {
        m53325a();
        f45359j = new ByteArrayOutputStream();
        try {
            f45358i = new GZIPOutputStream((OutputStream) f45359j, true);
        } catch (Exception unused) {
        }
    }

    /* renamed from: k */
    public static int m53335k(byte[] bArr) throws Throwable {
        int i11 = -1;
        if (bArr == null || bArr.length < 12) {
            AbstractC17461k.m57052i("", "recv errCode UNKNOWN_ERROR");
        } else {
            f45353d = bArr.length;
            if (AbstractC17455e.m57030b(bArr, 1, 3) + 8 != bArr.length) {
                AbstractC17461k.m57052i("", "recv len error");
            } else {
                boolean z11 = 1 == (bArr[5] & 1);
                int iM57030b = AbstractC17455e.m57030b(bArr, 8, 4);
                int length = bArr.length - 12 >= 0 ? bArr.length - 12 : 0;
                if (length <= 0) {
                    f45351b = null;
                } else if (z11) {
                    byte[] bArr2 = new byte[length];
                    System.arraycopy(bArr, 12, bArr2, 0, length);
                    byte[] bArrM57037b = AbstractC17456f.m57037b(bArr2);
                    f45351b = new String(bArrM57037b, 0, bArrM57037b.length);
                } else {
                    f45351b = new String(bArr, 12, length);
                }
                i11 = iM57030b;
            }
        }
        if (107 == i11) {
            C23156d.m73331o().m73353W(true);
        }
        if (109 == i11) {
            C23156d.m73331o().m73352V(true);
        }
        if (115 == i11) {
            C23156d.m73331o().m73356Z(true);
        }
        if (116 == i11) {
            C23156d.m73331o().m73346P(true);
        }
        AbstractC17461k.m57049f("", "errCode", Integer.valueOf(i11));
        return i11;
    }

    /* renamed from: l */
    public static void m53336l(long j11) {
        Object objM57088c;
        try {
            Context contextM73373k = C23156d.m73331o().m73373k();
            if (contextM73373k != null) {
                if (!f45354e && f45355f != null) {
                    f45355f = Class.forName("com.taobao.analysis.FlowCenter");
                    f45354e = true;
                }
                Class cls = f45355f;
                if (cls != null && (objM57088c = AbstractC17469s.m57088c(cls, "getInstance")) != null) {
                    AbstractC17461k.m57049f("", "sendBytes", Long.valueOf(j11), "mReceivedDataLen", Long.valueOf(f45353d));
                    Object[] objArr = {contextM73373k, "ut", Boolean.TRUE, "ut", Long.valueOf(j11), Long.valueOf(f45353d)};
                    Class cls2 = Long.TYPE;
                    AbstractC17469s.m57087b(objM57088c, "commitFlow", objArr, Context.class, String.class, Boolean.TYPE, String.class, cls2, cls2);
                }
            }
            f45353d = 0L;
        } catch (Throwable unused) {
            f45353d = 0L;
        }
    }
}
