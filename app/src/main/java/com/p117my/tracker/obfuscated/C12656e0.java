package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.text.TextUtils;
import com.p117my.tracker.ads.AdEvent;
import com.p117my.tracker.miniapps.MiniAppEvent;
import com.p117my.tracker.obfuscated.C12646c0;
import com.p117my.tracker.obfuscated.C12684k0;
import io.appmetrica.analytics.impl.C16177c9;
import java.io.ByteArrayOutputStream;
import java.io.OutputStream;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONObject;
import p764y.C23082f;

/* renamed from: com.my.tracker.obfuscated.e0 */
/* loaded from: classes.dex */
public final class C12656e0 {

    /* renamed from: n */
    static final DecimalFormat f37964n;

    /* renamed from: a */
    final Context f37965a;

    /* renamed from: b */
    final C12646c0 f37966b;

    /* renamed from: c */
    final C12732w0 f37967c;

    /* renamed from: d */
    final C12695n f37968d;

    /* renamed from: e */
    final int f37969e;

    /* renamed from: f */
    final int f37970f;

    /* renamed from: g */
    final int f37971g;

    /* renamed from: h */
    final int f37972h;

    /* renamed from: i */
    ByteArrayOutputStream f37973i = new ByteArrayOutputStream(65536);

    /* renamed from: j */
    ByteArrayOutputStream f37974j = new ByteArrayOutputStream(16384);

    /* renamed from: k */
    ByteArrayOutputStream f37975k = new ByteArrayOutputStream(4096);

    /* renamed from: l */
    long f37976l;

    /* renamed from: m */
    long f37977m;

    static {
        DecimalFormat decimalFormat = new DecimalFormat("0.0#####");
        f37964n = decimalFormat;
        decimalFormat.setDecimalFormatSymbols(DecimalFormatSymbols.getInstance(Locale.ROOT));
    }

    private C12656e0(C12646c0 c12646c0, C12732w0 c12732w0, int i11, int i12, int i13, int i14, Context context) {
        this.f37965a = context.getApplicationContext();
        this.f37968d = C12695n.m46246a(c12732w0);
        this.f37966b = c12646c0;
        this.f37967c = c12732w0;
        this.f37969e = i11;
        this.f37970f = i12;
        this.f37971g = i13;
        this.f37972h = i14;
        Long lM45962b = c12646c0.m45962b("timestamp_base");
        this.f37976l = lM45962b == null ? 0L : lM45962b.longValue();
        this.f37977m = c12646c0.m45974g();
    }

