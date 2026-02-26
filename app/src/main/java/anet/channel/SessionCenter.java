package anet.channel;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import android.util.LruCache;
import anet.channel.C3010c;
import anet.channel.detect.AbstractC3017c;
import anet.channel.entity.ConnType;
import anet.channel.entity.ENV;
import anet.channel.status.NetworkStatusHelper;
import anet.channel.strategy.AbstractC3052h;
import anet.channel.strategy.AbstractC3054j;
import anet.channel.strategy.ConnProtocol;
import anet.channel.strategy.InterfaceC3049e;
import anet.channel.util.ALog;
import com.taobao.accs.common.Constants;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.net.ConnectException;
import java.security.InvalidParameterException;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeoutException;
import org.android.spdy.SpdyAgent;
import org.android.spdy.SpdySessionKind;
import org.android.spdy.SpdyVersion;
import p178e5.AbstractC14154d;
import p355k5.AbstractC17677a;
import p409m5.InterfaceC19035a;
import p485p5.AbstractC20057a;
import p485p5.InterfaceC20064h;
import p601s5.AbstractC21428a;
import p601s5.AbstractC21440m;
import p601s5.AbstractC21441n;
import p601s5.AbstractC21443p;
import p601s5.C21434g;

/* loaded from: classes.dex */
public class SessionCenter {
    public static final String TAG = "awcn.SessionCenter";
    static Map<C3010c, SessionCenter> instancesMap = new HashMap();
    private static boolean mInit = false;
    final C3008a accsSessionManager;
    C3010c config;
    Context context;
    final C3006b innerListener;
    String seqNum;
    final C3025l sessionPool = new C3025l();
    final LruCache<String, C3026m> srCache = new LruCache<>(32);
    final C3022i attributeManager = new C3022i();

    /* renamed from: anet.channel.SessionCenter$a */
    public class C3005a implements InterfaceC20064h {

        /* renamed from: a */
        public final /* synthetic */ String f10896a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC19035a f10897b;

        public C3005a(String str, InterfaceC19035a interfaceC19035a) {
            this.f10896a = str;
            this.f10897b = interfaceC19035a;
        }

        @Override // p485p5.InterfaceC20064h
        /* renamed from: a */
        public boolean mo14085a() {
            return !this.f10897b.mo61037a();
        }

        @Override // p485p5.InterfaceC20064h
        /* renamed from: b */
        public String mo14086b(String str) {
            return this.f10897b.mo61040d(SessionCenter.this.context, "HMAC_SHA1", getAppkey(), str);
        }

        @Override // p485p5.InterfaceC20064h
        public String getAppkey() {
            return this.f10896a;
        }
    }

    private SessionCenter(C3010c c3010c) {
        C3006b c3006b = new C3006b(this, null);
        this.innerListener = c3006b;
        this.context = AbstractC3018e.m14179c();
        this.config = c3010c;
        this.seqNum = c3010c.m14136i();
        c3006b.m14091e();
        this.accsSessionManager = new C3008a(this);
        if (c3010c.m14136i().equals("[default]")) {
            return;
        }
        AbstractC20057a.m64359f(new C3005a(c3010c.m14136i(), c3010c.m14138m()));
    }

