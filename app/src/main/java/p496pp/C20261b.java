package p496pp;

import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.adjust.sdk.Constants;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4064f;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmBaseException;
import com.alibaba.aliexpress.gundam.ocean.exception.GdmRequestException;
import com.alibaba.wireless.security.open.SecException;
import com.alibaba.wireless.security.open.SecurityGuardManager;
import com.alibaba.wireless.security.open.middletier.IUnifiedSecurityComponent;
import com.alibaba.wireless.security.open.middletier.p066fc.FCAction;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCActionCallback;
import com.alibaba.wireless.security.open.middletier.p066fc.IFCComponent;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.tao.remotebusiness.p122js.MtopJSBridge;
import java.io.File;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import okhttp3.C19729s;
import p015ab.C0170f;
import p035b7.C3316g;
import p035b7.C3317h;
import p196eq.C14286a;
import p546r7.AbstractC20679a;
import p562rp.AbstractC20854a;
import p607sp.AbstractC21585b;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* renamed from: pp.b */
/* loaded from: classes4.dex */
public class C20261b extends AbstractC20854a<C3316g> {

    /* renamed from: p */
    private static final String f59570p = "b";

    /* renamed from: q */
    private static volatile CopyOnWriteArrayList<C20261b> f59571q = new CopyOnWriteArrayList<>();

    /* renamed from: a */
    final String f59572a;

    /* renamed from: b */
    final String f59573b;

    /* renamed from: c */
    private boolean f59574c;

    /* renamed from: d */
    private String f59575d;

    /* renamed from: e */
    private String f59576e;

    /* renamed from: f */
    private Map<String, File> f59577f;

    /* renamed from: g */
    private IFCComponent f59578g;

    /* renamed from: h */
    private d f59579h;

    /* renamed from: i */
    private WeakReference<Activity> f59580i;

    /* renamed from: j */
    private IUnifiedSecurityComponent f59581j;

    /* renamed from: k */
    private String f59582k;

    /* renamed from: l */
    private String f59583l;

    /* renamed from: m */
    private boolean f59584m;

    /* renamed from: n */
    private long f59585n;

    /* renamed from: o */
    private C3316g f59586o;

    /* renamed from: pp.b$b */
    public static /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f59590a;

