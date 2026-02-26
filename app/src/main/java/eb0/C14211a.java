package eb0;

import ab0.C0172a;
import bb0.InterfaceC3342a;
import bb0.InterfaceC3343b;
import com.taobao.orange.OConstant;
import java.net.URLDecoder;
import java.text.DecimalFormat;
import java.util.List;
import java.util.Map;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.common.MtopNetworkProp;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import mtopsdk.mtop.util.AbstractC19230d;
import mtopsdk.mtop.util.C19231e;
import nb0.C19418a;
import nb0.C19421d;
import wb0.C22723b;
import ya0.AbstractC23169a;
import ya0.AbstractC23171c;
import za0.C23378a;

/* renamed from: eb0.a */
/* loaded from: classes3.dex */
public class C14211a implements InterfaceC3343b, InterfaceC3342a {

    /* renamed from: eb0.a$a */
    /* loaded from: classes6.dex */
    public class a implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ C19418a f42019a;

        /* renamed from: b */
        public final /* synthetic */ long f42020b;

        /* renamed from: c */
        public final /* synthetic */ C0172a f42021c;

        public a(C19418a c19418a, long j11, C0172a c0172a) {
            this.f42019a = c19418a;
            this.f42020b = j11;
            this.f42021c = c0172a;
        }

        /* JADX WARN: Removed duplicated region for block: B:45:0x0090 A[EXC_TOP_SPLITTER, SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
        @Override // java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void run() {
            /*
                Method dump skipped, instructions count: 259
                To view this dump change 'Code comments level' option to 'DEBUG'
            */
            throw new UnsupportedOperationException("Method not decompiled: eb0.C14211a.a.run():void");
        }
    }

    /* renamed from: eb0.a$b */
    /* loaded from: classes6.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f42023a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f42023a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f42023a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f42023a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f42023a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    @Override // bb0.InterfaceC3342a
    /* renamed from: a */
    public String mo15106a(C0172a c0172a) throws NumberFormatException {
        long j11;
        Map<String, List<String>> headerFields = c0172a.f431c.getHeaderFields();
        C19418a c19418aM61607h = c0172a.f429a.m61607h();
        String strM73452b = AbstractC23169a.m73452b(headerFields, "x-orange-p-i");
        if (AbstractC23171c.m73458e(strM73452b) && AbstractC23171c.m73458e(strM73452b)) {
            try {
                C22723b.m72335a().m72336b(URLDecoder.decode(strM73452b, OConstant.UTF_8));
            } catch (Exception e11) {
                TBSdkLog.m61561s("mtopsdk.AppConfigDuplexFilter", c0172a.f436h, "parse XCommand header field x-orange-p error,xcmdOrange=" + strM73452b, e11);
            }
        }
        String strM73452b2 = AbstractC23169a.m73452b(headerFields, "x-app-conf-v");
        if (AbstractC23171c.m73456c(strM73452b2)) {
            return "CONTINUE";
        }
        try {
            j11 = Long.parseLong(strM73452b2);
        } catch (NumberFormatException e12) {
            TBSdkLog.m61548f("mtopsdk.AppConfigDuplexFilter", c0172a.f436h, "parse remoteAppConfigVersion error.appConfigVersion=" + strM73452b2, e12);
            j11 = 0;
        }
        if (j11 > c19418aM61607h.f56995t) {
            m50270c(j11, c0172a);
        }
        return "CONTINUE";
    }

    @Override // bb0.InterfaceC3343b
    /* renamed from: b */
    public String mo15107b(C0172a c0172a) {
        EnvModeEnum envModeEnum;
        Mtop mtop = c0172a.f429a;
        C19231e c19231e = c0172a.f435g;
        MtopNetworkProp mtopNetworkProp = c0172a.f432d;
        try {
            if (AbstractC23171c.m73458e(c19231e.f56261v0) && C19421d.m62241o().m62257h()) {
                String str = c19231e.f56261v0;
                mtopNetworkProp.clientTraceId = str;
                c19231e.f56223Y = str;
            } else {
                StringBuilder sb2 = new StringBuilder(64);
                sb2.append(mtop.m61607h().f56988m);
                sb2.append(System.currentTimeMillis());
                sb2.append(new DecimalFormat("0000").format(c19231e.f56219W % 10000));
                sb2.append("1");
                sb2.append(mtop.m61607h().f56991p);
                String string = sb2.toString();
                mtopNetworkProp.clientTraceId = string;
                c19231e.f56223Y = string;
            }
        } catch (Exception e11) {
            TBSdkLog.m61548f("mtopsdk.AppConfigDuplexFilter", c0172a.f436h, "generate client-trace-id failed.", e11);
        }
        mtopNetworkProp.falcoId = c19231e.f56261v0;
        try {
            if (C23378a.m74001e().m74004f(c0172a.f430b.getKey()) && (envModeEnum = mtop.m61607h().f56978c) != null) {
                int i11 = b.f42023a[envModeEnum.ordinal()];
                if (i11 == 1) {
                    mtopNetworkProp.customOnlineDomain = "trade-acs.m.taobao.com";
                } else if (i11 == 2) {
                    mtopNetworkProp.customPreDomain = "trade-acs.wapa.taobao.com";
                } else if (i11 == 3 || i11 == 4) {
                    mtopNetworkProp.customDailyDomain = "trade-acs.waptest.taobao.com";
                }
            }
            return "CONTINUE";
        } catch (Exception e12) {
            TBSdkLog.m61548f("mtopsdk.AppConfigDuplexFilter", c0172a.f436h, "setCustomDomain for trade unit api error", e12);
            return "CONTINUE";
        }
    }

    /* renamed from: c */
    public final void m50270c(long j11, C0172a c0172a) {
        AbstractC19230d.m61686e(new a(c0172a.f429a.m61607h(), j11, c0172a));
    }

    @Override // bb0.InterfaceC3344c
    public String getName() {
        return "mtopsdk.AppConfigDuplexFilter";
    }
}
