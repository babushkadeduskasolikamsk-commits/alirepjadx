package com.alibaba.aliexpress.gundam.init;

import android.content.Context;
import anet.channel.AbstractC3018e;
import anet.channel.C3010c;
import anet.channel.C3024k;
import anet.channel.SessionCenter;
import anet.channel.entity.ENV;
import anet.channel.util.ALog;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.accs.ACCSClient;
import com.taobao.accs.AccsClientConfig;
import com.taobao.accs.AccsException;
import java.util.HashMap;
import mtopsdk.common.util.TBSdkLog;
import mtopsdk.mtop.domain.EnvModeEnum;
import mtopsdk.mtop.intf.AbstractC19226c;
import mtopsdk.mtop.intf.Mtop;
import p011a7.InterfaceC0138b;
import p035b7.AbstractC3313d;
import p241g6.C14757a;
import p385l7.AbstractC18883b;
import p411m7.AbstractC19048a;
import p546r7.AbstractC20679a;
import p601s5.AbstractC21433f;
import p733x5.AbstractC22916b;

/* loaded from: classes.dex */
public class GdmNetConfig {

    /* renamed from: A */
    public static GdmNetConfig f13787A = null;

    /* renamed from: z */
    public static String f13788z = "Network.GdmNetConfig";

    /* renamed from: a */
    public GdmEnvModeEnum f13789a;

    /* renamed from: b */
    public String[] f13790b;

    /* renamed from: c */
    public HashMap f13791c;

    /* renamed from: d */
    public boolean f13792d;

    /* renamed from: e */
    public InterfaceC0138b f13793e;

    /* renamed from: f */
    public String f13794f;

    /* renamed from: h */
    public int f13796h;

    /* renamed from: i */
    public int f13797i;

    /* renamed from: n */
    public boolean f13802n;

    /* renamed from: o */
    public String f13803o;

    /* renamed from: q */
    public boolean f13805q;

    /* renamed from: r */
    public volatile Thread f13806r;

    /* renamed from: s */
    public String f13807s;

    /* renamed from: t */
    public String f13808t;

    /* renamed from: u */
    public String f13809u;

    /* renamed from: w */
    public boolean f13811w;

    /* renamed from: x */
    public Context f13812x;

    /* renamed from: y */
    public String[] f13813y;

    /* renamed from: g */
    public int f13795g = 0;

    /* renamed from: j */
    public int f13798j = 15;

    /* renamed from: k */
    public boolean f13799k = true;

    /* renamed from: l */
    public boolean f13800l = false;

    /* renamed from: m */
    public boolean f13801m = false;

    /* renamed from: p */
    public boolean f13804p = false;

    /* renamed from: v */
    public int[] f13810v = {0, 2};

    public enum GdmEnvModeEnum {
        ONLINE(0),
        PREPARE(1),
        TEST(2),
        PREPARE_HZ(3),
        PREPARE_RU(4),
        PREPARE_GE(5),
        PREPARE_EU(6),
        PREPARE_US(7),
        PREPARE_US_EAST(8);

        private int envMode;

        GdmEnvModeEnum(int i11) {
            this.envMode = i11;
        }

        public int getEnvMode() {
            return this.envMode;
        }
    }

    /* renamed from: com.alibaba.aliexpress.gundam.init.GdmNetConfig$a */
    public static class C4056a {

        /* renamed from: a */
        public String f13814a;

        /* renamed from: b */
        public String f13815b;

        /* renamed from: c */
        public String f13816c;

        /* renamed from: d */
        public boolean f13817d;

        /* renamed from: e */
        public String[] f13818e;

        /* renamed from: f */
        public Context f13819f;

        /* renamed from: h */
        public String[] f13821h;

        /* renamed from: i */
        public HashMap f13822i;

        /* renamed from: k */
        public InterfaceC0138b f13824k;

        /* renamed from: l */
        public int f13825l;

        /* renamed from: m */
        public int f13826m;

        /* renamed from: g */
        public GdmEnvModeEnum f13820g = GdmEnvModeEnum.ONLINE;

        /* renamed from: j */
        public boolean f13823j = true;

        /* renamed from: n */
        public boolean f13827n = true;

        /* renamed from: o */
        public boolean f13828o = false;

