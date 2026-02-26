package androidx.camera.core.impl;

import androidx.camera.core.AbstractC0967c1;
import androidx.camera.core.impl.C1133y2;
import androidx.camera.core.impl.SessionConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* renamed from: androidx.camera.core.impl.y2 */
/* loaded from: classes3.dex */
public final class C1133y2 {

    /* renamed from: a */
    public final String f3942a;

    /* renamed from: b */
    public final Map f3943b = new LinkedHashMap();

    /* renamed from: androidx.camera.core.impl.y2$a */
    public interface a {
        /* renamed from: a */
        boolean mo4278a(b bVar);
    }

    /* renamed from: androidx.camera.core.impl.y2$b */
    public static final class b {

        /* renamed from: a */
        public final SessionConfig f3944a;

        /* renamed from: b */
        public final InterfaceC1010a3 f3945b;

        /* renamed from: c */
        public final AbstractC1070p2 f3946c;

        /* renamed from: d */
        public final List f3947d;

        /* renamed from: e */
        public boolean f3948e = false;

        /* renamed from: f */
        public boolean f3949f = false;

        public b(SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) {
            this.f3944a = sessionConfig;
            this.f3945b = interfaceC1010a3;
            this.f3946c = abstractC1070p2;
            this.f3947d = list;
        }

        /* renamed from: a */
        public boolean m4471a() {
            return this.f3949f;
        }

        /* renamed from: b */
        public boolean m4472b() {
            return this.f3948e;
        }

        /* renamed from: c */
        public List m4473c() {
            return this.f3947d;
        }

        /* renamed from: d */
        public SessionConfig m4474d() {
            return this.f3944a;
        }

        /* renamed from: e */
        public AbstractC1070p2 m4475e() {
            return this.f3946c;
        }

        /* renamed from: f */
        public InterfaceC1010a3 m4476f() {
            return this.f3945b;
        }

        /* renamed from: g */
        public void m4477g(boolean z11) {
            this.f3949f = z11;
        }

        /* renamed from: h */
        public void m4478h(boolean z11) {
            this.f3948e = z11;
        }

        public String toString() {
            return "UseCaseAttachInfo{mSessionConfig=" + this.f3944a + ", mUseCaseConfig=" + this.f3945b + ", mStreamSpec=" + this.f3946c + ", mCaptureTypes=" + this.f3947d + ", mAttached=" + this.f3948e + ", mActive=" + this.f3949f + '}';
        }
    }

    public C1133y2(String str) {
        this.f3942a = str;
    }

    /* renamed from: a */
    public static /* synthetic */ boolean m4450a(b bVar) {
        return bVar.m4471a() && bVar.m4472b();
    }

