package com.bumptech.glide;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import androidx.annotation.GuardedBy;
import com.bumptech.glide.load.engine.AbstractC8354h;
import com.bumptech.glide.manager.C8439p;
import com.bumptech.glide.manager.C8441r;
import com.bumptech.glide.manager.InterfaceC8425b;
import com.bumptech.glide.manager.InterfaceC8426c;
import com.bumptech.glide.manager.InterfaceC8433j;
import com.bumptech.glide.manager.InterfaceC8434k;
import com.bumptech.glide.manager.InterfaceC8438o;
import com.bumptech.glide.request.C8448g;
import com.bumptech.glide.request.InterfaceC8445d;
import com.bumptech.glide.request.InterfaceC8447f;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import mv.C19244c;
import p533qv.AbstractC20529d;
import p533qv.InterfaceC20534i;
import p591rv.InterfaceC21305d;
import tv.AbstractC21946l;

/* renamed from: com.bumptech.glide.j */
/* loaded from: classes.dex */
public class ComponentCallbacks2C8308j implements ComponentCallbacks2, InterfaceC8434k {

    /* renamed from: k */
    public static final C8448g f25579k = (C8448g) C8448g.m31917A0(Bitmap.class).mo31860Y();

    /* renamed from: l */
    public static final C8448g f25580l = (C8448g) C8448g.m31917A0(C19244c.class).mo31860Y();

    /* renamed from: m */
    public static final C8448g f25581m = (C8448g) ((C8448g) C8448g.m31918B0(AbstractC8354h.f25772c).mo31873i0(Priority.LOW)).mo31890r0(true);

    /* renamed from: a */
    public final ComponentCallbacks2C8299c f25582a;

    /* renamed from: b */
    public final Context f25583b;

    /* renamed from: c */
    public final InterfaceC8433j f25584c;

    /* renamed from: d */
    public final C8439p f25585d;
    private final CopyOnWriteArrayList<InterfaceC8447f> defaultRequestListeners;

    /* renamed from: e */
    public final InterfaceC8438o f25586e;

    /* renamed from: f */
    public final Runnable f25587f;

    /* renamed from: g */
    public final InterfaceC8425b f25588g;

    /* renamed from: h */
    public C8448g f25589h;

    /* renamed from: i */
    public boolean f25590i;

    /* renamed from: j */
    public boolean f25591j;

    @GuardedBy
    private final C8441r targetTracker;

    /* renamed from: com.bumptech.glide.j$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ComponentCallbacks2C8308j componentCallbacks2C8308j = ComponentCallbacks2C8308j.this;
            componentCallbacks2C8308j.f25584c.mo31759c(componentCallbacks2C8308j);
        }
    }

    /* renamed from: com.bumptech.glide.j$c */
    public class c implements InterfaceC8425b.a {

        /* renamed from: a */
        public final C8439p f25593a;

        public c(C8439p c8439p) {
            this.f25593a = c8439p;
        }

        @Override // com.bumptech.glide.manager.InterfaceC8425b.a
        /* renamed from: a */
        public void mo31334a(boolean z11) {
            if (z11) {
                synchronized (ComponentCallbacks2C8308j.this) {
                    this.f25593a.m31784e();
                }
            }
        }
    }

    public ComponentCallbacks2C8308j(ComponentCallbacks2C8299c componentCallbacks2C8299c, InterfaceC8433j interfaceC8433j, InterfaceC8438o interfaceC8438o, Context context) {
        this(componentCallbacks2C8299c, interfaceC8433j, interfaceC8438o, new C8439p(), componentCallbacks2C8299c.m31218g(), context);
    }

    /* renamed from: A */
    public synchronized void m31309A() {
        this.f25585d.m31785f();
    }

    /* renamed from: B */
    public synchronized void mo31310B(C8448g c8448g) {
        this.f25589h = (C8448g) ((C8448g) c8448g.clone()).mo31864c();
    }

    /* renamed from: C */
    public synchronized void m31311C(InterfaceC20534i interfaceC20534i, InterfaceC8445d interfaceC8445d) {
        this.targetTracker.m31802j(interfaceC20534i);
        this.f25585d.m31786g(interfaceC8445d);
    }

    /* renamed from: D */
    public synchronized boolean m31312D(InterfaceC20534i interfaceC20534i) {
        InterfaceC8445d interfaceC8445dMo31909a = interfaceC20534i.mo31909a();
        if (interfaceC8445dMo31909a == null) {
            return true;
        }
        if (!this.f25585d.m31780a(interfaceC8445dMo31909a)) {
            return false;
        }
        this.targetTracker.m31803l(interfaceC20534i);
        interfaceC20534i.mo31911g(null);
        return true;
    }

    /* renamed from: E */
    public final void m31313E(InterfaceC20534i interfaceC20534i) {
        boolean zM31312D = m31312D(interfaceC20534i);
        InterfaceC8445d interfaceC8445dMo31909a = interfaceC20534i.mo31909a();
        if (zM31312D || this.f25582a.m31224r(interfaceC20534i) || interfaceC8445dMo31909a == null) {
            return;
        }
        interfaceC20534i.mo31911g(null);
        interfaceC8445dMo31909a.clear();
    }

    /* renamed from: b */
    public ComponentCallbacks2C8308j mo31314b(InterfaceC8447f interfaceC8447f) {
        this.defaultRequestListeners.add(interfaceC8447f);
        return this;
    }