    /* renamed from: a */
    public static int m46006a(C12646c0 c12646c0, ByteArrayOutputStream byteArrayOutputStream, ByteArrayOutputStream byteArrayOutputStream2, OutputStream outputStream) {
        C12646c0.e eVarM45953a;
        C12646c0.f fVarM45973f;
        int i11 = 0;
        C12646c0.f fVar = null;
        try {
            eVarM45953a = c12646c0.m45953a("default_session");
            while (eVarM45953a.m45977a()) {
                try {
                    byteArrayOutputStream.reset();
                    long jM45987b = eVarM45953a.m45987b();
                    String strM45988c = eVarM45953a.m45988c();
                    try {
                        fVarM45973f = c12646c0.m45973f(jM45987b);
                        while (fVarM45973f.m45977a()) {
                            try {
                                byteArrayOutputStream2.reset();
                                C12704p0.m46357a(1, fVarM45973f.m45992c(), (OutputStream) byteArrayOutputStream2);
                                if (!fVarM45973f.m45993d()) {
                                    C12704p0.m46357a(2, fVarM45973f.m45991b(), (OutputStream) byteArrayOutputStream2);
                                }
                                C12704p0.m46358a(1, byteArrayOutputStream2, byteArrayOutputStream);
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        try {
                            fVarM45973f.close();
                            if (byteArrayOutputStream.size() != 0) {
                                long jM45990e = eVarM45953a.m45990e();
                                if (jM45990e > 0) {
                                    C12704p0.m46357a(2, jM45990e, (OutputStream) byteArrayOutputStream);
                                }
                                C12704p0.m46358a(42, byteArrayOutputStream, outputStream);
                                i11++;
                            }
                        } catch (Throwable th3) {
                            C12728v0.m46444b("MyTrackerRepository error: failed to read session " + strM45988c + ": ", th3);
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        fVarM45973f = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    fVar = eVarM45953a;
                    try {
                        C12728v0.m46444b("MyTrackerRepository error: failed to read sessions: ", th);
                        if (fVar != null) {
                            eVarM45953a = fVar;
                            eVarM45953a.close();
                        }
                        C12728v0.m46439a("MyTrackerRepository: " + i11 + " sessions are prepared to sending");
                        return i11;
                    } finally {
                        if (fVar != null) {
                            fVar.close();
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
        eVarM45953a.close();
        C12728v0.m46439a("MyTrackerRepository: " + i11 + " sessions are prepared to sending");
        return i11;
    }

    /* renamed from: b */
    public List<C12712r0> m46030b() {
        ArrayList arrayList = new ArrayList();
        C12646c0.d dVarM45976i = null;
        try {
            dVarM45976i = this.f37966b.m45976i();
            while (dVarM45976i.m45977a()) {
                C12712r0 c12712r0M46396a = C12712r0.m46396a(dVarM45976i.m45983b(), dVarM45976i.m45985d(), dVarM45976i.m45986e());
                if (c12712r0M46396a != null) {
                    arrayList.add(c12712r0M46396a.m46398a(dVarM45976i.m45984c()));
                }
            }
        } catch (Throwable th2) {
            try {
                C12728v0.m46444b("MyTrackerRepository error: error while reading purchases", th2);
            } finally {
                if (dVarM45976i != null) {
                    dVarM45976i.close();
                }
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:20:0x009e A[Catch: all -> 0x0047, TryCatch #1 {all -> 0x0047, blocks: (B:6:0x0011, B:8:0x0041, B:12:0x004a, B:18:0x0066, B:20:0x009e, B:21:0x00a5, B:16:0x0060, B:14:0x005b), top: B:53:0x0011, inners: #0 }] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00c5 A[Catch: all -> 0x010f, TRY_LEAVE, TryCatch #3 {all -> 0x010f, blocks: (B:22:0x00bf, B:24:0x00c5, B:32:0x010b, B:36:0x0114, B:37:0x0117, B:38:0x0118, B:25:0x00f3, B:27:0x0101, B:28:0x0105), top: B:56:0x00bf, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0118 A[Catch: all -> 0x010f, TRY_LEAVE, TryCatch #3 {all -> 0x010f, blocks: (B:22:0x00bf, B:24:0x00c5, B:32:0x010b, B:36:0x0114, B:37:0x0117, B:38:0x0118, B:25:0x00f3, B:27:0x0101, B:28:0x0105), top: B:56:0x00bf, inners: #2 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x012e  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0150  */
    /* JADX WARN: Type inference failed for: r1v11, types: [com.my.tracker.obfuscated.t$b] */
    /* JADX WARN: Type inference failed for: r1v12 */
    /* JADX WARN: Type inference failed for: r1v13 */
    /* JADX WARN: Type inference failed for: r1v3 */
    /* JADX WARN: Type inference failed for: r1v4, types: [com.my.tracker.obfuscated.t$b<java.lang.String>] */
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.p117my.tracker.obfuscated.AbstractC12719t.b<java.lang.String> m46039c() {
        /*
            Method dump skipped, instructions count: 344
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.p117my.tracker.obfuscated.C12656e0.m46039c():com.my.tracker.obfuscated.t$b");
    }

    /* renamed from: d */
    public boolean m46041d(long j11, long j12) {
        AutoCloseable autoCloseable = null;
        try {
            C12646c0.e eVarM45953a = this.f37966b.m45953a("default_session");
            long jM45960b = 0;
            if (eVarM45953a.m45977a()) {
                long jM45987b = eVarM45953a.m45987b();
                long jM45989d = eVarM45953a.m45989d();
                long jM45990e = eVarM45953a.m45990e();
                if (this.f37976l == 0) {
                    m46031b(jM45989d);
                }
                C12728v0.m46439a("MyTrackerRepository: finish previous session");
                if (j12 == 0) {
                    this.f37966b.m45957a(jM45987b, jM45989d - this.f37976l, true, 0L);
                } else {
                    C12646c0 c12646c0 = this.f37966b;
                    long j13 = this.f37976l;
                    c12646c0.m45957a(jM45987b, jM45989d - j13, false, j12 - j13);
                }
                long jM45970e = this.f37966b.m45970e(jM45987b);
                C12728v0.m46439a("MyTrackerRepository: session timestamps count: " + jM45970e);
                long j14 = (long) this.f37971g;
                if (jM45970e > j14) {
                    jM45960b = this.f37966b.m45960b(jM45987b, jM45970e - j14);
                    C12728v0.m46439a("MyTrackerRepository: maximum count of session timestamps is exceeded, remove oldest timestamps, count: " + jM45960b);
                }
                C12728v0.m46439a("MyTrackerRepository: start new session");
                this.f37966b.m45956a(jM45987b, j11, jM45990e + jM45960b);
            } else {
                C12728v0.m46439a("MyTrackerRepository: insert session");
                if (this.f37966b.m45951a("default_session", j11) == C12646c0.f37915v) {
                    C12728v0.m46443b("MyTrackerRepository error: session insertion failed ");
                    eVarM45953a.close();
                    return false;
                }
                if (this.f37976l == 0) {
                    m46031b(j11);
                }
            }
            eVarM45953a.close();
            return true;
        } catch (Throwable th2) {
            try {
                C12728v0.m46444b("MyTrackerRepository error: session insertion failed ", th2);
                return false;
            } finally {
                if (0 != 0) {
                    autoCloseable.close();
                }
            }
        }
    }

    /* renamed from: a */
    public static int m46007a(C12646c0 c12646c0, ByteArrayOutputStream byteArrayOutputStream, OutputStream outputStream) {
        int i11;
        C12646c0.b bVarM45972f;
        C12646c0.c cVarM45964c;
        int i12;
        int i13 = 0;
        C12646c0.c cVar = null;
        try {
            bVarM45972f = c12646c0.m45972f();
            i11 = 0;
            while (bVarM45972f.m45977a()) {
                try {
                    byteArrayOutputStream.reset();
                    int iM45981e = (int) bVarM45972f.m45981e();
                    long jM45979c = bVarM45972f.m45979c();
                    byte[] bArrM45978b = bVarM45972f.m45978b();
                    try {
                        cVarM45964c = c12646c0.m45964c(jM45979c);
                        int i14 = 0;
                        while (cVarM45964c.m45977a()) {
                            try {
                                C12704p0.m46357a(2, cVarM45964c.m45982b(), (OutputStream) byteArrayOutputStream);
                                i14++;
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        if (i14 == 0) {
                            C12728v0.m46443b("MyTrackerRepository error: no timestamps for event " + iM45981e + ", event ignored");
                            try {
                                cVarM45964c.close();
                            } catch (Throwable th3) {
                                C12728v0.m46444b("MyTrackerRepository error: failed to read event " + iM45981e, th3);
                            }
                        } else {
                            cVarM45964c.close();
                            C12704p0.m46367b(1, iM45981e, byteArrayOutputStream);
                            long jM45980d = bVarM45972f.m45980d();
                            if (jM45980d > 0) {
                                C12704p0.m46357a(3, jM45980d, (OutputStream) byteArrayOutputStream);
                            }
                            if (bArrM45978b.length > 0) {
                                switch (iM45981e) {
                                    case 1:
                                        i12 = 12;
                                        break;
                                    case 2:
                                        i12 = 13;
                                        break;
                                    case 3:
                                        i12 = 11;
                                        break;
                                    case 4:
                                    case 11:
                                    case 12:
                                    case 16:
                                    case C23082f.HIGH_LIMITED_APP_NUM /* 30 */:
                                    case 32:
                                    default:
                                        C12728v0.m46443b("MyTrackerRepository error: unrecognized eventType " + iM45981e);
                                        continue;
                                    case 5:
                                        i12 = 17;
                                        break;
                                    case 6:
                                        i12 = 22;
                                        break;
                                    case 7:
                                        i12 = 18;
                                        break;
                                    case 8:
                                        i12 = 19;
                                        break;
                                    case 9:
                                        i12 = 20;
                                        break;
                                    case 10:
                                        i12 = 23;
                                        break;
                                    case 13:
                                        i12 = 21;
                                        break;
                                    case 14:
                                        i12 = 14;
                                        break;
                                    case 15:
                                        i12 = 16;
                                        break;
                                    case 17:
                                        i12 = 25;
                                        break;
                                    case 18:
                                        i12 = 26;
                                        break;
                                    case 19:
                                        i12 = 27;
                                        break;
                                    case 20:
                                        i12 = 28;
                                        break;
                                    case 21:
                                        i12 = 29;
                                        break;
                                    case 22:
                                        i12 = 30;
                                        break;
                                    case 23:
                                        i12 = 31;
                                        break;
                                    case 24:
                                        i12 = 32;
                                        break;
                                    case 25:
                                        i12 = 33;
                                        break;
                                    case 26:
                                        i12 = 34;
                                        break;
                                    case C16177c9.f47433J /* 27 */:
                                        i12 = 35;
                                        break;
                                    case 28:
                                        i12 = 36;
                                        break;
                                    case C16177c9.f47434K /* 29 */:
                                        i12 = 37;
                                        break;
                                    case 31:
                                        i12 = 39;
                                        break;
                                    case 33:
                                        i12 = 41;
                                        break;
                                }
                                C12704p0.m46361a(i12, bArrM45978b, byteArrayOutputStream);
                            }
                            C12704p0.m46358a(41, byteArrayOutputStream, outputStream);
                            i11++;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        cVarM45964c = null;
                    }
                } catch (Throwable th5) {
                    th = th5;
                    cVar = bVarM45972f;
                    i13 = i11;
                    try {
                        C12728v0.m46444b("MyTrackerRepository error: failed to read events: ", th);
                        if (cVar != null) {
                            i11 = i13;
                            bVarM45972f = cVar;
                            bVarM45972f.close();
                            i13 = i11;
                        }
                        C12728v0.m46439a("MyTrackerRepository: " + i13 + " events are prepared to sending");
                        return i13;
                    } finally {
                        if (cVar != null) {
                            cVar.close();
                        }
                    }
                }
            }
        } catch (Throwable th6) {
            th = th6;
        }
        bVarM45972f.close();
        i13 = i11;
        C12728v0.m46439a("MyTrackerRepository: " + i13 + " events are prepared to sending");
        return i13;
    }

    /* renamed from: b */
    public void m46031b(long j11) {
        try {
            this.f37966b.m45958a("timestamp_base", Long.valueOf(j11));
            this.f37976l = j11;
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: ", th2);
        }
    }

    /* renamed from: c */
    public boolean m46040c(long j11, long j12) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38279v) {
                if (i11 == 2) {
                    C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                }
            }
            return m46015a(29, this.f37973i.toByteArray(), false, true, j12);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 29", th2);
            return false;
        }
    }

    /* renamed from: a */
    public long m46010a() {
        return this.f37977m;
    }

    /* renamed from: b */
    public void m46032b(C12712r0 c12712r0) {
        Long lM46401b = c12712r0.m46401b();
        if (lM46401b != null) {
            try {
                this.f37966b.m45955a(lM46401b.longValue());
            } catch (Throwable th2) {
                C12728v0.m46444b("MyTrackerRepository error: error while removing raw purchase with id " + lM46401b, th2);
            }
        }
    }

    /* renamed from: a */
    public static C12656e0 m46008a(C12732w0 c12732w0, int i11, int i12, int i13, int i14, Context context) {
        C12646c0 c12646c0M45947a = C12646c0.m45947a(c12732w0.m46476g(), context);
        if (c12646c0M45947a == null) {
            C12728v0.m46443b("MyTrackerRepository error: database is null");
            return null;
        }
        try {
            return new C12656e0(c12646c0M45947a, c12732w0, i11, i12, i13, i14, context);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: failed to create MyTrackerRepository instance", th2);
            return null;
        }
    }

    /* renamed from: b */
    public boolean m46033b(long j11, long j12) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38278u) {
                if (i11 == 2) {
                    C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                }
            }
            return m46015a(28, this.f37973i.toByteArray(), false, true, j12);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 28", th2);
            return false;
        }
    }

    /* renamed from: a */
    public static C12656e0 m46009a(C12732w0 c12732w0, Context context) {
        return m46008a(c12732w0, 1000, 500, 500, 100, context);
    }

    /* renamed from: b */
    public boolean m46034b(long j11, long j12, long j13, long j14) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38276s) {
                if (i11 == 2) {
                    C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                } else if (i11 == 3) {
                    C12704p0.m46357a(i11, j12, (OutputStream) this.f37973i);
                } else if (i11 == 4) {
                    C12704p0.m46357a(i11, j13, (OutputStream) this.f37973i);
                }
            }
            return m46015a(26, this.f37973i.toByteArray(), false, true, j14);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 26", th2);
            return false;
        }
    }

    /* renamed from: a */
    public void m46011a(C12712r0 c12712r0) {
        String string = c12712r0.m46403d().toString();
        String strM46400a = c12712r0.m46400a();
        try {
            if (this.f37966b.m45975h() >= this.f37972h) {
                C12728v0.m46439a("MyTrackerRepository: max count of raw purchases is reached");
                C12728v0.m46439a("MyTrackerRepository: raw purchase with data: " + string + ", signature " + strM46400a + " isn't inserted");
                return;
            }
            long jM45952a = this.f37966b.m45952a(string, strM46400a, c12712r0.m46405f());
            if (jM45952a >= 0) {
                C12728v0.m46439a("MyTrackerRepository: raw purchase was inserted; id: " + jM45952a + ", data: " + string + ", signature: " + strM46400a);
                c12712r0.m46398a(jM45952a);
            }
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: can't insert raw purchase with data: " + string + ", signature " + strM46400a, th2);
        }
    }

    /* renamed from: b */
    public boolean m46035b(String str, String str2, long j11) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38265h) {
                if (i11 == 1) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                } else if (i11 == 2 && !TextUtils.isEmpty(str2)) {
                    C12704p0.m46360a(i11, str2, this.f37973i);
                }
            }
            return m46015a(2, this.f37973i.toByteArray(), true, false, j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 2", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46012a(int i11, String str, String str2, Map<String, String> map, long j11) {
        try {
            this.f37973i.reset();
            for (int i12 : InterfaceC12700o0.f38264g) {
                if (i12 == 1) {
                    C12739y.m46497a(i12, map, this.f37974j, this.f37973i);
                } else if (i12 == 2) {
                    C12704p0.m46360a(i12, str, this.f37973i);
                } else if (i12 == 3) {
                    C12704p0.m46360a(i12, str2, this.f37973i);
                }
            }
            return m46014a(i11, this.f37973i.toByteArray(), j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: " + i11, th2);
            return false;
        }
    }

    /* renamed from: b */
    public boolean m46036b(String str, String str2, long j11, long j12, long j13) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38267j) {
                if (i11 == 1) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                } else if (i11 != 2) {
                    if (i11 == 3) {
                        C12704p0.m46357a(i11, j12, (OutputStream) this.f37973i);
                    } else if (i11 == 4) {
                        C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                    }
                } else if (!TextUtils.isEmpty(str2)) {
                    C12704p0.m46360a(i11, str2, this.f37973i);
                }
            }
            return m46015a(31, this.f37973i.toByteArray(), true, false, j13);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 31", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46013a(int i11, Map<String, String> map, long j11) {
        try {
            this.f37973i.reset();
            for (int i12 : InterfaceC12700o0.f38259b) {
                if (i12 == 1) {
                    C12739y.m46497a(i12, map, this.f37974j, this.f37973i);
                } else if (i12 == 2) {
                    C12704p0.m46367b(i12, i11, this.f37973i);
                }
            }
            return m46014a(13, this.f37973i.toByteArray(), j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 13", th2);
            return false;
        }
    }

    /* renamed from: b */
    public boolean m46037b(String str, String str2, Map<String, String> map, long j11) {
        return m46012a(8, str, str2, map, j11);
    }

    /* renamed from: a */
    public boolean m46014a(int i11, byte[] bArr, long j11) {
        try {
            return m46015a(i11, bArr, false, true, j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: " + i11, th2);
            return false;
        }
    }

    /* renamed from: b */
    public boolean m46038b(Map<String, String> map, long j11) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38259b) {
                if (i11 == 1) {
                    C12739y.m46497a(i11, map, this.f37974j, this.f37973i);
                }
            }
            return m46014a(13, this.f37973i.toByteArray(), j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 13", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46015a(int i11, byte[] bArr, boolean z11, boolean z12, long j11) {
        long jM45979c;
        long jM45980d;
        boolean z13;
        long j12;
        boolean z14 = z11;
        try {
            jM45979c = C12646c0.f37915v;
            if (z12) {
                C12646c0.b bVarM45961b = null;
                try {
                    bVarM45961b = this.f37966b.m45961b(i11, bArr);
                    if (bVarM45961b.m45977a()) {
                        jM45979c = bVarM45961b.m45979c();
                        jM45980d = bVarM45961b.m45980d();
                    } else {
                        jM45980d = 0;
                    }
                    bVarM45961b.close();
                } catch (Throwable th2) {
                    if (bVarM45961b != null) {
                        bVarM45961b.close();
                    }
                    throw th2;
                }
            } else {
                jM45980d = 0;
            }
        } catch (Throwable th3) {
            th = th3;
            z14 = false;
            C12728v0.m46444b("MyTrackerRepository error: event insertion failed, type: " + i11, th);
            return z14;
        }
        try {
            if (jM45979c == C12646c0.f37915v) {
                C12728v0.m46439a("MyTrackerRepository: insert " + i11 + " event");
                long jM45948a = this.f37966b.m45948a(i11, bArr, z14);
                if (jM45948a == C12646c0.f37915v || !z14) {
                    j12 = jM45948a;
                    z13 = false;
                } else {
                    j12 = jM45948a;
                    z13 = false;
                    this.f37977m++;
                }
                jM45979c = j12;
            } else {
                z13 = false;
                C12728v0.m46439a("MyTrackerRepository: aggregate " + i11 + " event");
            }
            if (jM45979c == C12646c0.f37915v) {
                C12728v0.m46443b("MyTrackerRepository error: event insertion failed, type: " + i11);
                return z13;
            }
            if (this.f37976l == 0) {
                m46031b(j11);
            }
            this.f37966b.m45966c(jM45979c, j11 - this.f37976l);
            long jM45959b = this.f37966b.m45959b(jM45979c);
            C12728v0.m46439a("MyTrackerRepository: event timestamps count: " + jM45959b);
            long j13 = (long) this.f37969e;
            if (jM45959b <= j13) {
                return true;
            }
            long jM45949a = this.f37966b.m45949a(jM45979c, jM45959b - j13);
            this.f37966b.m45969d(jM45979c, jM45980d + jM45949a);
            C12728v0.m46439a("MyTrackerRepository: maximum count of event timestamps is exceeded, remove oldest timestamps, count: " + jM45949a);
            return true;
        } catch (Throwable th4) {
            th = th4;
            C12728v0.m46444b("MyTrackerRepository error: event insertion failed, type: " + i11, th);
            return z14;
        }
    }

    /* renamed from: a */
    public boolean m46016a(long j11) {
        return m46014a(3, new byte[0], j11);
    }

    /* renamed from: a */
    public boolean m46017a(long j11, long j12) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38275r) {
                if (i11 == 2) {
                    C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                }
            }
            return m46015a(25, this.f37973i.toByteArray(), false, true, j12);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 25", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46018a(long j11, long j12, long j13, long j14) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38277t) {
                if (i11 == 2) {
                    C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                } else if (i11 == 3) {
                    C12704p0.m46357a(i11, j12, (OutputStream) this.f37973i);
                } else if (i11 == 4) {
                    C12704p0.m46357a(i11, j13, (OutputStream) this.f37973i);
                }
            }
            return m46015a(27, this.f37973i.toByteArray(), false, true, j14);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 27", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46019a(long j11, String str, C12684k0.a aVar, long j12) {
        String str2;
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38260c) {
                if (i11 == 1) {
                    C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                } else if (i11 == 2) {
                    this.f37974j.reset();
                    for (int i12 : InterfaceC12700o0.f38261d) {
                        if (i12 == 1) {
                            if (!TextUtils.isEmpty(str)) {
                                C12704p0.m46360a(i12, str, this.f37974j);
                            }
                        } else if (i12 != 2) {
                            if (i12 != 3) {
                                if (i12 == 4 && aVar != null) {
                                    str2 = aVar.f38059c;
                                    C12704p0.m46360a(i12, str2, this.f37974j);
                                }
                            } else if (aVar != null) {
                                str2 = aVar.f38058b;
                                C12704p0.m46360a(i12, str2, this.f37974j);
                            }
                        } else if (aVar != null) {
                            C12704p0.m46367b(i12, aVar.f38057a, this.f37974j);
                        }
                    }
                    if (this.f37974j.size() > 0) {
                        C12704p0.m46358a(i11, this.f37974j, this.f37973i);
                    }
                }
            }
            return m46015a(1, this.f37973i.toByteArray(), true, false, j12);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 1", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46020a(AdEvent adEvent, long j11) {
        String str;
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38270m) {
                switch (i11) {
                    case 1:
                        C12704p0.m46367b(i11, adEvent.network, this.f37973i);
                        continue;
                    case 2:
                        if (adEvent.eventType == 19) {
                            str = f37964n.format(adEvent.revenue);
                            break;
                        }
                    case 3:
                        if (adEvent.eventType == 19) {
                            str = adEvent.currency;
                            break;
                        }
                    case 4:
                        str = adEvent.source;
                        break;
                    case 5:
                        str = adEvent.placementId;
                        break;
                    case 6:
                        str = adEvent.adId;
                        break;
                    case 7:
                        str = adEvent.adFormat;
                        break;
                    default:
                        continue;
                }
                C12704p0.m46360a(i11, str, this.f37973i);
            }
            return m46015a(adEvent.eventType, this.f37973i.toByteArray(), true, true, j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: " + adEvent.eventType, th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46021a(MiniAppEvent miniAppEvent, long j11) {
        String str;
        int i11 = miniAppEvent.eventType;
        try {
            this.f37973i.reset();
            boolean z11 = i11 == 20 || i11 == 21;
            for (int i12 : InterfaceC12700o0.f38274q) {
                switch (i12) {
                    case 1:
                        if (i11 == 24) {
                            C12739y.m46497a(i12, miniAppEvent.eventParams, this.f37974j, this.f37973i);
                            continue;
                        }
                    case 2:
                        str = miniAppEvent.miniAppId;
                        break;
                    case 3:
                        str = miniAppEvent.platformUserId;
                        break;
                    case 4:
                        if (i11 == 20) {
                            str = miniAppEvent.query;
                            break;
                        }
                    case 5:
                        if (i11 == 24 || i11 == 22 || i11 == 23) {
                            str = miniAppEvent.customUserId;
                            break;
                        }
                        break;
                    case 6:
                        if (i11 == 24) {
                            str = miniAppEvent.name;
                            break;
                        }
                    default:
                        continue;
                }
                C12704p0.m46360a(i12, str, this.f37973i);
            }
            byte[] byteArray = this.f37973i.toByteArray();
            if (i11 == 24) {
                long j12 = i11;
                if (this.f37966b.m45967d(j12) >= this.f37970f && this.f37966b.m45950a(j12, byteArray) == 0) {
                    C12728v0.m46439a("MyTrackerRepository: maximum count of mini-app custom events is exceeded, event has been skipped");
                    return false;
                }
            }
            return m46015a(i11, byteArray, z11, true, j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: " + i11, th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46022a(C12712r0 c12712r0, Map<String, String> map) {
        boolean z11;
        String string;
        String strOptString;
        try {
            this.f37973i.reset();
            JSONObject jSONObjectM46404e = c12712r0.m46404e();
            String str = null;
            if (jSONObjectM46404e != null) {
                try {
                    string = jSONObjectM46404e.toString();
                } catch (Throwable th2) {
                    C12728v0.m46440a("MyTrackerRepository error: can't convert skuDetails json to string", th2);
                    string = null;
                }
                try {
                    str = f37964n.format(Double.parseDouble(jSONObjectM46404e.optString("price_amount_micros")) / 1000000.0d);
                } catch (Throwable th3) {
                    C12728v0.m46440a("MyTrackerRepository error: wrong price in micros in sku details: ", th3);
                }
                strOptString = jSONObjectM46404e.optString("price_currency_code");
            } else {
                strOptString = null;
                string = null;
            }
            for (int i11 : InterfaceC12700o0.f38272o) {
                if (i11 == 1) {
                    C12739y.m46497a(i11, map, this.f37974j, this.f37973i);
                } else if (i11 == 2) {
                    this.f37974j.reset();
                    for (int i12 : InterfaceC12700o0.f38273p) {
                        if (i12 == 1) {
                            z11 = false;
                            try {
                                C12704p0.m46360a(i12, c12712r0.m46403d().toString(), this.f37974j);
                            } catch (Throwable th4) {
                                C12728v0.m46444b("MyTrackerRepository error: can't convert purchaseData json to string", th4);
                            }
                        } else if (i12 == 2) {
                            z11 = false;
                            try {
                                C12704p0.m46360a(i12, c12712r0.m46400a(), this.f37974j);
                            } catch (Throwable th5) {
                                th = th5;
                                C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 10", th);
                                return z11;
                            }
                        } else if (i12 == 3) {
                            C12704p0.m46360a(i12, string, this.f37974j);
                        }
                    }
                    if (this.f37974j.size() > 0) {
                        C12704p0.m46358a(i11, this.f37974j, this.f37973i);
                    }
                } else if (i11 == 4) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                } else if (i11 == 5) {
                    C12704p0.m46360a(i11, strOptString, this.f37973i);
                }
            }
            z11 = false;
            return m46015a(10, this.f37973i.toByteArray(), true, false, c12712r0.m46405f());
        } catch (Throwable th6) {
            th = th6;
            z11 = false;
        }
    }

    /* renamed from: a */
    public boolean m46023a(String str, long j11) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38268k) {
                if (i11 == 1) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                }
            }
            return m46015a(33, this.f37973i.toByteArray(), true, false, j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 33", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46024a(String str, String str2, long j11) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38271n) {
                if (i11 == 1) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                } else if (i11 == 2 && !TextUtils.isEmpty(str2)) {
                    C12704p0.m46360a(i11, str2, this.f37973i);
                }
            }
            return m46015a(15, this.f37973i.toByteArray(), true, true, j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 15", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46025a(String str, String str2, long j11, long j12, long j13) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38266i) {
                if (i11 == 1) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                } else if (i11 != 2) {
                    if (i11 == 3) {
                        C12704p0.m46357a(i11, j12, (OutputStream) this.f37973i);
                    } else if (i11 == 4) {
                        C12704p0.m46357a(i11, j11, (OutputStream) this.f37973i);
                    }
                } else if (!TextUtils.isEmpty(str2)) {
                    C12704p0.m46360a(i11, str2, this.f37973i);
                }
            }
            return m46015a(14, this.f37973i.toByteArray(), true, false, j13);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 14", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46026a(String str, String str2, String str3, String str4, String str5, long j11) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38262e) {
                if (i11 == 1) {
                    C12704p0.m46360a(i11, str3, this.f37973i);
                } else if (i11 == 2) {
                    C12704p0.m46360a(i11, str4, this.f37973i);
                } else if (i11 == 3) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                } else if (i11 == 4) {
                    C12704p0.m46360a(i11, str2, this.f37973i);
                } else if (i11 == 5) {
                    this.f37974j.reset();
                    for (int i12 : InterfaceC12700o0.f38263f) {
                        if (i12 == 1 && !TextUtils.isEmpty(str5)) {
                            C12704p0.m46360a(i12, str5, this.f37974j);
                        }
                    }
                    if (this.f37974j.size() > 0) {
                        C12704p0.m46358a(i11, this.f37974j, this.f37973i);
                    }
                }
            }
            return m46015a(5, this.f37973i.toByteArray(), true, false, j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 5", th2);
            return false;
        }
    }

    /* renamed from: a */
    public boolean m46027a(String str, String str2, Map<String, String> map, long j11) {
        return m46012a(7, str, str2, map, j11);
    }

    /* renamed from: a */
    public boolean m46028a(String str, Map<String, String> map, long j11) {
        byte[] byteArray;
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38269l) {
                if (i11 == 1) {
                    C12739y.m46497a(i11, map, this.f37974j, this.f37973i);
                } else if (i11 == 2) {
                    C12704p0.m46360a(i11, str, this.f37973i);
                }
            }
            byteArray = this.f37973i.toByteArray();
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 6", th2);
        }
        if (this.f37966b.m45967d(6L) >= this.f37970f) {
            long jLongValue = 0;
            if (this.f37966b.m45950a(6L, byteArray) == 0) {
                C12728v0.m46439a("MyTrackerRepository: maximum count of custom events is exceeded, event has been skipped");
                Long lM45962b = this.f37966b.m45962b("custom_events_skipped_count");
                if (lM45962b != null) {
                    jLongValue = lM45962b.longValue();
                }
                long j12 = jLongValue + 1;
                C12728v0.m46439a("MyTrackerRepository: skipped custom events count: " + j12);
                this.f37966b.m45958a("custom_events_skipped_count", Long.valueOf(j12));
                return false;
            }
        }
        return m46015a(6, byteArray, false, true, j11);
    }

    /* renamed from: a */
    public boolean m46029a(Map<String, String> map, long j11) {
        try {
            this.f37973i.reset();
            for (int i11 : InterfaceC12700o0.f38258a) {
                if (i11 == 1) {
                    C12739y.m46497a(i11, map, this.f37974j, this.f37973i);
                }
            }
            return m46014a(9, this.f37973i.toByteArray(), j11);
        } catch (Throwable th2) {
            C12728v0.m46444b("MyTrackerRepository error: event serialization failed, type: 9", th2);
            return false;
        }
    }
}
