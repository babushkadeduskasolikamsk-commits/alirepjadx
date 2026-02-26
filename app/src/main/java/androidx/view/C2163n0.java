package androidx.view;

import android.os.Handler;
import androidx.view.Lifecycle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: androidx.lifecycle.n0 */
/* loaded from: classes3.dex */
public class C2163n0 {

    /* renamed from: a */
    public final C2182x f7847a;

    /* renamed from: b */
    public final Handler f7848b;

    /* renamed from: c */
    public a f7849c;

    /* renamed from: androidx.lifecycle.n0$a */
    public static final class a implements Runnable {

        /* renamed from: a */
        public final C2182x f7850a;

        /* renamed from: b */
        public final Lifecycle.Event f7851b;

        /* renamed from: c */
        public boolean f7852c;

        public a(C2182x registry, Lifecycle.Event event) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(event, "event");
            this.f7850a = registry;
            this.f7851b = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f7852c) {
                return;
            }
            this.f7850a.m10431i(this.f7851b);
            this.f7852c = true;
        }
    }

    public C2163n0(InterfaceC2178v provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f7847a = new C2182x(provider);
        this.f7848b = new Handler();
    }

    /* renamed from: a */
    public Lifecycle m10391a() {
        return this.f7847a;
    }

    /* renamed from: b */
    public void m10392b() {
        m10396f(Lifecycle.Event.ON_START);
    }

    /* renamed from: c */
    public void m10393c() {
        m10396f(Lifecycle.Event.ON_CREATE);
    }

    /* renamed from: d */
    public void m10394d() {
        m10396f(Lifecycle.Event.ON_STOP);
        m10396f(Lifecycle.Event.ON_DESTROY);
    }

    /* renamed from: e */
    public void m10395e() {
        m10396f(Lifecycle.Event.ON_START);
    }

    /* renamed from: f */
    public final void m10396f(Lifecycle.Event event) {
        a aVar = this.f7849c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.f7847a, event);
        this.f7849c = aVar2;
        Handler handler = this.f7848b;
        Intrinsics.checkNotNull(aVar2);
        handler.postAtFrontOfQueue(aVar2);
    }
}
