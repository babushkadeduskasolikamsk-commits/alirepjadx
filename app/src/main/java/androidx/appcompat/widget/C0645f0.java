package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.util.Xml;
import androidx.collection.C1390g0;
import androidx.collection.C1392h0;
import androidx.collection.C1399m;
import androidx.collection.C1401o;
import androidx.core.content.ContextCompat;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import p257h4.C15034c;
import p257h4.C15039h;
import p419n0.C19263a;
import p444o0.AbstractC19532c;
import p444o0.AbstractC19533d;
import p613t2.AbstractC21672a;

/* renamed from: androidx.appcompat.widget.f0 */
/* loaded from: classes.dex */
public final class C0645f0 {

    /* renamed from: i */
    public static C0645f0 f2346i;

    /* renamed from: a */
    public WeakHashMap f2348a;

    /* renamed from: b */
    public C1390g0 f2349b;

    /* renamed from: c */
    public C1392h0 f2350c;

    /* renamed from: d */
    public final WeakHashMap f2351d = new WeakHashMap(0);

    /* renamed from: e */
    public TypedValue f2352e;

    /* renamed from: f */
    public boolean f2353f;

    /* renamed from: g */
    public f f2354g;

    /* renamed from: h */
    public static final PorterDuff.Mode f2345h = PorterDuff.Mode.SRC_IN;

    /* renamed from: j */
    public static final c f2347j = new c(6);

    /* renamed from: androidx.appcompat.widget.f0$a */
    /* loaded from: classes3.dex */
    public static class a implements e {
        @Override // androidx.appcompat.widget.C0645f0.e
        /* renamed from: a */
        public Drawable mo2238a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C19263a.m61835j(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e11) {
                Log.e("AsldcInflateDelegate", "Exception while inflating <animated-selector>", e11);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.f0$b */
    /* loaded from: classes3.dex */
    public static class b implements e {
        @Override // androidx.appcompat.widget.C0645f0.e
        /* renamed from: a */
        public Drawable mo2238a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C15034c.m52521b(context, context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e11) {
                Log.e("AvdcInflateDelegate", "Exception while inflating <animated-vector>", e11);
                return null;
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.f0$c */
    public static class c extends C1401o {
        public c(int i11) {
            super(i11);
        }

        /* renamed from: b */
        public static int m2239b(int i11, PorterDuff.Mode mode) {
            return ((i11 + 31) * 31) + mode.hashCode();
        }

        /* renamed from: c */
        public PorterDuffColorFilter m2240c(int i11, PorterDuff.Mode mode) {
            return (PorterDuffColorFilter) get(Integer.valueOf(m2239b(i11, mode)));
        }

        /* renamed from: d */
        public PorterDuffColorFilter m2241d(int i11, PorterDuff.Mode mode, PorterDuffColorFilter porterDuffColorFilter) {
            return (PorterDuffColorFilter) put(Integer.valueOf(m2239b(i11, mode)), porterDuffColorFilter);
        }
    }

    /* renamed from: androidx.appcompat.widget.f0$d */
    /* loaded from: classes3.dex */
    public static class d implements e {
        @Override // androidx.appcompat.widget.C0645f0.e
        /* renamed from: a */
        public Drawable mo2238a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            String classAttribute = attributeSet.getClassAttribute();
            if (classAttribute != null) {
                try {
                    Drawable drawable = (Drawable) d.class.getClassLoader().loadClass(classAttribute).asSubclass(Drawable.class).getDeclaredConstructor(null).newInstance(null);
                    AbstractC19532c.m62567c(drawable, context.getResources(), xmlPullParser, attributeSet, theme);
                    return drawable;
                } catch (Exception e11) {
                    Log.e("DrawableDelegate", "Exception while inflating <drawable>", e11);
                }
            }
            return null;
        }
    }

    /* renamed from: androidx.appcompat.widget.f0$e */
    /* loaded from: classes3.dex */
    public interface e {
        /* renamed from: a */
        Drawable mo2238a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme);
    }

    /* renamed from: androidx.appcompat.widget.f0$f */
    public interface f {
        /* renamed from: a */
        Drawable mo2242a(C0645f0 c0645f0, Context context, int i11);

        /* renamed from: b */
        ColorStateList mo2243b(Context context, int i11);

        /* renamed from: c */
        boolean mo2244c(Context context, int i11, Drawable drawable);

        /* renamed from: d */
        PorterDuff.Mode mo2245d(int i11);

        /* renamed from: e */
        boolean mo2246e(Context context, int i11, Drawable drawable);
    }

    /* renamed from: androidx.appcompat.widget.f0$g */
    /* loaded from: classes3.dex */
    public static class g implements e {
        @Override // androidx.appcompat.widget.C0645f0.e
        /* renamed from: a */
        public Drawable mo2238a(Context context, XmlPullParser xmlPullParser, AttributeSet attributeSet, Resources.Theme theme) {
            try {
                return C15039h.m52553c(context.getResources(), xmlPullParser, attributeSet, theme);
            } catch (Exception e11) {
                Log.e("VdcInflateDelegate", "Exception while inflating <vector>", e11);
                return null;
            }
        }
    }

    /* renamed from: e */
    public static long m2214e(TypedValue typedValue) {
        return (typedValue.assetCookie << 32) | typedValue.data;
    }

    /* renamed from: g */
    public static PorterDuffColorFilter m2215g(ColorStateList colorStateList, PorterDuff.Mode mode, int[] iArr) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return m2217l(colorStateList.getColorForState(iArr, 0), mode);
    }

