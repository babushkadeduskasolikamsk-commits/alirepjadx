package p293i9;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.android.spdy.AccsSSLCallback;
import org.android.spdy.SessionCb;
import org.android.spdy.SessionExtraCb;
import org.android.spdy.SpdyErrorException;
import org.android.spdy.SpdyProtocol;
import org.android.spdy.SpdySession;
import org.android.spdy.SuperviseConnectInfo;
import p244g9.C14788f;
import p244g9.C14789g;
import p326j9.AbstractC17450a0;
import p326j9.AbstractC17452b0;
import p326j9.AbstractC17455e;
import p326j9.AbstractC17461k;
import p773y8.C23156d;

/* renamed from: i9.g */
/* loaded from: classes4.dex */
public abstract class AbstractC15337g {

    /* renamed from: a */
    public static final C14789g f45379a = new C14789g();

    /* renamed from: b */
    public static int f45380b = 0;

    /* renamed from: c */
    public static final Object f45381c = new Object();

    /* renamed from: d */
    public static final Object f45382d = new Object();

    /* renamed from: e */
    public static int f45383e = -1;

    /* renamed from: f */
    public static int f45384f = 0;

    /* renamed from: g */
    public static SpdySession f45385g = null;

    /* renamed from: h */
    public static ByteArrayOutputStream f45386h = null;

    /* renamed from: i */
    public static long f45387i = 0;

    /* renamed from: j */
    public static long f45388j = 0;

    /* renamed from: k */
    public static byte[] f45389k = null;

    /* renamed from: l */
    public static boolean f45390l = true;

    /* renamed from: m */
    public static boolean f45391m = false;

    /* renamed from: i9.g$a */
    public static class a implements AccsSSLCallback {
        @Override // org.android.spdy.AccsSSLCallback
        public byte[] getSSLPublicKey(int i11, byte[] bArr) {
            return C15336f.m53347c().m53352f(16, SpdyProtocol.TNET_PUBKEY_SG_KEY, bArr);
        }
    }

    /* renamed from: p */
    public static void m53368p() {
        AbstractC17461k.m57047d();
        synchronized (f45382d) {
            try {
                SpdySession spdySession = f45385g;
                if (spdySession != null) {
                    spdySession.closeSession();
                }
                f45385g = null;
                AbstractC15331a.m53325a();
                AbstractC17452b0.m57006b();
            } catch (Throwable th2) {
                throw th2;
            }
        }
        m53372t();
    }

    /* renamed from: q */
    public static long m53369q(byte[] bArr) {
        if (bArr == null || bArr.length < 12) {
            return -1L;
        }
        return AbstractC17455e.m57030b(bArr, 1, 3);
    }

