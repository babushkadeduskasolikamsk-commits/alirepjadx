package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.LocaleList;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.TextView;
import androidx.core.content.res.AbstractC1576a;
import java.lang.ref.WeakReference;
import java.util.Locale;
import p049c3.AbstractC3584c;
import p378l0.AbstractC18824j;

/* renamed from: androidx.appcompat.widget.r */
/* loaded from: classes.dex */
public class C0668r {

    /* renamed from: a */
    public final TextView f2436a;

    /* renamed from: b */
    public C0659m0 f2437b;

    /* renamed from: c */
    public C0659m0 f2438c;

    /* renamed from: d */
    public C0659m0 f2439d;

    /* renamed from: e */
    public C0659m0 f2440e;

    /* renamed from: f */
    public C0659m0 f2441f;

    /* renamed from: g */
    public C0659m0 f2442g;

    /* renamed from: h */
    public C0659m0 f2443h;

    /* renamed from: i */
    public final C0670s f2444i;

    /* renamed from: j */
    public int f2445j = 0;

    /* renamed from: k */
    public int f2446k = -1;

    /* renamed from: l */
    public Typeface f2447l;

    /* renamed from: m */
    public boolean f2448m;

    /* renamed from: androidx.appcompat.widget.r$a */
    public class a extends AbstractC1576a.e {

        /* renamed from: a */
        public final /* synthetic */ int f2449a;

        /* renamed from: b */
        public final /* synthetic */ int f2450b;

        /* renamed from: c */
        public final /* synthetic */ WeakReference f2451c;

        public a(int i11, int i12, WeakReference weakReference) {
            this.f2449a = i11;
            this.f2450b = i12;
            this.f2451c = weakReference;
        }

        @Override // androidx.core.content.res.AbstractC1576a.e
        /* renamed from: f */
        public void mo2401f(int i11) {
        }

        @Override // androidx.core.content.res.AbstractC1576a.e
        /* renamed from: g */
        public void mo2402g(Typeface typeface) {
            int i11;
            if (Build.VERSION.SDK_INT >= 28 && (i11 = this.f2449a) != -1) {
                typeface = f.m2410a(typeface, i11, (this.f2450b & 2) != 0);
            }
            C0668r.this.m2388n(this.f2451c, typeface);
        }
    }

    /* renamed from: androidx.appcompat.widget.r$b */
    /* loaded from: classes3.dex */
    public class b implements Runnable {

        /* renamed from: a */
        public final /* synthetic */ TextView f2453a;

        /* renamed from: b */
        public final /* synthetic */ Typeface f2454b;

        /* renamed from: c */
        public final /* synthetic */ int f2455c;

        public b(TextView textView, Typeface typeface, int i11) {
            this.f2453a = textView;
            this.f2454b = typeface;
            this.f2455c = i11;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f2453a.setTypeface(this.f2454b, this.f2455c);
        }
    }

    /* renamed from: androidx.appcompat.widget.r$c */
    public static class c {
        /* renamed from: a */
        public static Locale m2403a(String str) {
            return Locale.forLanguageTag(str);
        }
    }

    /* renamed from: androidx.appcompat.widget.r$d */
    public static class d {
        /* renamed from: a */
        public static LocaleList m2404a(String str) {
            return LocaleList.forLanguageTags(str);
        }

        /* renamed from: b */
        public static void m2405b(TextView textView, LocaleList localeList) {
            textView.setTextLocales(localeList);
        }
    }

    /* renamed from: androidx.appcompat.widget.r$e */
    public static class e {
        /* renamed from: a */
        public static int m2406a(TextView textView) {
            return textView.getAutoSizeStepGranularity();
        }

        /* renamed from: b */
        public static void m2407b(TextView textView, int i11, int i12, int i13, int i14) {
            textView.setAutoSizeTextTypeUniformWithConfiguration(i11, i12, i13, i14);
        }

        /* renamed from: c */
        public static void m2408c(TextView textView, int[] iArr, int i11) {
            textView.setAutoSizeTextTypeUniformWithPresetSizes(iArr, i11);
        }

        /* renamed from: d */
        public static boolean m2409d(TextView textView, String str) {
            return textView.setFontVariationSettings(str);
        }
    }

    /* renamed from: androidx.appcompat.widget.r$f */
    public static class f {
        /* renamed from: a */
        public static Typeface m2410a(Typeface typeface, int i11, boolean z11) {
            return Typeface.create(typeface, i11, z11);
        }
    }