        /* renamed from: a */
        public GdmNetConfig m17020a() {
            GdmNetConfig gdmNetConfig = new GdmNetConfig();
            gdmNetConfig.f13807s = this.f13814a;
            gdmNetConfig.f13808t = this.f13815b;
            gdmNetConfig.f13809u = this.f13816c;
            gdmNetConfig.f13811w = this.f13817d;
            gdmNetConfig.f13812x = this.f13819f;
            gdmNetConfig.f13813y = this.f13818e;
            gdmNetConfig.f13790b = this.f13821h;
            gdmNetConfig.f13792d = this.f13823j;
            gdmNetConfig.f13789a = this.f13820g;
            gdmNetConfig.f13791c = this.f13822i;
            gdmNetConfig.f13793e = this.f13824k;
            gdmNetConfig.f13797i = this.f13825l;
            gdmNetConfig.f13796h = this.f13826m;
            gdmNetConfig.getClass();
            gdmNetConfig.f13805q = this.f13827n;
            gdmNetConfig.f13804p = this.f13828o;
            GdmNetConfig.f13787A = gdmNetConfig;
            return gdmNetConfig;
        }

        /* renamed from: b */
        public C4056a m17021b(boolean z11) {
            this.f13817d = z11;
            return this;
        }

        /* renamed from: c */
        public C4056a m17022c(boolean z11) {
            this.f13823j = z11;
            return this;
        }

        /* renamed from: d */
        public C4056a m17023d(String[] strArr) {
            this.f13821h = strArr;
            return this;
        }

        /* renamed from: e */
        public C4056a m17024e(String str) {
            this.f13815b = str;
            return this;
        }

        /* renamed from: f */
        public C4056a m17025f(String str) {
            this.f13816c = str;
            return this;
        }

        /* renamed from: g */
        public C4056a m17026g(Context context) {
            this.f13819f = context;
            return this;
        }

        /* renamed from: h */
        public C4056a m17027h(HashMap map) {
            this.f13822i = map;
            return this;
        }

        /* renamed from: i */
        public C4056a m17028i(boolean z11) {
            this.f13828o = z11;
            return this;
        }

        /* renamed from: j */
        public C4056a m17029j(GdmEnvModeEnum gdmEnvModeEnum) {
            this.f13820g = gdmEnvModeEnum;
            return this;
        }

        /* renamed from: k */
        public C4056a m17030k(InterfaceC0138b interfaceC0138b) {
            this.f13824k = interfaceC0138b;
            return this;
        }

        /* renamed from: l */
        public C4056a m17031l(String[] strArr) {
            this.f13818e = strArr;
            return this;
        }

        /* renamed from: m */
        public C4056a m17032m(String str) {
            this.f13814a = str;
            return this;
        }
    }

    /* renamed from: K */
    public static void m16969K(Context context) {
        Mtop.instance("INNER", context).m61618t();
        m16987v().m16998L(null);
        try {
            ACCSClient.getAccsClient(AccsClientConfig.DEFAULT_CONFIGTAG).unbindUser();
        } catch (AccsException e11) {
            e11.printStackTrace();
        }
    }

    /* renamed from: X */
    public static void m16970X(Context context, String str, String str2, String str3) {
        Mtop mtopInstance = Mtop.instance("INNER", context);
        if (AbstractC8194m.m30880a(str, mtopInstance.m61611m()) && AbstractC8194m.m30880a(str2, mtopInstance.m61613o())) {
            return;
        }
        mtopInstance.m61622x(str, str2);
        try {
            Thread thread = m16987v().f13806r;
            if (str3 != null) {
                if (thread != null) {
                    thread.join();
                }
                ACCSClient.getAccsClient(AccsClientConfig.DEFAULT_CONFIGTAG).bindUser(str3);
            }
        } catch (AccsException e11) {
            e11.printStackTrace();
        } catch (InterruptedException e12) {
            throw new RuntimeException(e12);
        }
        m16987v().m16998L(str3);
    }

    /* renamed from: v */
    public static GdmNetConfig m16987v() {
        GdmNetConfig gdmNetConfig = f13787A;
        if (gdmNetConfig != null) {
            return gdmNetConfig;
        }
        AbstractC8190i.m30865c(f13788z, "init first", new Object[0]);
        return new C4056a().m17020a();
    }

    /* renamed from: A */
    public final String m16988A() {
        if (this.f13813y.length > this.f13789a.envMode) {
            return this.f13813y[this.f13789a.envMode];
        }
        AbstractC8190i.m30865c(f13788z, "MTOP host out of index " + this.f13789a.envMode, new Object[0]);
        return "aer.acs.aliexpress.ru";
    }

