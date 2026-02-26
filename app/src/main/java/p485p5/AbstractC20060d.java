package p485p5;

import android.util.Base64InputStream;
import anet.channel.AbstractC3018e;
import anet.channel.statist.AmdcStatistic;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.C3045a;
import anet.channel.strategy.InterfaceC3046b;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.orange.OConstant;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.FilterInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Random;
import java.util.TreeMap;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import p009a5.AbstractC0115a;
import p208f5.AbstractC14427c;
import p208f5.C14425a;
import p508q5.AbstractC20367b;
import p601s5.AbstractC21435h;

/* renamed from: p5.d */
/* loaded from: classes.dex */
public abstract class AbstractC20060d {

    /* renamed from: a */
    public static AtomicInteger f58831a = new AtomicInteger(0);

    /* renamed from: b */
    public static HostnameVerifier f58832b = new a();

    /* renamed from: c */
    public static Random f58833c = new Random();

    /* renamed from: p5.d$a */
    public static class a implements HostnameVerifier {
        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return HttpsURLConnection.getDefaultHostnameVerifier().verify(AbstractC20059c.m64364a(), sSLSession);
        }
    }

    /* renamed from: a */
    public static String m64368a(String str, String str2, int i11, Map map, int i12) {
        StringBuilder sb2 = new StringBuilder(64);
        if (i12 == 2 && "https".equalsIgnoreCase(str) && f58833c.nextBoolean()) {
            str = OConstant.HTTP;
        }
        sb2.append(str);
        sb2.append("://");
        if (str2 != null) {
            if (AbstractC21435h.m68844n() && AbstractC20367b.m65195c(str2)) {
                try {
                    str2 = AbstractC21435h.m68835e(str2);
                } catch (Exception unused) {
                }
            }
            if (AbstractC20367b.m65196d(str2)) {
                sb2.append('[');
                sb2.append(str2);
                sb2.append(']');
            } else {
                sb2.append(str2);
            }
            if (i11 == 0) {
                i11 = "https".equalsIgnoreCase(str) ? Constants.PORT : 80;
            }
            sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
            sb2.append(i11);
        } else {
            sb2.append(AbstractC20059c.m64364a());
        }
        sb2.append("/amdc/mobileDispatch");
        TreeMap treeMap = new TreeMap();
        treeMap.put("appkey", map.remove("appkey"));
        treeMap.put(MtopJSBridge.MtopJSParam.f38572V, map.remove(MtopJSBridge.MtopJSParam.f38572V));
        treeMap.put("deviceId", map.remove("deviceId"));
        treeMap.put("platform", map.remove("platform"));
        sb2.append('?');
        sb2.append(AbstractC20367b.m65194b(treeMap, OConstant.UTF_8));
        return sb2.toString();
    }

    /* renamed from: b */
    public static void m64369b(String str, long j11, long j12) {
        try {
            C14425a c14425a = new C14425a();
            c14425a.f42681a = "amdc";
            c14425a.f42682b = OConstant.HTTP;
            c14425a.f42683c = str;
            c14425a.f42684d = j11;
            c14425a.f42685e = j12;
            AbstractC14427c.m50827a().mo50826a(c14425a);
        } catch (Exception e11) {
            ALog.m14358d("awcn.DispatchCore", "commit flow info failed!", null, e11, new Object[0]);
        }
    }

    /* renamed from: c */
    public static void m64370c(String str, String str2, URL url, int i11, int i12) {
        if ((i12 != 1 || i11 == 2) && AbstractC3018e.m14186j()) {
            try {
                AmdcStatistic amdcStatistic = new AmdcStatistic();
                amdcStatistic.errorCode = str;
                amdcStatistic.errorMsg = str2;
                if (url != null) {
                    amdcStatistic.host = url.getHost();
                    amdcStatistic.url = url.toString();
                }
                amdcStatistic.retryTimes = i11;
                AbstractC0115a.m388b().mo392c(amdcStatistic);
            } catch (Exception unused) {
            }
        }
    }

    /* renamed from: d */
    public static List m64371d(String str) {
        List listMo14325f = Collections.EMPTY_LIST;
        if (!NetworkStatusHelper.m14289n()) {
            listMo14325f = AbstractC3052h.m14339a().mo14325f(AbstractC20059c.m64364a());
            ListIterator listIterator = listMo14325f.listIterator();
            while (listIterator.hasNext()) {
                if (!((InterfaceC3046b) listIterator.next()).getProtocol().protocol.equalsIgnoreCase(str)) {
                    listIterator.remove();
                }
            }
        }
        return listMo14325f;
    }

    /* renamed from: e */
    public static String m64372e(InputStream inputStream, boolean z11) throws Throwable {
        Throwable th2;
        IOException e11;
        FilterInputStream bufferedInputStream = new BufferedInputStream(inputStream);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(1024);
        if (z11) {
            try {
                try {
                    bufferedInputStream = new GZIPInputStream(bufferedInputStream);
                } catch (Throwable th3) {
                    th2 = th3;
                    try {
                        bufferedInputStream.close();
                    } catch (IOException unused) {
                    }
                    throw th2;
                }
            } catch (IOException e12) {
                e11 = e12;
                ALog.m14358d("awcn.DispatchCore", "", null, e11, new Object[0]);
                try {
                    bufferedInputStream.close();
                } catch (IOException unused2) {
                }
                return null;
            }
        }
        FilterInputStream base64InputStream = new Base64InputStream(bufferedInputStream, 0);
        try {
            byte[] bArr = new byte[1024];
            while (true) {
                int i11 = base64InputStream.read(bArr);
                if (i11 == -1) {
                    break;
                }
                byteArrayOutputStream.write(bArr, 0, i11);
            }
            String str = new String(byteArrayOutputStream.toByteArray(), OConstant.UTF_8);
            try {
                base64InputStream.close();
            } catch (IOException unused3) {
            }
            return str;
        } catch (IOException e13) {
            e11 = e13;
            bufferedInputStream = base64InputStream;
            ALog.m14358d("awcn.DispatchCore", "", null, e11, new Object[0]);
            bufferedInputStream.close();
            return null;
        } catch (Throwable th4) {
            th2 = th4;
            bufferedInputStream = base64InputStream;
            bufferedInputStream.close();
            throw th2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0270 A[Catch: all -> 0x0275, TryCatch #12 {all -> 0x0275, blocks: (B:103:0x0266, B:105:0x0270, B:108:0x0278), top: B:146:0x0266 }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0288 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:154:? A[RETURN, SYNTHETIC] */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m64373f(java.lang.String r19, java.util.Map r20, int r21) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p485p5.AbstractC20060d.m64373f(java.lang.String, java.util.Map, int):int");
    }

    /* renamed from: g */
    public static void m64374g(Map map) {
        InterfaceC3046b interfaceC3046b;
        String strM64368a;
        if (map == null) {
            return;
        }
        String strMo14326g = AbstractC3052h.m14339a().mo14326g(AbstractC20059c.m64364a(), OConstant.HTTP);
        List listM64371d = m64371d(strMo14326g);
        for (int i11 = 0; i11 < 3; i11++) {
            HashMap map2 = new HashMap(map);
            if (i11 != 2) {
                interfaceC3046b = !listM64371d.isEmpty() ? (InterfaceC3046b) listM64371d.remove(0) : null;
                strM64368a = interfaceC3046b != null ? m64368a(strMo14326g, interfaceC3046b.getIp(), interfaceC3046b.getPort(), map2, i11) : m64368a(strMo14326g, null, 0, map2, i11);
            } else {
                String[] strArrM64365b = AbstractC20059c.m64365b();
                String strM64368a2 = (strArrM64365b == null || strArrM64365b.length <= 0) ? m64368a(strMo14326g, null, 0, map2, i11) : m64368a(strMo14326g, strArrM64365b[f58833c.nextInt(strArrM64365b.length)], 0, map2, i11);
                interfaceC3046b = null;
                strM64368a = strM64368a2;
            }
            int iM64373f = m64373f(strM64368a, map2, i11);
            if (interfaceC3046b != null) {
                C3045a c3045a = new C3045a();
                c3045a.f11111a = iM64373f == 0;
                AbstractC3052h.m14339a().mo14329j(AbstractC20059c.m64364a(), interfaceC3046b, c3045a);
            }
            if (iM64373f == 0 || iM64373f == 2) {
                return;
            }
        }
    }
}
