package p287i3;

import android.os.Looper;
import android.support.v4.media.AbstractC0272a;
import android.util.AndroidRuntimeException;
import android.view.View;
import androidx.core.view.ViewCompat;
import java.util.ArrayList;
import p287i3.C15297a;

/* renamed from: i3.b */
/* loaded from: classes3.dex */
public abstract class AbstractC15298b implements C15297a.b {

    /* renamed from: m */
    public static final p f45251m = new f("translationX");

    /* renamed from: n */
    public static final p f45252n = new g("translationY");

    /* renamed from: o */
    public static final p f45253o = new h("translationZ");

    /* renamed from: p */
    public static final p f45254p = new i("scaleX");

    /* renamed from: q */
    public static final p f45255q = new j("scaleY");

    /* renamed from: r */
    public static final p f45256r = new k("rotation");

    /* renamed from: s */
    public static final p f45257s = new l("rotationX");

    /* renamed from: t */
    public static final p f45258t = new m("rotationY");

    /* renamed from: u */
    public static final p f45259u = new n("x");

    /* renamed from: v */
    public static final p f45260v = new a("y");

    /* renamed from: w */
    public static final p f45261w = new b("z");

    /* renamed from: x */
    public static final p f45262x = new c("alpha");

    /* renamed from: y */
    public static final p f45263y = new d("scrollX");

    /* renamed from: z */
    public static final p f45264z = new e("scrollY");

    /* renamed from: d */
    public final Object f45268d;

    /* renamed from: e */
    public final AbstractC15299c f45269e;

    /* renamed from: j */
    public float f45274j;

    /* renamed from: a */
    public float f45265a = 0.0f;

    /* renamed from: b */
    public float f45266b = Float.MAX_VALUE;

    /* renamed from: c */
    public boolean f45267c = false;

    /* renamed from: f */
    public boolean f45270f = false;

    /* renamed from: g */
    public float f45271g = Float.MAX_VALUE;

    /* renamed from: h */
    public float f45272h = -Float.MAX_VALUE;

    /* renamed from: i */
    public long f45273i = 0;

    /* renamed from: k */
    public final ArrayList f45275k = new ArrayList();

    /* renamed from: l */
    public final ArrayList f45276l = new ArrayList();

    /* renamed from: i3.b$a */
    public static class a extends p {
        public a(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getY();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setY(f11);
        }
    }

    /* renamed from: i3.b$b */
    public static class b extends p {
        public b(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return ViewCompat.m7239W(view);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            ViewCompat.m7255c1(view, f11);
        }
    }

    /* renamed from: i3.b$c */
    public static class c extends p {
        public c(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getAlpha();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setAlpha(f11);
        }
    }

    /* renamed from: i3.b$d */
    public static class d extends p {
        public d(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getScrollX();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setScrollX((int) f11);
        }
    }

    /* renamed from: i3.b$e */
    public static class e extends p {
        public e(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getScrollY();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setScrollY((int) f11);
        }
    }

    /* renamed from: i3.b$f */
    public static class f extends p {
        public f(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getTranslationX();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setTranslationX(f11);
        }
    }

    /* renamed from: i3.b$g */
    public static class g extends p {
        public g(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getTranslationY();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setTranslationY(f11);
        }
    }

    /* renamed from: i3.b$h */
    public static class h extends p {
        public h(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return ViewCompat.m7231S(view);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            ViewCompat.m7249a1(view, f11);
        }
    }

    /* renamed from: i3.b$i */
    public static class i extends p {
        public i(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getScaleX();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setScaleX(f11);
        }
    }

    /* renamed from: i3.b$j */
    public static class j extends p {
        public j(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getScaleY();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setScaleY(f11);
        }
    }

    /* renamed from: i3.b$k */
    public static class k extends p {
        public k(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getRotation();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setRotation(f11);
        }
    }

    /* renamed from: i3.b$l */
    public static class l extends p {
        public l(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getRotationX();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setRotationX(f11);
        }
    }

    /* renamed from: i3.b$m */
    public static class m extends p {
        public m(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getRotationY();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setRotationY(f11);
        }
    }

