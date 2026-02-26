package p419n0;

import android.animation.ObjectAnimator;
import android.animation.TimeInterpolator;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.AnimationDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.StateSet;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.C0645f0;
import androidx.collection.C1392h0;
import androidx.collection.C1399m;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p257h4.C15034c;
import p257h4.C15039h;
import p419n0.AbstractC19264b;
import p419n0.AbstractC19266d;
import p444o0.AbstractC19531b;
import p444o0.AbstractC19532c;
import p444o0.AbstractC19534e;
import p541r2.AbstractC20623i;
import p613t2.InterfaceC21673b;

/* renamed from: n0.a */
/* loaded from: classes3.dex */
public class C19263a extends AbstractC19266d implements InterfaceC21673b {

    /* renamed from: o */
    public c f56414o;

    /* renamed from: p */
    public g f56415p;

    /* renamed from: q */
    public int f56416q;

    /* renamed from: r */
    public int f56417r;

    /* renamed from: s */
    public boolean f56418s;

    /* renamed from: n0.a$b */
    public static class b extends g {

        /* renamed from: a */
        public final Animatable f56419a;

        public b(Animatable animatable) {
            super();
            this.f56419a = animatable;
        }

        @Override // p419n0.C19263a.g
        /* renamed from: c */
        public void mo61845c() {
            this.f56419a.start();
        }

        @Override // p419n0.C19263a.g
        /* renamed from: d */
        public void mo61846d() {
            this.f56419a.stop();
        }
    }

    /* renamed from: n0.a$c */
    public static class c extends AbstractC19266d.a {

        /* renamed from: K */
        public C1399m f56420K;

        /* renamed from: L */
        public C1392h0 f56421L;

        public c(c cVar, C19263a c19263a, Resources resources) {
            super(cVar, c19263a, resources);
            if (cVar != null) {
                this.f56420K = cVar.f56420K;
                this.f56421L = cVar.f56421L;
            } else {
                this.f56420K = new C1399m();
                this.f56421L = new C1392h0();
            }
        }

        /* renamed from: D */
        public static long m61847D(int i11, int i12) {
            return i12 | (i11 << 32);
        }

        /* renamed from: B */
        public int m61848B(int[] iArr, Drawable drawable, int i11) {
            int iM61897z = super.m61897z(iArr, drawable);
            this.f56421L.m5535m(iM61897z, Integer.valueOf(i11));
            return iM61897z;
        }

        /* renamed from: C */
        public int m61849C(int i11, int i12, Drawable drawable, boolean z11) {
            int iM61871a = super.m61871a(drawable);
            long jM61847D = m61847D(i11, i12);
            long j11 = z11 ? 8589934592L : 0L;
            long j12 = iM61871a;
            this.f56420K.m5558a(jM61847D, Long.valueOf(j12 | j11));
            if (z11) {
                this.f56420K.m5558a(m61847D(i12, i11), Long.valueOf(4294967296L | j12 | j11));
            }
            return iM61871a;
        }

        /* renamed from: E */
        public int m61850E(int i11) {
            if (i11 < 0) {
                return 0;
            }
            return ((Integer) this.f56421L.m5531f(i11, 0)).intValue();
        }

        /* renamed from: F */
        public int m61851F(int[] iArr) {
            int iM61896A = super.m61896A(iArr);
            return iM61896A >= 0 ? iM61896A : super.m61896A(StateSet.WILD_CARD);
        }

        /* renamed from: G */
        public int m61852G(int i11, int i12) {
            return (int) ((Long) this.f56420K.m5563h(m61847D(i11, i12), -1L)).longValue();
        }

        /* renamed from: H */
        public boolean m61853H(int i11, int i12) {
            return (((Long) this.f56420K.m5563h(m61847D(i11, i12), -1L)).longValue() & 4294967296L) != 0;
        }

