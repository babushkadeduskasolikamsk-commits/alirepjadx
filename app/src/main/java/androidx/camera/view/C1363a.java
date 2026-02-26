package androidx.camera.view;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.CameraInfo;
import androidx.camera.core.impl.AbstractC1059n;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.InterfaceC1071q;
import androidx.camera.core.impl.InterfaceC1124w1;
import androidx.camera.core.impl.utils.executor.AbstractC1101a;
import androidx.camera.view.C1363a;
import androidx.camera.view.PreviewView;
import androidx.concurrent.futures.CallbackToFutureAdapter;
import androidx.view.C2141c0;
import com.google.common.util.concurrent.InterfaceFutureC11769o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p254h1.AbstractC15002n;
import p254h1.C14992d;
import p254h1.InterfaceC14989a;
import p254h1.InterfaceC14991c;
import p632u0.InterfaceC21967a;

/* renamed from: androidx.camera.view.a */
/* loaded from: classes3.dex */
public final class C1363a implements InterfaceC1124w1.a {

    /* renamed from: a */
    public final InterfaceC1012b0 f4693a;

    /* renamed from: b */
    public final C2141c0 f4694b;

    /* renamed from: c */
    public PreviewView.StreamState f4695c;

    /* renamed from: d */
    public final AbstractC1365c f4696d;

    /* renamed from: e */
    public InterfaceFutureC11769o f4697e;

    /* renamed from: f */
    public boolean f4698f = false;

    /* renamed from: androidx.camera.view.a$a */
    public class a implements InterfaceC14991c {

        /* renamed from: a */
        public final /* synthetic */ List f4699a;

        /* renamed from: b */
        public final /* synthetic */ CameraInfo f4700b;

        public a(List list, CameraInfo cameraInfo) {
            this.f4699a = list;
            this.f4700b = cameraInfo;
        }

        @Override // p254h1.InterfaceC14991c
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Void r22) {
            C1363a.this.f4697e = null;
        }

        @Override // p254h1.InterfaceC14991c
        public void onFailure(Throwable th2) {
            C1363a.this.f4697e = null;
            if (this.f4699a.isEmpty()) {
                return;
            }
            Iterator it = this.f4699a.iterator();
            while (it.hasNext()) {
                ((InterfaceC1012b0) this.f4700b).mo3254i((AbstractC1059n) it.next());
            }
            this.f4699a.clear();
        }
    }

    /* renamed from: androidx.camera.view.a$b */
    public class b extends AbstractC1059n {

        /* renamed from: a */
        public final /* synthetic */ CallbackToFutureAdapter.C1421a f4702a;

        /* renamed from: b */
        public final /* synthetic */ CameraInfo f4703b;

        public b(CallbackToFutureAdapter.C1421a c1421a, CameraInfo cameraInfo) {
            this.f4702a = c1421a;
            this.f4703b = cameraInfo;
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
            this.f4702a.m5632c(null);
            ((InterfaceC1012b0) this.f4703b).mo3254i(this);
        }
    }

    public C1363a(InterfaceC1012b0 interfaceC1012b0, C2141c0 c2141c0, AbstractC1365c abstractC1365c) {
        this.f4693a = interfaceC1012b0;
        this.f4694b = c2141c0;
        this.f4696d = abstractC1365c;
        synchronized (this) {
            this.f4695c = (PreviewView.StreamState) c2141c0.mo3271f();
        }
    }

    /* renamed from: b */
    public static /* synthetic */ Object m5359b(C1363a c1363a, CameraInfo cameraInfo, List list, CallbackToFutureAdapter.C1421a c1421a) {
        c1363a.getClass();
        b bVar = c1363a.new b(c1421a, cameraInfo);
        list.add(bVar);
        ((InterfaceC1012b0) cameraInfo).mo3249d(AbstractC1101a.m4330a(), bVar);
        return "waitForCaptureResult";
    }

    /* renamed from: d */
    public static /* synthetic */ Void m5361d(C1363a c1363a, Void r12) {
        c1363a.getClass();
        c1363a.m5366i(PreviewView.StreamState.STREAMING);
        return null;
    }

    /* renamed from: e */
    public final void m5362e() {
        InterfaceFutureC11769o interfaceFutureC11769o = this.f4697e;
        if (interfaceFutureC11769o != null) {
            interfaceFutureC11769o.cancel(false);
            this.f4697e = null;
        }
    }

    /* renamed from: f */
    public void m5363f() {
        m5362e();
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1.a
    /* renamed from: g, reason: merged with bridge method [inline-methods] */
    public void mo4082a(CameraInternal.State state) {
        if (state == CameraInternal.State.CLOSING || state == CameraInternal.State.CLOSED || state == CameraInternal.State.RELEASING || state == CameraInternal.State.RELEASED) {
            m5366i(PreviewView.StreamState.IDLE);
            if (this.f4698f) {
                this.f4698f = false;
                m5362e();
                return;
            }
            return;
        }
        if ((state == CameraInternal.State.OPENING || state == CameraInternal.State.OPEN || state == CameraInternal.State.PENDING_OPEN) && !this.f4698f) {
            m5365h(this.f4693a);
            this.f4698f = true;
        }
    }

    /* renamed from: h */
    public final void m5365h(CameraInfo cameraInfo) {
        m5366i(PreviewView.StreamState.IDLE);
        ArrayList arrayList = new ArrayList();
        C14992d c14992dM52403e = C14992d.m52400a(m5367j(cameraInfo, arrayList)).m52404f(new InterfaceC14989a() { // from class: b2.m
            @Override // p254h1.InterfaceC14989a
            public final InterfaceFutureC11769o apply(Object obj) {
                return this.f11667a.f4696d.mo5396i();
            }
        }, AbstractC1101a.m4330a()).m52403e(new InterfaceC21967a() { // from class: b2.n
            @Override // p632u0.InterfaceC21967a
            public final Object apply(Object obj) {
                return C1363a.m5361d(this.f11668a, (Void) obj);
            }
        }, AbstractC1101a.m4330a());
        this.f4697e = c14992dM52403e;
        AbstractC15002n.m52414j(c14992dM52403e, new a(arrayList, cameraInfo), AbstractC1101a.m4330a());
    }

    /* renamed from: i */
    public void m5366i(PreviewView.StreamState streamState) {
        synchronized (this) {
            try {
                if (this.f4695c.equals(streamState)) {
                    return;
                }
                this.f4695c = streamState;
                AbstractC0967c1.m3806a("StreamStateObserver", "Update Preview stream state to " + streamState);
                this.f4694b.mo10281m(streamState);
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: j */
    public final InterfaceFutureC11769o m5367j(final CameraInfo cameraInfo, final List list) {
        return CallbackToFutureAdapter.m5629a(new CallbackToFutureAdapter.InterfaceC1422b() { // from class: b2.o
            @Override // androidx.concurrent.futures.CallbackToFutureAdapter.InterfaceC1422b
            /* renamed from: a */
            public final Object mo2729a(CallbackToFutureAdapter.C1421a c1421a) {
                return C1363a.m5359b(this.f11669a, cameraInfo, list, c1421a);
            }
        });
    }

    @Override // androidx.camera.core.impl.InterfaceC1124w1.a
    public void onError(Throwable th2) {
        m5363f();
        m5366i(PreviewView.StreamState.IDLE);
    }
}
