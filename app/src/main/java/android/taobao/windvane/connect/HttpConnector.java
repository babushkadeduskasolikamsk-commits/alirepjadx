package android.taobao.windvane.connect;

import java.net.HttpURLConnection;
import java.util.Map;
import p172e.AbstractC14100a;
import p235g0.AbstractC14671l;

/* loaded from: classes.dex */
public class HttpConnector {

    /* renamed from: c */
    public static String f772c = "HttpConnector";

    /* renamed from: a */
    public int f773a = 0;

    /* renamed from: b */
    public AbstractC0304b f774b = null;

    public class HttpOverFlowException extends Exception {
        public HttpOverFlowException(String str) {
            super(str);
        }
    }

    public class HttpsErrorException extends Exception {
        public HttpsErrorException(String str) {
            super(str);
        }
    }

    public class NetWorkErrorException extends Exception {
        public NetWorkErrorException(String str) {
            super(str);
        }
    }

    public class RedirectException extends Exception {
        public RedirectException(String str) {
            super(str);
        }
    }

    static {
        System.setProperty("http.keepAlive", "false");
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 16, insn: 0x0361: MOVE (r3 I:??[OBJECT, ARRAY]) = (r16 I:??[OBJECT, ARRAY]) (LINE:866), block:B:222:0x0361 */
    /* JADX WARN: Removed duplicated region for block: B:220:0x034a A[Catch: all -> 0x0360, TryCatch #33 {all -> 0x0360, blocks: (B:218:0x0342, B:220:0x034a, B:223:0x0368, B:224:0x0373, B:287:0x040f, B:289:0x0413, B:290:0x0419, B:291:0x041a, B:293:0x041e, B:294:0x0421), top: B:333:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:227:0x0378 A[Catch: all -> 0x037f, TryCatch #46 {all -> 0x037f, blocks: (B:225:0x0374, B:227:0x0378, B:230:0x0386, B:252:0x03b8, B:254:0x03bc, B:255:0x03c2, B:285:0x0405, B:286:0x040e, B:283:0x0403), top: B:346:0x002c, inners: #48 }] */
    /* JADX WARN: Removed duplicated region for block: B:251:0x03b4 A[PHI: r6
  0x03b4: PHI (r6v10 ??) = (r6v9 ??), (r6v11 ??) binds: [B:276:0x03ee, B:250:0x03b2] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:254:0x03bc A[Catch: all -> 0x037f, TryCatch #46 {all -> 0x037f, blocks: (B:225:0x0374, B:227:0x0378, B:230:0x0386, B:252:0x03b8, B:254:0x03bc, B:255:0x03c2, B:285:0x0405, B:286:0x040e, B:283:0x0403), top: B:346:0x002c, inners: #48 }] */
    /* JADX WARN: Removed duplicated region for block: B:257:0x03c8  */
    /* JADX WARN: Removed duplicated region for block: B:280:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x0413 A[Catch: all -> 0x0360, TryCatch #33 {all -> 0x0360, blocks: (B:218:0x0342, B:220:0x034a, B:223:0x0368, B:224:0x0373, B:287:0x040f, B:289:0x0413, B:290:0x0419, B:291:0x041a, B:293:0x041e, B:294:0x0421), top: B:333:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:293:0x041e A[Catch: all -> 0x0360, TryCatch #33 {all -> 0x0360, blocks: (B:218:0x0342, B:220:0x034a, B:223:0x0368, B:224:0x0373, B:287:0x040f, B:289:0x0413, B:290:0x0419, B:291:0x041a, B:293:0x041e, B:294:0x0421), top: B:333:0x002c }] */
    /* JADX WARN: Removed duplicated region for block: B:329:0x038e A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:340:0x0398 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:344:0x03a2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:349:0x0403 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r16v1, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v39 */
    /* JADX WARN: Type inference failed for: r18v0, types: [android.taobao.windvane.connect.HttpConnector] */
    /* JADX WARN: Type inference failed for: r2v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r2v1 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11 */
    /* JADX WARN: Type inference failed for: r2v12, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v14, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17 */
    /* JADX WARN: Type inference failed for: r2v21 */
    /* JADX WARN: Type inference failed for: r2v22 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32, types: [java.util.zip.GZIPInputStream] */
    /* JADX WARN: Type inference failed for: r2v39 */
    /* JADX WARN: Type inference failed for: r2v40 */
    /* JADX WARN: Type inference failed for: r2v41 */
    /* JADX WARN: Type inference failed for: r2v42 */
    /* JADX WARN: Type inference failed for: r2v43 */
    /* JADX WARN: Type inference failed for: r2v44 */
    /* JADX WARN: Type inference failed for: r2v45 */
    /* JADX WARN: Type inference failed for: r2v46 */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r2v6 */
    /* JADX WARN: Type inference failed for: r4v1 */
    /* JADX WARN: Type inference failed for: r4v2, types: [java.io.InputStream] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r6v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r6v10, types: [java.net.HttpURLConnection] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v13 */
    /* JADX WARN: Type inference failed for: r6v14 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v20, types: [java.net.URLConnection, javax.net.ssl.HttpsURLConnection] */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24 */
    /* JADX WARN: Type inference failed for: r6v25 */
    /* JADX WARN: Type inference failed for: r6v27 */
    /* JADX WARN: Type inference failed for: r6v29 */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v30, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v34 */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v45 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6 */
    /* JADX WARN: Type inference failed for: r6v9 */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.taobao.windvane.connect.C0306d m967a(android.taobao.windvane.connect.C0305c r19) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 1102
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: android.taobao.windvane.connect.HttpConnector.m967a(android.taobao.windvane.connect.c):android.taobao.windvane.connect.d");
    }

