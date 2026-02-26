package p506q3;

import android.os.Bundle;
import android.os.Looper;
import androidx.collection.C1392h0;
import androidx.core.util.AbstractC1608c;
import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2171r0;
import androidx.view.C2141c0;
import androidx.view.C2169q0;
import androidx.view.C2177u0;
import androidx.view.InterfaceC2143d0;
import androidx.view.InterfaceC2178v;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.reflect.Modifier;
import p315j$.util.Objects;
import p483p3.AbstractC20042a;
import p506q3.AbstractC20352a;
import p542r3.AbstractC20649c;

/* renamed from: q3.b */
/* loaded from: classes.dex */
public class C20353b extends AbstractC20352a {

    /* renamed from: c */
    public static boolean f59927c = false;

    /* renamed from: a */
    public final InterfaceC2178v f59928a;

    /* renamed from: b */
    public final c f59929b;

    /* renamed from: q3.b$a */
    /* loaded from: classes3.dex */
    public static class a extends C2141c0 implements AbstractC20649c.b {

        /* renamed from: l */
        public final int f59930l;

        /* renamed from: m */
        public final Bundle f59931m;

        /* renamed from: n */
        public final AbstractC20649c f59932n;

        /* renamed from: o */
        public InterfaceC2178v f59933o;

        /* renamed from: p */
        public b f59934p;

        /* renamed from: q */
        public AbstractC20649c f59935q;

        public a(int i11, Bundle bundle, AbstractC20649c abstractC20649c, AbstractC20649c abstractC20649c2) {
            this.f59930l = i11;
            this.f59931m = bundle;
            this.f59932n = abstractC20649c;
            this.f59935q = abstractC20649c2;
            abstractC20649c.m66082t(i11, this);
        }

        @Override // p542r3.AbstractC20649c.b
        /* renamed from: a */
        public void mo65151a(AbstractC20649c abstractC20649c, Object obj) {
            if (C20353b.f59927c) {
                toString();
            }
            if (Looper.myLooper() == Looper.getMainLooper()) {
                mo10283o(obj);
            } else {
                boolean z11 = C20353b.f59927c;
                mo10281m(obj);
            }
        }

        @Override // androidx.view.LiveData
        /* renamed from: k */
        public void mo10279k() {
            if (C20353b.f59927c) {
                toString();
            }
            this.f59932n.m66085w();
        }

        @Override // androidx.view.LiveData
        /* renamed from: l */
        public void mo10280l() {
            if (C20353b.f59927c) {
                toString();
            }
            this.f59932n.m66086x();
        }

        @Override // androidx.view.LiveData
        /* renamed from: n */
        public void mo10282n(InterfaceC2143d0 interfaceC2143d0) {
            super.mo10282n(interfaceC2143d0);
            this.f59933o = null;
            this.f59934p = null;
        }

        @Override // androidx.view.C2141c0, androidx.view.LiveData
        /* renamed from: o */
        public void mo10283o(Object obj) {
            super.mo10283o(obj);
            AbstractC20649c abstractC20649c = this.f59935q;
            if (abstractC20649c != null) {
                abstractC20649c.m66083u();
                this.f59935q = null;
            }
        }

        /* renamed from: p */
        public AbstractC20649c m65152p(boolean z11) {
            if (C20353b.f59927c) {
                toString();
            }
            this.f59932n.m66071b();
            this.f59932n.m66070a();
            b bVar = this.f59934p;
            if (bVar != null) {
                mo10282n(bVar);
                if (z11) {
                    bVar.m65159d();
                }
            }
            this.f59932n.m66088z(this);
            if ((bVar == null || bVar.m65158c()) && !z11) {
                return this.f59932n;
            }
            this.f59932n.m66083u();
            return this.f59935q;
        }

        /* renamed from: q */
        public void m65153q(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            printWriter.print(str);
            printWriter.print("mId=");
            printWriter.print(this.f59930l);
            printWriter.print(" mArgs=");
            printWriter.println(this.f59931m);
            printWriter.print(str);
            printWriter.print("mLoader=");
            printWriter.println(this.f59932n);
            this.f59932n.mo66059g(str + "  ", fileDescriptor, printWriter, strArr);
            if (this.f59934p != null) {
                printWriter.print(str);
                printWriter.print("mCallbacks=");
                printWriter.println(this.f59934p);
                this.f59934p.m65157b(str + "  ", printWriter);
            }
            printWriter.print(str);
            printWriter.print("mData=");
            printWriter.println(m65154r().m66073d(mo3271f()));
            printWriter.print(str);
            printWriter.print("mStarted=");
            printWriter.println(m10276h());
        }

