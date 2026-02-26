package p509q6;

import android.view.animation.Interpolator;
import com.airbnb.lottie.AbstractC3973d;
import java.util.ArrayList;
import java.util.List;
import p699w6.C22679a;
import p699w6.C22681c;

/* renamed from: q6.a */
/* loaded from: classes3.dex */
public abstract class AbstractC20371a {

    /* renamed from: c */
    public final d f59973c;

    /* renamed from: e */
    public C22681c f59975e;

    /* renamed from: a */
    public final List f59971a = new ArrayList(1);

    /* renamed from: b */
    public boolean f59972b = false;

    /* renamed from: d */
    public float f59974d = 0.0f;

    /* renamed from: f */
    public Object f59976f = null;

    /* renamed from: g */
    public float f59977g = -1.0f;

    /* renamed from: h */
    public float f59978h = -1.0f;

    /* renamed from: q6.a$b */
    public interface b {
        void onValueChanged();
    }

    /* renamed from: q6.a$c */
    public static final class c implements d {
        public c() {
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: a */
        public boolean mo65228a(float f11) {
            throw new IllegalStateException("not implemented");
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: b */
        public C22679a mo65229b() {
            throw new IllegalStateException("not implemented");
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: c */
        public boolean mo65230c(float f11) {
            return false;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: d */
        public float mo65231d() {
            return 0.0f;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: e */
        public float mo65232e() {
            return 1.0f;
        }

        @Override // p509q6.AbstractC20371a.d
        public boolean isEmpty() {
            return true;
        }
    }

    /* renamed from: q6.a$d */
    public interface d {
        /* renamed from: a */
        boolean mo65228a(float f11);

        /* renamed from: b */
        C22679a mo65229b();

        /* renamed from: c */
        boolean mo65230c(float f11);

        /* renamed from: d */
        float mo65231d();

        /* renamed from: e */
        float mo65232e();

        boolean isEmpty();
    }

    /* renamed from: q6.a$e */
    public static final class e implements d {

        /* renamed from: a */
        public final List f59979a;

        /* renamed from: c */
        public C22679a f59981c = null;

        /* renamed from: d */
        public float f59982d = -1.0f;

        /* renamed from: b */
        public C22679a f59980b = m65233f(0.0f);

        public e(List list) {
            this.f59979a = list;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: a */
        public boolean mo65228a(float f11) {
            C22679a c22679a = this.f59981c;
            C22679a c22679a2 = this.f59980b;
            if (c22679a == c22679a2 && this.f59982d == f11) {
                return true;
            }
            this.f59981c = c22679a2;
            this.f59982d = f11;
            return false;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: b */
        public C22679a mo65229b() {
            return this.f59980b;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: c */
        public boolean mo65230c(float f11) {
            if (this.f59980b.m72237a(f11)) {
                return !this.f59980b.m72245i();
            }
            this.f59980b = m65233f(f11);
            return true;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: d */
        public float mo65231d() {
            return ((C22679a) this.f59979a.get(0)).m72242f();
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: e */
        public float mo65232e() {
            return ((C22679a) this.f59979a.get(r0.size() - 1)).m72239c();
        }

        /* renamed from: f */
        public final C22679a m65233f(float f11) {
            List list = this.f59979a;
            C22679a c22679a = (C22679a) list.get(list.size() - 1);
            if (f11 >= c22679a.m72242f()) {
                return c22679a;
            }
            for (int size = this.f59979a.size() - 2; size >= 1; size--) {
                C22679a c22679a2 = (C22679a) this.f59979a.get(size);
                if (this.f59980b != c22679a2 && c22679a2.m72237a(f11)) {
                    return c22679a2;
                }
            }
            return (C22679a) this.f59979a.get(0);
        }

        @Override // p509q6.AbstractC20371a.d
        public boolean isEmpty() {
            return false;
        }
    }

    /* renamed from: q6.a$f */
    public static final class f implements d {

        /* renamed from: a */
        public final C22679a f59983a;

        /* renamed from: b */
        public float f59984b = -1.0f;

        public f(List list) {
            this.f59983a = (C22679a) list.get(0);
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: a */
        public boolean mo65228a(float f11) {
            if (this.f59984b == f11) {
                return true;
            }
            this.f59984b = f11;
            return false;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: b */
        public C22679a mo65229b() {
            return this.f59983a;
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: c */
        public boolean mo65230c(float f11) {
            return !this.f59983a.m72245i();
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: d */
        public float mo65231d() {
            return this.f59983a.m72242f();
        }

        @Override // p509q6.AbstractC20371a.d
        /* renamed from: e */
        public float mo65232e() {
            return this.f59983a.m72239c();
        }

        @Override // p509q6.AbstractC20371a.d
        public boolean isEmpty() {
            return false;
        }
    }

    public AbstractC20371a(List list) {
        this.f59973c = m65211q(list);
    }

    /* renamed from: q */
    public static d m65211q(List list) {
        return list.isEmpty() ? new c() : list.size() == 1 ? new f(list) : new e(list);
    }

    /* renamed from: a */
    public void m65212a(b bVar) {
        this.f59971a.add(bVar);
    }

    /* renamed from: b */
    public C22679a m65213b() {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        C22679a c22679aMo65229b = this.f59973c.mo65229b();
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("BaseKeyframeAnimation#getCurrentKeyframe");
        }
        return c22679aMo65229b;
    }

    /* renamed from: c */
    public float mo65214c() {
        if (this.f59978h == -1.0f) {
            this.f59978h = this.f59973c.mo65232e();
        }
        return this.f59978h;
    }

    /* renamed from: d */
    public float m65215d() {
        Interpolator interpolator;
        C22679a c22679aM65213b = m65213b();
        if (c22679aM65213b == null || c22679aM65213b.m72245i() || (interpolator = c22679aM65213b.f67422d) == null) {
            return 0.0f;
        }
        return interpolator.getInterpolation(m65216e());
    }

    /* renamed from: e */
    public float m65216e() {
        if (this.f59972b) {
            return 0.0f;
        }
        C22679a c22679aM65213b = m65213b();
        if (c22679aM65213b.m72245i()) {
            return 0.0f;
        }
        return (this.f59974d - c22679aM65213b.m72242f()) / (c22679aM65213b.m72239c() - c22679aM65213b.m72242f());
    }

    /* renamed from: f */
    public float m65217f() {
        return this.f59974d;
    }

    /* renamed from: g */
    public final float m65218g() {
        if (this.f59977g == -1.0f) {
            this.f59977g = this.f59973c.mo65231d();
        }
        return this.f59977g;
    }

    /* renamed from: h */
    public Object mo65219h() {
        float fM65216e = m65216e();
        if (this.f59975e == null && this.f59973c.mo65228a(fM65216e) && !mo65227p()) {
            return this.f59976f;
        }
        C22679a c22679aM65213b = m65213b();
        Interpolator interpolator = c22679aM65213b.f67423e;
        Object objMo65220i = (interpolator == null || c22679aM65213b.f67424f == null) ? mo65220i(c22679aM65213b, m65215d()) : mo65221j(c22679aM65213b, fM65216e, interpolator.getInterpolation(fM65216e), c22679aM65213b.f67424f.getInterpolation(fM65216e));
        this.f59976f = objMo65220i;
        return objMo65220i;
    }

    /* renamed from: i */
    public abstract Object mo65220i(C22679a c22679a, float f11);

    /* renamed from: j */
    public Object mo65221j(C22679a c22679a, float f11, float f12, float f13) {
        throw new UnsupportedOperationException("This animation does not support split dimensions!");
    }

    /* renamed from: k */
    public boolean m65222k() {
        return this.f59975e != null;
    }

    /* renamed from: l */
    public void mo65223l() {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("BaseKeyframeAnimation#notifyListeners");
        }
        for (int i11 = 0; i11 < this.f59971a.size(); i11++) {
            ((b) this.f59971a.get(i11)).onValueChanged();
        }
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16674c("BaseKeyframeAnimation#notifyListeners");
        }
    }

    /* renamed from: m */
    public void m65224m() {
        this.f59972b = true;
    }

    /* renamed from: n */
    public void mo65225n(float f11) {
        if (AbstractC3973d.m16679h()) {
            AbstractC3973d.m16673b("BaseKeyframeAnimation#setProgress");
        }
        if (this.f59973c.isEmpty()) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("BaseKeyframeAnimation#setProgress");
                return;
            }
            return;
        }
        if (f11 < m65218g()) {
            f11 = m65218g();
        } else if (f11 > mo65214c()) {
            f11 = mo65214c();
        }
        if (f11 == this.f59974d) {
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("BaseKeyframeAnimation#setProgress");
            }
        } else {
            this.f59974d = f11;
            if (this.f59973c.mo65230c(f11)) {
                mo65223l();
            }
            if (AbstractC3973d.m16679h()) {
                AbstractC3973d.m16674c("BaseKeyframeAnimation#setProgress");
            }
        }
    }

    /* renamed from: o */
    public void m65226o(C22681c c22681c) {
        C22681c c22681c2 = this.f59975e;
        if (c22681c2 != null) {
            c22681c2.m72255c(null);
        }
        this.f59975e = c22681c;
        if (c22681c != null) {
            c22681c.m72255c(this);
        }
    }

    /* renamed from: p */
    public boolean mo65227p() {
        return false;
    }
}
