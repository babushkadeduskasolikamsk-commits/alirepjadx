package androidx.camera.core;

import android.graphics.Matrix;
import android.graphics.Rect;
import android.util.Size;
import androidx.camera.core.impl.AbstractC1060n0;
import androidx.camera.core.impl.AbstractC1070p2;
import androidx.camera.core.impl.C1085t1;
import androidx.camera.core.impl.CameraControlInternal;
import androidx.camera.core.impl.CameraInternal;
import androidx.camera.core.impl.Config;
import androidx.camera.core.impl.DeferrableSurface;
import androidx.camera.core.impl.ImageOutputConfig;
import androidx.camera.core.impl.InterfaceC1010a3;
import androidx.camera.core.impl.InterfaceC1012b0;
import androidx.camera.core.impl.SessionConfig;
import androidx.camera.core.impl.UseCaseConfigFactory;
import androidx.camera.core.impl.utils.AbstractC1117p;
import androidx.camera.core.resolutionselector.ResolutionSelector;
import androidx.core.util.AbstractC1614i;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p285i1.InterfaceC15248l;
import p315j$.util.Objects;
import p405m1.AbstractC19014d;
import p420n1.AbstractC19329t0;

/* loaded from: classes3.dex */
public abstract class UseCase {

    /* renamed from: d */
    public InterfaceC1010a3 f3416d;

    /* renamed from: e */
    public InterfaceC1010a3 f3417e;

    /* renamed from: f */
    public InterfaceC1010a3 f3418f;

    /* renamed from: g */
    public AbstractC1070p2 f3419g;

    /* renamed from: h */
    public InterfaceC1010a3 f3420h;

    /* renamed from: i */
    public Rect f3421i;

    /* renamed from: k */
    public CameraInternal f3423k;

    /* renamed from: l */
    public CameraInternal f3424l;

    /* renamed from: m */
    public String f3425m;

    /* renamed from: a */
    public final Set f3413a = new HashSet();

    /* renamed from: b */
    public final Object f3414b = new Object();

    /* renamed from: c */
    public State f3415c = State.INACTIVE;

    /* renamed from: j */
    public Matrix f3422j = new Matrix();

    /* renamed from: n */
    public SessionConfig f3426n = SessionConfig.m3965b();

    /* renamed from: o */
    public SessionConfig f3427o = SessionConfig.m3965b();

    public enum State {
        ACTIVE,
        INACTIVE
    }

    /* renamed from: androidx.camera.core.UseCase$a */
    public interface InterfaceC0955a {
        /* renamed from: b */
        void mo2618b(UseCase useCase);

        /* renamed from: d */
        void mo2620d(UseCase useCase);

        /* renamed from: g */
        void mo2626g(UseCase useCase);

        /* renamed from: q */
        void mo2646q(UseCase useCase);
    }

    public UseCase(InterfaceC1010a3 interfaceC1010a3) {
        this.f3417e = interfaceC1010a3;
        this.f3418f = interfaceC1010a3;
    }

    /* renamed from: A */
    public Rect m3733A() {
        return this.f3421i;
    }

