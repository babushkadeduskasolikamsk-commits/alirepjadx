package com.google.android.material.carousel;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import androidx.core.util.AbstractC1614i;
import androidx.recyclerview.widget.C2606m;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.carousel.C10841b;
import com.google.android.material.carousel.CarouselLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import k10.AbstractC17637e;
import k10.AbstractC17645m;
import l10.AbstractC18834a;
import p598s2.AbstractC21373b;
import p695w2.AbstractC22626a;
import r10.AbstractC20608e;
import r10.AbstractC20609f;
import r10.C20613j;
import r10.InterfaceC20605b;
import r10.InterfaceC20610g;

/* loaded from: classes5.dex */
public class CarouselLayoutManager extends RecyclerView.LayoutManager implements InterfaceC20605b, RecyclerView.AbstractC2580v.b {

    /* renamed from: a */
    public int f33053a;

    /* renamed from: b */
    public int f33054b;

    /* renamed from: c */
    public int f33055c;

    /* renamed from: d */
    public boolean f33056d;

    /* renamed from: e */
    public final C10838c f33057e;

    /* renamed from: f */
    public AbstractC20609f f33058f;

    /* renamed from: g */
    public C10842c f33059g;

    /* renamed from: h */
    public C10841b f33060h;

    /* renamed from: i */
    public int f33061i;

    /* renamed from: j */
    public Map f33062j;

    /* renamed from: k */
    public AbstractC20608e f33063k;

    /* renamed from: l */
    public final View.OnLayoutChangeListener f33064l;

    /* renamed from: m */
    public int f33065m;

    /* renamed from: n */
    public int f33066n;