    /* renamed from: B */
    public void m16989B() {
        m16990C();
        m16992E();
        m17008V();
        if (this.f13792d) {
            m16991D();
        }
    }

    /* renamed from: C */
    public final void m16990C() {
        AbstractC4057a.m17036d(this.f13789a);
        this.f13806r = AbstractC4057a.m17034b(this.f13812x, this.f13807s, this.f13811w, null);
    }

    /* renamed from: D */
    public final void m16991D() {
        String str;
        if (this.f13811w) {
            TBSdkLog.m61558p(false);
            TBSdkLog.m61557o(true);
            TBSdkLog.m61556n(TBSdkLog.LogEnable.VerboseEnable);
            ALog.setUseTlog(false);
            AbstractC21433f.m68814c(AbstractC21433f.f63455c);
            AbstractC21433f.m68815d(AbstractC21433f.f63456d);
            if (AbstractC18883b.f55088a) {
                AbstractC22916b.m72599H(false);
                AbstractC22916b.m72598G(false);
                AbstractC3313d.m14994b().m15770l(false);
            }
        } else {
            TBSdkLog.m61558p(true);
            TBSdkLog.m61557o(false);
            ALog.setUseTlog(true);
        }
        int[] iArr = this.f13810v;
        AbstractC19226c.m61645b("INNER", iArr[0], iArr[1]);
        AbstractC19226c.m61646c("INNER", this.f13809u);
        AbstractC19226c.m61648e("INNER", "ENABLE_NEW_DEVICE_ID", false);
        AbstractC19226c.m61647d("INNER", new C14757a());
        Mtop mtopInstance = Mtop.instance("INNER", this.f13812x, this.f13807s);
        mtopInstance.m61620v(AbstractC20679a.m66169c(this.f13812x));
        mtopInstance.m61623y(this.f13807s);
        if (this.f13811w) {
            mtopInstance.m61617s(false);
        }
        if (this.f13813y.length > this.f13789a.envMode) {
            GdmEnvModeEnum gdmEnvModeEnum = this.f13789a;
            str = (gdmEnvModeEnum == GdmEnvModeEnum.PREPARE_EU || gdmEnvModeEnum == GdmEnvModeEnum.PREPARE_RU || gdmEnvModeEnum == GdmEnvModeEnum.PREPARE_US || gdmEnvModeEnum == GdmEnvModeEnum.PREPARE_HZ || gdmEnvModeEnum == GdmEnvModeEnum.PREPARE_US_EAST) ? this.f13813y[gdmEnvModeEnum.envMode] : this.f13813y[GdmEnvModeEnum.PREPARE.envMode];
        } else {
            AbstractC8190i.m30865c(f13788z, "MTOP host out of index " + this.f13789a.envMode, new Object[0]);
            str = "pre-aer.acs.aliexpress.ru";
        }
        GdmEnvModeEnum gdmEnvModeEnum2 = this.f13789a;
        AbstractC19226c.m61649f("INNER", this.f13813y[GdmEnvModeEnum.ONLINE.envMode], str, this.f13813y[GdmEnvModeEnum.TEST.envMode]);
        m17009W(this.f13812x, gdmEnvModeEnum2);
    }

    /* renamed from: E */
    public final void m16992E() {
        AbstractC19048a.m61073c(this.f13812x);
    }

    /* renamed from: F */
    public boolean m16993F() {
        return this.f13811w;
    }

    /* renamed from: G */
    public boolean m16994G() {
        return this.f13805q;
    }

    /* renamed from: H */
    public boolean m16995H() {
        return this.f13801m;
    }

    /* renamed from: I */
    public boolean m16996I() {
        return this.f13802n;
    }

    /* renamed from: J */
    public boolean m16997J() {
        return this.f13804p;
    }

    /* renamed from: L */
    public void m16998L(String str) {
        this.f13794f = str;
    }

    /* renamed from: M */
    public void m16999M(boolean z11) {
        this.f13800l = z11;
    }

    /* renamed from: N */
    public void m17000N(boolean z11) {
        this.f13799k = z11;
    }

    /* renamed from: O */
    public void m17001O(boolean z11) {
        this.f13805q = z11;
    }

    /* renamed from: P */
    public void m17002P(boolean z11) {
        this.f13801m = z11;
    }

    /* renamed from: Q */
    public void m17003Q(int i11) {
        this.f13798j = i11;
    }