        /* renamed from: I */
        public boolean m61854I(int i11, int i12) {
            return (((Long) this.f56420K.m5563h(m61847D(i11, i12), -1L)).longValue() & 8589934592L) != 0;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable() {
            return new C19263a(this, null);
        }

        @Override // p419n0.AbstractC19266d.a, p419n0.AbstractC19264b.d
        /* renamed from: r */
        public void mo61855r() {
            this.f56420K = this.f56420K.clone();
            this.f56421L = this.f56421L.clone();
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public Drawable newDrawable(Resources resources) {
            return new C19263a(this, resources);
        }
    }

    /* renamed from: n0.a$d */
    public static class d extends g {

        /* renamed from: a */
        public final C15034c f56422a;

        public d(C15034c c15034c) {
            super();
            this.f56422a = c15034c;
        }

        @Override // p419n0.C19263a.g
        /* renamed from: c */
        public void mo61845c() {
            this.f56422a.start();
        }

        @Override // p419n0.C19263a.g
        /* renamed from: d */
        public void mo61846d() {
            this.f56422a.stop();
        }
    }

    /* renamed from: n0.a$e */
    public static class e extends g {

        /* renamed from: a */
        public final ObjectAnimator f56423a;

        /* renamed from: b */
        public final boolean f56424b;

        public e(AnimationDrawable animationDrawable, boolean z11, boolean z12) {
            super();
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            int i11 = z11 ? numberOfFrames - 1 : 0;
            int i12 = z11 ? 0 : numberOfFrames - 1;
            f fVar = new f(animationDrawable, z11);
            ObjectAnimator objectAnimatorOfInt = ObjectAnimator.ofInt(animationDrawable, "currentIndex", i11, i12);
            AbstractC19531b.m62564a(objectAnimatorOfInt, true);
            objectAnimatorOfInt.setDuration(fVar.m61858a());
            objectAnimatorOfInt.setInterpolator(fVar);
            this.f56424b = z12;
            this.f56423a = objectAnimatorOfInt;
        }

        @Override // p419n0.C19263a.g
        /* renamed from: a */
        public boolean mo61856a() {
            return this.f56424b;
        }

        @Override // p419n0.C19263a.g
        /* renamed from: b */
        public void mo61857b() {
            this.f56423a.reverse();
        }

        @Override // p419n0.C19263a.g
        /* renamed from: c */
        public void mo61845c() {
            this.f56423a.start();
        }

        @Override // p419n0.C19263a.g
        /* renamed from: d */
        public void mo61846d() {
            this.f56423a.cancel();
        }
    }

    /* renamed from: n0.a$f */
    public static class f implements TimeInterpolator {

        /* renamed from: a */
        public int[] f56425a;

        /* renamed from: b */
        public int f56426b;

        /* renamed from: c */
        public int f56427c;

        public f(AnimationDrawable animationDrawable, boolean z11) {
            m61859b(animationDrawable, z11);
        }

        /* renamed from: a */
        public int m61858a() {
            return this.f56427c;
        }

        /* renamed from: b */
        public int m61859b(AnimationDrawable animationDrawable, boolean z11) {
            int numberOfFrames = animationDrawable.getNumberOfFrames();
            this.f56426b = numberOfFrames;
            int[] iArr = this.f56425a;
            if (iArr == null || iArr.length < numberOfFrames) {
                this.f56425a = new int[numberOfFrames];
            }
            int[] iArr2 = this.f56425a;
            int i11 = 0;
            for (int i12 = 0; i12 < numberOfFrames; i12++) {
                int duration = animationDrawable.getDuration(z11 ? (numberOfFrames - i12) - 1 : i12);
                iArr2[i12] = duration;
                i11 += duration;
            }
            this.f56427c = i11;
            return i11;
        }

        @Override // android.animation.TimeInterpolator
        public float getInterpolation(float f11) {
            int i11 = (int) ((f11 * this.f56427c) + 0.5f);
            int i12 = this.f56426b;
            int[] iArr = this.f56425a;
            int i13 = 0;
            while (i13 < i12) {
                int i14 = iArr[i13];
                if (i11 < i14) {
                    break;
                }
                i11 -= i14;
                i13++;
            }
            return (i13 / i12) + (i13 < i12 ? i11 / this.f56427c : 0.0f);
        }
    }

    public C19263a() {
        this(null, null);
    }

    /* renamed from: j */
    public static C19263a m61835j(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        String name = xmlPullParser.getName();
        if (name.equals("animated-selector")) {
            C19263a c19263a = new C19263a();
            c19263a.m61839k(context, resources, xmlPullParser, attributeSet, theme);
            return c19263a;
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": invalid animated-selector tag " + name);
    }

    /* renamed from: m */
    private void m61836m() {
        onStateChange(getState());
    }

    @Override // p419n0.AbstractC19264b
    /* renamed from: i, reason: merged with bridge method [inline-methods] */
    public c mo61837b() {
        return new c(this.f56414o, this, null);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return true;
    }

    @Override // p419n0.AbstractC19264b, android.graphics.drawable.Drawable
    public void jumpToCurrentState() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.jumpToCurrentState();
        g gVar = this.f56415p;
        if (gVar != null) {
            gVar.mo61846d();
            this.f56415p = null;
            m61864f(this.f56416q);
            this.f56416q = -1;
            this.f56417r = -1;
        }
    }

