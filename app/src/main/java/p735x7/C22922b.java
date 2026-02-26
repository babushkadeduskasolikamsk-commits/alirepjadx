package p735x7;

import android.animation.ObjectAnimator;
import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.NinePatchDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import android.os.NetworkOnMainThreadException;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import com.alibaba.aliexpress.painter.image.plugin.glide.ActivityDestroyedException;
import com.alibaba.aliexpress.painter.image.request.RequestParams;
import com.alibaba.aliexpress.painter.util.AbstractC4098c;
import com.alibaba.aliexpress.painter.util.NetWorkUtil;
import com.aliexpress.imagestrategy.image.NetworkSpeed;
import com.aliexpress.imagestrategy.util.AEImageUrlStrategy;
import com.aliexpress.service.app.BaseApplication;
import com.aliexpress.service.utils.AbstractC8190i;
import com.bumptech.glide.C8307i;
import com.bumptech.glide.ComponentCallbacks2C8299c;
import com.bumptech.glide.ComponentCallbacks2C8308j;
import com.bumptech.glide.MemoryCategory;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.AbstractC8354h;
import com.bumptech.glide.load.model.ModelCache;
import com.bumptech.glide.load.resource.bitmap.C8405h;
import com.bumptech.glide.load.resource.bitmap.DownsampleStrategy;
import com.bumptech.glide.manager.C8428e;
import com.bumptech.glide.manager.InterfaceC8425b;
import com.bumptech.glide.request.C8448g;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.WeakHashMap;
import okhttp3.C19769x;
import okhttp3.InterfaceC19693e;
import p012a8.AbstractC0141a;
import p036b8.AbstractC3324a;
import p036b8.C3326c;
import p054c8.C3624a;
import p054c8.C3626c;
import p054c8.C3627d;
import p054c8.C3628e;
import p150d8.InterfaceC13982a;
import p181e8.C14183d;
import p197ev.C14299c;
import p197ev.InterfaceC14304h;
import p211f8.InterfaceC14452a;
import p375kv.C18787f;
import p591rv.C21308g;
import p670v7.InterfaceC22420a;
import p700w7.InterfaceC22684a;
import p807z7.C23344a;
import p807z7.C23346c;
import p807z7.C23347d;
import s30.C21415i;

/* renamed from: x7.b */
/* loaded from: classes4.dex */
public class C22922b implements InterfaceC13982a {

    /* renamed from: a */
    public final Context f67862a;

    /* renamed from: b */
    public C23344a f67863b = new C23344a();

    /* renamed from: c */
    public boolean f67864c = true;

    /* renamed from: d */
    public DownsampleStrategy f67865d = new C22928h();

    /* renamed from: e */
    public C14183d f67866e = new C14183d();

    /* renamed from: f */
    public boolean f67867f;

    /* renamed from: g */
    public boolean f67868g;

    /* renamed from: h */
    public AEImageUrlStrategy f67869h;

    /* renamed from: i */
    public C23346c.a f67870i;

    /* renamed from: j */
    public final ModelCache f67871j;

    /* renamed from: k */
    public InterfaceC8425b.a f67872k;

    /* renamed from: l */
    public InterfaceC8425b f67873l;

    /* renamed from: m */
    public Handler f67874m;

    /* renamed from: n */
    public boolean f67875n;

    /* renamed from: o */
    public int f67876o;

    /* renamed from: p */
    public WeakHashMap f67877p;

    /* renamed from: q */
    public boolean f67878q;

    /* renamed from: r */
    public Bitmap.Config f67879r;

    /* renamed from: s */
    public boolean f67880s;

    /* renamed from: t */
    public NetworkSpeed f67881t;

    /* renamed from: u */
    public final f f67882u;

    /* renamed from: x7.b$a */
    public class a implements InterfaceC8425b.a {
        public a() {
        }

        @Override // com.bumptech.glide.manager.InterfaceC8425b.a
        /* renamed from: a */
        public void mo31334a(boolean z11) {
            if (!C22922b.this.f67875n) {
                C22922b.this.f67864c = true;
                C22922b.this.m72649L();
                return;
            }
            C22922b.this.f67864c = z11;
            if (z11) {
                C22922b.this.m72649L();
            } else {
                C22922b.this.m72648K();
            }
        }
    }