    /* renamed from: R */
    public void m17004R(boolean z11) {
        this.f13802n = z11;
    }

    /* renamed from: S */
    public void m17005S(String str) {
        this.f13803o = str;
    }

    /* renamed from: T */
    public void m17006T(int i11) {
        this.f13796h = i11;
    }

    /* renamed from: U */
    public void m17007U(int i11) {
        this.f13797i = i11;
    }

    /* renamed from: V */
    public final void m17008V() {
        GdmEnvModeEnum gdmEnvModeEnum;
        GdmEnvModeEnum gdmEnvModeEnum2 = this.f13789a;
        ENV env = gdmEnvModeEnum2 == GdmEnvModeEnum.ONLINE ? ENV.ONLINE : (gdmEnvModeEnum2 == GdmEnvModeEnum.PREPARE || gdmEnvModeEnum2 == (gdmEnvModeEnum = GdmEnvModeEnum.PREPARE_EU) || gdmEnvModeEnum2 == GdmEnvModeEnum.PREPARE_HZ || gdmEnvModeEnum2 == gdmEnvModeEnum || gdmEnvModeEnum2 == GdmEnvModeEnum.PREPARE_US || gdmEnvModeEnum2 == GdmEnvModeEnum.PREPARE_US_EAST) ? ENV.PREPARE : ENV.ONLINE;
        C3010c c3010cM14139a = new C3010c.a().m14141c(this.f13808t).m14143e(env).m14144f(AccsClientConfig.DEFAULT_CONFIGTAG).m14139a();
        SessionCenter.init(this.f13812x, c3010cM14139a);
        AbstractC3018e.m14193q(this.f13807s);
        if (m16997J()) {
            SessionCenter.getInstance(c3010cM14139a).registerSessionInfo(C3024k.m14218a(m16988A(), true, false, null, null, null));
        }
        SessionCenter.getInstance(c3010cM14139a).registerPublicKey(m16988A(), 5);
        SessionCenter.getInstance(c3010cM14139a).registerPublicKey("api.aliexpress.com", 5);
        SessionCenter.getInstance(c3010cM14139a).registerPublicKey("gtr.aliexpress.com", 5);
        AbstractC8190i.m30867e(f13788z, "current host " + m16988A() + "  env " + env, new Object[0]);
    }

    /* renamed from: W */
    public final void m17009W(Context context, GdmEnvModeEnum gdmEnvModeEnum) {
        Mtop mtopInstance = Mtop.instance("INNER", context, this.f13807s);
        EnvModeEnum envModeEnum = EnvModeEnum.ONLINE;
        switch (gdmEnvModeEnum.envMode) {
            case 0:
                AbstractC19226c.m61649f("INNER", m16988A(), null, null);
                break;
            case 1:
                envModeEnum = EnvModeEnum.PREPARE;
                AbstractC19226c.m61649f("INNER", null, m16988A(), null);
                break;
            case 2:
                envModeEnum = EnvModeEnum.TEST;
                AbstractC19226c.m61649f("INNER", null, null, m16988A());
                break;
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                AbstractC19226c.m61649f("INNER", null, m16988A(), null);
                envModeEnum = EnvModeEnum.PREPARE;
                break;
        }
        mtopInstance.m61601A(envModeEnum);
    }

    /* renamed from: q */
    public String m17010q() {
        String[] strArr = this.f13790b;
        if (strArr != null && strArr.length > this.f13789a.envMode) {
            return this.f13790b[this.f13789a.envMode];
        }
        AbstractC8190i.m30865c(f13788z, "ACCS host out of index " + this.f13789a.envMode, new Object[0]);
        return "api.aliexpress.com";
    }

    /* renamed from: r */
    public HashMap m17011r() {
        return this.f13791c;
    }

    /* renamed from: s */
    public String m17012s() {
        return this.f13794f;
    }

    /* renamed from: t */
    public String m17013t() {
        return this.f13808t;
    }

    /* renamed from: u */
    public Context m17014u() {
        return this.f13812x;
    }

    /* renamed from: w */
    public InterfaceC0138b m17015w() {
        return this.f13793e;
    }

    /* renamed from: x */
    public String m17016x() {
        return this.f13803o;
    }

    /* renamed from: y */
    public int m17017y() {
        return this.f13796h;
    }

    /* renamed from: z */
    public int m17018z() {
        return this.f13797i;
    }
}
