package coil.util;

import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.res.Configuration;
import coil.RealImageLoader;
import coil.network.AbstractC3787d;
import coil.network.C3785b;
import coil.network.InterfaceC3786c;
import java.lang.ref.WeakReference;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: coil.util.t */
/* loaded from: classes3.dex */
public final class ComponentCallbacks2C3836t implements ComponentCallbacks2, InterfaceC3786c.a {

    /* renamed from: f */
    public static final a f13133f = new a(null);

    /* renamed from: a */
    public final Context f13134a;

    /* renamed from: b */
    public final WeakReference f13135b;

    /* renamed from: c */
    public final InterfaceC3786c f13136c;

    /* renamed from: d */
    public volatile boolean f13137d;

    /* renamed from: e */
    public final AtomicBoolean f13138e;

    /* renamed from: coil.util.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public ComponentCallbacks2C3836t(RealImageLoader realImageLoader, Context context, boolean z11) {
        InterfaceC3786c c3785b;
        this.f13134a = context;
        this.f13135b = new WeakReference(realImageLoader);
        if (z11) {
            realImageLoader.m16070h();
            c3785b = AbstractC3787d.m16340a(context, this, null);
        } else {
            c3785b = new C3785b();
        }
        this.f13136c = c3785b;
        this.f13137d = c3785b.mo16338a();
        this.f13138e = new AtomicBoolean(false);
        context.registerComponentCallbacks(this);
    }

    @Override // coil.network.InterfaceC3786c.a
    /* renamed from: a */
    public void mo16339a(boolean z11) {
        Unit unit;
        RealImageLoader realImageLoader = (RealImageLoader) this.f13135b.get();
        if (realImageLoader != null) {
            realImageLoader.m16070h();
            this.f13137d = z11;
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            m16572c();
        }
    }

    /* renamed from: b */
    public final boolean m16571b() {
        return this.f13137d;
    }

    /* renamed from: c */
    public final void m16572c() {
        if (this.f13138e.getAndSet(true)) {
            return;
        }
        this.f13134a.unregisterComponentCallbacks(this);
        this.f13136c.shutdown();
    }

    @Override // android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        if (((RealImageLoader) this.f13135b.get()) == null) {
            m16572c();
            Unit unit = Unit.INSTANCE;
        }
    }

    @Override // android.content.ComponentCallbacks
    public void onLowMemory() {
        onTrimMemory(80);
    }

    @Override // android.content.ComponentCallbacks2
    public void onTrimMemory(int i11) {
        Unit unit;
        RealImageLoader realImageLoader = (RealImageLoader) this.f13135b.get();
        if (realImageLoader != null) {
            realImageLoader.m16070h();
            realImageLoader.m16074l(i11);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            m16572c();
        }
    }
}