    /* renamed from: x7.b$b */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ComponentCallbacks2C8299c.m31203c(C22922b.this.f67862a).m31215b();
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: x7.b$c */
    public class c implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ boolean f67885a;

        public c(boolean z11) {
            this.f67885a = z11;
        }

        @Override // java.lang.Runnable
        public void run() {
            C22922b.this.m72638A(this.f67885a);
        }
    }

    /* renamed from: x7.b$d */
    public class d implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ int f67887a;

        public d(int i11) {
            this.f67887a = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            C22922b.this.m72656z(this.f67887a);
        }
    }

    /* renamed from: x7.b$e */
    public class e implements C21308g.a {
        public e() {
        }

        @Override // p591rv.C21308g.a
        /* renamed from: a */
        public void mo68510a(View view) {
            view.setAlpha(0.3f);
            ObjectAnimator objectAnimatorOfFloat = ObjectAnimator.ofFloat(view, "alpha", 0.3f, 1.0f);
            objectAnimatorOfFloat.setDuration(300L);
            objectAnimatorOfFloat.start();
        }
    }

    /* renamed from: x7.b$f */
    public class f implements BaseApplication.InterfaceC8159c {
        @Override // com.aliexpress.service.app.BaseApplication.InterfaceC8159c
        /* renamed from: a */
        public void mo29112a(Application application) {
            try {
                C22922b.this.f67873l.onStop();
            } catch (Throwable th2) {
                C21415i.m68740b().m68743e(th2);
            }
        }

        @Override // com.aliexpress.service.app.BaseApplication.InterfaceC8159c
        /* renamed from: c */
        public void mo29113c(Application application) {
            try {
                C22922b.this.f67873l.onStart();
            } catch (Throwable th2) {
                C21415i.m68740b().m68743e(th2);
            }
        }

        public f() {
        }
    }

    public C22922b(Context context, InterfaceC22420a interfaceC22420a) {
        ModelCache modelCache = new ModelCache(500L);
        this.f67871j = modelCache;
        this.f67872k = new a();
        this.f67874m = new Handler(Looper.getMainLooper());
        this.f67875n = true;
        this.f67876o = 0;
        this.f67877p = new WeakHashMap();
        this.f67880s = true;
        this.f67881t = NetworkSpeed.GOOD;
        this.f67882u = new f();
        if (context == null) {
            throw new NullPointerException("context can't be null");
        }
        this.f67862a = context.getApplicationContext();
        if (this.f67869h == null) {
            this.f67869h = AEImageUrlStrategy.m29994p();
        }
        this.f67869h.m30006L(this.f67880s);
        this.f67870i = new C23346c.a(interfaceC22420a, this.f67869h, modelCache);
        ComponentCallbacks2C8299c.m31203c(context).m31221l().m31199r(C23347d.class, InputStream.class, this.f67870i);
        InterfaceC8425b interfaceC8425bMo31760a = new C8428e().mo31760a(context, this.f67872k);
        this.f67873l = interfaceC8425bMo31760a;
        interfaceC8425bMo31760a.onStart();
        m72650t();
    }

    /* renamed from: A */
    public final void m72638A(boolean z11) {
        if (this.f67875n == z11) {
            return;
        }
        this.f67875n = z11;
        if (z11) {
            return;
        }
        try {
            this.f67864c = true;
            m72649L();
            AbstractC8190i.m30863a("Painter.GlideImageLoaderEngine", "doSetImagePauseLoadNoConnection:" + Boolean.valueOf(z11), new Object[0]);
        } catch (Throwable th2) {
            AbstractC8190i.m30864b("Painter.GlideImageLoaderEngine", "doSetImagePauseLoadNoConnection", th2, new Object[0]);
        }
    }

    /* renamed from: B */
    public final C8307i m72639B(Context context, String str, RequestParams requestParams) {
        if (context == null) {
            context = this.f67862a;
        }
        if (requestParams == null) {
            requestParams = RequestParams.m17213m();
        }
        if (!TextUtils.isEmpty(str) && requestParams.m17220G()) {
            return m72643F(context).mo31316j().mo31294S0(Uri.fromFile(new File(str)));
        }
        if (TextUtils.isEmpty(str) || str.startsWith("/") || (!TextUtils.isEmpty(str) && str.startsWith("android.resource://"))) {
            return m72643F(context).mo31316j().mo31298W0(str);
        }
        if (!TextUtils.isEmpty(str) && str.startsWith("data:image")) {
            return m72643F(context).mo31316j().mo31298W0(str);
        }
        ComponentCallbacks2C8308j componentCallbacks2C8308jM72643F = m72643F(context);
        requestParams.m17240a("Pragma", "akamai-x-cache-on");
        return componentCallbacks2C8308jM72643F.mo31316j().mo31297V0(new C23347d(str).m73883i(requestParams.m17247d0()).m73881g(requestParams.m17237X()).m73879e(requestParams.m17226M()).m73880f(requestParams.f13959w).m73877c(requestParams.m17217D()).m73876b(requestParams.m17261n()).m73882h(requestParams.m17245c0()).m73875a(requestParams.m17272y()));
    }

    /* renamed from: C */
    public final DecodeFormat m72640C(Bitmap.Config config) {
        if (config == null || config.ordinal() < this.f67879r.ordinal()) {
            config = this.f67879r;
        }
        return config == Bitmap.Config.ARGB_8888 ? DecodeFormat.PREFER_ARGB_8888 : DecodeFormat.PREFER_RGB_565;
    }

    /* renamed from: D */
    public final C8307i m72641D(Context context, String str, RequestParams requestParams) {
        if (context == null) {
            context = this.f67862a;
        }
        if (requestParams == null) {
            requestParams = RequestParams.m17213m();
        }
        if (!TextUtils.isEmpty(str) && requestParams.m17220G()) {
            return m72643F(context).mo31325t(Uri.fromFile(new File(str)));
        }
        if (TextUtils.isEmpty(str) || str.startsWith("/") || (!TextUtils.isEmpty(str) && str.startsWith("android.resource://"))) {
            return m72643F(context).mo31328w(str);
        }
        if (!TextUtils.isEmpty(str) && str.startsWith("data:image")) {
            return m72643F(context).mo31328w(str);
        }
        ComponentCallbacks2C8308j componentCallbacks2C8308jM72643F = m72643F(context);
        requestParams.m17240a("Pragma", "akamai-x-cache-on");
        return componentCallbacks2C8308jM72643F.mo31327v(new C23347d(str).m73883i(requestParams.m17247d0()).m73881g(requestParams.m17237X()).m73879e(requestParams.m17226M()).m73877c(requestParams.m17217D()).m73880f(requestParams.f13959w).m73876b(requestParams.m17261n()).m73882h(requestParams.m17245c0()).m73875a(requestParams.m17272y()));
    }

    /* renamed from: E */
    public final Priority m72642E(RequestParams requestParams) {
        Priority priority = Priority.NORMAL;
        if (requestParams != null) {
            if (requestParams.m17229P() == RequestParams.Priority.IMMEDIATE) {
                return Priority.IMMEDIATE;
            }
            if (requestParams.m17229P() == RequestParams.Priority.HIGH) {
                return Priority.HIGH;
            }
            if (requestParams.m17229P() == RequestParams.Priority.LOW) {
                return Priority.LOW;
            }
        }
        return priority;
    }

    /* renamed from: F */
    public final ComponentCallbacks2C8308j m72643F(Context context) {
        try {
            return ComponentCallbacks2C8299c.m31211w(context);
        } catch (IllegalArgumentException | IllegalStateException unused) {
            throw new ActivityDestroyedException();
        }
    }

    /* renamed from: G */
    public boolean m72644G() {
        InterfaceC19693e.a aVar = this.f67870i.f69502a;
        if (aVar instanceof C19769x) {
            return ((C19769x) aVar).m63580J();
        }
        return false;
    }

    /* renamed from: H */
    public final ArrayList m72645H(Context context, RequestParams requestParams) {
        ArrayList arrayList = new ArrayList();
        if (requestParams.m17219F()) {
            arrayList.add(new C3624a());
        }
        if (requestParams.m17232S() && requestParams.m17223J()) {
            arrayList.add(new C3627d(context));
            arrayList.add(new C3628e());
        } else if (requestParams.m17232S()) {
            arrayList.add(new C3628e());
        }
        InterfaceC14304h interfaceC14304hMo482b = AbstractC0141a.m481a(requestParams.m17265r()).mo482b(context);
        if (interfaceC14304hMo482b != null) {
            arrayList.add(interfaceC14304hMo482b);
        }
        InterfaceC14304h interfaceC14304hMo15050b = AbstractC3324a.m15049a(requestParams.m17266s()).mo15050b(context);
        if (interfaceC14304hMo15050b != null) {
            if (interfaceC14304hMo15050b instanceof C3628e) {
                arrayList.add(C3326c.m15052c().m15053d(requestParams.m17254h()));
            } else {
                arrayList.add(interfaceC14304hMo15050b);
            }
        }
        if (requestParams.m17267t() != null) {
            Iterator it = requestParams.m17267t().iterator();
            while (it.hasNext()) {
                AbstractC0272a.m854a(it.next());
                arrayList.add(new C3626c(null));
            }
        }
        return arrayList;
    }

    /* renamed from: I */
    public final boolean m72646I(Context context) {
        if (context instanceof Activity) {
            return m72647J((Activity) context);
        }
        if (context instanceof ContextWrapper) {
            return m72646I(((ContextWrapper) context).getBaseContext());
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J */
    public final boolean m72647J(Activity activity) {
        if (activity.isDestroyed()) {
            return true;
        }
        if (activity instanceof InterfaceC22684a) {
            return ((InterfaceC22684a) activity).mo29832n();
        }
        return false;
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: a */
    public boolean mo49507a(String str, File file) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            throw new NetworkOnMainThreadException();
        }
        for (int i11 = 0; i11 < 3; i11++) {
            if (m72655y(str, file).booleanValue()) {
                return true;
            }
        }
        return false;
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: b */
    public void mo49508b(boolean z11) {
        this.f67880s = z11;
        AEImageUrlStrategy aEImageUrlStrategy = this.f67869h;
        if (aEImageUrlStrategy != null) {
            aEImageUrlStrategy.m30006L(z11);
        }
    }

    /* JADX WARN: Unreachable blocks removed: 2, instructions: 3 */
    @Override // p150d8.InterfaceC13982a
    /* renamed from: c */
    public void mo49509c(ImageView imageView, RequestParams requestParams) {
        if (imageView != null) {
            Context context = imageView.getContext();
            if (!m72646I(context)) {
                if (requestParams != null && !TextUtils.isEmpty(requestParams.m17271x())) {
                    if (!this.f67864c) {
                        m72654x(context);
                    }
                    try {
                    } catch (ActivityDestroyedException e11) {
                        e = e11;
                    }
                    try {
                        m72653w(imageView.getContext(), requestParams).m31287K0(this.f67866e.m50159a(imageView, requestParams.m17216C() ? Bitmap.class : Drawable.class, requestParams.m17264q(), this, this.f67867f));
                        return;
                    } catch (ActivityDestroyedException e12) {
                        e = e12;
                        AbstractC8190i.m30866d("Painter.GlideImageLoaderEngine", e, new Object[0]);
                        return;
                    }
                }
                try {
                    m72643F(imageView.getContext()).m31318m(imageView);
                } catch (ActivityDestroyedException e13) {
                    AbstractC8190i.m30866d("Painter.GlideImageLoaderEngine", e13, new Object[0]);
                }
                if (requestParams != null) {
                    if (requestParams.m17269v() > 0) {
                        imageView.setImageResource(requestParams.m17269v());
                    } else if (requestParams.m17268u() != null) {
                        imageView.setImageDrawable(requestParams.m17268u());
                    }
                }
            }
        }
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: d */
    public void mo49510d(NetworkSpeed networkSpeed) {
        NetworkSpeed networkSpeed2;
        if (networkSpeed == null || networkSpeed == (networkSpeed2 = this.f67881t)) {
            return;
        }
        this.f67881t = networkSpeed;
        if (this.f67871j == null || networkSpeed2 == null || networkSpeed.ordinal() <= networkSpeed2.ordinal()) {
            return;
        }
        this.f67871j.clear();
        if (Log.isLoggable("Painter", 3)) {
            networkSpeed2.name();
            this.f67881t.name();
        }
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: e */
    public void mo49511e(InterfaceC14452a interfaceC14452a) {
        this.f67863b.m73869g(interfaceC14452a);
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: f */
    public void mo49512f(ImageView imageView) {
        if (imageView == null || m72646I(imageView.getContext())) {
            return;
        }
        try {
            m72643F(imageView.getContext()).m31318m(imageView);
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: g */
    public void mo49513g(boolean z11) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m72638A(z11);
        } else {
            this.f67874m.post(new c(z11));
        }
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: h */
    public void mo49514h(boolean z11) {
        this.f67867f = z11;
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: i */
    public void mo49515i(Bitmap.Config config) {
        this.f67879r = config;
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: j */
    public void mo49516j(int i11) {
        if (Looper.getMainLooper() == Looper.myLooper()) {
            m72656z(i11);
        } else {
            this.f67874m.post(new d(i11));
        }
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: k */
    public boolean mo49517k() {
        Context context = this.f67862a;
        if (context == null) {
            return false;
        }
        AbstractC4098c.m17290d(ComponentCallbacks2C8299c.m31205j(context));
        return true;
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: l */
    public void mo49518l() {
        this.f67868g = true;
    }

    @Override // p150d8.InterfaceC13982a
    /* renamed from: m */
    public void mo49519m(boolean z11) {
        this.f67878q = z11;
        C23344a c23344a = this.f67863b;
        if (c23344a != null) {
            c23344a.m73868f(z11);
        }
    }

    @Override // p150d8.InterfaceC13982a
    public void onLowMemory() {
        if (this.f67862a != null) {
            try {
                if (Looper.getMainLooper() == Looper.myLooper()) {
                    ComponentCallbacks2C8299c.m31203c(this.f67862a).m31215b();
                } else {
                    this.f67874m.post(new b());
                }
            } catch (Throwable unused) {
            }
        }
    }

    /* renamed from: t */
    public final void m72650t() {
        if (this.f67862a.getApplicationContext() instanceof BaseApplication) {
            try {
                ((BaseApplication) this.f67862a.getApplicationContext()).m30690A(this.f67882u);
            } catch (Throwable th2) {
                C21415i.m68740b().m68743e(th2);
            }
        }
    }

    /* renamed from: u */
    public final C8307i m72651u(Context context, RequestParams requestParams) {
        String strM17271x = requestParams.m17271x();
        C8448g c8448g = new C8448g();
        C8405h c8405h = new C8405h();
        C8307i c8307iM72639B = m72639B(context, strM17271x, requestParams);
        if (requestParams.m17263p() != 0) {
            c8448g.mo31881n(requestParams.m17263p());
        } else if (requestParams.m17262o() != null) {
            c8448g.mo31883o(requestParams.m17262o());
        }
        if (requestParams.m17269v() != 0) {
            c8448g.mo31870g0(requestParams.m17269v());
        } else if (requestParams.m17268u() != null) {
            c8448g.mo31872h0(requestParams.m17268u());
        }
        C8307i c8307iMo31308z0 = c8307iM72639B.mo31308z0(this.f67863b);
        ArrayList arrayListM72645H = m72645H(context, requestParams);
        if (!arrayListM72645H.isEmpty()) {
            c8448g.mo31895u0(new C14299c(arrayListM72645H));
        }
        if (!requestParams.m17215B() || this.f67868g) {
            c8405h.m31336c();
        }
        c8448g.mo31873i0(m72642E(requestParams));
        c8448g.mo31879m(this.f67865d);
        c8307iMo31308z0.mo31301a(c8448g).mo31306e1(c8405h);
        return c8307iMo31308z0;
    }

    /* renamed from: v */
    public final C8307i m72652v(Context context, RequestParams requestParams) {
        String strM17271x = requestParams.m17271x();
        C8448g c8448g = new C8448g();
        c8448g.mo31887q(m72640C(requestParams.m17250f()));
        C18787f c18787f = new C18787f();
        C8307i c8307iM72641D = m72641D(context, strM17271x, requestParams);
        if (requestParams.m17263p() != 0) {
            c8448g.mo31881n(requestParams.m17263p());
        } else if (requestParams.m17262o() != null) {
            c8448g.mo31883o(requestParams.m17262o());
        }
        Drawable drawable = requestParams.m17269v() != 0 ? context.getDrawable(requestParams.m17269v()) : requestParams.m17268u() != null ? requestParams.m17268u() : null;
        if (drawable != null) {
            c8448g.mo31872h0(drawable);
        }
        ArrayList arrayListM72645H = m72645H(context, requestParams);
        if (!arrayListM72645H.isEmpty()) {
            c8448g = (C8448g) c8448g.mo31895u0(new C14299c(arrayListM72645H));
        }
        if (!requestParams.m17215B() || this.f67868g) {
            c18787f.m31336c();
        } else if (drawable == null || !(drawable instanceof NinePatchDrawable)) {
            if (drawable == null) {
                c18787f.m60453j();
            } else {
                c18787f.m60454l(300);
            }
        } else if (Build.VERSION.SDK_INT >= 23) {
            c18787f.m31340h(new e());
        }
        if (!TextUtils.isEmpty(requestParams.m17270w())) {
            c8448g = (C8448g) c8448g.mo31877l();
            String strM17270w = requestParams.m17270w();
            C8448g c8448g2 = new C8448g();
            C18787f c18787f2 = new C18787f();
            C8307i c8307iM72641D2 = m72641D(context, strM17270w, requestParams);
            c8448g2.mo31887q(m72640C(this.f67879r));
            if (!arrayListM72645H.isEmpty()) {
                c8448g2 = (C8448g) c8448g2.mo31895u0(new C14299c(arrayListM72645H));
            }
            c8448g2.mo31874j(AbstractC8354h.f25772c);
            if (requestParams.m17239Z() <= 0 || requestParams.m17241a0() <= 0) {
                c8448g2.mo31869f0(150, 150);
            } else {
                c8448g2.mo31869f0(requestParams.m17241a0(), requestParams.m17239Z());
            }
            if (requestParams.m17269v() != 0) {
                c8448g2.mo31870g0(requestParams.m17269v());
            } else if (requestParams.m17268u() != null) {
                c8448g2.mo31872h0(requestParams.m17268u());
            }
            c18787f.m31336c();
            c8448g2.mo31879m(this.f67865d);
            c8307iM72641D2.mo31301a(c8448g2).mo31306e1(c18787f2);
            c8307iM72641D.mo31305d1(c8307iM72641D2);
        }
        C8307i c8307iMo31308z0 = c8307iM72641D.mo31308z0(this.f67863b);
        if (!requestParams.m17220G()) {
            c8448g.mo31874j(AbstractC8354h.f25772c);
        }
        if (requestParams.m17255h0() > 0 && requestParams.m17273z() > 0) {
            c8448g.mo31869f0(requestParams.m17255h0(), requestParams.m17273z());
        }
        c8448g.mo31874j(AbstractC8354h.f25772c);
        if (requestParams.m17218E()) {
            c8448g.mo31869f0(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        if (requestParams.m17255h0() > 0 && requestParams.m17255h0() > 0) {
            c8448g.mo31869f0(requestParams.m17255h0(), requestParams.m17273z());
        }
        c8448g.mo31873i0(m72642E(requestParams));
        c8448g.mo31879m(this.f67865d);
        c8307iMo31308z0.mo31301a(c8448g);
        return c8307iMo31308z0;
    }

    /* renamed from: w */
    public final C8307i m72653w(Context context, RequestParams requestParams) {
        requestParams.m17271x();
        return !requestParams.m17216C() ? m72652v(context, requestParams) : m72651u(context, requestParams);
    }

    /* renamed from: x */
    public final void m72654x(Context context) {
        if (!NetWorkUtil.m17279e(context) || this.f67864c) {
            return;
        }
        this.f67864c = true;
        m72649L();
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* renamed from: y */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Boolean m72655y(java.lang.String r7, java.io.File r8) throws java.lang.Throwable {
        /*
            r6 = this;
            java.lang.String r0 = "Painter.GlideImageLoaderEngine"
            android.content.Context r1 = r6.f67862a
            com.alibaba.aliexpress.painter.image.request.RequestParams r2 = com.alibaba.aliexpress.painter.image.request.RequestParams.m17213m()
            com.bumptech.glide.i r1 = r6.m72641D(r1, r7, r2)
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            com.bumptech.glide.request.c r1 = r1.m31283G0(r2, r2)
            r2 = 0
            java.lang.Object r1 = r1.get()     // Catch: java.lang.Exception -> L67
            java.io.File r1 = (java.io.File) r1     // Catch: java.lang.Exception -> L67
            java.lang.String r3 = "_.webp"
            boolean r7 = r7.endsWith(r3)     // Catch: java.lang.Exception -> L67
            r3 = 1
            if (r7 == 0) goto L6a
            if (r1 == 0) goto L6a
            r7 = 0
            android.content.Context r4 = r6.f67862a     // Catch: java.lang.Throwable -> L32 java.lang.OutOfMemoryError -> L34
            java.lang.String r1 = r1.getPath()     // Catch: java.lang.Throwable -> L32 java.lang.OutOfMemoryError -> L34
            r5 = 1065353216(0x3f800000, float:1.0)
            android.graphics.Bitmap r1 = com.alibaba.aliexpress.painter.util.AbstractC4101f.m17313e(r4, r1, r2, r2, r5)     // Catch: java.lang.Throwable -> L32 java.lang.OutOfMemoryError -> L34
            goto L3d
        L32:
            r8 = move-exception
            goto L5a
        L34:
            r6.onLowMemory()     // Catch: java.lang.Throwable -> L32
            r4 = 200(0xc8, double:9.9E-322)
            java.lang.Thread.sleep(r4)     // Catch: java.lang.Throwable -> L32
            r1 = r7
        L3d:
            java.io.FileOutputStream r4 = new java.io.FileOutputStream     // Catch: java.lang.Throwable -> L32
            r4.<init>(r8)     // Catch: java.lang.Throwable -> L32
            android.graphics.Bitmap$CompressFormat r7 = android.graphics.Bitmap.CompressFormat.JPEG     // Catch: java.lang.Throwable -> L58
            r8 = 100
            r1.compress(r7, r8, r4)     // Catch: java.lang.Throwable -> L58
            r4.close()     // Catch: java.lang.Exception -> L4d
            goto L53
        L4d:
            r7 = move-exception
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L55
            com.aliexpress.service.utils.AbstractC8190i.m30866d(r0, r7, r8)     // Catch: java.lang.Exception -> L55
        L53:
            r2 = 1
            goto L71
        L55:
            r7 = move-exception
            r2 = 1
            goto L76
        L58:
            r8 = move-exception
            r7 = r4
        L5a:
            if (r7 == 0) goto L69
            r7.close()     // Catch: java.lang.Exception -> L60
            goto L69
        L60:
            r7 = move-exception
            java.lang.Object[] r1 = new java.lang.Object[r2]     // Catch: java.lang.Exception -> L67
            com.aliexpress.service.utils.AbstractC8190i.m30866d(r0, r7, r1)     // Catch: java.lang.Exception -> L67
            goto L69
        L67:
            r7 = move-exception
            goto L76
        L69:
            throw r8     // Catch: java.lang.Exception -> L67
        L6a:
            boolean r7 = com.alibaba.aliexpress.painter.util.AbstractC4098c.m17287a(r1, r8)     // Catch: java.lang.Exception -> L67
            if (r7 == 0) goto L71
            goto L53
        L71:
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)     // Catch: java.lang.Exception -> L67
            return r7
        L76:
            r7.printStackTrace()
            java.lang.Boolean r7 = java.lang.Boolean.valueOf(r2)
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: p735x7.C22922b.m72655y(java.lang.String, java.io.File):java.lang.Boolean");
    }

    /* renamed from: z */
    public final void m72656z(int i11) {
        try {
            if (this.f67876o != i11) {
                this.f67876o = i11;
                if (i11 == 0) {
                    ComponentCallbacks2C8299c.m31203c(this.f67862a).m31225s(MemoryCategory.NORMAL);
                } else if (i11 == 1) {
                    ComponentCallbacks2C8299c.m31203c(this.f67862a).m31225s(MemoryCategory.LOW);
                }
                AbstractC8190i.m30863a("Painter.GlideImageLoaderEngine", "setImageMemoryMode:" + i11, new Object[0]);
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30864b("Painter.GlideImageLoaderEngine", "setImageMemoryMode", th2, new Object[0]);
        }
    }

    /* renamed from: K */
    public void m72648K() {
    }

    /* renamed from: L */
    public void m72649L() {
    }
}
