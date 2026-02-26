package androidx.view;

import java.util.Iterator;
import java.util.Map;
import p611t0.C21657b;

/* renamed from: androidx.lifecycle.a0 */
/* loaded from: classes3.dex */
public abstract class AbstractC2137a0 extends C2141c0 {

    /* renamed from: l */
    public C21657b f7794l = new C21657b();

    /* renamed from: androidx.lifecycle.a0$a */
    public static class a implements InterfaceC2143d0 {

        /* renamed from: a */
        public final LiveData f7795a;

        /* renamed from: b */
        public final InterfaceC2143d0 f7796b;

        /* renamed from: c */
        public int f7797c = -1;

        public a(LiveData liveData, InterfaceC2143d0 interfaceC2143d0) {
            this.f7795a = liveData;
            this.f7796b = interfaceC2143d0;
        }

        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: a */
        public void mo3238a(Object obj) {
            if (this.f7797c != this.f7795a.m10275g()) {
                this.f7797c = this.f7795a.m10275g();
                this.f7796b.mo3238a(obj);
            }
        }

        /* renamed from: b */
        public void m10318b() {
            this.f7795a.m10278j(this);
        }

        /* renamed from: c */
        public void m10319c() {
            this.f7795a.mo10282n(this);
        }
    }

    @Override // androidx.view.LiveData
    /* renamed from: k */
    public void mo10279k() {
        Iterator it = this.f7794l.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).m10318b();
        }
    }

    @Override // androidx.view.LiveData
    /* renamed from: l */
    public void mo10280l() {
        Iterator it = this.f7794l.iterator();
        while (it.hasNext()) {
            ((a) ((Map.Entry) it.next()).getValue()).m10319c();
        }
    }

    /* renamed from: p */
    public void mo3272p(LiveData liveData, InterfaceC2143d0 interfaceC2143d0) {
        if (liveData == null) {
            throw new NullPointerException("source cannot be null");
        }
        a aVar = new a(liveData, interfaceC2143d0);
        a aVar2 = (a) this.f7794l.mo69400l(liveData, aVar);
        if (aVar2 != null && aVar2.f7796b != interfaceC2143d0) {
            throw new IllegalArgumentException("This source was already added with the different observer");
        }
        if (aVar2 == null && m10276h()) {
            aVar.m10318b();
        }
    }

    /* renamed from: q */
    public void m10317q(LiveData liveData) {
        a aVar = (a) this.f7794l.mo69401o(liveData);
        if (aVar != null) {
            aVar.m10319c();
        }
    }
}