        /* renamed from: r */
        public AbstractC20649c m65154r() {
            return this.f59932n;
        }

        /* renamed from: s */
        public void m65155s() {
            InterfaceC2178v interfaceC2178v = this.f59933o;
            b bVar = this.f59934p;
            if (interfaceC2178v == null || bVar == null) {
                return;
            }
            super.mo10282n(bVar);
            m10277i(interfaceC2178v, bVar);
        }

        /* renamed from: t */
        public AbstractC20649c m65156t(InterfaceC2178v interfaceC2178v, AbstractC20352a.a aVar) {
            b bVar = new b(this.f59932n, aVar);
            m10277i(interfaceC2178v, bVar);
            InterfaceC2143d0 interfaceC2143d0 = this.f59934p;
            if (interfaceC2143d0 != null) {
                mo10282n(interfaceC2143d0);
            }
            this.f59933o = interfaceC2178v;
            this.f59934p = bVar;
            return this.f59932n;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder(64);
            sb2.append("LoaderInfo{");
            sb2.append(Integer.toHexString(System.identityHashCode(this)));
            sb2.append(" #");
            sb2.append(this.f59930l);
            sb2.append(" : ");
            AbstractC1608c.m7150a(this.f59932n, sb2);
            sb2.append("}}");
            return sb2.toString();
        }
    }

    /* renamed from: q3.b$b */
    /* loaded from: classes3.dex */
    public static class b implements InterfaceC2143d0 {

        /* renamed from: a */
        public final AbstractC20649c f59936a;

        /* renamed from: b */
        public final AbstractC20352a.a f59937b;

        /* renamed from: c */
        public boolean f59938c = false;

        public b(AbstractC20649c abstractC20649c, AbstractC20352a.a aVar) {
            this.f59936a = abstractC20649c;
            this.f59937b = aVar;
        }

        @Override // androidx.view.InterfaceC2143d0
        /* renamed from: a */
        public void mo3238a(Object obj) {
            if (C20353b.f59927c) {
                Objects.toString(this.f59936a);
                this.f59936a.m66073d(obj);
            }
            this.f59937b.mo62485a(this.f59936a, obj);
            this.f59938c = true;
        }

        /* renamed from: b */
        public void m65157b(String str, PrintWriter printWriter) {
            printWriter.print(str);
            printWriter.print("mDeliveredData=");
            printWriter.println(this.f59938c);
        }

        /* renamed from: c */
        public boolean m65158c() {
            return this.f59938c;
        }

        /* renamed from: d */
        public void m65159d() {
            if (this.f59938c) {
                if (C20353b.f59927c) {
                    Objects.toString(this.f59936a);
                }
                this.f59937b.mo62487c(this.f59936a);
            }
        }

        public String toString() {
            return this.f59937b.toString();
        }
    }

    /* renamed from: q3.b$c */
    public static class c extends AbstractC2165o0 {

        /* renamed from: f */
        public static final C2169q0.b f59939f = new a();

        /* renamed from: d */
        public C1392h0 f59940d = new C1392h0();

        /* renamed from: e */
        public boolean f59941e = false;

        /* renamed from: q3.b$c$a */
        public static class a implements C2169q0.b {
            @Override // androidx.view.C2169q0.b
            public /* synthetic */ AbstractC2165o0 create(Class cls, AbstractC20042a abstractC20042a) {
                return AbstractC2171r0.m10417b(this, cls, abstractC20042a);
            }

            @Override // androidx.view.C2169q0.b
            public AbstractC2165o0 create(Class cls) {
                return new c();
            }
        }

        /* renamed from: T */
        public static c m65160T(C2177u0 c2177u0) {
            return (c) new C2169q0(c2177u0, f59939f).m10405a(c.class);
        }

        @Override // androidx.view.AbstractC2165o0
        /* renamed from: P */
        public void mo9939P() {
            super.mo9939P();
            int iM5538p = this.f59940d.m5538p();
            for (int i11 = 0; i11 < iM5538p; i11++) {
                ((a) this.f59940d.m5539q(i11)).m65152p(true);
            }
            this.f59940d.m5528c();
        }

        /* renamed from: R */
        public void m65161R(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
            if (this.f59940d.m5538p() > 0) {
                printWriter.print(str);
                printWriter.println("Loaders:");
                String str2 = str + "    ";
                for (int i11 = 0; i11 < this.f59940d.m5538p(); i11++) {
                    a aVar = (a) this.f59940d.m5539q(i11);
                    printWriter.print(str);
                    printWriter.print("  #");
                    printWriter.print(this.f59940d.m5534l(i11));
                    printWriter.print(": ");
                    printWriter.println(aVar.toString());
                    aVar.m65153q(str2, fileDescriptor, printWriter, strArr);
                }
            }
        }