    /* renamed from: c */
    public C8307i mo31315c(Class cls) {
        return new C8307i(this.f25582a, this, cls, this.f25583b);
    }

    /* renamed from: j */
    public C8307i mo31316j() {
        return mo31315c(Bitmap.class).mo31301a(f25579k);
    }

    /* renamed from: l */
    public C8307i mo31317l() {
        return mo31315c(Drawable.class);
    }

    /* renamed from: m */
    public void m31318m(View view) {
        m31319n(new b(view));
    }

    /* renamed from: n */
    public void m31319n(InterfaceC20534i interfaceC20534i) {
        if (interfaceC20534i == null) {
            return;
        }
        m31313E(interfaceC20534i);
    }

    /* renamed from: o */
    public final synchronized void m31320o() {
        try {
            Iterator it = this.targetTracker.m31801c().iterator();
            while (it.hasNext()) {
                m31319n((InterfaceC20534i) it.next());
            }
            this.targetTracker.m31800b();
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public synchronized void onDestroy() {
        this.targetTracker.onDestroy();
        m31320o();
        this.f25585d.m31781b();
        this.f25584c.mo31758a(this);
        this.f25584c.mo31758a(this.f25588g);
        AbstractC21946l.m70078x(this.f25587f);
        this.f25582a.m31227v(this);
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public synchronized void onStart() {
        m31309A();
        this.targetTracker.onStart();
    }

    @Override // com.bumptech.glide.manager.InterfaceC8434k
    public synchronized void onStop() {
        try {
            this.targetTracker.onStop();
            if (this.f25591j) {
                m31320o();
            } else {
                m31331z();
            }
        } catch (Throwable th2) {
            throw th2;
        }
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        if (i11 == 60 && this.f25590i) {
            m31330y();
        }
    }

    /* renamed from: p */
    public List m31321p() {
        return this.defaultRequestListeners;
    }

    /* renamed from: q */
    public synchronized C8448g m31322q() {
        return this.f25589h;
    }

    /* renamed from: r */
    public AbstractC8309k m31323r(Class cls) {
        return this.f25582a.m31220i().m31239e(cls);
    }

    /* renamed from: s */
    public C8307i mo31324s(Bitmap bitmap) {
        return mo31317l().mo31293R0(bitmap);
    }

    /* renamed from: t */
    public C8307i mo31325t(Uri uri) {
        return mo31317l().mo31294S0(uri);
    }

    public synchronized String toString() {
        return super.toString() + "{tracker=" + this.f25585d + ", treeNode=" + this.f25586e + "}";
    }

    /* renamed from: u */
    public C8307i mo31326u(File file) {
        return mo31317l().mo31295T0(file);
    }

    /* renamed from: v */
    public C8307i mo31327v(Object obj) {
        return mo31317l().mo31297V0(obj);
    }

    /* renamed from: w */
    public C8307i mo31328w(String str) {
        return mo31317l().mo31298W0(str);
    }

    /* renamed from: x */
    public synchronized void m31329x() {
        this.f25585d.m31782c();
    }

    /* renamed from: y */
    public synchronized void m31330y() {
        m31329x();
        Iterator it = this.f25586e.mo31764a().iterator();
        while (it.hasNext()) {
            ((ComponentCallbacks2C8308j) it.next()).m31329x();
        }
    }

    /* renamed from: z */
    public synchronized void m31331z() {
        this.f25585d.m31783d();
    }

    public ComponentCallbacks2C8308j(ComponentCallbacks2C8299c componentCallbacks2C8299c, InterfaceC8433j interfaceC8433j, InterfaceC8438o interfaceC8438o, C8439p c8439p, InterfaceC8426c interfaceC8426c, Context context) {
        this.targetTracker = new C8441r();
        a aVar = new a();
        this.f25587f = aVar;
        this.f25582a = componentCallbacks2C8299c;
        this.f25584c = interfaceC8433j;
        this.f25586e = interfaceC8438o;
        this.f25585d = c8439p;
        this.f25583b = context;
        InterfaceC8425b interfaceC8425bMo31760a = interfaceC8426c.mo31760a(context.getApplicationContext(), new c(c8439p));
        this.f25588g = interfaceC8425bMo31760a;
        componentCallbacks2C8299c.m31223q(this);
        if (AbstractC21946l.m70073s()) {
            AbstractC21946l.m70077w(aVar);
        } else {
            interfaceC8433j.mo31759c(this);
        }
        interfaceC8433j.mo31759c(interfaceC8425bMo31760a);
        this.defaultRequestListeners = new CopyOnWriteArrayList<>(componentCallbacks2C8299c.m31220i().m31237c());
        mo31310B(componentCallbacks2C8299c.m31220i().m31238d());
    }

    /* renamed from: com.bumptech.glide.j$b */
    public static class b extends AbstractC20529d {
        public b(View view) {
            super(view);
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: i */
        public void mo31332i(Drawable drawable) {
        }

        @Override // p533qv.AbstractC20529d
        /* renamed from: l */
        public void mo31333l(Drawable drawable) {
        }

        @Override // p533qv.InterfaceC20534i
        /* renamed from: f */
        public void mo28297f(Object obj, InterfaceC21305d interfaceC21305d) {
        }
    }
}