    /* renamed from: k */
    public void m61839k(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IllegalAccessException, NoSuchMethodException, SecurityException, IOException, IllegalArgumentException, InvocationTargetException {
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC19534e.f57387a);
        setVisible(typedArrayM65999s.getBoolean(AbstractC19534e.f57389c, true), true);
        m61844q(typedArrayM65999s);
        m61865g(resources);
        typedArrayM65999s.recycle();
        m61840l(context, resources, xmlPullParser, attributeSet, theme);
        m61836m();
    }

    /* renamed from: l */
    public final void m61840l(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int depth = xmlPullParser.getDepth() + 1;
        while (true) {
            int next = xmlPullParser.next();
            if (next == 1) {
                return;
            }
            int depth2 = xmlPullParser.getDepth();
            if (depth2 < depth && next == 3) {
                return;
            }
            if (next == 2 && depth2 <= depth) {
                if (xmlPullParser.getName().equals("item")) {
                    m61841n(context, resources, xmlPullParser, attributeSet, theme);
                } else if (xmlPullParser.getName().equals("transition")) {
                    m61842o(context, resources, xmlPullParser, attributeSet, theme);
                }
            }
        }
    }

    @Override // p419n0.AbstractC19266d, p419n0.AbstractC19264b, android.graphics.drawable.Drawable
    public Drawable mutate() {
        if (!this.f56418s && super.mutate() == this) {
            this.f56414o.mo61855r();
            this.f56418s = true;
        }
        return this;
    }

    /* renamed from: n */
    public final int m61841n(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC19534e.f57394h);
        int resourceId = typedArrayM65999s.getResourceId(AbstractC19534e.f57395i, 0);
        int resourceId2 = typedArrayM65999s.getResourceId(AbstractC19534e.f57396j, -1);
        Drawable drawableM2227j = resourceId2 > 0 ? C0645f0.m2216h().m2227j(context, resourceId2) : null;
        typedArrayM65999s.recycle();
        int[] iArrM61895h = m61895h(attributeSet);
        if (drawableM2227j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM2227j = xmlPullParser.getName().equals("vector") ? C15039h.m52553c(resources, xmlPullParser, attributeSet, theme) : AbstractC19532c.m62565a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM2227j != null) {
            return this.f56414o.m61848B(iArrM61895h, drawableM2227j, resourceId);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <item> tag requires a 'drawable' attribute or child tag defining a drawable");
    }

    /* renamed from: o */
    public final int m61842o(Context context, Resources resources, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) throws XmlPullParserException, IOException {
        int next;
        TypedArray typedArrayM65999s = AbstractC20623i.m65999s(resources, theme, attributeSet, AbstractC19534e.f57397k);
        int resourceId = typedArrayM65999s.getResourceId(AbstractC19534e.f57400n, -1);
        int resourceId2 = typedArrayM65999s.getResourceId(AbstractC19534e.f57399m, -1);
        int resourceId3 = typedArrayM65999s.getResourceId(AbstractC19534e.f57398l, -1);
        Drawable drawableM2227j = resourceId3 > 0 ? C0645f0.m2216h().m2227j(context, resourceId3) : null;
        boolean z11 = typedArrayM65999s.getBoolean(AbstractC19534e.f57401o, false);
        typedArrayM65999s.recycle();
        if (drawableM2227j == null) {
            do {
                next = xmlPullParser.next();
            } while (next == 4);
            if (next != 2) {
                throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
            }
            drawableM2227j = xmlPullParser.getName().equals("animated-vector") ? C15034c.m52521b(context, resources, xmlPullParser, attributeSet, theme) : AbstractC19532c.m62565a(resources, xmlPullParser, attributeSet, theme);
        }
        if (drawableM2227j == null) {
            throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires a 'drawable' attribute or child tag defining a drawable");
        }
        if (resourceId != -1 && resourceId2 != -1) {
            return this.f56414o.m61849C(resourceId, resourceId2, drawableM2227j, z11);
        }
        throw new XmlPullParserException(xmlPullParser.getPositionDescription() + ": <transition> tag requires 'fromId' & 'toId' attributes");
    }