    /* renamed from: h */
    public static synchronized C0645f0 m2216h() {
        try {
            if (f2346i == null) {
                C0645f0 c0645f0 = new C0645f0();
                f2346i = c0645f0;
                m2218p(c0645f0);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return f2346i;
    }

    /* renamed from: l */
    public static synchronized PorterDuffColorFilter m2217l(int i11, PorterDuff.Mode mode) {
        PorterDuffColorFilter porterDuffColorFilterM2240c;
        c cVar = f2347j;
        porterDuffColorFilterM2240c = cVar.m2240c(i11, mode);
        if (porterDuffColorFilterM2240c == null) {
            porterDuffColorFilterM2240c = new PorterDuffColorFilter(i11, mode);
            cVar.m2241d(i11, mode, porterDuffColorFilterM2240c);
        }
        return porterDuffColorFilterM2240c;
    }

    /* renamed from: p */
    public static void m2218p(C0645f0 c0645f0) {
        if (Build.VERSION.SDK_INT < 24) {
            c0645f0.m2221a("vector", new g());
            c0645f0.m2221a("animated-vector", new b());
            c0645f0.m2221a("animated-selector", new a());
            c0645f0.m2221a("drawable", new d());
        }
    }

    /* renamed from: q */
    public static boolean m2219q(Drawable drawable) {
        return (drawable instanceof C15039h) || "android.graphics.drawable.VectorDrawable".equals(drawable.getClass().getName());
    }

    /* renamed from: w */
    public static void m2220w(Drawable drawable, C0659m0 c0659m0, int[] iArr) {
        int[] state = drawable.getState();
        if (!AbstractC0684z.m2498a(drawable) || drawable.mutate() == drawable) {
            if ((drawable instanceof LayerDrawable) && drawable.isStateful()) {
                drawable.setState(new int[0]);
                drawable.setState(state);
            }
            boolean z11 = c0659m0.f2421d;
            if (z11 || c0659m0.f2420c) {
                drawable.setColorFilter(m2215g(z11 ? c0659m0.f2418a : null, c0659m0.f2420c ? c0659m0.f2419b : f2345h, iArr));
            } else {
                drawable.clearColorFilter();
            }
            if (Build.VERSION.SDK_INT <= 23) {
                drawable.invalidateSelf();
            }
        }
    }

    /* renamed from: a */
    public final void m2221a(String str, e eVar) {
        if (this.f2349b == null) {
            this.f2349b = new C1390g0();
        }
        this.f2349b.put(str, eVar);
    }

    /* renamed from: b */
    public final synchronized boolean m2222b(Context context, long j11, Drawable drawable) {
        try {
            Drawable.ConstantState constantState = drawable.getConstantState();
            if (constantState == null) {
                return false;
            }
            C1399m c1399m = (C1399m) this.f2351d.get(context);
            if (c1399m == null) {
                c1399m = new C1399m();
                this.f2351d.put(context, c1399m);
            }
            c1399m.mo5566m(j11, new WeakReference(constantState));
            return true;
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: c */
    public final void m2223c(Context context, int i11, ColorStateList colorStateList) {
        if (this.f2348a == null) {
            this.f2348a = new WeakHashMap();
        }
        C1392h0 c1392h0 = (C1392h0) this.f2348a.get(context);
        if (c1392h0 == null) {
            c1392h0 = new C1392h0();
            this.f2348a.put(context, c1392h0);
        }
        c1392h0.m5527a(i11, colorStateList);
    }

    /* renamed from: d */
    public final void m2224d(Context context) {
        if (this.f2353f) {
            return;
        }
        this.f2353f = true;
        Drawable drawableM2227j = m2227j(context, AbstractC19533d.f57386a);
        if (drawableM2227j == null || !m2219q(drawableM2227j)) {
            this.f2353f = false;
            throw new IllegalStateException("This app has been built with an incorrect configuration. Please configure your build for VectorDrawableCompat.");
        }
    }

    /* renamed from: f */
    public final Drawable m2225f(Context context, int i11) throws Resources.NotFoundException {
        if (this.f2352e == null) {
            this.f2352e = new TypedValue();
        }
        TypedValue typedValue = this.f2352e;
        context.getResources().getValue(i11, typedValue, true);
        long jM2214e = m2214e(typedValue);
        Drawable drawableM2226i = m2226i(context, jM2214e);
        if (drawableM2226i != null) {
            return drawableM2226i;
        }
        f fVar = this.f2354g;
        Drawable drawableMo2242a = fVar == null ? null : fVar.mo2242a(this, context, i11);
        if (drawableMo2242a != null) {
            drawableMo2242a.setChangingConfigurations(typedValue.changingConfigurations);
            m2222b(context, jM2214e, drawableMo2242a);
        }
        return drawableMo2242a;
    }

    /* renamed from: i */
    public final synchronized Drawable m2226i(Context context, long j11) {
        C1399m c1399m = (C1399m) this.f2351d.get(context);
        if (c1399m == null) {
            return null;
        }
        WeakReference weakReference = (WeakReference) c1399m.m5562f(j11);
        if (weakReference != null) {
            Drawable.ConstantState constantState = (Drawable.ConstantState) weakReference.get();
            if (constantState != null) {
                return constantState.newDrawable(context.getResources());
            }
            c1399m.m5567n(j11);
        }
        return null;
    }

    /* renamed from: j */
    public synchronized Drawable m2227j(Context context, int i11) {
        return m2228k(context, i11, false);
    }

    /* renamed from: k */
    public synchronized Drawable m2228k(Context context, int i11, boolean z11) {
        Drawable drawableM2232r;
        try {
            m2224d(context);
            drawableM2232r = m2232r(context, i11);
            if (drawableM2232r == null) {
                drawableM2232r = m2225f(context, i11);
            }
            if (drawableM2232r == null) {
                drawableM2232r = ContextCompat.m6903g(context, i11);
            }
            if (drawableM2232r != null) {
                drawableM2232r = m2236v(context, i11, z11, drawableM2232r);
            }
            if (drawableM2232r != null) {
                AbstractC0684z.m2499b(drawableM2232r);
            }
        } catch (Throwable th2) {
            throw th2;
        }
        return drawableM2232r;
    }

    /* renamed from: m */
    public synchronized ColorStateList m2229m(Context context, int i11) {
        ColorStateList colorStateListM2230n;
        colorStateListM2230n = m2230n(context, i11);
        if (colorStateListM2230n == null) {
            f fVar = this.f2354g;
            colorStateListM2230n = fVar == null ? null : fVar.mo2243b(context, i11);
            if (colorStateListM2230n != null) {
                m2223c(context, i11, colorStateListM2230n);
            }
        }
        return colorStateListM2230n;
    }

    /* renamed from: n */
    public final ColorStateList m2230n(Context context, int i11) {
        C1392h0 c1392h0;
        WeakHashMap weakHashMap = this.f2348a;
        if (weakHashMap == null || (c1392h0 = (C1392h0) weakHashMap.get(context)) == null) {
            return null;
        }
        return (ColorStateList) c1392h0.m5530e(i11);
    }

    /* renamed from: o */
    public PorterDuff.Mode m2231o(int i11) {
        f fVar = this.f2354g;
        if (fVar == null) {
            return null;
        }
        return fVar.mo2245d(i11);
    }

    /* renamed from: r */
    public final Drawable m2232r(Context context, int i11) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        C1390g0 c1390g0 = this.f2349b;
        if (c1390g0 == null || c1390g0.isEmpty()) {
            return null;
        }
        C1392h0 c1392h0 = this.f2350c;
        if (c1392h0 != null) {
            String str = (String) c1392h0.m5530e(i11);
            if ("appcompat_skip_skip".equals(str) || (str != null && this.f2349b.get(str) == null)) {
                return null;
            }
        } else {
            this.f2350c = new C1392h0();
        }
        if (this.f2352e == null) {
            this.f2352e = new TypedValue();
        }
        TypedValue typedValue = this.f2352e;
        Resources resources = context.getResources();
        resources.getValue(i11, typedValue, true);
        long jM2214e = m2214e(typedValue);
        Drawable drawableM2226i = m2226i(context, jM2214e);
        if (drawableM2226i != null) {
            return drawableM2226i;
        }
        CharSequence charSequence = typedValue.string;
        if (charSequence != null && charSequence.toString().endsWith(".xml")) {
            try {
                XmlResourceParser xml = resources.getXml(i11);
                AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
                do {
                    next = xml.next();
                    if (next == 2) {
                        break;
                    }
                } while (next != 1);
                if (next != 2) {
                    throw new XmlPullParserException("No start tag found");
                }
                String name = xml.getName();
                this.f2350c.m5527a(i11, name);
                e eVar = (e) this.f2349b.get(name);
                if (eVar != null) {
                    drawableM2226i = eVar.mo2238a(context, xml, attributeSetAsAttributeSet, context.getTheme());
                }
                if (drawableM2226i != null) {
                    drawableM2226i.setChangingConfigurations(typedValue.changingConfigurations);
                    m2222b(context, jM2214e, drawableM2226i);
                }
            } catch (Exception e11) {
                Log.e("ResourceManagerInternal", "Exception while inflating drawable", e11);
            }
        }
        if (drawableM2226i == null) {
            this.f2350c.m5527a(i11, "appcompat_skip_skip");
        }
        return drawableM2226i;
    }

    /* renamed from: s */
    public synchronized void m2233s(Context context) {
        C1399m c1399m = (C1399m) this.f2351d.get(context);
        if (c1399m != null) {
            c1399m.m5559c();
        }
    }

    /* renamed from: t */
    public synchronized Drawable m2234t(Context context, C0683y0 c0683y0, int i11) {
        try {
            Drawable drawableM2232r = m2232r(context, i11);
            if (drawableM2232r == null) {
                drawableM2232r = c0683y0.m2264a(i11);
            }
            if (drawableM2232r == null) {
                return null;
            }
            return m2236v(context, i11, false, drawableM2232r);
        } catch (Throwable th2) {
            throw th2;
        }
    }

    /* renamed from: u */
    public synchronized void m2235u(f fVar) {
        this.f2354g = fVar;
    }

    /* renamed from: v */
    public final Drawable m2236v(Context context, int i11, boolean z11, Drawable drawable) {
        ColorStateList colorStateListM2229m = m2229m(context, i11);
        if (colorStateListM2229m == null) {
            f fVar = this.f2354g;
            if ((fVar == null || !fVar.mo2246e(context, i11, drawable)) && !m2237x(context, i11, drawable) && z11) {
                return null;
            }
            return drawable;
        }
        if (AbstractC0684z.m2498a(drawable)) {
            drawable = drawable.mutate();
        }
        Drawable drawableM69447r = AbstractC21672a.m69447r(drawable);
        AbstractC21672a.m69444o(drawableM69447r, colorStateListM2229m);
        PorterDuff.Mode modeM2231o = m2231o(i11);
        if (modeM2231o != null) {
            AbstractC21672a.m69445p(drawableM69447r, modeM2231o);
        }
        return drawableM69447r;
    }

    /* renamed from: x */
    public boolean m2237x(Context context, int i11, Drawable drawable) {
        f fVar = this.f2354g;
        return fVar != null && fVar.mo2244c(context, i11, drawable);
    }
}