    public static void checkAndStartAccsSession() {
        Iterator<SessionCenter> it = instancesMap.values().iterator();
        while (it.hasNext()) {
            it.next().accsSessionManager.m14094a();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkStrategy(AbstractC3054j.d dVar) {
        try {
            for (AbstractC3054j.b bVar : dVar.f11153b) {
                if (bVar.f11148k) {
                    handleEffectNow(bVar);
                }
                if (bVar.f11142e != null) {
                    handleUnitChange(bVar);
                }
            }
        } catch (Exception e11) {
            ALog.m14358d(TAG, "checkStrategy failed", this.seqNum, e11, new Object[0]);
        }
    }

    public static synchronized SessionCenter getInstance(String str) {
        C3010c c3010cM14135k;
        c3010cM14135k = C3010c.m14135k(str);
        if (c3010cM14135k == null) {
            throw new RuntimeException("tag not exist!");
        }
        return getInstance(c3010cM14135k);
    }

    private C3026m getSessionRequestByUrl(C21434g c21434g) {
        String strMo14321b = AbstractC3052h.m14339a().mo14321b(c21434g.m68821d());
        if (strMo14321b == null) {
            strMo14321b = c21434g.m68821d();
        }
        String strM68826j = c21434g.m68826j();
        if (!c21434g.m68822e()) {
            strM68826j = AbstractC3052h.m14339a().mo14326g(strMo14321b, strM68826j);
        }
        return getSessionRequest(AbstractC21441n.m68856e(strM68826j, "://", strMo14321b));
    }

    private void handleEffectNow(AbstractC3054j.b bVar) {
        int i11;
        ALog.m14360f(TAG, "find effectNow", this.seqNum, Constants.KEY_HOST, bVar.f11138a);
        AbstractC3054j.a[] aVarArr = bVar.f11145h;
        String[] strArr = bVar.f11143f;
        for (AbstractC3021h abstractC3021h : this.sessionPool.m14223e(getSessionRequest(AbstractC21441n.m68852a(bVar.f11140c, bVar.f11138a)))) {
            if (!abstractC3021h.getConnType().m14204h()) {
                int i12 = 0;
                while (true) {
                    if (i12 >= strArr.length) {
                        if (ALog.m14361g(2)) {
                            ALog.m14360f(TAG, "ip not match", abstractC3021h.mSeq, "session ip", abstractC3021h.getIp(), "ips", Arrays.toString(strArr));
                        }
                        abstractC3021h.close(true);
                    } else if (abstractC3021h.getIp().equals(strArr[i12])) {
                        while (true) {
                            if (i11 < aVarArr.length) {
                                i11 = (abstractC3021h.getPort() == aVarArr[i11].f11130a && abstractC3021h.getConnType().equals(ConnType.m14197l(ConnProtocol.valueOf(aVarArr[i11])))) ? 0 : i11 + 1;
                            } else {
                                if (ALog.m14361g(2)) {
                                    ALog.m14360f(TAG, "aisle not match", abstractC3021h.mSeq, "port", Integer.valueOf(abstractC3021h.getPort()), "connType", abstractC3021h.getConnType(), "aisle", Arrays.toString(aVarArr));
                                }
                                abstractC3021h.close(true);
                            }
                        }
                    } else {
                        i12++;
                    }
                }
            }
        }
    }

    private void handleUnitChange(AbstractC3054j.b bVar) {
        for (AbstractC3021h abstractC3021h : this.sessionPool.m14223e(getSessionRequest(AbstractC21441n.m68852a(bVar.f11140c, bVar.f11138a)))) {
            if (!AbstractC21441n.m68858g(abstractC3021h.unit, bVar.f11142e)) {
                ALog.m14360f(TAG, "unit change", abstractC3021h.mSeq, "session unit", abstractC3021h.unit, "unit", bVar.f11142e);
                abstractC3021h.close(true);
            }
        }
    }

    public static synchronized void init(Context context) {
        try {
            if (context == null) {
                ALog.m14359e(TAG, "context is null!", null, new Object[0]);
                throw new NullPointerException("init failed. context is null");
            }
            AbstractC3018e.m14188l(context.getApplicationContext());
            if (!mInit) {
                Map<C3010c, SessionCenter> map = instancesMap;
                C3010c c3010c = C3010c.f10920f;
                map.put(c3010c, new SessionCenter(c3010c));
                AbstractC21428a.m68792b();
                NetworkStatusHelper.m14294s(context);
                if (!AbstractC3009b.m14113n()) {
                    AbstractC3052h.m14339a().initialize(AbstractC3018e.m14179c());
                }
                if (AbstractC3018e.m14186j()) {
                    AbstractC3017c.m14176b();
                    AbstractC17677a.m57597f();
                }
                mInit = true;
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void switchEnvironment(ENV env) {
        try {
            if (AbstractC3018e.m14181e() != env) {
                ALog.m14360f(TAG, "switch env", null, "old", AbstractC3018e.m14181e(), "new", env);
                AbstractC3018e.m14190n(env);
                AbstractC3052h.m14339a().mo14328i();
                SpdyAgent.getInstance(AbstractC3018e.m14179c(), SpdyVersion.SPDY3, SpdySessionKind.NONE_SESSION).switchAccsServer(env == ENV.TEST ? 0 : 1);
            }
            Iterator<Map.Entry<C3010c, SessionCenter>> it = instancesMap.entrySet().iterator();
            while (it.hasNext()) {
                SessionCenter value = it.next().getValue();
                if (value.config.m14137l() != env) {
                    ALog.m14360f(TAG, "remove instance", value.seqNum, "ENVIRONMENT", value.config.m14137l());
                    value.accsSessionManager.m14096c(false);
                    value.innerListener.m14092f();
                    it.remove();
                }
            }
        } finally {
        }
    }

    public void asyncGet(C21434g c21434g, int i11, long j11, InterfaceC3023j interfaceC3023j) {
        if (interfaceC3023j == null) {
            throw new NullPointerException("cb is null");
        }
        if (j11 <= 0) {
            throw new InvalidParameterException("timeout must > 0");
        }
        try {
            getInternalAsync(c21434g, i11, j11, interfaceC3023j);
        } catch (Exception unused) {
            interfaceC3023j.mo14216a();
        }
    }

    @Deprecated
    public void enterBackground() {
        AbstractC21428a.m68794d();
    }

    @Deprecated
    public void enterForeground() {
        AbstractC21428a.m68795e();
    }

    public void forceRecreateAccsSession() {
        this.accsSessionManager.m14096c(true);
    }

    public AbstractC3021h get(String str, long j11) {
        return get(C21434g.m68817g(str), AbstractC14154d.f41845c, j11);
    }

    public AbstractC3021h getInternal(C21434g c21434g, int i11, long j11, InterfaceC3023j interfaceC3023j) throws Exception {
        C3024k c3024kM14211b;
        if (!mInit) {
            ALog.m14359e(TAG, "getInternal not inited!", this.seqNum, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        if (c21434g == null) {
            throw new InvalidParameterException("httpUrl is null");
        }
        ALog.m14357c(TAG, "getInternal", this.seqNum, "u", c21434g.m68830n(), "sessionType", i11 == AbstractC14154d.f41843a ? "LongLink" : "ShortLink", MtopJSBridge.MtopJSParam.TIMEOUT, Long.valueOf(j11));
        C3026m sessionRequestByUrl = getSessionRequestByUrl(c21434g);
        AbstractC3021h abstractC3021hM14222d = this.sessionPool.m14222d(sessionRequestByUrl, i11);
        if (abstractC3021hM14222d != null) {
            ALog.m14357c(TAG, "get internal hit cache session", this.seqNum, "session", abstractC3021hM14222d);
            return abstractC3021hM14222d;
        }
        if (this.config == C3010c.f10920f && i11 != AbstractC14154d.f41844b) {
            if (interfaceC3023j == null) {
                return null;
            }
            interfaceC3023j.mo14216a();
            return null;
        }
        if (AbstractC3018e.m14185i() && i11 == AbstractC14154d.f41843a && AbstractC3009b.m14102c() && (c3024kM14211b = this.attributeManager.m14211b(c21434g.m68821d())) != null && c3024kM14211b.f10994c) {
            ALog.m14365k(TAG, "app background, forbid to create accs session", this.seqNum, new Object[0]);
            throw new ConnectException("accs session connecting forbidden in background");
        }
        sessionRequestByUrl.m14248x(this.context, i11, AbstractC21440m.m68851a(this.seqNum), interfaceC3023j, j11);
        if (interfaceC3023j != null || j11 <= 0 || (i11 != AbstractC14154d.f41845c && sessionRequestByUrl.m14242r() != i11)) {
            return abstractC3021hM14222d;
        }
        sessionRequestByUrl.m14234j(j11);
        AbstractC3021h abstractC3021hM14222d2 = this.sessionPool.m14222d(sessionRequestByUrl, i11);
        if (abstractC3021hM14222d2 != null) {
            return abstractC3021hM14222d2;
        }
        throw new ConnectException("session connecting failed or timeout");
    }

    public void getInternalAsync(C21434g c21434g, int i11, long j11, InterfaceC3023j interfaceC3023j) throws Exception {
        C3024k c3024kM14211b;
        if (!mInit) {
            ALog.m14359e(TAG, "getInternal not inited!", this.seqNum, new Object[0]);
            throw new IllegalStateException("getInternal not inited");
        }
        if (c21434g == null) {
            throw new InvalidParameterException("httpUrl is null");
        }
        if (interfaceC3023j == null) {
            throw new InvalidParameterException("sessionGetCallback is null");
        }
        ALog.m14357c(TAG, "getInternal", this.seqNum, "u", c21434g.m68830n(), "sessionType", i11 == AbstractC14154d.f41843a ? "LongLink" : "ShortLink", MtopJSBridge.MtopJSParam.TIMEOUT, Long.valueOf(j11));
        C3026m sessionRequestByUrl = getSessionRequestByUrl(c21434g);
        AbstractC3021h abstractC3021hM14222d = this.sessionPool.m14222d(sessionRequestByUrl, i11);
        if (abstractC3021hM14222d != null) {
            ALog.m14357c(TAG, "get internal hit cache session", this.seqNum, "session", abstractC3021hM14222d);
            interfaceC3023j.mo14217b(abstractC3021hM14222d);
            return;
        }
        if (this.config == C3010c.f10920f && i11 != AbstractC14154d.f41844b) {
            interfaceC3023j.mo14216a();
            return;
        }
        if (AbstractC3018e.m14185i() && i11 == AbstractC14154d.f41843a && AbstractC3009b.m14102c() && (c3024kM14211b = this.attributeManager.m14211b(c21434g.m68821d())) != null && c3024kM14211b.f10994c) {
            ALog.m14365k(TAG, "app background, forbid to create accs session", this.seqNum, new Object[0]);
            throw new ConnectException("accs session connecting forbidden in background");
        }
        sessionRequestByUrl.m14249y(this.context, i11, AbstractC21440m.m68851a(this.seqNum), interfaceC3023j, j11);
    }

    public C3026m getSessionRequest(String str) {
        C3026m c3026m;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.srCache) {
            try {
                c3026m = this.srCache.get(str);
                if (c3026m == null) {
                    c3026m = new C3026m(str, this);
                    this.srCache.put(str, c3026m);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return c3026m;
    }

    public AbstractC3021h getThrowsException(String str, long j11) throws Exception {
        return getInternal(C21434g.m68817g(str), AbstractC14154d.f41845c, j11, null);
    }

    public void registerPublicKey(String str, int i11) {
        this.attributeManager.m14213d(str, i11);
    }

    public void registerSessionInfo(C3024k c3024k) {
        this.attributeManager.m14214e(c3024k);
        if (c3024k.f10993b) {
            this.accsSessionManager.m14094a();
        }
    }

    @Deprecated
    public synchronized void switchEnv(ENV env) {
        switchEnvironment(env);
    }

    public void unregisterSessionInfo(String str) {
        C3024k c3024kM14215f = this.attributeManager.m14215f(str);
        if (c3024kM14215f == null || !c3024kM14215f.f10993b) {
            return;
        }
        this.accsSessionManager.m14094a();
    }

    /* renamed from: anet.channel.SessionCenter$b */
    public class C3006b implements NetworkStatusHelper.InterfaceC3036b, AbstractC21428a.d, InterfaceC3049e {

        /* renamed from: a */
        public boolean f10899a;

        public C3006b() {
            this.f10899a = false;
        }

        @Override // p601s5.AbstractC21428a.d
        /* renamed from: a */
        public void mo14087a() {
            ALog.m14360f(SessionCenter.TAG, "[background]", SessionCenter.this.seqNum, new Object[0]);
            if (!SessionCenter.mInit) {
                ALog.m14359e(SessionCenter.TAG, "background not inited!", SessionCenter.this.seqNum, new Object[0]);
                return;
            }
            try {
                AbstractC3052h.m14339a().mo14330k();
                if (AbstractC3009b.m14102c() && "OPPO".equalsIgnoreCase(Build.BRAND)) {
                    ALog.m14360f(SessionCenter.TAG, "close session for OPPO", SessionCenter.this.seqNum, new Object[0]);
                    SessionCenter.this.accsSessionManager.m14096c(false);
                }
            } catch (Exception unused) {
            }
        }

        @Override // p601s5.AbstractC21428a.d
        /* renamed from: b */
        public void mo14088b() {
            ALog.m14360f(SessionCenter.TAG, "[forground]", SessionCenter.this.seqNum, new Object[0]);
            if (SessionCenter.this.context == null || this.f10899a) {
                return;
            }
            this.f10899a = true;
            try {
                if (!SessionCenter.mInit) {
                    ALog.m14359e(SessionCenter.TAG, "forground not inited!", SessionCenter.this.seqNum, new Object[0]);
                    return;
                }
                try {
                    if (AbstractC21428a.f63445b == 0 || System.currentTimeMillis() - AbstractC21428a.f63445b <= 60000) {
                        SessionCenter.this.accsSessionManager.m14094a();
                    } else {
                        SessionCenter.this.accsSessionManager.m14096c(true);
                    }
                } catch (Exception unused) {
                } catch (Throwable th2) {
                    this.f10899a = false;
                    throw th2;
                }
                this.f10899a = false;
            } catch (Exception unused2) {
            }
        }

        @Override // anet.channel.strategy.InterfaceC3049e
        /* renamed from: c */
        public void mo14089c(AbstractC3054j.d dVar) {
            SessionCenter.this.checkStrategy(dVar);
            SessionCenter.this.accsSessionManager.m14094a();
        }

        @Override // anet.channel.status.NetworkStatusHelper.InterfaceC3036b
        /* renamed from: d */
        public void mo14090d(NetworkStatusHelper.NetworkStatus networkStatus) {
            ALog.m14359e(SessionCenter.TAG, "onNetworkStatusChanged.", SessionCenter.this.seqNum, "networkStatus", networkStatus);
            List<C3026m> listM14221c = SessionCenter.this.sessionPool.m14221c();
            if (!listM14221c.isEmpty()) {
                for (C3026m c3026m : listM14221c) {
                    ALog.m14357c(SessionCenter.TAG, "network change, try recreate session", SessionCenter.this.seqNum, new Object[0]);
                    c3026m.m14244t(null);
                }
            }
            SessionCenter.this.accsSessionManager.m14094a();
        }

        /* renamed from: e */
        public void m14091e() {
            AbstractC21428a.m68796f(this);
            NetworkStatusHelper.m14276a(this);
            AbstractC3052h.m14339a().mo14327h(this);
        }

        /* renamed from: f */
        public void m14092f() {
            AbstractC3052h.m14339a().mo14323d(this);
            AbstractC21428a.m68797g(this);
            NetworkStatusHelper.m14293r(this);
        }

        public /* synthetic */ C3006b(SessionCenter sessionCenter, C3005a c3005a) {
            this();
        }
    }

    @Deprecated
    public AbstractC3021h get(String str, ConnType.TypeLevel typeLevel, long j11) {
        return get(C21434g.m68817g(str), typeLevel == ConnType.TypeLevel.SPDY ? AbstractC14154d.f41843a : AbstractC14154d.f41844b, j11);
    }

    @Deprecated
    public AbstractC3021h getThrowsException(String str, ConnType.TypeLevel typeLevel, long j11) throws Exception {
        return getInternal(C21434g.m68817g(str), typeLevel == ConnType.TypeLevel.SPDY ? AbstractC14154d.f41843a : AbstractC14154d.f41844b, j11, null);
    }

    @Deprecated
    public AbstractC3021h get(C21434g c21434g, ConnType.TypeLevel typeLevel, long j11) {
        return get(c21434g, typeLevel == ConnType.TypeLevel.SPDY ? AbstractC14154d.f41843a : AbstractC14154d.f41844b, j11);
    }

    public AbstractC3021h getThrowsException(C21434g c21434g, int i11, long j11) throws Exception {
        return getInternal(c21434g, i11, j11, null);
    }

    public AbstractC3021h get(C21434g c21434g, int i11, long j11) {
        try {
            return getInternal(c21434g, i11, j11, null);
        } catch (NoAvailStrategyException e11) {
            ALog.m14360f(TAG, "[Get]" + e11.getMessage(), this.seqNum, null, "url", c21434g.m68830n());
            return null;
        } catch (ConnectException e12) {
            ALog.m14359e(TAG, "[Get]connect exception", this.seqNum, "errMsg", e12.getMessage(), "url", c21434g.m68830n());
            return null;
        } catch (InvalidParameterException e13) {
            ALog.m14358d(TAG, "[Get]param url is invalid", this.seqNum, e13, "url", c21434g);
            return null;
        } catch (TimeoutException e14) {
            ALog.m14358d(TAG, "[Get]timeout exception", this.seqNum, e14, "url", c21434g.m68830n());
            return null;
        } catch (Exception e15) {
            ALog.m14358d(TAG, "[Get]" + e15.getMessage(), this.seqNum, null, "url", c21434g.m68830n());
            return null;
        }
    }

    @Deprecated
    public AbstractC3021h getThrowsException(C21434g c21434g, ConnType.TypeLevel typeLevel, long j11) throws Exception {
        return getInternal(c21434g, typeLevel == ConnType.TypeLevel.SPDY ? AbstractC14154d.f41843a : AbstractC14154d.f41844b, j11, null);
    }

    public static synchronized SessionCenter getInstance(C3010c c3010c) {
        SessionCenter sessionCenter;
        Context contextM68861a;
        try {
            if (c3010c != null) {
                if (!mInit && (contextM68861a = AbstractC21443p.m68861a()) != null) {
                    init(contextM68861a);
                }
                sessionCenter = instancesMap.get(c3010c);
                if (sessionCenter == null) {
                    sessionCenter = new SessionCenter(c3010c);
                    instancesMap.put(c3010c, sessionCenter);
                }
            } else {
                throw new NullPointerException("config is null!");
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return sessionCenter;
    }

    @Deprecated
    public static synchronized SessionCenter getInstance() {
        Context contextM68861a;
        try {
            if (!mInit && (contextM68861a = AbstractC21443p.m68861a()) != null) {
                init(contextM68861a);
            }
            SessionCenter sessionCenter = null;
            for (Map.Entry<C3010c, SessionCenter> entry : instancesMap.entrySet()) {
                SessionCenter value = entry.getValue();
                if (entry.getKey() != C3010c.f10920f) {
                    return value;
                }
                sessionCenter = value;
            }
            return sessionCenter;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Deprecated
    public static synchronized void init(Context context, String str) {
        init(context, str, AbstractC3018e.m14181e());
    }

    public static synchronized void init(Context context, String str, ENV env) {
        try {
            if (context != null) {
                C3010c c3010cM14134j = C3010c.m14134j(str, env);
                if (c3010cM14134j == null) {
                    c3010cM14134j = new C3010c.a().m14141c(str).m14143e(env).m14139a();
                }
                init(context, c3010cM14134j);
            } else {
                ALog.m14359e(TAG, "context is null!", null, new Object[0]);
                throw new NullPointerException("init failed. context is null");
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    public static synchronized void init(Context context, C3010c c3010c) {
        if (context == null) {
            ALog.m14359e(TAG, "context is null!", null, new Object[0]);
            throw new NullPointerException("init failed. context is null");
        }
        if (c3010c != null) {
            init(context);
            if (!instancesMap.containsKey(c3010c)) {
                instancesMap.put(c3010c, new SessionCenter(c3010c));
            }
        } else {
            ALog.m14359e(TAG, "paramter config is null!", null, new Object[0]);
            throw new NullPointerException("init failed. config is null");
        }
    }
}