    /* renamed from: B */
    public boolean m3734B(int i11) {
        Iterator it = mo3616x().iterator();
        while (it.hasNext()) {
            if (AbstractC19329t0.m62031b(i11, ((Integer) it.next()).intValue())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: C */
    public boolean m3735C(CameraInternal cameraInternal) {
        int iM3762n = m3762n();
        if (iM3762n == -1 || iM3762n == 0) {
            return false;
        }
        if (iM3762n == 1) {
            return true;
        }
        if (iM3762n == 2) {
            return cameraInternal.mo2636l();
        }
        throw new AssertionError("Unknown mirrorMode: " + iM3762n);
    }

    /* renamed from: D */
    public InterfaceC1010a3 m3736D(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3 interfaceC1010a3, InterfaceC1010a3 interfaceC1010a32) {
        C1085t1 c1085t1M4272V;
        if (interfaceC1010a32 != null) {
            c1085t1M4272V = C1085t1.m4273W(interfaceC1010a32);
            c1085t1M4272V.m4274X(InterfaceC15248l.f45165F);
        } else {
            c1085t1M4272V = C1085t1.m4272V();
        }
        if (this.f3417e.mo2767b(ImageOutputConfig.f3574j) || this.f3417e.mo2767b(ImageOutputConfig.f3578n)) {
            Config.AbstractC0993a abstractC0993a = ImageOutputConfig.f3582r;
            if (c1085t1M4272V.mo2767b(abstractC0993a)) {
                c1085t1M4272V.m4274X(abstractC0993a);
            }
        }
        InterfaceC1010a3 interfaceC1010a33 = this.f3417e;
        Config.AbstractC0993a abstractC0993a2 = ImageOutputConfig.f3582r;
        if (interfaceC1010a33.mo2767b(abstractC0993a2)) {
            Config.AbstractC0993a abstractC0993a3 = ImageOutputConfig.f3580p;
            if (c1085t1M4272V.mo2767b(abstractC0993a3) && ((ResolutionSelector) this.f3417e.mo2766a(abstractC0993a2)).m4695d() != null) {
                c1085t1M4272V.m4274X(abstractC0993a3);
            }
        }
        Iterator it = this.f3417e.mo2768c().iterator();
        while (it.hasNext()) {
            AbstractC1060n0.m4209c(c1085t1M4272V, c1085t1M4272V, this.f3417e, (Config.AbstractC0993a) it.next());
        }
        if (interfaceC1010a3 != null) {
            for (Config.AbstractC0993a abstractC0993a4 : interfaceC1010a3.mo2768c()) {
                if (!abstractC0993a4.mo3902c().equals(InterfaceC15248l.f45165F.mo3902c())) {
                    AbstractC1060n0.m4209c(c1085t1M4272V, c1085t1M4272V, interfaceC1010a3, abstractC0993a4);
                }
            }
        }
        if (c1085t1M4272V.mo2767b(ImageOutputConfig.f3578n)) {
            Config.AbstractC0993a abstractC0993a5 = ImageOutputConfig.f3574j;
            if (c1085t1M4272V.mo2767b(abstractC0993a5)) {
                c1085t1M4272V.m4274X(abstractC0993a5);
            }
        }
        Config.AbstractC0993a abstractC0993a6 = ImageOutputConfig.f3582r;
        if (c1085t1M4272V.mo2767b(abstractC0993a6) && ((ResolutionSelector) c1085t1M4272V.mo2766a(abstractC0993a6)).m4692a() != 0) {
            c1085t1M4272V.mo4265o(InterfaceC1010a3.f3626z, Boolean.TRUE);
        }
        return mo3537L(interfaceC1012b0, mo3556z(c1085t1M4272V));
    }

    /* renamed from: E */
    public final void m3737E() {
        this.f3415c = State.ACTIVE;
        m3740H();
    }

    /* renamed from: F */
    public final void m3738F() {
        this.f3415c = State.INACTIVE;
        m3740H();
    }

    /* renamed from: G */
    public final void m3739G() {
        Iterator it = this.f3413a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0955a) it.next()).mo2626g(this);
        }
    }

    /* renamed from: H */
    public final void m3740H() {
        int iOrdinal = this.f3415c.ordinal();
        if (iOrdinal == 0) {
            Iterator it = this.f3413a.iterator();
            while (it.hasNext()) {
                ((InterfaceC0955a) it.next()).mo2618b(this);
            }
        } else {
            if (iOrdinal != 1) {
                return;
            }
            Iterator it2 = this.f3413a.iterator();
            while (it2.hasNext()) {
                ((InterfaceC0955a) it2.next()).mo2646q(this);
            }
        }
    }

    /* renamed from: I */
    public final void m3741I() {
        Iterator it = this.f3413a.iterator();
        while (it.hasNext()) {
            ((InterfaceC0955a) it.next()).mo2620d(this);
        }
    }

    /* renamed from: J */
    public void mo3536J() {
    }