        static {
            int[] iArr = new int[FCAction.FCMainAction.values().length];
            f59590a = iArr;
            try {
                iArr[FCAction.FCMainAction.FAIL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f59590a[FCAction.FCMainAction.RETRY.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f59590a[FCAction.FCMainAction.TIMEOUT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* renamed from: pp.b$c */
    public static class c {

        /* renamed from: a */
        public boolean f59591a = true;

        /* renamed from: b */
        public String f59592b = null;

        /* renamed from: c */
        public String f59593c = "";

        /* renamed from: d */
        public final String f59594d = "data2sign";

        /* renamed from: e */
        public String f59595e = "data2sign";

        /* renamed from: f */
        public Map f59596f;

        /* renamed from: g */
        public d f59597g;

        /* renamed from: h */
        public Activity f59598h;

        /* renamed from: a */
        public C20261b m64837a() {
            Map map = this.f59596f;
            if (map == null || map.isEmpty()) {
                AbstractC8190i.m30865c(C20261b.f59570p, "build failed: file not exist", new Object[0]);
                return null;
            }
            if (TextUtils.isEmpty(this.f59593c)) {
                AbstractC8190i.m30865c(C20261b.f59570p, "build failed: bizCode is empty", new Object[0]);
                return null;
            }
            if (TextUtils.isEmpty(this.f59592b)) {
                AbstractC8190i.m30865c(C20261b.f59570p, "build failed: host is empty", new Object[0]);
                return null;
            }
            if (TextUtils.isEmpty(this.f59595e)) {
                this.f59595e = "data2sign";
            }
            return new C20261b(this.f59598h, this.f59592b, this.f59593c, this.f59596f, this.f59591a, this.f59595e, this.f59597g);
        }

        /* renamed from: b */
        public c m64838b(boolean z11) {
            this.f59591a = z11;
            return this;
        }

        /* renamed from: c */
        public c m64839c(String str) {
            this.f59593c = str;
            return this;
        }

        /* renamed from: d */
        public c m64840d(Activity activity) {
            this.f59598h = activity;
            return this;
        }

        /* renamed from: e */
        public c m64841e(Map map) {
            this.f59596f = map;
            return this;
        }

        /* renamed from: f */
        public c m64842f(String str) {
            this.f59592b = str;
            return this;
        }

        /* renamed from: g */
        public c m64843g(String str) {
            this.f59595e = str;
            return this;
        }

        /* renamed from: h */
        public c m64844h(d dVar) {
            this.f59597g = dVar;
            return this;
        }
    }

    /* renamed from: pp.b$d */
    public interface d {
        /* renamed from: a */
        void mo64845a(C3316g c3316g, long j11);
    }

    public C20261b(Activity activity, String str, String str2, Map<String, File> map, boolean z11, String str3, d dVar) {
        super("NSUploadPhoto3", "", "", "POST");
        this.f59572a = "/a/pupload";
        this.f59573b = "/a/upload";
        this.f59582k = "";
        this.f59584m = false;
        this.f59585n = 0L;
        if (activity != null) {
            this.f59580i = new WeakReference<>(activity);
        }
        this.f59575d = str;
        this.f59576e = str2;
        this.f59577f = map;
        this.f59583l = str3;
        this.f59574c = z11;
        this.f59579h = dVar;
        m64830p();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: l */
    public Activity m64827l() {
        WeakReference<Activity> weakReference = this.f59580i;
        return (weakReference == null || weakReference.get() == null) ? C14286a.m50428c().m50433f() : this.f59580i.get();
    }

    /* renamed from: m */
    private String m64828m() {
        return this.f59574c ? "/a/upload" : "/a/pupload";
    }

    /* renamed from: o */
    private HashMap<String, Object> m64829o(C19729s c19729s) {
        HashMap<String, Object> map = new HashMap<>();
        if (c19729s != null) {
            for (String str : c19729s.m63265i()) {
                if (!TextUtils.isEmpty(str)) {
                    map.put(str, c19729s.m63262b(str));
                }
            }
        }
        return map;
    }

    /* renamed from: p */
    private void m64830p() {
        try {
            SecurityGuardManager securityGuardManager = SecurityGuardManager.getInstance(AbstractC8160a.m30717b());
            this.f59581j = (IUnifiedSecurityComponent) securityGuardManager.getInterface(IUnifiedSecurityComponent.class);
            this.f59578g = (IFCComponent) securityGuardManager.getInterface(IFCComponent.class);
            HashMap<String, Object> map = new HashMap<>();
            map.put("authCode", "");
            this.f59581j.init(map);
            HashMap map2 = new HashMap();
            map2.put(IFCComponent.KEY_LOGIN_MODULE, Boolean.TRUE);
            C20263d.m64850a().m64851b(this.f59578g, this.f59580i, map2);
            this.f59582k = this.f59578g.getFCPluginVersion();
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: r */
    public void m64831r() {
        AbstractC8190i.m30865c(f59570p, "FCProcess retryAllRequest", new Object[0]);
        Iterator<C20261b> it = f59571q.iterator();
        while (it.hasNext()) {
            C20261b next = it.next();
            if (next != null) {
                try {
                    if (next.f59584m) {
                        m64833t(next.f59579h, next.f59586o);
                    } else {
                        next.f59584m = true;
                        next.request();
                    }
                } catch (Exception e11) {
                    e11.printStackTrace();
                    m64833t(next.f59579h, next.f59586o);
                }
            }
        }
        f59571q.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: s */
    public void m64832s() {
        AbstractC8190i.m30865c(f59570p, "FCProcess sendAllResponse", new Object[0]);
        Iterator<C20261b> it = f59571q.iterator();
        while (it.hasNext()) {
            C20261b next = it.next();
            if (next != null) {
                next.m64834u(next.f59579h, next.f59586o, next.f59585n);
            }
        }
        f59571q.clear();
    }

    /* renamed from: t */
    private void m64833t(d dVar, C3316g c3316g) {
        m64834u(dVar, c3316g, 0L);
    }

    /* renamed from: u */
    private void m64834u(d dVar, C3316g c3316g, long j11) {
        dVar.mo64845a(c3316g, j11);
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean checkLogin() {
        return false;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public C3317h getExtraHeaders() {
        C3317h.a aVar = new C3317h.a();
        aVar.m15039g("x-sid", C0170f.m557g().m565e());
        aVar.m15039g("x-appKey", AbstractC21585b.a.f63931a);
        WeakReference<Activity> weakReference = this.f59580i;
        aVar.m15039g("wua", AbstractC4064f.m17069l(weakReference != null ? weakReference.get() : AbstractC8160a.m30717b()));
        aVar.m15039g("x-devid", AbstractC20679a.m66169c(AbstractC8160a.m30717b()));
        aVar.m15039g("x-bx-version", this.f59582k);
        aVar.m15039g("User-Agent", "Android AliExpress/" + AbstractC21585b.b.m69236b());
        aVar.m15039g("Cookie", CookieManager.getInstance().getCookie(this.f59575d));
        try {
            HashMap<String, Object> map = new HashMap<>();
            map.put("data", this.f59583l);
            map.put("env", 0);
            map.put("appkey", AbstractC21585b.a.f63931a);
            map.put(MtopJSBridge.MtopJSParam.API, m64828m());
            map.put("useWua", Boolean.TRUE);
            for (Map.Entry<String, String> entry : this.f59581j.getSecurityFactors(map).entrySet()) {
                aVar.m15039g(entry.getKey(), URLEncoder.encode(entry.getValue(), Constants.ENCODING));
            }
        } catch (Exception e11) {
            e11.printStackTrace();
        }
        return aVar.m15036d();
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public String getProfile() {
        return "com.alibaba.aliexpress.gundam.ocean.net.GdmNetOriginResponsePhotoImpl";
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene, com.alibaba.aliexpress.gundam.ocean.netscene.AbstractC4077e
    public String getUrl() {
        return Uri.parse(this.f59575d).buildUpon().authority(this.f59575d).scheme("https").path(m64828m()).build().toString();
    }

    @Override // p562rp.AbstractC20854a, com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public C3316g getResponse() throws GdmRequestException {
        Object obj = this.f13900rr.f13894b.f13897a;
        if (obj != null) {
            return (C3316g) obj;
        }
        return null;
    }

    @Override // com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    public boolean needToken() {
        return false;
    }

    @Override // p562rp.AbstractC20854a, com.alibaba.aliexpress.gundam.ocean.netscene.GdmOceanNetScene
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public C3316g request() throws GdmBaseException {
        putRequest("bizCode", this.f59576e);
        Iterator<Map.Entry<String, File>> it = this.f59577f.entrySet().iterator();
        while (it.hasNext()) {
            File value = it.next().getValue();
            if (value == null || !value.exists()) {
                AbstractC8190i.m30865c(f59570p, "file not exist", new Object[0]);
                throw new GdmBaseException("file not exist");
            }
        }
        this.f13900rr.f13893a.m17136f(this.f59577f);
        C3316g c3316g = (C3316g) super.request();
        int i11 = c3316g.f11771d;
        try {
            HashMap<String, Object> mapM64829o = m64829o(c3316g.f11777j);
            IFCComponent iFCComponent = this.f59578g;
            IFCComponent.ResponseHeaderType responseHeaderType = IFCComponent.ResponseHeaderType.KVO;
            if (!iFCComponent.needFCProcessOrNot(i11, mapM64829o, responseHeaderType)) {
                m64833t(this.f59579h, c3316g);
                return c3316g;
            }
            synchronized (C20261b.class) {
                try {
                    this.f59586o = c3316g;
                    AbstractC8190i.m30865c(f59570p, "needFCProcess", new Object[0]);
                    if (f59571q.size() == 0) {
                        this.f59578g.processFCContent(i11, mapM64829o, new a(), responseHeaderType);
                    }
                    f59571q.add(this);
                } finally {
                }
            }
            return c3316g;
        } catch (SecException e11) {
            e11.printStackTrace();
            m64833t(this.f59579h, c3316g);
            return c3316g;
        }
    }

    /* renamed from: pp.b$a */
    public class a implements IFCActionCallback {

        /* renamed from: pp.b$a$b */
        public class b implements InterfaceC22816b {
            public b() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
                C20261b.this.m64832s();
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
                C20261b.this.m64831r();
            }
        }

        public a() {
        }

        @Override // com.alibaba.wireless.security.open.middletier.p066fc.IFCActionCallback
        public void onAction(long j11, FCAction.FCMainAction fCMainAction, long j12, HashMap map) {
            AbstractC8190i.m30865c(C20261b.f59570p, "FCProcess status mainAction: " + fCMainAction + " subAction: " + j12, new Object[0]);
            int i11 = b.f59590a[fCMainAction.ordinal()];
            if (i11 == 1) {
                if (j12 == FCAction.FCSubAction.LOGIN.getValue()) {
                    Activity activityM64827l = C20261b.this.m64827l();
                    if (activityM64827l != null) {
                        AbstractC22815a.m72456b(activityM64827l, new C23813a());
                    }
                    C20261b.this.m64832s();
                    return;
                }
                if (j12 != FCAction.FCSubAction.FL.getValue()) {
                    C20261b.this.m64832s();
                    return;
                } else {
                    C20261b.this.f59585n = map.containsKey(IFCComponent.KEY_BX_SLEEP) ? ((Long) map.get(IFCComponent.KEY_BX_SLEEP)).longValue() : 0L;
                    C20261b.this.m64832s();
                    return;
                }
            }
            if (i11 != 2) {
                if (i11 != 3) {
                    C20261b.this.m64832s();
                    return;
                } else {
                    C20261b.this.m64832s();
                    return;
                }
            }
            if (j12 != FCAction.FCSubAction.LOGIN.getValue()) {
                C20261b.this.m64831r();
                return;
            }
            Activity activityM64827l2 = C20261b.this.m64827l();
            if (activityM64827l2 != null) {
                AbstractC22815a.m72456b(activityM64827l2, new b());
            } else {
                C20261b.this.m64832s();
            }
        }

        /* renamed from: pp.b$a$a, reason: collision with other inner class name */
        public class C23813a implements InterfaceC22816b {
            public C23813a() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginCancel() {
            }

            @Override // p718wq.InterfaceC22816b
            public void onLoginSuccess() {
            }
        }

        @Override // com.alibaba.wireless.security.open.middletier.p066fc.IFCActionCallback
        public void onPreAction(long j11, boolean z11) {
        }
    }
}
