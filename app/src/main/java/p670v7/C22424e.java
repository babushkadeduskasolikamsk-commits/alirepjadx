package p670v7;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Process;
import android.preference.PreferenceManager;
import android.taobao.windvane.jsbridge.utils.WVUtils;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.cache.dns.C4093a;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.util.AbstractC4096a;
import com.alibaba.aliexpress.painter.util.AbstractC4101f;
import com.alibaba.aliexpress.painter.util.C4099d;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OConstant;
import java.io.File;
import java.util.HashMap;
import p150d8.InterfaceC13982a;
import p771y6.AbstractC23146c;
import p772y7.C23149a;
import p772y7.C23150b;

/* renamed from: v7.e */
/* loaded from: classes.dex */
public class C22424e {

    /* renamed from: v */
    public static volatile C22424e f66624v;

    /* renamed from: w */
    public static final byte[] f66625w = {82, 73, 70, 70, 26, 0, 0, 0, 87, 69, 66, 80, 86, 80, 56, 76, 13, 0, 0, 0, 47, 0, 0, 0, 16, 7, 16, 17, 17, -120, -120, -2, 7, 0};

    /* renamed from: x */
    public static final byte[] f66626x = {82, 73, 70, 70, 36, 0, 0, 0, 87, 69, 66, 80, 86, 80, 56, 32, 24, 0, 0, 0, 48, 1, 0, -99, 1, 42, 1, 0, 1, 0, 3, 0, 52, 37, -92, 0, 3, 112, 0, -2, -5, -108, 0, 0};

    /* renamed from: b */
    public C4099d f66628b;

    /* renamed from: c */
    public Context f66629c;

    /* renamed from: d */
    public InterfaceC13982a f66630d;

    /* renamed from: e */
    public InterfaceC22422c f66631e;

    /* renamed from: f */
    public InterfaceC22420a f66632f;

    /* renamed from: n */
    public boolean f66640n;

    /* renamed from: o */
    public boolean f66641o;

    /* renamed from: r */
    public boolean f66644r;

    /* renamed from: u */
    public boolean f66647u;

    /* renamed from: a */
    public boolean f66627a = false;

    /* renamed from: g */
    public NetworkSpeed f66633g = NetworkSpeed.GOOD;

    /* renamed from: h */
    public volatile boolean f66634h = false;

    /* renamed from: i */
    public volatile boolean f66635i = true;

    /* renamed from: j */
    public int f66636j = -1;

    /* renamed from: k */
    public boolean f66637k = false;

    /* renamed from: l */
    public boolean f66638l = false;

    /* renamed from: m */
    public Bitmap.Config f66639m = Bitmap.Config.ARGB_8888;

    /* renamed from: p */
    public boolean f66642p = true;

    /* renamed from: q */
    public View.OnLayoutChangeListener f66643q = new a();

    /* renamed from: s */
    public boolean f66645s = true;

    /* renamed from: t */
    public int f66646t = 0;

    /* renamed from: v7.e$a */
    public class a implements View.OnLayoutChangeListener {
        public a() {
        }

        @Override // android.view.View.OnLayoutChangeListener
        public void onLayoutChange(View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
            Object tag;
            if (view != null) {
                if (view.isActivated() || (view instanceof ImageView)) {
                    int i19 = i17 - i15;
                    int i21 = i18 - i16;
                    int i22 = i13 - i11;
                    int i23 = i14 - i12;
                    int i24 = i19 * i21;
                    if (i24 <= 0 || i21 == i23 || i19 == i22 || i23 * i22 <= i24 * 1.5d || (tag = view.getTag(AbstractC23146c.f68641c)) == null || !(tag instanceof RequestParams)) {
                        return;
                    }
                    C22424e.this.m71566B(view, (RequestParams) tag);
                    AbstractC8190i.m30863a("Painter", "reload: left:" + i11 + " top:" + i12 + " right:" + i13 + " bottom:" + i14 + " oldLeft:" + i15 + " oldTop:" + i16 + " oldRight:" + i17 + " oldBottom:" + i18, new Object[0]);
                }
            }
        }
    }

    /* renamed from: v7.e$b */
    public class b extends Thread {
        public b() {
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() throws SecurityException, IllegalArgumentException {
            Process.setThreadPriority(-4);
            C22424e.this.m71589w();
        }
    }

    /* renamed from: v7.e$c */
    /* loaded from: classes4.dex */
    public class c implements NetWorkUtil.InterfaceC4095a {
        public c() {
        }