    /* renamed from: K */
    public void mo3599K() {
    }

    /* renamed from: L */
    public abstract InterfaceC1010a3 mo3537L(InterfaceC1012b0 interfaceC1012b0, InterfaceC1010a3.a aVar);

    /* renamed from: M */
    public void mo3742M() {
    }

    /* renamed from: N */
    public void mo3600N() {
    }

    /* renamed from: O */
    public abstract AbstractC1070p2 mo3538O(Config config);

    /* renamed from: P */
    public abstract AbstractC1070p2 mo3539P(AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22);

    /* renamed from: Q */
    public void mo3540Q() {
    }

    /* renamed from: R */
    public final void m3743R(InterfaceC0955a interfaceC0955a) {
        this.f3413a.remove(interfaceC0955a);
    }

    /* renamed from: S */
    public void m3744S(CameraEffect cameraEffect) {
        AbstractC1614i.m7162a(true);
    }

    /* renamed from: T */
    public void mo3541T(Matrix matrix) {
        this.f3422j = new Matrix(matrix);
    }

    /* renamed from: U */
    public boolean m3745U(int i11) {
        int iMo3944B = ((ImageOutputConfig) m3759j()).mo3944B(-1);
        if (iMo3944B != -1 && iMo3944B == i11) {
            return false;
        }
        InterfaceC1010a3.a aVarMo3556z = mo3556z(this.f3417e);
        AbstractC19014d.m60981a(aVarMo3556z, i11);
        this.f3417e = aVarMo3556z.mo3566e();
        CameraInternal cameraInternalM3756g = m3756g();
        if (cameraInternalM3756g == null) {
            this.f3418f = this.f3417e;
            return true;
        }
        this.f3418f = m3736D(cameraInternalM3756g.mo2634k(), this.f3416d, this.f3420h);
        return true;
    }

    /* renamed from: V */
    public void mo3542V(Rect rect) {
        this.f3421i = rect;
    }

