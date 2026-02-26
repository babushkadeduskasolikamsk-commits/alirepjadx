package nb0;

import android.content.Context;
import bc0.InterfaceC3348b;
import fb0.InterfaceC14463a;
import ib0.InterfaceC15350a;
import java.io.IOException;
import java.io.InputStream;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicBoolean;
import mtopsdk.common.log.LogAdapter;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EntranceEnum;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.Mtop;
import p241g6.InterfaceC14758b;
import p315j$.util.concurrent.ConcurrentHashMap;
import pb0.InterfaceC20128b;
import vb0.InterfaceC22479b;
import xb0.InterfaceC22958b;

/* renamed from: nb0.a */
/* loaded from: classes3.dex */
public class C19418a {

    /* renamed from: M */
    public static LogAdapter f56963M;

    /* renamed from: a */
    public final String f56976a;

    /* renamed from: b */
    public Mtop f56977b;

    /* renamed from: e */
    public Context f56980e;

    /* renamed from: h */
    public String f56983h;

    /* renamed from: i */
    public String f56984i;

    /* renamed from: j */
    public int f56985j;

    /* renamed from: k */
    public volatile InterfaceC3348b f56986k;

    /* renamed from: l */
    public String f56987l;

    /* renamed from: m */
    public String f56988m;

    /* renamed from: n */
    public String f56989n;

    /* renamed from: o */
    public String f56990o;

    /* renamed from: p */
    public int f56991p;

    /* renamed from: q */
    public String f56992q;

    /* renamed from: r */
    public String f56993r;

    /* renamed from: s */
    public String f56994s;

    /* renamed from: t */
    public volatile long f56995t;

    /* renamed from: v */
    public InterfaceC14758b f56997v;

    /* renamed from: w */
    public InterfaceC22479b f56998w;

    /* renamed from: x */
    public InterfaceC15350a f56999x;

    /* renamed from: y */
    public volatile InterfaceC20128b f57000y;

    /* renamed from: c */
    public EnvModeEnum f56978c = EnvModeEnum.ONLINE;

    /* renamed from: d */
    public EntranceEnum f56979d = EntranceEnum.GW_INNER;

    /* renamed from: f */
    public int f56981f = 0;

    /* renamed from: g */
    public int f56982g = 0;

    /* renamed from: u */
    public final byte[] f56996u = new byte[0];

    /* renamed from: z */
    public AtomicBoolean f57001z = new AtomicBoolean(true);

    /* renamed from: A */
    public volatile boolean f56964A = false;

    /* renamed from: B */
    public volatile boolean f56965B = true;

    /* renamed from: C */
    public volatile boolean f56966C = false;

    /* renamed from: D */
    public final Set f56967D = new CopyOnWriteArraySet();

    /* renamed from: E */
    public final Map f56968E = new ConcurrentHashMap();

    /* renamed from: F */
    public final Map f56969F = new ConcurrentHashMap();

    /* renamed from: G */
    public final Map f56970G = new ConcurrentHashMap();

    /* renamed from: H */
    public final Map f56971H = new ConcurrentHashMap();

    /* renamed from: I */
    public AtomicBoolean f56972I = new AtomicBoolean(false);

    /* renamed from: J */
    public InterfaceC22958b.a f56973J = null;

    /* renamed from: K */
    public InterfaceC14463a f56974K = null;

    /* renamed from: L */
    public final b f56975L = new b();

    /* renamed from: nb0.a$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f57002a;

        static {
            int[] iArr = new int[EnvModeEnum.values().length];
            f57002a = iArr;
            try {
                iArr[EnvModeEnum.ONLINE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f57002a[EnvModeEnum.PREPARE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f57002a[EnvModeEnum.TEST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f57002a[EnvModeEnum.TEST_SANDBOX.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* renamed from: nb0.a$b */
    public static class b {

        /* renamed from: a */
        public final String[] f57003a = {"acs.m.taobao.com", "acs.wapa.taobao.com", "acs.waptest.taobao.com", "api.waptest2nd.taobao.com"};

        /* renamed from: a */
        public String m62235a(EnvModeEnum envModeEnum) {
            int i11 = a.f57002a[envModeEnum.ordinal()];
            return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? this.f57003a[0] : this.f57003a[3] : this.f57003a[2] : this.f57003a[1] : this.f57003a[0];
        }

        /* renamed from: b */
        public void m62236b(EnvModeEnum envModeEnum, String str) {
            int i11 = a.f57002a[envModeEnum.ordinal()];
            if (i11 == 1) {
                this.f57003a[0] = str;
                return;
            }
            if (i11 == 2) {
                this.f57003a[1] = str;
            } else if (i11 == 3) {
                this.f57003a[2] = str;
            } else {
                if (i11 != 4) {
                    return;
                }
                this.f57003a[3] = str;
            }
        }
    }

    public C19418a(String str) {
        this.f56976a = str;
    }

    /* renamed from: a */
    public Map m62234a() throws IOException {
        Object key;
        Object value;
        if (this.f56972I.compareAndSet(false, true)) {
            try {
                InputStream inputStreamOpen = this.f56980e.getAssets().open("mtopsdk.property");
                Properties properties = new Properties();
                properties.load(inputStreamOpen);
                if (!properties.isEmpty()) {
                    for (Map.Entry entry : properties.entrySet()) {
                        try {
                            key = entry.getKey();
                            value = entry.getValue();
                        } catch (Exception e11) {
                            TBSdkLog.m61549g("mtopsdk.MtopConfig", "load mtopsdk.property in android assets directory error.", e11);
                        }
                        if (key == null || value == null) {
                            TBSdkLog.m61546d("mtopsdk.MtopConfig", "invalid mtopsdk property,key=" + key + ",value=" + value);
                        } else {
                            this.f56968E.put(key.toString(), value.toString());
                        }
                    }
                }
                if (TBSdkLog.m61552j(TBSdkLog.LogEnable.InfoEnable)) {
                    TBSdkLog.m61550h("mtopsdk.MtopConfig", " load mtopsdk.property file in android assets directory succeed");
                }
            } catch (Exception unused) {
                TBSdkLog.m61546d("mtopsdk.MtopConfig", "load mtopsdk.property in android assets directory failed!");
            }
        }
        return this.f56968E;
    }
}
