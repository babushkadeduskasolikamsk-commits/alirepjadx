package androidx.camera.camera2.internal;

import android.hardware.camera2.CameraDevice;
import androidx.camera.camera2.internal.C0781d3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Executor;

/* renamed from: androidx.camera.camera2.internal.d3 */
/* loaded from: classes3.dex */
public class C0781d3 {

    /* renamed from: a */
    public final Executor f2839a;

    /* renamed from: b */
    public final Object f2840b = new Object();

    /* renamed from: c */
    public final Set f2841c = new LinkedHashSet();

    /* renamed from: d */
    public final Set f2842d = new LinkedHashSet();

    /* renamed from: e */
    public final Set f2843e = new LinkedHashSet();

    /* renamed from: f */
    public final CameraDevice.StateCallback f2844f = new a();

    /* renamed from: androidx.camera.camera2.internal.d3$a */
    public class a extends CameraDevice.StateCallback {
        public a() {
        }

        /* renamed from: a */
        public static /* synthetic */ void m3030a(LinkedHashSet linkedHashSet, int i11) {
            Iterator it = linkedHashSet.iterator();
            while (it.hasNext()) {
                ((InterfaceC0810h4) it.next()).mo3166f(i11);
            }
        }

        /* renamed from: c */
        public final void m3032c() {
            List listM3024f;
            synchronized (C0781d3.this.f2840b) {
                listM3024f = C0781d3.this.m3024f();
                C0781d3.this.f2843e.clear();
                C0781d3.this.f2841c.clear();
                C0781d3.this.f2842d.clear();
            }
            Iterator it = listM3024f.iterator();
            while (it.hasNext()) {
                ((InterfaceC0810h4) it.next()).mo3165e();
            }
        }

        /* renamed from: d */
        public final void m3033d(final int i11) {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C0781d3.this.f2840b) {
                linkedHashSet.addAll(C0781d3.this.f2843e);
                linkedHashSet.addAll(C0781d3.this.f2841c);
            }
            C0781d3.this.f2839a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.c3
                @Override // java.lang.Runnable
                public final void run() {
                    C0781d3.a.m3030a(linkedHashSet, i11);
                }
            });
        }

        /* renamed from: e */
        public final void m3034e() {
            final LinkedHashSet linkedHashSet = new LinkedHashSet();
            synchronized (C0781d3.this.f2840b) {
                linkedHashSet.addAll(C0781d3.this.f2843e);
                linkedHashSet.addAll(C0781d3.this.f2841c);
            }
            C0781d3.this.f2839a.execute(new Runnable() { // from class: androidx.camera.camera2.internal.b3
                @Override // java.lang.Runnable
                public final void run() {
                    C0781d3.m3019b(linkedHashSet);
                }
            });
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onClosed(CameraDevice cameraDevice) {
            m3034e();
            m3032c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onDisconnected(CameraDevice cameraDevice) {
            m3034e();
            m3032c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onError(CameraDevice cameraDevice, int i11) {
            m3034e();
            m3033d(i11);
            m3032c();
        }

        @Override // android.hardware.camera2.CameraDevice.StateCallback
        public void onOpened(CameraDevice cameraDevice) {
        }
    }

    public C0781d3(Executor executor) {
        this.f2839a = executor;
    }

    /* renamed from: b */
    public static void m3019b(Set set) {
        Iterator it = set.iterator();
        while (it.hasNext()) {
            InterfaceC0810h4 interfaceC0810h4 = (InterfaceC0810h4) it.next();
            interfaceC0810h4.mo3163c().mo3179q(interfaceC0810h4);
        }
    }

    /* renamed from: a */
    public final void m3020a(InterfaceC0810h4 interfaceC0810h4) {
        InterfaceC0810h4 interfaceC0810h42;
        Iterator it = m3024f().iterator();
        while (it.hasNext() && (interfaceC0810h42 = (InterfaceC0810h4) it.next()) != interfaceC0810h4) {
            interfaceC0810h42.mo3165e();
        }
    }

    /* renamed from: c */
    public CameraDevice.StateCallback m3021c() {
        return this.f2844f;
    }

    /* renamed from: d */
    public List m3022d() {
        ArrayList arrayList;
        synchronized (this.f2840b) {
            arrayList = new ArrayList(this.f2841c);
        }
        return arrayList;
    }

    /* renamed from: e */
    public List m3023e() {
        ArrayList arrayList;
        synchronized (this.f2840b) {
            arrayList = new ArrayList(this.f2843e);
        }
        return arrayList;
    }

    /* renamed from: f */
    public List m3024f() {
        ArrayList arrayList;
        synchronized (this.f2840b) {
            arrayList = new ArrayList();
            arrayList.addAll(m3022d());
            arrayList.addAll(m3023e());
        }
        return arrayList;
    }

    /* renamed from: g */
    public void m3025g(InterfaceC0810h4 interfaceC0810h4) {
        synchronized (this.f2840b) {
            this.f2841c.remove(interfaceC0810h4);
            this.f2842d.remove(interfaceC0810h4);
        }
    }

    /* renamed from: h */
    public void m3026h(InterfaceC0810h4 interfaceC0810h4) {
        synchronized (this.f2840b) {
            this.f2842d.add(interfaceC0810h4);
        }
    }

    /* renamed from: i */
    public void m3027i(InterfaceC0810h4 interfaceC0810h4) {
        m3020a(interfaceC0810h4);
        synchronized (this.f2840b) {
            this.f2843e.remove(interfaceC0810h4);
        }
    }

    /* renamed from: j */
    public void m3028j(InterfaceC0810h4 interfaceC0810h4) {
        synchronized (this.f2840b) {
            this.f2841c.add(interfaceC0810h4);
            this.f2843e.remove(interfaceC0810h4);
        }
        m3020a(interfaceC0810h4);
    }

    /* renamed from: k */
    public void m3029k(InterfaceC0810h4 interfaceC0810h4) {
        synchronized (this.f2840b) {
            this.f2843e.add(interfaceC0810h4);
        }
    }
}