    @Override // p419n0.AbstractC19266d, android.graphics.drawable.Drawable
    public boolean onStateChange(int[] iArr) {
        int iM61851F = this.f56414o.m61851F(iArr);
        boolean z11 = iM61851F != getCurrentIndex() && (m61843p(iM61851F) || m61864f(iM61851F));
        Drawable current = getCurrent();
        return current != null ? current.setState(iArr) | z11 : z11;
    }

    /* renamed from: p */
    public final boolean m61843p(int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        int currentIndex;
        int iM61852G;
        g bVar;
        g gVar = this.f56415p;
        if (gVar == null) {
            currentIndex = getCurrentIndex();
        } else {
            if (i11 == this.f56416q) {
                return true;
            }
            if (i11 == this.f56417r && gVar.mo61856a()) {
                gVar.mo61857b();
                this.f56416q = this.f56417r;
                this.f56417r = i11;
                return true;
            }
            currentIndex = this.f56416q;
            gVar.mo61846d();
        }
        this.f56415p = null;
        this.f56417r = -1;
        this.f56416q = -1;
        c cVar = this.f56414o;
        int iM61850E = cVar.m61850E(currentIndex);
        int iM61850E2 = cVar.m61850E(i11);
        if (iM61850E2 == 0 || iM61850E == 0 || (iM61852G = cVar.m61852G(iM61850E, iM61850E2)) < 0) {
            return false;
        }
        boolean zM61854I = cVar.m61854I(iM61850E, iM61850E2);
        m61864f(iM61852G);
        Object current = getCurrent();
        if (current instanceof AnimationDrawable) {
            bVar = new e((AnimationDrawable) current, cVar.m61853H(iM61850E, iM61850E2), zM61854I);
        } else {
            if (!(current instanceof C15034c)) {
                if (current instanceof Animatable) {
                    bVar = new b((Animatable) current);
                }
                return false;
            }
            bVar = new d((C15034c) current);
        }
        bVar.mo61845c();
        this.f56415p = bVar;
        this.f56417r = currentIndex;
        this.f56416q = i11;
        return true;
    }

    /* renamed from: q */
    public final void m61844q(TypedArray typedArray) {
        c cVar = this.f56414o;
        cVar.f56454d |= AbstractC19532c.m62566b(typedArray);
        cVar.m61893x(typedArray.getBoolean(AbstractC19534e.f57390d, cVar.f56459i));
        cVar.m61889t(typedArray.getBoolean(AbstractC19534e.f57391e, cVar.f56462l));
        cVar.m61890u(typedArray.getInt(AbstractC19534e.f57392f, cVar.f56442A));
        cVar.m61891v(typedArray.getInt(AbstractC19534e.f57393g, cVar.f56443B));
        setDither(typedArray.getBoolean(AbstractC19534e.f57388b, cVar.f56474x));
    }

    @Override // p419n0.AbstractC19266d, p419n0.AbstractC19264b
    public void setConstantState(@NonNull AbstractC19264b.d dVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super.setConstantState(dVar);
        if (dVar instanceof c) {
            this.f56414o = (c) dVar;
        }
    }

    @Override // p419n0.AbstractC19264b, android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        boolean visible = super.setVisible(z11, z12);
        g gVar = this.f56415p;
        if (gVar != null && (visible || z12)) {
            if (z11) {
                gVar.mo61845c();
                return visible;
            }
            jumpToCurrentState();
        }
        return visible;
    }

    public C19263a(c cVar, Resources resources) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        super(null);
        this.f56416q = -1;
        this.f56417r = -1;
        setConstantState(new c(cVar, this, resources));
        onStateChange(getState());
        jumpToCurrentState();
    }

    /* renamed from: n0.a$g */
    public static abstract class g {
        public g() {
        }

        /* renamed from: a */
        public boolean mo61856a() {
            return false;
        }

        /* renamed from: c */
        public abstract void mo61845c();

        /* renamed from: d */
        public abstract void mo61846d();

        /* renamed from: b */
        public void mo61857b() {
        }
    }
}