    /* renamed from: r */
    public static void m53370r() {
        synchronized (f45382d) {
            try {
                if (f45385g == null) {
                    AbstractC17452b0.m57006b();
                    AbstractC15331a.m53334j();
                    f45390l = true;
                } else {
                    f45390l = false;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: s */
    public static void m53371s() {
        if (f45385g == null) {
            AbstractC15331a.f45352c = AbstractC17450a0.m56997a();
            f45391m = true;
        }
    }

    /* renamed from: t */
    public static void m53372t() {
        Object obj = f45381c;
        synchronized (obj) {
            obj.notifyAll();
        }
    }

    /* renamed from: u */
    public static void m53373u(SpdySession spdySession) {
        byte[] bArr;
        synchronized (f45382d) {
            while (true) {
                try {
                    SpdySession spdySession2 = f45385g;
                    if (spdySession == spdySession2 && spdySession2 != null && (bArr = f45389k) != null) {
                        int length = bArr.length;
                        int i11 = f45384f;
                        if (length <= i11) {
                            break;
                        }
                        try {
                            if (bArr.length - i11 > 131072) {
                                spdySession.sendCustomControlFrame(-1, -1, -1, 131072, AbstractC17455e.m57035g(bArr, i11, 131072));
                                f45384f += 131072;
                            } else {
                                int length2 = bArr.length - i11;
                                if (length2 > 0) {
                                    spdySession.sendCustomControlFrame(-1, -1, -1, length2, AbstractC17455e.m57035g(bArr, i11, length2));
                                    f45384f += length2;
                                }
                            }
                        } catch (SpdyErrorException e11) {
                            AbstractC17461k.m57052i("TnetUtil", "SpdyErrorException", e11);
                            if (e11.SpdyErrorGetCode() != -3848) {
                                f45383e = e11.SpdyErrorGetCode();
                                m53368p();
                            }
                            return;
                        }
                    } else {
                        break;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:72:0x01a3 A[Catch: all -> 0x002e, TryCatch #6 {, blocks: (B:8:0x0026, B:10:0x002a, B:14:0x0031, B:16:0x0046, B:18:0x004a, B:20:0x004e, B:26:0x0062, B:28:0x006c, B:29:0x0077, B:31:0x0091, B:32:0x0099, B:34:0x00a3, B:36:0x00ad, B:39:0x00d1, B:41:0x00d9, B:43:0x010e, B:47:0x011c, B:48:0x0123, B:56:0x0156, B:70:0x019a, B:72:0x01a3, B:74:0x01ad, B:75:0x01b8, B:76:0x01c6, B:59:0x0168, B:46:0x0117, B:69:0x018a, B:38:0x00c0, B:60:0x0169, B:62:0x016d, B:64:0x0171, B:66:0x017b, B:67:0x0186), top: B:103:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x01d0 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r25v1 */
    /* JADX WARN: Type inference failed for: r25v2 */
    /* JADX WARN: Type inference failed for: r25v8 */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static p293i9.C15332b m53374v(byte[] r25) {
        /*
            Method dump skipped, instructions count: 541
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: p293i9.AbstractC15337g.m53374v(byte[]):i9.b");
    }

    /* renamed from: i9.g$b */
    public static class b implements SessionCb, SessionExtraCb {

        /* renamed from: a */
        public byte[] f45392a;

        /* renamed from: b */
        public String f45393b;

        public b(String str) {
            this.f45393b = "accs_ssl_key2_" + str;
        }

        /* renamed from: a */
        public final int m53375a(byte[] bArr) {
            return (bArr == null || C15336f.m53347c().m53351e(this.f45393b, bArr) == 0) ? -1 : 0;
        }

        @Override // org.android.spdy.SessionCb
        public byte[] getSSLMeta(SpdySession spdySession) {
            if (!C15336f.m53347c().m53349b()) {
                return this.f45392a;
            }
            byte[] bArrM53348a = C15336f.m53347c().m53348a(this.f45393b);
            return bArrM53348a != null ? bArrM53348a : new byte[0];
        }

        @Override // org.android.spdy.SessionCb
        public int putSSLMeta(SpdySession spdySession, byte[] bArr) {
            if (C15336f.m53347c().m53349b()) {
                return m53375a(bArr);
            }
            this.f45392a = bArr;
            return 0;
        }

        @Override // org.android.spdy.SessionCb
        public void spdyCustomControlFrameRecvCallback(SpdySession spdySession, Object obj, int i11, int i12, int i13, int i14, byte[] bArr) throws IOException {
            if (spdySession != AbstractC15337g.f45385g) {
                AbstractC17461k.m57063t("TnetUtil", "[spdyCustomControlFrameRecvCallback] session != spdySessionUT");
                return;
            }
            if (AbstractC15337g.f45386h == null) {
                ByteArrayOutputStream unused = AbstractC15337g.f45386h = new ByteArrayOutputStream(1024);
                long unused2 = AbstractC15337g.f45388j = AbstractC15337g.m53369q(bArr);
            }
            if (AbstractC15337g.f45388j == -1) {
                int unused3 = AbstractC15337g.f45383e = -1;
                AbstractC15337g.m53368p();
                AbstractC15337g.m53372t();
                return;
            }
            try {
                AbstractC15337g.f45386h.write(bArr);
            } catch (IOException unused4) {
            }
            AbstractC15337g.f45387i += bArr.length;
            if (AbstractC15337g.f45388j == AbstractC15337g.f45387i - 8) {
                try {
                    AbstractC15337g.f45386h.flush();
                } catch (IOException unused5) {
                }
                byte[] byteArray = AbstractC15337g.f45386h.toByteArray();
                try {
                    AbstractC15337g.f45386h.close();
                } catch (IOException unused6) {
                }
                int unused7 = AbstractC15337g.f45383e = AbstractC15331a.m53335k(byteArray);
                if (AbstractC15337g.f45383e != 0) {
                    AbstractC15337g.m53368p();
                }
                AbstractC15337g.m53372t();
            }
        }

        @Override // org.android.spdy.SessionCb
        public void spdySessionCloseCallback(SpdySession spdySession, Object obj, SuperviseConnectInfo superviseConnectInfo, int i11) {
            if (spdySession == AbstractC15337g.f45385g) {
                int unused = AbstractC15337g.f45383e = i11;
                synchronized (AbstractC15337g.f45382d) {
                    SpdySession unused2 = AbstractC15337g.f45385g = null;
                }
            }
        }

        @Override // org.android.spdy.SessionCb
        public void spdySessionConnectCB(SpdySession spdySession, SuperviseConnectInfo superviseConnectInfo) {
            if (spdySession == AbstractC15337g.f45385g) {
                AbstractC15337g.m53373u(spdySession);
            }
        }

        @Override // org.android.spdy.SessionCb
        public void spdySessionFailedError(SpdySession spdySession, int i11, Object obj) {
            if (C23156d.m73331o().m73344N()) {
                AbstractC15337g.f45379a.onEvent(C14788f.m51964a(C14788f.f43727q, null, Double.valueOf(1.0d)));
            }
            if (spdySession == AbstractC15337g.f45385g) {
                int unused = AbstractC15337g.f45383e = i11;
                AbstractC15337g.m53368p();
            }
        }

        @Override // org.android.spdy.SessionExtraCb
        public void spdySessionOnWritable(SpdySession spdySession, Object obj, int i11) {
            if (spdySession == AbstractC15337g.f45385g) {
                AbstractC15337g.m53373u(spdySession);
            }
        }

        @Override // org.android.spdy.SessionCb
        public void bioPingRecvCallback(SpdySession spdySession, int i11) {
        }

        @Override // org.android.spdy.SessionCb
        public void spdyPingRecvCallback(SpdySession spdySession, long j11, Object obj) {
        }

        @Override // org.android.spdy.SessionCb
        public void spdyCustomControlFrameFailCallback(SpdySession spdySession, Object obj, int i11, int i12) {
        }
    }
}