    /* renamed from: o */
    public int f33067o;

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$a */
    public class C10836a extends C2606m {
        public C10836a(Context context) {
            super(context);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v
        /* renamed from: a */
        public PointF mo12049a(int i11) {
            return CarouselLayoutManager.this.computeScrollVectorForPosition(i11);
        }

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: t */
        public int mo12422t(View view, int i11) {
            if (CarouselLayoutManager.this.f33059g == null || !CarouselLayoutManager.this.mo38380h()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m38356K(carouselLayoutManager.getPosition(view));
        }

        @Override // androidx.recyclerview.widget.C2606m
        /* renamed from: u */
        public int mo12423u(View view, int i11) {
            if (CarouselLayoutManager.this.f33059g == null || CarouselLayoutManager.this.mo38380h()) {
                return 0;
            }
            CarouselLayoutManager carouselLayoutManager = CarouselLayoutManager.this;
            return carouselLayoutManager.m38356K(carouselLayoutManager.getPosition(view));
        }
    }

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$b */
    public static final class C10837b {

        /* renamed from: a */
        public final View f33069a;

        /* renamed from: b */
        public final float f33070b;

        /* renamed from: c */
        public final float f33071c;

        /* renamed from: d */
        public final C10839d f33072d;

        public C10837b(View view, float f11, float f12, C10839d c10839d) {
            this.f33069a = view;
            this.f33070b = f11;
            this.f33071c = f12;
            this.f33072d = c10839d;
        }
    }

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$c */
    public static class C10838c extends RecyclerView.AbstractC2570l {

        /* renamed from: a */
        public final Paint f33073a;

        /* renamed from: b */
        public List f33074b;

        public C10838c() {
            Paint paint = new Paint();
            this.f33073a = paint;
            this.f33074b = Collections.unmodifiableList(new ArrayList());
            paint.setStrokeWidth(5.0f);
            paint.setColor(-65281);
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
        /* renamed from: i */
        public void mo11983i(Canvas canvas, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
            super.mo11983i(canvas, recyclerView, c2581w);
            this.f33073a.setStrokeWidth(recyclerView.getResources().getDimension(AbstractC17637e.f50925C));
            for (C10841b.c cVar : this.f33074b) {
                this.f33073a.setColor(AbstractC21373b.m68578c(-65281, -16776961, cVar.f33097c));
                if (((CarouselLayoutManager) recyclerView.getLayoutManager()).mo38380h()) {
                    canvas.drawLine(cVar.f33096b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m38372a0(), cVar.f33096b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m38366V(), this.f33073a);
                } else {
                    canvas.drawLine(((CarouselLayoutManager) recyclerView.getLayoutManager()).m38368X(), cVar.f33096b, ((CarouselLayoutManager) recyclerView.getLayoutManager()).m38369Y(), cVar.f33096b, this.f33073a);
                }
            }
        }

        /* renamed from: j */
        public void m38395j(List list) {
            this.f33074b = Collections.unmodifiableList(list);
        }
    }

    /* renamed from: com.google.android.material.carousel.CarouselLayoutManager$d */
    public static class C10839d {

        /* renamed from: a */
        public final C10841b.c f33075a;

        /* renamed from: b */
        public final C10841b.c f33076b;

        public C10839d(C10841b.c cVar, C10841b.c cVar2) {
            AbstractC1614i.m7162a(cVar.f33095a <= cVar2.f33095a);
            this.f33075a = cVar;
            this.f33076b = cVar2;
        }
    }

    public CarouselLayoutManager() {
        this(new C20613j());
    }

    /* renamed from: L */
    public static int m38339L(int i11, int i12, int i13, int i14) {
        int i15 = i12 + i11;
        return i15 < i13 ? i13 - i12 : i15 > i14 ? i14 - i12 : i11;
    }

    private int convertFocusDirectionToLayoutDirection(int i11) {
        int orientation = getOrientation();
        if (i11 == 1) {
            return -1;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 17) {
            if (orientation == 0) {
                return m38376e0() ? 1 : -1;
            }
            return Integer.MIN_VALUE;
        }
        if (i11 == 33) {
            return orientation == 1 ? -1 : Integer.MIN_VALUE;
        }
        if (i11 != 66) {
            return (i11 == 130 && orientation == 1) ? 1 : Integer.MIN_VALUE;
        }
        if (orientation == 0) {
            return m38376e0() ? -1 : 1;
        }
        return Integer.MIN_VALUE;
    }

    /* renamed from: d0 */
    public static C10839d m38340d0(List list, float f11, boolean z11) {
        float f12 = Float.MAX_VALUE;
        float f13 = Float.MAX_VALUE;
        float f14 = Float.MAX_VALUE;
        float f15 = -3.4028235E38f;
        int i11 = -1;
        int i12 = -1;
        int i13 = -1;
        int i14 = -1;
        for (int i15 = 0; i15 < list.size(); i15++) {
            C10841b.c cVar = (C10841b.c) list.get(i15);
            float f16 = z11 ? cVar.f33096b : cVar.f33095a;
            float fAbs = Math.abs(f16 - f11);
            if (f16 <= f11 && fAbs <= f12) {
                i11 = i15;
                f12 = fAbs;
            }
            if (f16 > f11 && fAbs <= f13) {
                i13 = i15;
                f13 = fAbs;
            }
            if (f16 <= f14) {
                i12 = i15;
                f14 = f16;
            }
            if (f16 > f15) {
                i14 = i15;
                f15 = f16;
            }
        }
        if (i11 == -1) {
            i11 = i12;
        }
        if (i13 == -1) {
            i13 = i14;
        }
        return new C10839d((C10841b.c) list.get(i11), (C10841b.c) list.get(i13));
    }

    private int scrollBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0 || i11 == 0) {
            return 0;
        }
        if (this.f33059g == null) {
            m38384k0(c2577s);
        }
        int iM38339L = m38339L(i11, this.f33053a, this.f33054b, this.f33055c);
        this.f33053a += iM38339L;
        m38392s0(this.f33059g);
        float fM38417f = this.f33060h.m38417f() / 2.0f;
        float fM38354I = m38354I(getPosition(getChildAt(0)));
        Rect rect = new Rect();
        float f11 = m38376e0() ? this.f33060h.m38419h().f33096b : this.f33060h.m38412a().f33096b;
        float f12 = Float.MAX_VALUE;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            View childAt = getChildAt(i12);
            float fAbs = Math.abs(f11 - m38383j0(childAt, fM38354I, fM38417f, rect));
            if (childAt != null && fAbs < f12) {
                this.f33066n = getPosition(childAt);
                f12 = fAbs;
            }
            fM38354I = m38348C(fM38354I, this.f33060h.m38417f());
        }
        m38358N(c2577s, c2581w);
        return iM38339L;
    }

    /* renamed from: v */
    public static /* synthetic */ void m38342v(final CarouselLayoutManager carouselLayoutManager, View view, int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        carouselLayoutManager.getClass();
        if (i11 == i15 && i12 == i16 && i13 == i17 && i14 == i18) {
            return;
        }
        view.post(new Runnable() { // from class: r10.d
            @Override // java.lang.Runnable
            public final void run() {
                this.f60710a.m38385l0();
            }
        });
    }