        /* renamed from: S */
        public void m65162S() {
            this.f59941e = false;
        }

        /* renamed from: U */
        public a m65163U(int i11) {
            return (a) this.f59940d.m5530e(i11);
        }

        /* renamed from: V */
        public boolean m65164V() {
            return this.f59941e;
        }

        /* renamed from: W */
        public void m65165W() {
            int iM5538p = this.f59940d.m5538p();
            for (int i11 = 0; i11 < iM5538p; i11++) {
                ((a) this.f59940d.m5539q(i11)).m65155s();
            }
        }

        /* renamed from: X */
        public void m65166X(int i11, a aVar) {
            this.f59940d.m5535m(i11, aVar);
        }

        /* renamed from: Y */
        public void m65167Y() {
            this.f59941e = true;
        }
    }

    public C20353b(InterfaceC2178v interfaceC2178v, C2177u0 c2177u0) {
        this.f59928a = interfaceC2178v;
        this.f59929b = c.m65160T(c2177u0);
    }

    @Override // p506q3.AbstractC20352a
    /* renamed from: a */
    public void mo65145a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
        this.f59929b.m65161R(str, fileDescriptor, printWriter, strArr);
    }

    @Override // p506q3.AbstractC20352a
    /* renamed from: c */
    public AbstractC20649c mo65146c(int i11) {
        if (this.f59929b.m65164V()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        a aVarM65163U = this.f59929b.m65163U(i11);
        if (aVarM65163U != null) {
            return aVarM65163U.m65154r();
        }
        return null;
    }

    @Override // p506q3.AbstractC20352a
    /* renamed from: d */
    public AbstractC20649c mo65147d(int i11, Bundle bundle, AbstractC20352a.a aVar) {
        if (this.f59929b.m65164V()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("initLoader must be called on the main thread");
        }
        a aVarM65163U = this.f59929b.m65163U(i11);
        if (f59927c) {
            toString();
            Objects.toString(bundle);
        }
        if (aVarM65163U == null) {
            return m65150g(i11, bundle, aVar, null);
        }
        if (f59927c) {
            aVarM65163U.toString();
        }
        return aVarM65163U.m65156t(this.f59928a, aVar);
    }

    @Override // p506q3.AbstractC20352a
    /* renamed from: e */
    public void mo65148e() {
        this.f59929b.m65165W();
    }

    @Override // p506q3.AbstractC20352a
    /* renamed from: f */
    public AbstractC20649c mo65149f(int i11, Bundle bundle, AbstractC20352a.a aVar) {
        if (this.f59929b.m65164V()) {
            throw new IllegalStateException("Called while creating a loader");
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            throw new IllegalStateException("restartLoader must be called on the main thread");
        }
        if (f59927c) {
            toString();
            Objects.toString(bundle);
        }
        a aVarM65163U = this.f59929b.m65163U(i11);
        return m65150g(i11, bundle, aVar, aVarM65163U != null ? aVarM65163U.m65152p(false) : null);
    }

    /* renamed from: g */
    public final AbstractC20649c m65150g(int i11, Bundle bundle, AbstractC20352a.a aVar, AbstractC20649c abstractC20649c) {
        try {
            this.f59929b.m65167Y();
            AbstractC20649c abstractC20649cMo62486b = aVar.mo62486b(i11, bundle);
            if (abstractC20649cMo62486b == null) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be null");
            }
            if (abstractC20649cMo62486b.getClass().isMemberClass() && !Modifier.isStatic(abstractC20649cMo62486b.getClass().getModifiers())) {
                throw new IllegalArgumentException("Object returned from onCreateLoader must not be a non-static inner member class: " + abstractC20649cMo62486b);
            }
            a aVar2 = new a(i11, bundle, abstractC20649cMo62486b, abstractC20649c);
            if (f59927c) {
                aVar2.toString();
            }
            this.f59929b.m65166X(i11, aVar2);
            this.f59929b.m65162S();
            return aVar2.m65156t(this.f59928a, aVar);
        } catch (Throwable th2) {
            this.f59929b.m65162S();
            throw th2;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("LoaderManager{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        sb2.append(" in ");
        AbstractC1608c.m7150a(this.f59928a, sb2);
        sb2.append("}}");
        return sb2.toString();
    }
}
