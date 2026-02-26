package p048c2;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt;

/* renamed from: c2.a */
/* loaded from: classes3.dex */
public final class C3569a {

    /* renamed from: x */
    public static final a f12225x = new a(null);

    /* renamed from: a */
    public final Context f12226a;

    /* renamed from: b */
    public final int f12227b;

    /* renamed from: c */
    public final int f12228c;

    /* renamed from: d */
    public final b f12229d;

    /* renamed from: e */
    public int f12230e;

    /* renamed from: f */
    public int f12231f;

    /* renamed from: g */
    public boolean f12232g;

    /* renamed from: h */
    public boolean f12233h;

    /* renamed from: i */
    public float f12234i;

    /* renamed from: j */
    public float f12235j;

    /* renamed from: k */
    public float f12236k;

    /* renamed from: l */
    public float f12237l;

    /* renamed from: m */
    public float f12238m;

    /* renamed from: n */
    public float f12239n;

    /* renamed from: o */
    public long f12240o;

    /* renamed from: p */
    public boolean f12241p;

    /* renamed from: q */
    public float f12242q;

    /* renamed from: r */
    public long f12243r;

    /* renamed from: s */
    public float f12244s;

    /* renamed from: t */
    public float f12245t;

    /* renamed from: u */
    public int f12246u;

    /* renamed from: v */
    public GestureDetector f12247v;

    /* renamed from: w */
    public boolean f12248w;

    /* renamed from: c2.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: c2.a$b */
    public interface b {
        /* renamed from: a */
        boolean mo14908a(c cVar);
    }

    /* renamed from: c2.a$c */
    public static abstract class c {

        /* renamed from: a */
        public final long f12249a;

        /* renamed from: b */
        public final int f12250b;

        /* renamed from: c */
        public final int f12251c;

        /* renamed from: c2.a$c$a */
        public static final class a extends c {
            public a(long j11, int i11, int i12) {
                super(j11, i11, i12, null);
            }
        }

        /* renamed from: c2.a$c$b */
        public static final class b extends c {

            /* renamed from: d */
            public final float f12252d;

            public b(long j11, int i11, int i12, float f11) {
                super(j11, i11, i12, null);
                this.f12252d = f11;
            }
        }

        /* renamed from: c2.a$c$c, reason: collision with other inner class name */
        public static final class C23528c extends c {

            /* renamed from: d */
            public final float f12253d;

            public C23528c(long j11, int i11, int i12, float f11) {
                super(j11, i11, i12, null);
                this.f12253d = f11;
            }

            /* renamed from: a */
            public final float m15532a() {
                return this.f12253d;
            }
        }

        public /* synthetic */ c(long j11, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
            this(j11, i11, i12);
        }

        public c(long j11, int i11, int i12) {
            this.f12249a = j11;
            this.f12250b = i11;
            this.f12251c = i12;
        }
    }

    /* renamed from: c2.a$d */
    public static final class d extends GestureDetector.SimpleOnGestureListener {
        public d() {
        }