    public C0668r(TextView textView) {
        this.f2436a = textView;
        this.f2444i = new C0670s(textView);
    }

    /* renamed from: d */
    public static C0659m0 m2372d(Context context, C0646g c0646g, int i11) {
        ColorStateList colorStateListM2254f = c0646g.m2254f(context, i11);
        if (colorStateListM2254f == null) {
            return null;
        }
        C0659m0 c0659m0 = new C0659m0();
        c0659m0.f2421d = true;
        c0659m0.f2418a = colorStateListM2254f;
        return c0659m0;
    }

    /* renamed from: A */
    public void m2373A(int i11, float f11) {
        if (AbstractC0685z0.f2527c || m2386l()) {
            return;
        }
        m2374B(i11, f11);
    }

    /* renamed from: B */
    public final void m2374B(int i11, float f11) {
        this.f2444i.m2430t(i11, f11);
    }

    /* renamed from: C */
    public final void m2375C(Context context, C0663o0 c0663o0) {
        String strM2361o;
        this.f2445j = c0663o0.m2357k(AbstractC18824j.f54807f3, this.f2445j);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 >= 28) {
            int iM2357k = c0663o0.m2357k(AbstractC18824j.f54832k3, -1);
            this.f2446k = iM2357k;
            if (iM2357k != -1) {
                this.f2445j &= 2;
            }
        }
        if (!c0663o0.m2365s(AbstractC18824j.f54827j3) && !c0663o0.m2365s(AbstractC18824j.f54837l3)) {
            if (c0663o0.m2365s(AbstractC18824j.f54802e3)) {
                this.f2448m = false;
                int iM2357k2 = c0663o0.m2357k(AbstractC18824j.f54802e3, 1);
                if (iM2357k2 == 1) {
                    this.f2447l = Typeface.SANS_SERIF;
                    return;
                } else if (iM2357k2 == 2) {
                    this.f2447l = Typeface.SERIF;
                    return;
                } else {
                    if (iM2357k2 != 3) {
                        return;
                    }
                    this.f2447l = Typeface.MONOSPACE;
                    return;
                }
            }
            return;
        }
        this.f2447l = null;
        int i12 = c0663o0.m2365s(AbstractC18824j.f54837l3) ? AbstractC18824j.f54837l3 : AbstractC18824j.f54827j3;
        int i13 = this.f2446k;
        int i14 = this.f2445j;
        if (!context.isRestricted()) {
            try {
                Typeface typefaceM2356j = c0663o0.m2356j(i12, this.f2445j, new a(i13, i14, new WeakReference(this.f2436a)));
                if (typefaceM2356j != null) {
                    if (i11 < 28 || this.f2446k == -1) {
                        this.f2447l = typefaceM2356j;
                    } else {
                        this.f2447l = f.m2410a(Typeface.create(typefaceM2356j, 0), this.f2446k, (this.f2445j & 2) != 0);
                    }
                }
                this.f2448m = this.f2447l == null;
            } catch (Resources.NotFoundException | UnsupportedOperationException unused) {
            }
        }
        if (this.f2447l != null || (strM2361o = c0663o0.m2361o(i12)) == null) {
            return;
        }
        if (Build.VERSION.SDK_INT < 28 || this.f2446k == -1) {
            this.f2447l = Typeface.create(strM2361o, this.f2445j);
        } else {
            this.f2447l = f.m2410a(Typeface.create(strM2361o, 0), this.f2446k, (this.f2445j & 2) != 0);
        }
    }

    /* renamed from: a */
    public final void m2376a(Drawable drawable, C0659m0 c0659m0) {
        if (drawable == null || c0659m0 == null) {
            return;
        }
        C0646g.m2251i(drawable, c0659m0, this.f2436a.getDrawableState());
    }

    /* renamed from: b */
    public void m2377b() {
        if (this.f2437b != null || this.f2438c != null || this.f2439d != null || this.f2440e != null) {
            Drawable[] compoundDrawables = this.f2436a.getCompoundDrawables();
            m2376a(compoundDrawables[0], this.f2437b);
            m2376a(compoundDrawables[1], this.f2438c);
            m2376a(compoundDrawables[2], this.f2439d);
            m2376a(compoundDrawables[3], this.f2440e);
        }
        if (this.f2441f == null && this.f2442g == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative = this.f2436a.getCompoundDrawablesRelative();
        m2376a(compoundDrawablesRelative[0], this.f2441f);
        m2376a(compoundDrawablesRelative[2], this.f2442g);
    }

    /* renamed from: c */
    public void m2378c() {
        this.f2444i.m2413a();
    }

    /* renamed from: e */
    public int m2379e() {
        return this.f2444i.m2418f();
    }

    /* renamed from: f */
    public int m2380f() {
        return this.f2444i.m2419g();
    }

    /* renamed from: g */
    public int m2381g() {
        return this.f2444i.m2420h();
    }

    /* renamed from: h */
    public int[] m2382h() {
        return this.f2444i.m2421i();
    }

    /* renamed from: i */
    public int m2383i() {
        return this.f2444i.m2422j();
    }

    /* renamed from: j */
    public ColorStateList m2384j() {
        C0659m0 c0659m0 = this.f2443h;
        if (c0659m0 != null) {
            return c0659m0.f2418a;
        }
        return null;
    }

    /* renamed from: k */
    public PorterDuff.Mode m2385k() {
        C0659m0 c0659m0 = this.f2443h;
        if (c0659m0 != null) {
            return c0659m0.f2419b;
        }
        return null;
    }

    /* renamed from: l */
    public boolean m2386l() {
        return this.f2444i.m2424n();
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0201  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x0245  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x027e  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x0283  */
    /* JADX WARN: Removed duplicated region for block: B:126:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x029a  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x029f  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x02a8  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x02ad  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x02b6  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:143:0x02d1  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x02f4  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x0306  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x0341  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0351  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x035a  */
    /* JADX WARN: Removed duplicated region for block: B:173:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01cf  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01d6  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x01ed  */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m2387m(android.util.AttributeSet r21, int r22) {
        /*
            Method dump skipped, instructions count: 873
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0668r.m2387m(android.util.AttributeSet, int):void");
    }

    /* renamed from: n */
    public void m2388n(WeakReference weakReference, Typeface typeface) {
        if (this.f2448m) {
            this.f2447l = typeface;
            TextView textView = (TextView) weakReference.get();
            if (textView != null) {
                if (textView.isAttachedToWindow()) {
                    textView.post(new b(textView, typeface, this.f2445j));
                } else {
                    textView.setTypeface(typeface, this.f2445j);
                }
            }
        }
    }

    /* renamed from: o */
    public void m2389o(boolean z11, int i11, int i12, int i13, int i14) {
        if (AbstractC0685z0.f2527c) {
            return;
        }
        m2378c();
    }

    /* renamed from: p */
    public void m2390p() {
        m2377b();
    }

    /* renamed from: q */
    public void m2391q(Context context, int i11) {
        String strM2361o;
        ColorStateList colorStateListM2349c;
        ColorStateList colorStateListM2349c2;
        ColorStateList colorStateListM2349c3;
        C0663o0 c0663o0M2344t = C0663o0.m2344t(context, i11, AbstractC18824j.f54790c3);
        if (c0663o0M2344t.m2365s(AbstractC18824j.f54847n3)) {
            m2393s(c0663o0M2344t.m2347a(AbstractC18824j.f54847n3, false));
        }
        int i12 = Build.VERSION.SDK_INT;
        if (i12 < 23) {
            if (c0663o0M2344t.m2365s(AbstractC18824j.f54812g3) && (colorStateListM2349c3 = c0663o0M2344t.m2349c(AbstractC18824j.f54812g3)) != null) {
                this.f2436a.setTextColor(colorStateListM2349c3);
            }
            if (c0663o0M2344t.m2365s(AbstractC18824j.f54822i3) && (colorStateListM2349c2 = c0663o0M2344t.m2349c(AbstractC18824j.f54822i3)) != null) {
                this.f2436a.setLinkTextColor(colorStateListM2349c2);
            }
            if (c0663o0M2344t.m2365s(AbstractC18824j.f54817h3) && (colorStateListM2349c = c0663o0M2344t.m2349c(AbstractC18824j.f54817h3)) != null) {
                this.f2436a.setHintTextColor(colorStateListM2349c);
            }
        }
        if (c0663o0M2344t.m2365s(AbstractC18824j.f54796d3) && c0663o0M2344t.m2352f(AbstractC18824j.f54796d3, -1) == 0) {
            this.f2436a.setTextSize(0, 0.0f);
        }
        m2375C(context, c0663o0M2344t);
        if (i12 >= 26 && c0663o0M2344t.m2365s(AbstractC18824j.f54842m3) && (strM2361o = c0663o0M2344t.m2361o(AbstractC18824j.f54842m3)) != null) {
            e.m2409d(this.f2436a, strM2361o);
        }
        c0663o0M2344t.m2367x();
        Typeface typeface = this.f2447l;
        if (typeface != null) {
            this.f2436a.setTypeface(typeface, this.f2445j);
        }
    }

    /* renamed from: r */
    public void m2392r(TextView textView, InputConnection inputConnection, EditorInfo editorInfo) {
        if (Build.VERSION.SDK_INT >= 30 || inputConnection == null) {
            return;
        }
        AbstractC3584c.m15636f(editorInfo, textView.getText());
    }

    /* renamed from: s */
    public void m2393s(boolean z11) {
        this.f2436a.setAllCaps(z11);
    }

    /* renamed from: t */
    public void m2394t(int i11, int i12, int i13, int i14) {
        this.f2444i.m2426p(i11, i12, i13, i14);
    }

    /* renamed from: u */
    public void m2395u(int[] iArr, int i11) {
        this.f2444i.m2427q(iArr, i11);
    }

    /* renamed from: v */
    public void m2396v(int i11) {
        this.f2444i.m2428r(i11);
    }

    /* renamed from: w */
    public void m2397w(ColorStateList colorStateList) {
        if (this.f2443h == null) {
            this.f2443h = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2443h;
        c0659m0.f2418a = colorStateList;
        c0659m0.f2421d = colorStateList != null;
        m2400z();
    }

    /* renamed from: x */
    public void m2398x(PorterDuff.Mode mode) {
        if (this.f2443h == null) {
            this.f2443h = new C0659m0();
        }
        C0659m0 c0659m0 = this.f2443h;
        c0659m0.f2419b = mode;
        c0659m0.f2420c = mode != null;
        m2400z();
    }

    /* renamed from: y */
    public final void m2399y(Drawable drawable, Drawable drawable2, Drawable drawable3, Drawable drawable4, Drawable drawable5, Drawable drawable6) {
        if (drawable5 != null || drawable6 != null) {
            Drawable[] compoundDrawablesRelative = this.f2436a.getCompoundDrawablesRelative();
            if (drawable5 == null) {
                drawable5 = compoundDrawablesRelative[0];
            }
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative[1];
            }
            if (drawable6 == null) {
                drawable6 = compoundDrawablesRelative[2];
            }
            TextView textView = this.f2436a;
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative[3];
            }
            textView.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable5, drawable2, drawable6, drawable4);
            return;
        }
        if (drawable == null && drawable2 == null && drawable3 == null && drawable4 == null) {
            return;
        }
        Drawable[] compoundDrawablesRelative2 = this.f2436a.getCompoundDrawablesRelative();
        Drawable drawable7 = compoundDrawablesRelative2[0];
        if (drawable7 != null || compoundDrawablesRelative2[2] != null) {
            if (drawable2 == null) {
                drawable2 = compoundDrawablesRelative2[1];
            }
            if (drawable4 == null) {
                drawable4 = compoundDrawablesRelative2[3];
            }
            this.f2436a.setCompoundDrawablesRelativeWithIntrinsicBounds(drawable7, drawable2, compoundDrawablesRelative2[2], drawable4);
            return;
        }
        Drawable[] compoundDrawables = this.f2436a.getCompoundDrawables();
        TextView textView2 = this.f2436a;
        if (drawable == null) {
            drawable = compoundDrawables[0];
        }
        if (drawable2 == null) {
            drawable2 = compoundDrawables[1];
        }
        if (drawable3 == null) {
            drawable3 = compoundDrawables[2];
        }
        if (drawable4 == null) {
            drawable4 = compoundDrawables[3];
        }
        textView2.setCompoundDrawablesWithIntrinsicBounds(drawable, drawable2, drawable3, drawable4);
    }

    /* renamed from: z */
    public final void m2400z() {
        C0659m0 c0659m0 = this.f2443h;
        this.f2437b = c0659m0;
        this.f2438c = c0659m0;
        this.f2439d = c0659m0;
        this.f2440e = c0659m0;
        this.f2441f = c0659m0;
        this.f2442g = c0659m0;
    }
}