    /* renamed from: W */
    public final void m3746W(CameraInternal cameraInternal) {
        mo3540Q();
        synchronized (this.f3414b) {
            try {
                CameraInternal cameraInternal2 = this.f3423k;
                if (cameraInternal == cameraInternal2) {
                    m3743R(cameraInternal2);
                    this.f3423k = null;
                }
                CameraInternal cameraInternal3 = this.f3424l;
                if (cameraInternal == cameraInternal3) {
                    m3743R(cameraInternal3);
                    this.f3424l = null;
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f3419g = null;
        this.f3421i = null;
        this.f3418f = this.f3417e;
        this.f3416d = null;
        this.f3420h = null;
    }

    /* renamed from: X */
    public void m3747X(List list) {
        if (list.isEmpty()) {
            return;
        }
        this.f3426n = (SessionConfig) list.get(0);
        if (list.size() > 1) {
            this.f3427o = (SessionConfig) list.get(1);
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            for (DeferrableSurface deferrableSurface : ((SessionConfig) it.next()).m3977n()) {
                if (deferrableSurface.m3912g() == null) {
                    deferrableSurface.m3920p(getClass());
                }
            }
        }
    }

    /* renamed from: Y */
    public void m3748Y(AbstractC1070p2 abstractC1070p2, AbstractC1070p2 abstractC1070p22) {
        this.f3419g = mo3539P(abstractC1070p2, abstractC1070p22);
    }

    /* renamed from: Z */
    public void m3749Z(Config config) {
        this.f3419g = mo3538O(config);
    }

    /* renamed from: a */
    public final void m3750a(InterfaceC0955a interfaceC0955a) {
        this.f3413a.add(interfaceC0955a);
    }

    /* renamed from: b */
    public final void m3751b(CameraInternal cameraInternal, CameraInternal cameraInternal2, InterfaceC1010a3 interfaceC1010a3, InterfaceC1010a3 interfaceC1010a32) {
        synchronized (this.f3414b) {
            try {
                this.f3423k = cameraInternal;
                this.f3424l = cameraInternal2;
                m3750a(cameraInternal);
                if (cameraInternal2 != null) {
                    m3750a(cameraInternal2);
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.f3416d = interfaceC1010a3;
        this.f3420h = interfaceC1010a32;
        this.f3418f = m3736D(cameraInternal.mo2634k(), this.f3416d, this.f3420h);
        mo3536J();
    }

    /* renamed from: c */
    public InterfaceC1010a3 m3752c() {
        return this.f3417e;
    }

    /* renamed from: d */
    public int m3753d() {
        return ((ImageOutputConfig) this.f3418f).mo3952q(-1);
    }

    /* renamed from: e */
    public AbstractC1070p2 m3754e() {
        return this.f3419g;
    }

    /* renamed from: f */
    public Size m3755f() {
        AbstractC1070p2 abstractC1070p2 = this.f3419g;
        if (abstractC1070p2 != null) {
            return abstractC1070p2.mo4149e();
        }
        return null;
    }

    /* renamed from: g */
    public CameraInternal m3756g() {
        CameraInternal cameraInternal;
        synchronized (this.f3414b) {
            cameraInternal = this.f3423k;
        }
        return cameraInternal;
    }

    /* renamed from: h */
    public CameraControlInternal m3757h() {
        synchronized (this.f3414b) {
            try {
                CameraInternal cameraInternal = this.f3423k;
                if (cameraInternal == null) {
                    return CameraControlInternal.f3558a;
                }
                return cameraInternal.mo2622e();
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* renamed from: i */
    public String m3758i() {
        return ((CameraInternal) AbstractC1614i.m7169h(m3756g(), "No camera attached to use case: " + this)).mo2634k().mo3248c();
    }

    /* renamed from: j */
    public InterfaceC1010a3 m3759j() {
        return this.f3418f;
    }

    /* renamed from: k */
    public abstract InterfaceC1010a3 mo3549k(boolean z11, UseCaseConfigFactory useCaseConfigFactory);

    /* renamed from: l */
    public CameraEffect m3760l() {
        return null;
    }

    /* renamed from: m */
    public int m3761m() {
        return this.f3418f.mo2770i();
    }

    /* renamed from: n */
    public int m3762n() {
        return ((ImageOutputConfig) this.f3418f).mo3948Q(-1);
    }

    /* renamed from: o */
    public String m3763o() {
        String strMo2776r = this.f3418f.mo2776r("<UnknownUseCase-" + hashCode() + ">");
        Objects.requireNonNull(strMo2776r);
        return strMo2776r;
    }

    /* renamed from: p */
    public String m3764p() {
        return this.f3425m;
    }

    /* renamed from: q */
    public int m3765q(CameraInternal cameraInternal) {
        return m3766r(cameraInternal, false);
    }

    /* renamed from: r */
    public int m3766r(CameraInternal cameraInternal, boolean z11) {
        int iMo3260o = cameraInternal.mo2634k().mo3260o(m3772y());
        return (cameraInternal.mo2642o() || !z11) ? iMo3260o : AbstractC1117p.m4426v(-iMo3260o);
    }

    /* renamed from: s */
    public CameraInternal m3767s() {
        CameraInternal cameraInternal;
        synchronized (this.f3414b) {
            cameraInternal = this.f3424l;
        }
        return cameraInternal;
    }

    /* renamed from: t */
    public String m3768t() {
        if (m3767s() == null) {
            return null;
        }
        return m3767s().mo2634k().mo3248c();
    }

    /* renamed from: u */
    public SessionConfig m3769u() {
        return this.f3427o;
    }

    /* renamed from: v */
    public Matrix m3770v() {
        return this.f3422j;
    }

    /* renamed from: w */
    public SessionConfig m3771w() {
        return this.f3426n;
    }

    /* renamed from: x */
    public Set mo3616x() {
        return Collections.EMPTY_SET;
    }

    /* renamed from: y */
    public int m3772y() {
        return ((ImageOutputConfig) this.f3418f).mo3944B(0);
    }

    /* renamed from: z */
    public abstract InterfaceC1010a3.a mo3556z(Config config);
}