        @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnDoubleTapListener
        public boolean onDoubleTap(MotionEvent e11) {
            Intrinsics.checkNotNullParameter(e11, "e");
            C3569a.this.f12244s = e11.getX();
            C3569a.this.f12245t = e11.getY();
            C3569a.this.f12246u = 1;
            return true;
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C3569a(Context context, b listener) {
        this(context, 0, 0, listener, 6, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
    }

    /* renamed from: d */
    public final float m15529d() {
        if (!m15530e()) {
            float f11 = this.f12235j;
            if (f11 > 0.0f) {
                return this.f12234i / f11;
            }
            return 1.0f;
        }
        boolean z11 = this.f12248w;
        boolean z12 = (z11 && this.f12234i < this.f12235j) || (!z11 && this.f12234i > this.f12235j);
        float fAbs = Math.abs(1 - (this.f12234i / this.f12235j)) * 0.5f;
        if (this.f12235j <= this.f12227b) {
            return 1.0f;
        }
        return z12 ? fAbs + 1.0f : 1.0f - fAbs;
    }

    /* renamed from: e */
    public final boolean m15530e() {
        return this.f12246u != 0;
    }

    /* renamed from: f */
    public final boolean m15531f(MotionEvent event) {
        boolean z11;
        float f11;
        float f12;
        Intrinsics.checkNotNullParameter(event, "event");
        this.f12240o = event.getEventTime();
        int actionMasked = event.getActionMasked();
        if (this.f12232g) {
            this.f12247v.onTouchEvent(event);
        }
        int pointerCount = event.getPointerCount();
        boolean z12 = (event.getButtonState() & 32) != 0;
        boolean z13 = this.f12246u == 2 && !z12;
        boolean z14 = actionMasked == 1 || actionMasked == 3 || z13;
        float fAbs = 0.0f;
        if (actionMasked == 0 || z14) {
            if (this.f12241p) {
                z11 = true;
                this.f12229d.mo14908a(new c.b(this.f12240o, this.f12230e, this.f12231f, m15529d()));
                this.f12241p = false;
                this.f12242q = 0.0f;
                this.f12246u = 0;
            } else {
                z11 = true;
                if (m15530e() && z14) {
                    this.f12241p = false;
                    this.f12242q = 0.0f;
                    this.f12246u = 0;
                }
            }
            if (z14) {
                return z11;
            }
        } else {
            z11 = true;
        }
        if (!this.f12241p && this.f12233h && !m15530e() && !z14 && z12) {
            this.f12244s = event.getX();
            this.f12245t = event.getY();
            this.f12246u = 2;
            this.f12242q = 0.0f;
        }
        boolean z15 = actionMasked == 0 || actionMasked == 6 || actionMasked == 5 || z13;
        boolean z16 = actionMasked == 6;
        int actionIndex = z16 ? event.getActionIndex() : -1;
        int i11 = z16 ? pointerCount - 1 : pointerCount;
        if (m15530e()) {
            f12 = this.f12244s;
            f11 = this.f12245t;
            this.f12248w = event.getY() < f11;
        } else {
            float x11 = 0.0f;
            float y11 = 0.0f;
            for (int i12 = 0; i12 < pointerCount; i12++) {
                if (actionIndex != i12) {
                    x11 += event.getX(i12);
                    y11 += event.getY(i12);
                }
            }
            float f13 = i11;
            float f14 = x11 / f13;
            f11 = y11 / f13;
            f12 = f14;
        }
        float fAbs2 = 0.0f;
        for (int i13 = 0; i13 < pointerCount; i13++) {
            if (actionIndex != i13) {
                fAbs += Math.abs(event.getX(i13) - f12);
                fAbs2 += Math.abs(event.getY(i13) - f11);
            }
        }
        float f15 = i11;
        float f16 = fAbs / f15;
        float f17 = fAbs2 / f15;
        float f18 = 2;
        float f19 = f16 * f18;
        float f21 = f17 * f18;
        float fHypot = m15530e() ? f21 : (float) Math.hypot(f19, f21);
        boolean z17 = this.f12241p;
        this.f12230e = MathKt.roundToInt(f12);
        this.f12231f = MathKt.roundToInt(f11);
        if (!m15530e() && this.f12241p && (fHypot < this.f12228c || z15)) {
            this.f12229d.mo14908a(new c.b(this.f12240o, this.f12230e, this.f12231f, m15529d()));
            this.f12241p = false;
            this.f12242q = fHypot;
        }
        if (z15) {
            this.f12236k = f19;
            this.f12238m = f19;
            this.f12237l = f21;
            this.f12239n = f21;
            this.f12234i = fHypot;
            this.f12235j = fHypot;
            this.f12242q = fHypot;
        }
        int i14 = m15530e() ? this.f12227b : this.f12228c;
        if (!this.f12241p && fHypot >= i14 && (z17 || Math.abs(fHypot - this.f12242q) > this.f12227b)) {
            this.f12236k = f19;
            this.f12238m = f19;
            this.f12237l = f21;
            this.f12239n = f21;
            this.f12234i = fHypot;
            this.f12235j = fHypot;
            long j11 = this.f12240o;
            this.f12243r = j11;
            this.f12241p = this.f12229d.mo14908a(new c.a(j11, this.f12230e, this.f12231f));
        }
        if (actionMasked == 2) {
            this.f12236k = f19;
            this.f12237l = f21;
            this.f12234i = fHypot;
            if (this.f12241p ? this.f12229d.mo14908a(new c.C23528c(this.f12240o, this.f12230e, this.f12231f, m15529d())) : true) {
                this.f12238m = this.f12236k;
                this.f12239n = this.f12237l;
                this.f12235j = this.f12234i;
                this.f12243r = this.f12240o;
            }
        }
        return z11;
    }

    public C3569a(Context context, int i11, int i12, b listener) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.f12226a = context;
        this.f12227b = i11;
        this.f12228c = i12;
        this.f12229d = listener;
        this.f12232g = true;
        this.f12233h = true;
        this.f12247v = new GestureDetector(context, new d());
    }

    public /* synthetic */ C3569a(Context context, int i11, int i12, b bVar, int i13, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i13 & 2) != 0 ? ViewConfiguration.get(context).getScaledTouchSlop() * 2 : i11, (i13 & 4) != 0 ? 0 : i12, bVar);
    }
}