        @Override // com.alibaba.aliexpress.painter.util.NetWorkUtil.InterfaceC4095a
        /* renamed from: a */
        public void mo17280a(NetWorkUtil.ConnectType connectType, NetWorkUtil.MobileNetworkType mobileNetworkType) {
            C22424e.this.f66628b.m17304k(NetWorkUtil.m17278d());
            NetworkSpeed networkSpeedM17278d = NetWorkUtil.m17278d();
            if (networkSpeedM17278d != C22424e.this.f66633g) {
                C22424e.this.f66633g = networkSpeedM17278d;
                if (C22424e.this.f66630d != null) {
                    C22424e.this.f66630d.mo49510d(C22424e.this.f66633g);
                }
            }
        }
    }

    /* renamed from: f */
    public static void m71560f(Context context, InterfaceC22422c interfaceC22422c, InterfaceC22420a interfaceC22420a) {
        if (f66624v == null) {
            synchronized (C22424e.class) {
                try {
                    if (f66624v == null) {
                        f66624v = new C22424e();
                        f66624v.f66629c = context;
                        C22424e c22424e = f66624v;
                        if (interfaceC22420a == null) {
                            interfaceC22420a = new C23150b();
                        }
                        c22424e.f66632f = interfaceC22420a;
                        C22424e c22424e2 = f66624v;
                        if (interfaceC22422c == null) {
                            interfaceC22422c = new C23149a(context);
                        }
                        c22424e2.f66631e = interfaceC22422c;
                        f66624v.m71579i();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    /* renamed from: n */
    public static C22424e m71561n(Context context) {
        return m71562o(context, null, null);
    }

    /* renamed from: o */
    public static C22424e m71562o(Context context, InterfaceC22422c interfaceC22422c, InterfaceC22420a interfaceC22420a) {
        if (context == null) {
            throw new NullPointerException("Context can't be null!");
        }
        m71560f(context, interfaceC22422c, interfaceC22420a);
        AbstractC4096a.m17285e(context);
        return f66624v;
    }

    /* renamed from: p */
    public static Context m71563p(Context context) {
        while (!(context instanceof Activity) && (context instanceof ContextWrapper) && (context = ((ContextWrapper) context).getBaseContext()) != null) {
        }
        return context;
    }

    /* renamed from: s */
    public static C22424e m71564s() {
        if (f66624v == null) {
            throw new IllegalArgumentException("Please call get() first");
        }
        if (f66624v.f66629c == null) {
            Process.killProcess(Process.myPid());
        }
        if (f66624v.f66632f == null) {
            throw new IllegalArgumentException("Please call get() first, sInstance.callFactory is null");
        }
        if (f66624v.f66631e != null) {
            return f66624v;
        }
        throw new IllegalArgumentException("Please call get() first,sInstance.imageLoaderEngineFactory is null");
    }

    /* renamed from: A */
    public boolean m71565A() {
        return this.f66634h;
    }

    /* renamed from: B */
    public void m71566B(Object obj, RequestParams requestParams) {
        ViewGroup.LayoutParams layoutParams;
        m71578h();
        m71580j(obj, requestParams);
        if (obj == null || requestParams == null || this.f66630d == null) {
            return;
        }
        try {
            if (!"ilce.aliexpress.com".equals(Uri.parse(requestParams.m17271x()).getHost())) {
                requestParams.m17251f0(this.f66628b.m17298c(requestParams.m17271x(), requestParams.m17261n() != null ? requestParams.m17261n() : C4099d.b.f13990I));
                if (!TextUtils.isEmpty(requestParams.m17270w())) {
                    requestParams.m17238Y(this.f66628b.m17298c(requestParams.m17270w(), requestParams.m17261n() != null ? requestParams.m17261n() : C4099d.b.f13990I));
                }
            }
        } catch (Exception e11) {
            AbstractC8190i.m30866d("Painter", e11, new Object[0]);
        }
        if (obj instanceof ImageView) {
            ImageView imageView = (ImageView) obj;
            m71576L(imageView, requestParams);
            imageView.addOnLayoutChangeListener(this.f66643q);
            if ((requestParams.m17255h0() <= 0 || requestParams.m17273z() <= 0) && (layoutParams = imageView.getLayoutParams()) != null && (layoutParams.width == -2 || layoutParams.height == -2)) {
                requestParams.m17221H(true);
                if (this.f66637k) {
                    AbstractC8190i.m30865c("Painter", imageView.toString() + " reset autoDeciderUrl", new Object[0]);
                }
            }
            imageView.setTag(AbstractC23146c.f68641c, requestParams);
            this.f66630d.mo49509c(imageView, requestParams);
        }
    }

    /* renamed from: C */
    public void m71567C() {
        m71585r().onLowMemory();
    }

    /* renamed from: E */
    public void m71569E(boolean z11) {
        this.f66640n = z11;
        InterfaceC13982a interfaceC13982a = this.f66630d;
        if (interfaceC13982a != null) {
            interfaceC13982a.mo49514h(z11);
        }
    }

    /* renamed from: F */
    public void m71570F(boolean z11) {
        this.f66635i = z11;
        synchronized (this) {
            this.f66635i = z11;
        }
        SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.f66629c).edit();
        editorEdit.putBoolean("imageDomainSharing", z11);
        editorEdit.apply();
    }

    /* renamed from: G */
    public void m71571G(int i11) {
        this.f66646t = i11;
        InterfaceC13982a interfaceC13982a = this.f66630d;
        if (interfaceC13982a != null) {
            interfaceC13982a.mo49516j(i11);
        }
    }

    /* renamed from: H */
    public void m71572H(boolean z11) {
        this.f66645s = z11;
        InterfaceC13982a interfaceC13982a = this.f66630d;
        if (interfaceC13982a != null) {
            interfaceC13982a.mo49513g(z11);
        }
    }

    /* renamed from: I */
    public void m71573I(Bitmap.Config config) {
        if (config != this.f66639m) {
            this.f66639m = config;
            InterfaceC13982a interfaceC13982a = this.f66630d;
            if (interfaceC13982a != null) {
                interfaceC13982a.mo49515i(config);
            }
        }
    }

    /* renamed from: J */
    public C22424e m71574J(boolean z11) {
        this.f66634h = z11;
        return this;
    }

    /* renamed from: K */
    public void m71575K(boolean z11) {
        if (z11 != this.f66642p) {
            this.f66642p = z11;
            InterfaceC13982a interfaceC13982a = this.f66630d;
            if (interfaceC13982a != null) {
                interfaceC13982a.mo49508b(z11);
            }
            SharedPreferences.Editor editorEdit = PreferenceManager.getDefaultSharedPreferences(this.f66629c).edit();
            editorEdit.putBoolean("skipImageStrategy", this.f66642p);
            editorEdit.apply();
        }
    }

    /* renamed from: L */
    public final void m71576L(ImageView imageView, RequestParams requestParams) {
        if (imageView == null || requestParams == null) {
            return;
        }
        requestParams.m17225L(m71586t(imageView));
        requestParams.m17236W(m71587u(imageView));
        if (TextUtils.isEmpty(requestParams.m17237X())) {
            requestParams.m17236W(requestParams.m17226M());
        }
    }

    /* renamed from: h */
    public final void m71578h() {
        if (this.f66627a) {
            return;
        }
        synchronized (f66624v) {
            try {
                this.f66628b = new C4099d(this.f66629c);
                NetWorkUtil.m17275a(new c());
                InterfaceC13982a interfaceC13982aMo29865a = this.f66631e.mo29865a(this.f66632f);
                this.f66630d = interfaceC13982aMo29865a;
                interfaceC13982aMo29865a.mo49511e(new C22423d(this.f66629c, m71564s()));
                this.f66630d.mo49513g(this.f66645s);
                this.f66630d.mo49516j(this.f66646t);
                this.f66630d.mo49519m(this.f66637k);
                this.f66630d.mo49515i(this.f66639m);
                this.f66630d.mo49514h(this.f66640n);
                this.f66630d.mo49510d(this.f66633g);
                this.f66630d.mo49508b(this.f66642p);
                if (this.f66641o) {
                    this.f66630d.mo49518l();
                }
                this.f66627a = true;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public final void m71579i() {
        if (this.f66644r) {
            return;
        }
        this.f66644r = true;
        new b().start();
    }

    /* renamed from: j */
    public final void m71580j(Object obj, RequestParams requestParams) {
        if (obj != null && requestParams != null && requestParams.m17271x() != null && requestParams.m17271x().startsWith(WVUtils.URL_SEPARATOR)) {
            HashMap map = new HashMap();
            map.put("url", requestParams.m17271x());
            String strM71586t = m71586t(obj);
            String strM71587u = m71587u(obj);
            if (!TextUtils.isEmpty(strM71587u)) {
                strM71586t = strM71587u;
            }
            if (!TextUtils.isEmpty(strM71586t)) {
                map.put("tag", strM71586t);
            }
            requestParams.m17251f0("https:" + requestParams.m17271x());
        }
        if (requestParams != null && requestParams.m17271x() == null) {
            requestParams.m17251f0("");
        }
        if (!this.f66647u || requestParams.m17271x().startsWith("https")) {
            return;
        }
        requestParams.m17251f0(requestParams.m17271x().replace(OConstant.HTTP, "https"));
    }

    /* renamed from: k */
    public void m71581k(ImageView imageView) {
        InterfaceC13982a interfaceC13982a = this.f66630d;
        if (interfaceC13982a != null) {
            interfaceC13982a.mo49512f(imageView);
        }
    }

    /* renamed from: l */
    public boolean m71582l() {
        return m71585r().mo49517k();
    }

    /* renamed from: m */
    public boolean m71583m(String str, File file) {
        m71578h();
        if (str != null && str.startsWith(WVUtils.URL_SEPARATOR)) {
            str = "https:" + str;
        }
        boolean zMo49507a = this.f66630d.mo49507a(str, file);
        if (zMo49507a) {
            AbstractC4096a.m17284d(file.getPath(), this.f66629c);
        }
        return zMo49507a;
    }

    /* renamed from: q */
    public InterfaceC22420a m71584q() {
        return this.f66632f;
    }

    /* renamed from: r */
    public InterfaceC13982a m71585r() {
        m71578h();
        return this.f66630d;
    }

    /* renamed from: t */
    public final String m71586t(Object obj) {
        Context context;
        Context contextM71563p;
        if (obj == null || !(obj instanceof ImageView) || (context = ((ImageView) obj).getContext()) == null || (contextM71563p = m71563p(context)) == null || !(contextM71563p instanceof Activity)) {
            return null;
        }
        return ((Activity) contextM71563p).getClass().getSimpleName();
    }

    /* renamed from: u */
    public final String m71587u(Object obj) {
        Object tag;
        if (obj == null || !(obj instanceof ImageView) || (tag = ((ImageView) obj).getTag(AbstractC23146c.f68640b)) == null || !(tag instanceof String)) {
            return null;
        }
        return (String) tag;
    }

    /* renamed from: v */
    public int m71588v() {
        return this.f66636j;
    }

    /* renamed from: w */
    public final void m71589w() {
        int i11;
        int i12;
        Bitmap bitmapDecodeByteArray;
        try {
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.f66629c);
            boolean z11 = defaultSharedPreferences.getBoolean("imageDomainSharing", false);
            boolean z12 = defaultSharedPreferences.getBoolean("httpdnsIsAvailable", true);
            boolean z13 = defaultSharedPreferences.getBoolean("skipImageStrategy", true);
            C4093a.m17198t(defaultSharedPreferences.getBoolean("preferHttpdns", false), true);
            C4093a.m17197s(z12);
            synchronized (this) {
                this.f66635i = z11;
                this.f66642p = z13;
            }
            int i13 = defaultSharedPreferences.getInt("photo_loader_version", 0);
            if (!defaultSharedPreferences.contains("SupportWebpType") || i13 < 4) {
                try {
                    byte[] bArr = f66625w;
                    bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length);
                } catch (Throwable unused) {
                }
                if (bitmapDecodeByteArray != null) {
                    try {
                        bitmapDecodeByteArray.recycle();
                    } catch (Throwable unused2) {
                    }
                    i11 = 4;
                } else {
                    i11 = 0;
                }
                try {
                    byte[] bArr2 = f66626x;
                    Bitmap bitmapDecodeByteArray2 = BitmapFactory.decodeByteArray(bArr2, 0, bArr2.length);
                    if (bitmapDecodeByteArray2 != null) {
                        i11 |= 2;
                        bitmapDecodeByteArray2.recycle();
                    }
                } catch (Throwable unused3) {
                }
                try {
                    SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
                    editorEdit.putInt("SupportWebpType", i11);
                    editorEdit.putInt("photo_loader_version", 4);
                    editorEdit.commit();
                    m71582l();
                    i12 = i11;
                } catch (Throwable th2) {
                    th = th2;
                    try {
                        AbstractC8190i.m30866d("Painter", th, new Object[0]);
                    } finally {
                        this.f66636j = i11;
                    }
                }
            } else {
                i12 = defaultSharedPreferences.getInt("SupportWebpType", 0);
            }
            try {
                AbstractC4101f.m17321m(i12);
                AbstractC8190i.m30863a("Painter", "IMAGE_WEBP_SUPPORT_TYPE:" + i12, new Object[0]);
                this.f66636j = i12;
            } catch (Throwable th3) {
                i11 = i12;
                th = th3;
                AbstractC8190i.m30866d("Painter", th, new Object[0]);
            }
        } catch (Throwable th4) {
            th = th4;
            i11 = 0;
        }
    }

    /* renamed from: x */
    public boolean m71590x() {
        ConnectivityManager connectivityManager;
        Context context = this.f66629c;
        if (context != null) {
            try {
                if (context.getPackageManager().checkPermission("android.permission.ACCESS_NETWORK_STATE", this.f66629c.getPackageName()) == 0 && (connectivityManager = (ConnectivityManager) this.f66629c.getSystemService("connectivity")) != null) {
                    NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                    if (activeNetworkInfo != null) {
                        return activeNetworkInfo.isConnected();
                    }
                    return false;
                }
            } catch (Exception unused) {
            }
        }
        return true;
    }

    /* renamed from: y */
    public boolean m71591y() {
        return this.f66638l;
    }

    /* renamed from: z */
    public boolean m71592z() {
        return this.f66635i;
    }

    /* renamed from: D */
    public void m71568D() {
    }

    /* renamed from: g */
    public void m71577g(Object obj) {
    }
}