    /* renamed from: i3.b$n */
    public static class n extends p {
        public n(String str) {
            super(str, null);
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public float mo15581a(View view) {
            return view.getX();
        }

        @Override // p287i3.AbstractC15299c
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public void mo15582b(View view, float f11) {
            view.setX(f11);
        }
    }

    /* renamed from: i3.b$o */
    public static class o {

        /* renamed from: a */
        public float f45277a;

        /* renamed from: b */
        public float f45278b;
    }

    /* renamed from: i3.b$p */
    public static abstract class p extends AbstractC15299c {
        public /* synthetic */ p(String str, f fVar) {
            this(str);
        }

        public p(String str) {
            super(str);
        }
    }

    public AbstractC15298b(Object obj, AbstractC15299c abstractC15299c) {
        this.f45268d = obj;
        this.f45269e = abstractC15299c;
        if (abstractC15299c == f45256r || abstractC15299c == f45257s || abstractC15299c == f45258t) {
            this.f45274j = 0.1f;
            return;
        }
        if (abstractC15299c == f45262x) {
            this.f45274j = 0.00390625f;
        } else if (abstractC15299c == f45254p || abstractC15299c == f45255q) {
            this.f45274j = 0.00390625f;
        } else {
            this.f45274j = 1.0f;
        }
    }

    /* renamed from: f */
    public static void m53219f(ArrayList arrayList) {
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (arrayList.get(size) == null) {
                arrayList.remove(size);
            }
        }
    }

    @Override // p287i3.C15297a.b
    /* renamed from: a */
    public boolean mo53217a(long j11) {
        long j12 = this.f45273i;
        if (j12 == 0) {
            this.f45273i = j11;
            m53224g(this.f45266b);
            return false;
        }
        this.f45273i = j11;
        boolean zMo53228k = mo53228k(j11 - j12);
        float fMin = Math.min(this.f45266b, this.f45271g);
        this.f45266b = fMin;
        float fMax = Math.max(fMin, this.f45272h);
        this.f45266b = fMax;
        m53224g(fMax);
        if (zMo53228k) {
            m53220b(false);
        }
        return zMo53228k;
    }

    /* renamed from: b */
    public final void m53220b(boolean z11) {
        this.f45270f = false;
        C15297a.m53209d().m53215g(this);
        this.f45273i = 0L;
        this.f45267c = false;
        for (int i11 = 0; i11 < this.f45275k.size(); i11++) {
            if (this.f45275k.get(i11) != null) {
                AbstractC0272a.m854a(this.f45275k.get(i11));
                throw null;
            }
        }
        m53219f(this.f45275k);
    }

    /* renamed from: c */
    public final float m53221c() {
        return this.f45269e.mo15581a(this.f45268d);
    }

    /* renamed from: d */
    public float m53222d() {
        return this.f45274j * 0.75f;
    }

    /* renamed from: e */
    public boolean m53223e() {
        return this.f45270f;
    }

    /* renamed from: g */
    public void m53224g(float f11) {
        this.f45269e.mo15582b(this.f45268d, f11);
        for (int i11 = 0; i11 < this.f45276l.size(); i11++) {
            if (this.f45276l.get(i11) != null) {
                AbstractC0272a.m854a(this.f45276l.get(i11));
                throw null;
            }
        }
        m53219f(this.f45276l);
    }

    /* renamed from: h */
    public AbstractC15298b m53225h(float f11) {
        this.f45266b = f11;
        this.f45267c = true;
        return this;
    }

    /* renamed from: i */
    public void mo53226i() {
        if (Looper.myLooper() != Looper.getMainLooper()) {
            throw new AndroidRuntimeException("Animations may only be started on the main thread");
        }
        if (this.f45270f) {
            return;
        }
        m53227j();
    }

    /* renamed from: j */
    public final void m53227j() {
        if (this.f45270f) {
            return;
        }
        this.f45270f = true;
        if (!this.f45267c) {
            this.f45266b = m53221c();
        }
        float f11 = this.f45266b;
        if (f11 > this.f45271g || f11 < this.f45272h) {
            throw new IllegalArgumentException("Starting value need to be in between min value and max value");
        }
        C15297a.m53209d().m53210a(this, 0L);
    }

    /* renamed from: k */
    public abstract boolean mo53228k(long j11);
}