    /* renamed from: e */
    public SessionConfig.C1003g m4454e() {
        SessionConfig.C1003g c1003g = new SessionConfig.C1003g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3943b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (bVar.m4471a() && bVar.m4472b()) {
                String str = (String) entry.getKey();
                c1003g.m4021b(bVar.m4474d());
                arrayList.add(str);
            }
        }
        AbstractC0967c1.m3806a("UseCaseAttachState", "Active and attached use case: " + arrayList + " for camera: " + this.f3942a);
        return c1003g;
    }

    /* renamed from: f */
    public Collection m4455f() {
        return Collections.unmodifiableCollection(m4461l(new a() { // from class: androidx.camera.core.impl.w2
            @Override // androidx.camera.core.impl.C1133y2.a
            /* renamed from: a */
            public final boolean mo4278a(C1133y2.b bVar) {
                return C1133y2.m4450a(bVar);
            }
        }));
    }

    /* renamed from: g */
    public SessionConfig.C1003g m4456g() {
        SessionConfig.C1003g c1003g = new SessionConfig.C1003g();
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3943b.entrySet()) {
            b bVar = (b) entry.getValue();
            if (bVar.m4472b()) {
                c1003g.m4021b(bVar.m4474d());
                arrayList.add((String) entry.getKey());
            }
        }
        AbstractC0967c1.m3806a("UseCaseAttachState", "All use case: " + arrayList + " for camera: " + this.f3942a);
        return c1003g;
    }

    /* renamed from: h */
    public Collection m4457h() {
        return Collections.unmodifiableCollection(m4461l(new a() { // from class: androidx.camera.core.impl.u2
            @Override // androidx.camera.core.impl.C1133y2.a
            /* renamed from: a */
            public final boolean mo4278a(C1133y2.b bVar) {
                return bVar.m4472b();
            }
        }));
    }

    /* renamed from: i */
    public Collection m4458i() {
        return Collections.unmodifiableCollection(m4462m(new a() { // from class: androidx.camera.core.impl.v2
            @Override // androidx.camera.core.impl.C1133y2.a
            /* renamed from: a */
            public final boolean mo4278a(C1133y2.b bVar) {
                return bVar.m4472b();
            }
        }));
    }

    /* renamed from: j */
    public Collection m4459j() {
        return Collections.unmodifiableCollection(m4463n(new a() { // from class: androidx.camera.core.impl.x2
            @Override // androidx.camera.core.impl.C1133y2.a
            /* renamed from: a */
            public final boolean mo4278a(C1133y2.b bVar) {
                return bVar.m4472b();
            }
        }));
    }

    /* renamed from: k */
    public final b m4460k(String str, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) {
        b bVar = (b) this.f3943b.get(str);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(sessionConfig, interfaceC1010a3, abstractC1070p2, list);
        this.f3943b.put(str, bVar2);
        return bVar2;
    }

    /* renamed from: l */
    public final Collection m4461l(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3943b.entrySet()) {
            if (aVar == null || aVar.mo4278a((b) entry.getValue())) {
                arrayList.add(((b) entry.getValue()).m4474d());
            }
        }
        return arrayList;
    }

    /* renamed from: m */
    public final Collection m4462m(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3943b.entrySet()) {
            if (aVar == null || aVar.mo4278a((b) entry.getValue())) {
                arrayList.add(((b) entry.getValue()).m4476f());
            }
        }
        return arrayList;
    }

    /* renamed from: n */
    public final Collection m4463n(a aVar) {
        ArrayList arrayList = new ArrayList();
        for (Map.Entry entry : this.f3943b.entrySet()) {
            if (aVar == null || aVar.mo4278a((b) entry.getValue())) {
                arrayList.add((b) entry.getValue());
            }
        }
        return arrayList;
    }

    /* renamed from: o */
    public boolean m4464o(String str) {
        if (this.f3943b.containsKey(str)) {
            return ((b) this.f3943b.get(str)).m4472b();
        }
        return false;
    }

    /* renamed from: p */
    public void m4465p(String str) {
        this.f3943b.remove(str);
    }

    /* renamed from: q */
    public void m4466q(String str, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) {
        m4460k(str, sessionConfig, interfaceC1010a3, abstractC1070p2, list).m4477g(true);
    }

    /* renamed from: r */
    public void m4467r(String str, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) {
        m4460k(str, sessionConfig, interfaceC1010a3, abstractC1070p2, list).m4478h(true);
        m4470u(str, sessionConfig, interfaceC1010a3, abstractC1070p2, list);
    }

    /* renamed from: s */
    public void m4468s(String str) {
        if (this.f3943b.containsKey(str)) {
            b bVar = (b) this.f3943b.get(str);
            bVar.m4478h(false);
            if (bVar.m4471a()) {
                return;
            }
            this.f3943b.remove(str);
        }
    }

    /* renamed from: t */
    public void m4469t(String str) {
        if (this.f3943b.containsKey(str)) {
            b bVar = (b) this.f3943b.get(str);
            bVar.m4477g(false);
            if (bVar.m4472b()) {
                return;
            }
            this.f3943b.remove(str);
        }
    }

    /* renamed from: u */
    public void m4470u(String str, SessionConfig sessionConfig, InterfaceC1010a3 interfaceC1010a3, AbstractC1070p2 abstractC1070p2, List list) {
        if (this.f3943b.containsKey(str)) {
            b bVar = new b(sessionConfig, interfaceC1010a3, abstractC1070p2, list);
            b bVar2 = (b) this.f3943b.get(str);
            bVar.m4478h(bVar2.m4472b());
            bVar.m4477g(bVar2.m4471a());
            this.f3943b.put(str, bVar);
        }
    }
}