    /* renamed from: B */
    public final void m38347B(View view, int i11, C10837b c10837b) {
        float fM38417f = this.f33060h.m38417f() / 2.0f;
        addView(view, i11);
        float f11 = c10837b.f33071c;
        this.f33063k.mo65921m(view, (int) (f11 - fM38417f), (int) (f11 + fM38417f));
        m38391r0(view, c10837b.f33070b, c10837b.f33072d);
    }

    /* renamed from: C */
    public final float m38348C(float f11, float f12) {
        return m38376e0() ? f11 - f12 : f11 + f12;
    }

    /* renamed from: D */
    public final float m38349D(float f11, float f12) {
        return m38376e0() ? f11 + f12 : f11 - f12;
    }

    /* renamed from: E */
    public final void m38350E(RecyclerView.C2577s c2577s, int i11, int i12) {
        if (i11 < 0 || i11 >= getItemCount()) {
            return;
        }
        C10837b c10837bM38382i0 = m38382i0(c2577s, m38354I(i11), i11);
        m38347B(c10837bM38382i0.f33069a, i12, c10837bM38382i0);
    }

    /* renamed from: F */
    public final void m38351F(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w, int i11) {
        float fM38354I = m38354I(i11);
        while (i11 < c2581w.m12074c()) {
            C10837b c10837bM38382i0 = m38382i0(c2577s, fM38354I, i11);
            if (m38378f0(c10837bM38382i0.f33071c, c10837bM38382i0.f33072d)) {
                return;
            }
            fM38354I = m38348C(fM38354I, this.f33060h.m38417f());
            if (!m38379g0(c10837bM38382i0.f33071c, c10837bM38382i0.f33072d)) {
                m38347B(c10837bM38382i0.f33069a, -1, c10837bM38382i0);
            }
            i11++;
        }
    }

    /* renamed from: G */
    public final void m38352G(RecyclerView.C2577s c2577s, int i11) {
        float fM38354I = m38354I(i11);
        while (i11 >= 0) {
            C10837b c10837bM38382i0 = m38382i0(c2577s, fM38354I, i11);
            if (m38379g0(c10837bM38382i0.f33071c, c10837bM38382i0.f33072d)) {
                return;
            }
            fM38354I = m38349D(fM38354I, this.f33060h.m38417f());
            if (!m38378f0(c10837bM38382i0.f33071c, c10837bM38382i0.f33072d)) {
                m38347B(c10837bM38382i0.f33069a, 0, c10837bM38382i0);
            }
            i11--;
        }
    }

    /* renamed from: H */
    public final float m38353H(View view, float f11, C10839d c10839d) {
        C10841b.c cVar = c10839d.f33075a;
        float f12 = cVar.f33096b;
        C10841b.c cVar2 = c10839d.f33076b;
        float fM60535b = AbstractC18834a.m60535b(f12, cVar2.f33096b, cVar.f33095a, cVar2.f33095a, f11);
        if (c10839d.f33076b != this.f33060h.m38414c() && c10839d.f33075a != this.f33060h.m38421j()) {
            return fM60535b;
        }
        float fMo65913e = this.f33063k.mo65913e((RecyclerView.C2571m) view.getLayoutParams()) / this.f33060h.m38417f();
        C10841b.c cVar3 = c10839d.f33076b;
        return fM60535b + ((f11 - cVar3.f33095a) * ((1.0f - cVar3.f33097c) + fMo65913e));
    }

    /* renamed from: I */
    public final float m38354I(int i11) {
        return m38348C(m38370Z() - this.f33053a, this.f33060h.m38417f() * i11);
    }

    /* renamed from: J */
    public final int m38355J(RecyclerView.C2581w c2581w, C10842c c10842c) {
        boolean zM38376e0 = m38376e0();
        C10841b c10841bM38453l = zM38376e0 ? c10842c.m38453l() : c10842c.m38449h();
        C10841b.c cVarM38412a = zM38376e0 ? c10841bM38453l.m38412a() : c10841bM38453l.m38419h();
        int iM12074c = (int) ((((((c2581w.m12074c() - 1) * c10841bM38453l.m38417f()) + getPaddingEnd()) * (zM38376e0 ? -1.0f : 1.0f)) - (cVarM38412a.f33095a - m38370Z())) + (m38367W() - cVarM38412a.f33095a));
        return zM38376e0 ? Math.min(0, iM12074c) : Math.max(0, iM12074c);
    }

    /* renamed from: K */
    public int m38356K(int i11) {
        return (int) (this.f33053a - m38374b0(i11, m38363S(i11)));
    }