    /* renamed from: b */
    public final void m968b(HttpURLConnection httpURLConnection, C0305c c0305c) {
        int iM980f = c0305c.m980f() + 1;
        httpURLConnection.setConnectTimeout(c0305c.m975a() * iM980f);
        httpURLConnection.setReadTimeout(c0305c.m979e() * iM980f);
        httpURLConnection.setInstanceFollowRedirects(false);
        httpURLConnection.setRequestProperty("Host", c0305c.m981g().getHost());
        httpURLConnection.setRequestProperty("Connection", "close");
        httpURLConnection.setRequestProperty("Accept-Encoding", "gzip");
        String strM49805a = AbstractC14100a.m49805a(httpURLConnection.getURL().toString());
        if (strM49805a != null) {
            httpURLConnection.setRequestProperty("Cookie", strM49805a);
        }
        Map mapM976b = c0305c.m976b();
        if (mapM976b != null) {
            for (Map.Entry entry : mapM976b.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnection.setUseCaches(false);
    }

    /* renamed from: c */
    public C0306d m969c(C0305c c0305c) {
        return m970d(c0305c, null);
    }

    /* renamed from: d */
    public C0306d m970d(C0305c c0305c, AbstractC0304b abstractC0304b) {
        if (c0305c == null) {
            throw new NullPointerException("Http connect error, request is null");
        }
        this.f774b = abstractC0304b;
        int i11 = 0;
        this.f773a = 0;
        int iM980f = c0305c.m980f();
        String string = null;
        while (i11 < iM980f) {
            try {
                return m967a(c0305c);
            } catch (HttpOverFlowException e11) {
                e11.printStackTrace();
                string = e11.toString();
            } catch (HttpsErrorException e12) {
                e12.printStackTrace();
                string = e12.toString();
            } catch (NetWorkErrorException e13) {
                e13.printStackTrace();
                string = e13.toString();
                i11++;
                try {
                    Thread.sleep(i11 * 2000);
                } catch (InterruptedException unused) {
                    AbstractC14671l.m51722d(f772c, "HttpConnector retry Sleep has been interrupted, go ahead");
                }
            } catch (RedirectException e14) {
                e14.printStackTrace();
                string = e14.toString();
            }
        }
        C0306d c0306d = new C0306d();
        c0306d.m993g(string);
        return c0306d;
    }
}