    /* renamed from: M */
    public final int m38357M(C10842c c10842c) {
        boolean zM38376e0 = m38376e0();
        C10841b c10841bM38449h = zM38376e0 ? c10842c.m38449h() : c10842c.m38453l();
        return (int) (((getPaddingStart() * (zM38376e0 ? 1 : -1)) + m38370Z()) - m38349D((zM38376e0 ? c10841bM38449h.m38419h() : c10841bM38449h.m38412a()).f33095a, c10841bM38449h.m38417f() / 2.0f));
    }

    /* renamed from: N */
    public final void m38358N(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        m38386m0(c2577s);
        if (getChildCount() == 0) {
            m38352G(c2577s, this.f33061i - 1);
            m38351F(c2577s, c2581w, this.f33061i);
        } else {
            int position = getPosition(getChildAt(0));
            int position2 = getPosition(getChildAt(getChildCount() - 1));
            m38352G(c2577s, position - 1);
            m38351F(c2577s, c2581w, position2 + 1);
        }
        m38394u0();
    }

    /* renamed from: O */
    public final View m38359O() {
        return getChildAt(m38376e0() ? 0 : getChildCount() - 1);
    }

    /* renamed from: P */
    public final View m38360P() {
        return getChildAt(m38376e0() ? getChildCount() - 1 : 0);
    }

    /* renamed from: Q */
    public final int m38361Q() {
        return mo38380h() ? mo38371a() : mo38373b();
    }

    /* renamed from: R */
    public final float m38362R(View view) {
        super.getDecoratedBoundsWithMargins(view, new Rect());
        return mo38380h() ? r0.centerX() : r0.centerY();
    }

    /* renamed from: S */
    public final C10841b m38363S(int i11) {
        C10841b c10841b;
        Map map = this.f33062j;
        return (map == null || (c10841b = (C10841b) map.get(Integer.valueOf(AbstractC22626a.m72048c(i11, 0, Math.max(0, getItemCount() + (-1)))))) == null) ? this.f33059g.m38448g() : c10841b;
    }

    /* renamed from: T */
    public final float m38364T(float f11, C10839d c10839d) {
        C10841b.c cVar = c10839d.f33075a;
        float f12 = cVar.f33098d;
        C10841b.c cVar2 = c10839d.f33076b;
        return AbstractC18834a.m60535b(f12, cVar2.f33098d, cVar.f33096b, cVar2.f33096b, f11);
    }

    /* renamed from: U */
    public int m38365U(int i11, C10841b c10841b) {
        return m38374b0(i11, c10841b) - this.f33053a;
    }

    /* renamed from: V */
    public final int m38366V() {
        return this.f33063k.mo65915g();
    }

    /* renamed from: W */
    public final int m38367W() {
        return this.f33063k.mo65916h();
    }

    /* renamed from: X */
    public final int m38368X() {
        return this.f33063k.mo65917i();
    }

    /* renamed from: Y */
    public final int m38369Y() {
        return this.f33063k.mo65918j();
    }

    /* renamed from: Z */
    public final int m38370Z() {
        return this.f33063k.mo65919k();
    }

    @Override // r10.InterfaceC20605b
    /* renamed from: a */
    public int mo38371a() {
        return getWidth();
    }

    /* renamed from: a0 */
    public final int m38372a0() {
        return this.f33063k.mo65920l();
    }

    @Override // r10.InterfaceC20605b
    /* renamed from: b */
    public int mo38373b() {
        return getHeight();
    }

    /* renamed from: b0 */
    public final int m38374b0(int i11, C10841b c10841b) {
        return m38376e0() ? (int) (((m38361Q() - c10841b.m38419h().f33095a) - (i11 * c10841b.m38417f())) - (c10841b.m38417f() / 2.0f)) : (int) (((i11 * c10841b.m38417f()) - c10841b.m38412a().f33095a) + (c10841b.m38417f() / 2.0f));
    }

    /* renamed from: c0 */
    public final int m38375c0(int i11, C10841b c10841b) {
        int i12 = Integer.MAX_VALUE;
        for (C10841b.c cVar : c10841b.m38416e()) {
            float fM38417f = (i11 * c10841b.m38417f()) + (c10841b.m38417f() / 2.0f);
            int iM38361Q = (m38376e0() ? (int) ((m38361Q() - cVar.f33095a) - fM38417f) : (int) (fM38417f - cVar.f33095a)) - this.f33053a;
            if (Math.abs(i12) > Math.abs(iM38361Q)) {
                i12 = iM38361Q;
            }
        }
        return i12;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollHorizontally() {
        return mo38380h();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean canScrollVertically() {
        return !mo38380h();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollExtent(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0 || this.f33059g == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getWidth() * (this.f33059g.m38448g().m38417f() / computeHorizontalScrollRange(c2581w)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollOffset(RecyclerView.C2581w c2581w) {
        return this.f33053a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeHorizontalScrollRange(RecyclerView.C2581w c2581w) {
        return this.f33055c - this.f33054b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2580v.b
    public PointF computeScrollVectorForPosition(int i11) {
        if (this.f33059g == null) {
            return null;
        }
        int iM38365U = m38365U(i11, m38363S(i11));
        return mo38380h() ? new PointF(iM38365U, 0.0f) : new PointF(0.0f, iM38365U);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollExtent(RecyclerView.C2581w c2581w) {
        if (getChildCount() == 0 || this.f33059g == null || getItemCount() <= 1) {
            return 0;
        }
        return (int) (getHeight() * (this.f33059g.m38448g().m38417f() / computeVerticalScrollRange(c2581w)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollOffset(RecyclerView.C2581w c2581w) {
        return this.f33053a;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int computeVerticalScrollRange(RecyclerView.C2581w c2581w) {
        return this.f33055c - this.f33054b;
    }

    /* renamed from: e0 */
    public boolean m38376e0() {
        return mo38380h() && getLayoutDirection() == 1;
    }

    @Override // r10.InterfaceC20605b
    /* renamed from: f */
    public int mo38377f() {
        return this.f33067o;
    }

    /* renamed from: f0 */
    public final boolean m38378f0(float f11, C10839d c10839d) {
        float fM38349D = m38349D(f11, m38364T(f11, c10839d) / 2.0f);
        return m38376e0() ? fM38349D < 0.0f : fM38349D > ((float) m38361Q());
    }

    /* renamed from: g0 */
    public final boolean m38379g0(float f11, C10839d c10839d) {
        float fM38348C = m38348C(f11, m38364T(f11, c10839d) / 2.0f);
        return m38376e0() ? fM38348C > ((float) m38361Q()) : fM38348C < 0.0f;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public RecyclerView.C2571m generateDefaultLayoutParams() {
        return new RecyclerView.C2571m(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void getDecoratedBoundsWithMargins(View view, Rect rect) {
        super.getDecoratedBoundsWithMargins(view, rect);
        float fCenterY = rect.centerY();
        if (mo38380h()) {
            fCenterY = rect.centerX();
        }
        float fM38364T = m38364T(fCenterY, m38340d0(this.f33060h.m38418g(), fCenterY, true));
        float fWidth = mo38380h() ? (rect.width() - fM38364T) / 2.0f : 0.0f;
        float fHeight = mo38380h() ? 0.0f : (rect.height() - fM38364T) / 2.0f;
        rect.set((int) (rect.left + fWidth), (int) (rect.top + fHeight), (int) (rect.right - fWidth), (int) (rect.bottom - fHeight));
    }

    public int getOrientation() {
        return this.f33063k.f60711a;
    }

    @Override // r10.InterfaceC20605b
    /* renamed from: h */
    public boolean mo38380h() {
        return this.f33063k.f60711a == 0;
    }

    /* renamed from: h0 */
    public final void m38381h0() {
        if (this.f33056d && Log.isLoggable("CarouselLayoutManager", 3)) {
            for (int i11 = 0; i11 < getChildCount(); i11++) {
                View childAt = getChildAt(i11);
                m38362R(childAt);
                getPosition(childAt);
            }
        }
    }

    /* renamed from: i0 */
    public final C10837b m38382i0(RecyclerView.C2577s c2577s, float f11, int i11) {
        View viewM12036o = c2577s.m12036o(i11);
        measureChildWithMargins(viewM12036o, 0, 0);
        float fM38348C = m38348C(f11, this.f33060h.m38417f() / 2.0f);
        C10839d c10839dM38340d0 = m38340d0(this.f33060h.m38418g(), fM38348C, false);
        return new C10837b(viewM12036o, fM38348C, m38353H(viewM12036o, fM38348C, c10839dM38340d0), c10839dM38340d0);
    }

    /* renamed from: j0 */
    public final float m38383j0(View view, float f11, float f12, Rect rect) {
        float fM38348C = m38348C(f11, f12);
        C10839d c10839dM38340d0 = m38340d0(this.f33060h.m38418g(), fM38348C, false);
        float fM38353H = m38353H(view, fM38348C, c10839dM38340d0);
        super.getDecoratedBoundsWithMargins(view, rect);
        m38391r0(view, fM38348C, c10839dM38340d0);
        this.f33063k.mo65923o(view, rect, f12, fM38353H);
        return fM38353H;
    }

    /* renamed from: k0 */
    public final void m38384k0(RecyclerView.C2577s c2577s) {
        View viewM12036o = c2577s.m12036o(0);
        measureChildWithMargins(viewM12036o, 0, 0);
        C10841b c10841bMo65927d = this.f33058f.mo65927d(this, viewM12036o);
        if (m38376e0()) {
            c10841bMo65927d = C10841b.m38411m(c10841bMo65927d, m38361Q());
        }
        this.f33059g = C10842c.m38437f(this, c10841bMo65927d);
    }

    /* renamed from: l0 */
    public final void m38385l0() {
        this.f33059g = null;
        requestLayout();
    }

    /* renamed from: m0 */
    public final void m38386m0(RecyclerView.C2577s c2577s) {
        while (getChildCount() > 0) {
            View childAt = getChildAt(0);
            float fM38362R = m38362R(childAt);
            if (!m38379g0(fM38362R, m38340d0(this.f33060h.m38418g(), fM38362R, true))) {
                break;
            } else {
                removeAndRecycleView(childAt, c2577s);
            }
        }
        while (getChildCount() - 1 >= 0) {
            View childAt2 = getChildAt(getChildCount() - 1);
            float fM38362R2 = m38362R(childAt2);
            if (!m38378f0(fM38362R2, m38340d0(this.f33060h.m38418g(), fM38362R2, true))) {
                return;
            } else {
                removeAndRecycleView(childAt2, c2577s);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void measureChildWithMargins(View view, int i11, int i12) {
        if (!(view instanceof InterfaceC20610g)) {
            throw new IllegalStateException("All children of a RecyclerView using CarouselLayoutManager must use MaskableFrameLayout as their root ViewGroup.");
        }
        RecyclerView.C2571m c2571m = (RecyclerView.C2571m) view.getLayoutParams();
        Rect rect = new Rect();
        calculateItemDecorationsForChild(view, rect);
        int i13 = i11 + rect.left + rect.right;
        int i14 = i12 + rect.top + rect.bottom;
        C10842c c10842c = this.f33059g;
        float fM38417f = (c10842c == null || this.f33063k.f60711a != 0) ? ((ViewGroup.MarginLayoutParams) c2571m).width : c10842c.m38448g().m38417f();
        C10842c c10842c2 = this.f33059g;
        view.measure(RecyclerView.LayoutManager.getChildMeasureSpec(getWidth(), getWidthMode(), getPaddingLeft() + getPaddingRight() + ((ViewGroup.MarginLayoutParams) c2571m).leftMargin + ((ViewGroup.MarginLayoutParams) c2571m).rightMargin + i13, (int) fM38417f, canScrollHorizontally()), RecyclerView.LayoutManager.getChildMeasureSpec(getHeight(), getHeightMode(), getPaddingTop() + getPaddingBottom() + ((ViewGroup.MarginLayoutParams) c2571m).topMargin + ((ViewGroup.MarginLayoutParams) c2571m).bottomMargin + i14, (int) ((c10842c2 == null || this.f33063k.f60711a != 1) ? ((ViewGroup.MarginLayoutParams) c2571m).height : c10842c2.m38448g().m38417f()), canScrollVertically()));
    }

    /* renamed from: n0 */
    public final void m38387n0(RecyclerView recyclerView, int i11) {
        if (mo38380h()) {
            recyclerView.scrollBy(i11, 0);
        } else {
            recyclerView.scrollBy(0, i11);
        }
    }

    /* renamed from: o0 */
    public void m38388o0(int i11) {
        this.f33067o = i11;
        m38385l0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onAttachedToWindow(RecyclerView recyclerView) {
        super.onAttachedToWindow(recyclerView);
        m38385l0();
        recyclerView.addOnLayoutChangeListener(this.f33064l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onDetachedFromWindow(RecyclerView recyclerView, RecyclerView.C2577s c2577s) {
        super.onDetachedFromWindow(recyclerView, c2577s);
        recyclerView.removeOnLayoutChangeListener(this.f33064l);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public View onFocusSearchFailed(View view, int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        int iConvertFocusDirectionToLayoutDirection;
        if (getChildCount() == 0 || (iConvertFocusDirectionToLayoutDirection = convertFocusDirectionToLayoutDirection(i11)) == Integer.MIN_VALUE) {
            return null;
        }
        if (iConvertFocusDirectionToLayoutDirection == -1) {
            if (getPosition(view) == 0) {
                return null;
            }
            m38350E(c2577s, getPosition(getChildAt(0)) - 1, 0);
            return m38360P();
        }
        if (getPosition(view) == getItemCount() - 1) {
            return null;
        }
        m38350E(c2577s, getPosition(getChildAt(getChildCount() - 1)) + 1, -1);
        return m38359O();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onInitializeAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        super.onInitializeAccessibilityEvent(accessibilityEvent);
        if (getChildCount() > 0) {
            accessibilityEvent.setFromIndex(getPosition(getChildAt(0)));
            accessibilityEvent.setToIndex(getPosition(getChildAt(getChildCount() - 1)));
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsAdded(recyclerView, i11, i12);
        m38393t0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsRemoved(RecyclerView recyclerView, int i11, int i12) {
        super.onItemsRemoved(recyclerView, i11, i12);
        m38393t0();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (c2581w.m12074c() <= 0 || m38361Q() <= 0.0f) {
            removeAndRecycleAllViews(c2577s);
            this.f33061i = 0;
            return;
        }
        boolean zM38376e0 = m38376e0();
        boolean z11 = this.f33059g == null;
        if (z11) {
            m38384k0(c2577s);
        }
        int iM38357M = m38357M(this.f33059g);
        int iM38355J = m38355J(c2581w, this.f33059g);
        this.f33054b = zM38376e0 ? iM38355J : iM38357M;
        if (zM38376e0) {
            iM38355J = iM38357M;
        }
        this.f33055c = iM38355J;
        if (z11) {
            this.f33053a = iM38357M;
            this.f33062j = this.f33059g.m38450i(getItemCount(), this.f33054b, this.f33055c, m38376e0());
            int i11 = this.f33066n;
            if (i11 != -1) {
                this.f33053a = m38374b0(i11, m38363S(i11));
            }
        }
        int i12 = this.f33053a;
        this.f33053a = i12 + m38339L(0, i12, this.f33054b, this.f33055c);
        this.f33061i = AbstractC22626a.m72048c(this.f33061i, 0, c2581w.m12074c());
        m38392s0(this.f33059g);
        detachAndScrapAttachedViews(c2577s);
        m38358N(c2577s, c2581w);
        this.f33065m = getItemCount();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutCompleted(RecyclerView.C2581w c2581w) {
        super.onLayoutCompleted(c2581w);
        if (getChildCount() == 0) {
            this.f33061i = 0;
        } else {
            this.f33061i = getPosition(getChildAt(0));
        }
        m38394u0();
    }

    /* renamed from: p0 */
    public final void m38389p0(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC17645m.f51806o1);
            m38388o0(typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51820p1, 0));
            setOrientation(typedArrayObtainStyledAttributes.getInt(AbstractC17645m.f51771l8, 0));
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: q0 */
    public void m38390q0(AbstractC20609f abstractC20609f) {
        this.f33058f = abstractC20609f;
        m38385l0();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: r0 */
    public final void m38391r0(View view, float f11, C10839d c10839d) {
        if (view instanceof InterfaceC20610g) {
            C10841b.c cVar = c10839d.f33075a;
            float f12 = cVar.f33097c;
            C10841b.c cVar2 = c10839d.f33076b;
            float fM60535b = AbstractC18834a.m60535b(f12, cVar2.f33097c, cVar.f33095a, cVar2.f33095a, f11);
            float height = view.getHeight();
            float width = view.getWidth();
            RectF rectFMo65914f = this.f33063k.mo65914f(height, width, AbstractC18834a.m60535b(0.0f, height / 2.0f, 0.0f, 1.0f, fM60535b), AbstractC18834a.m60535b(0.0f, width / 2.0f, 0.0f, 1.0f, fM60535b));
            float fM38353H = m38353H(view, f11, c10839d);
            RectF rectF = new RectF(fM38353H - (rectFMo65914f.width() / 2.0f), fM38353H - (rectFMo65914f.height() / 2.0f), fM38353H + (rectFMo65914f.width() / 2.0f), (rectFMo65914f.height() / 2.0f) + fM38353H);
            RectF rectF2 = new RectF(m38368X(), m38372a0(), m38369Y(), m38366V());
            if (this.f33058f.m65926c()) {
                this.f33063k.mo65912a(rectFMo65914f, rectF, rectF2);
            }
            this.f33063k.mo65922n(rectFMo65914f, rectF, rectF2);
            ((InterfaceC20610g) view).setMaskRectF(rectFMo65914f);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public boolean requestChildRectangleOnScreen(RecyclerView recyclerView, View view, Rect rect, boolean z11, boolean z12) {
        int iM38375c0;
        if (this.f33059g == null || (iM38375c0 = m38375c0(getPosition(view), m38363S(getPosition(view)))) == 0) {
            return false;
        }
        m38387n0(recyclerView, m38375c0(getPosition(view), this.f33059g.m38451j(this.f33053a + m38339L(iM38375c0, this.f33053a, this.f33054b, this.f33055c), this.f33054b, this.f33055c)));
        return true;
    }

    /* renamed from: s0 */
    public final void m38392s0(C10842c c10842c) {
        int i11 = this.f33055c;
        int i12 = this.f33054b;
        if (i11 <= i12) {
            this.f33060h = m38376e0() ? c10842c.m38449h() : c10842c.m38453l();
        } else {
            this.f33060h = c10842c.m38451j(this.f33053a, i12, i11);
        }
        this.f33057e.m38395j(this.f33060h.m38418g());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollHorizontallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (canScrollHorizontally()) {
            return scrollBy(i11, c2577s, c2581w);
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void scrollToPosition(int i11) {
        this.f33066n = i11;
        if (this.f33059g == null) {
            return;
        }
        this.f33053a = m38374b0(i11, m38363S(i11));
        this.f33061i = AbstractC22626a.m72048c(i11, 0, Math.max(0, getItemCount() - 1));
        m38392s0(this.f33059g);
        requestLayout();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        if (canScrollVertically()) {
            return scrollBy(i11, c2577s, c2581w);
        }
        return 0;
    }

    public void setOrientation(int i11) {
        if (i11 != 0 && i11 != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i11);
        }
        assertNotInLayoutOrScroll(null);
        AbstractC20608e abstractC20608e = this.f33063k;
        if (abstractC20608e == null || i11 != abstractC20608e.f60711a) {
            this.f33063k = AbstractC20608e.m65910c(this, i11);
            m38385l0();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void smoothScrollToPosition(RecyclerView recyclerView, RecyclerView.C2581w c2581w, int i11) {
        C10836a c10836a = new C10836a(recyclerView.getContext());
        c10836a.m12064p(i11);
        startSmoothScroll(c10836a);
    }

    /* renamed from: t0 */
    public final void m38393t0() {
        int itemCount = getItemCount();
        int i11 = this.f33065m;
        if (itemCount == i11 || this.f33059g == null) {
            return;
        }
        if (this.f33058f.mo65928e(this, i11)) {
            m38385l0();
        }
        this.f33065m = itemCount;
    }

    /* renamed from: u0 */
    public final void m38394u0() {
        if (!this.f33056d || getChildCount() < 1) {
            return;
        }
        int i11 = 0;
        while (i11 < getChildCount() - 1) {
            int position = getPosition(getChildAt(i11));
            int i12 = i11 + 1;
            int position2 = getPosition(getChildAt(i12));
            if (position > position2) {
                m38381h0();
                throw new IllegalStateException("Detected invalid child order. Child at index [" + i11 + "] had adapter position [" + position + "] and child at index [" + i12 + "] had adapter position [" + position2 + "].");
            }
            i11 = i12;
        }
    }

    public CarouselLayoutManager(AbstractC20609f abstractC20609f) {
        this(abstractC20609f, 0);
    }

    public CarouselLayoutManager(AbstractC20609f abstractC20609f, int i11) {
        this.f33056d = false;
        this.f33057e = new C10838c();
        this.f33061i = 0;
        this.f33064l = new View.OnLayoutChangeListener() { // from class: r10.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i12, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.m38342v(this.f60709a, view, i12, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f33066n = -1;
        this.f33067o = 0;
        m38390q0(abstractC20609f);
        setOrientation(i11);
    }

    @SuppressLint({"UnknownNullness"})
    public CarouselLayoutManager(Context context, AttributeSet attributeSet, int i11, int i12) {
        this.f33056d = false;
        this.f33057e = new C10838c();
        this.f33061i = 0;
        this.f33064l = new View.OnLayoutChangeListener() { // from class: r10.c
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i122, int i13, int i14, int i15, int i16, int i17, int i18, int i19) {
                CarouselLayoutManager.m38342v(this.f60709a, view, i122, i13, i14, i15, i16, i17, i18, i19);
            }
        };
        this.f33066n = -1;
        this.f33067o = 0;
        m38390q0(new C20613j());
        m38389p0(context, attributeSet);
    }
}
