package p419n0;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Outline;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.util.SparseArray;
import androidx.annotation.ColorInt;
import androidx.annotation.NonNull;
import java.lang.reflect.InvocationTargetException;
import kotlin.KotlinVersion;
import p613t2.AbstractC21672a;

/* renamed from: n0.b */
/* loaded from: classes3.dex */
public abstract class AbstractC19264b extends Drawable implements Drawable.Callback {

    /* renamed from: a */
    public d f56428a;

    /* renamed from: b */
    public Rect f56429b;

    /* renamed from: c */
    public Drawable f56430c;

    /* renamed from: d */
    public Drawable f56431d;

    /* renamed from: f */
    public boolean f56433f;

    /* renamed from: h */
    public boolean f56435h;

    /* renamed from: i */
    public Runnable f56436i;

    /* renamed from: j */
    public long f56437j;

    /* renamed from: k */
    public long f56438k;

    /* renamed from: l */
    public c f56439l;

    /* renamed from: e */
    public int f56432e = KotlinVersion.MAX_COMPONENT_VALUE;

    /* renamed from: g */
    public int f56434g = -1;

    /* renamed from: n0.b$a */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC19264b.this.m61861a(true);
            AbstractC19264b.this.invalidateSelf();
        }
    }

    /* renamed from: n0.b$b */
    public static class b {
        /* renamed from: a */
        public static boolean m61866a(Drawable.ConstantState constantState) {
            return constantState.canApplyTheme();
        }

        /* renamed from: b */
        public static void m61867b(Drawable drawable, Outline outline) {
            drawable.getOutline(outline);
        }

        /* renamed from: c */
        public static Resources m61868c(Resources.Theme theme) {
            return theme.getResources();
        }
    }

    /* renamed from: n0.b$d */
    public static abstract class d extends Drawable.ConstantState {

        /* renamed from: A */
        public int f56442A;

        /* renamed from: B */
        public int f56443B;

        /* renamed from: C */
        public boolean f56444C;

        /* renamed from: D */
        public ColorFilter f56445D;

        /* renamed from: E */
        public boolean f56446E;

        /* renamed from: F */
        public ColorStateList f56447F;

        /* renamed from: G */
        public PorterDuff.Mode f56448G;

        /* renamed from: H */
        public boolean f56449H;

        /* renamed from: I */
        public boolean f56450I;

        /* renamed from: a */
        public final AbstractC19264b f56451a;

        /* renamed from: b */
        public Resources f56452b;

        /* renamed from: c */
        public int f56453c;

        /* renamed from: d */
        public int f56454d;

        /* renamed from: e */
        public int f56455e;

        /* renamed from: f */
        public SparseArray f56456f;

        /* renamed from: g */
        public Drawable[] f56457g;

        /* renamed from: h */
        public int f56458h;

        /* renamed from: i */
        public boolean f56459i;

        /* renamed from: j */
        public boolean f56460j;

        /* renamed from: k */
        public Rect f56461k;

        /* renamed from: l */
        public boolean f56462l;

        /* renamed from: m */
        public boolean f56463m;

        /* renamed from: n */
        public int f56464n;

        /* renamed from: o */
        public int f56465o;

        /* renamed from: p */
        public int f56466p;

        /* renamed from: q */
        public int f56467q;

        /* renamed from: r */
        public boolean f56468r;

        /* renamed from: s */
        public int f56469s;

        /* renamed from: t */
        public boolean f56470t;

        /* renamed from: u */
        public boolean f56471u;

        /* renamed from: v */
        public boolean f56472v;

        /* renamed from: w */
        public boolean f56473w;

        /* renamed from: x */
        public boolean f56474x;

        /* renamed from: y */
        public boolean f56475y;

        /* renamed from: z */
        public int f56476z;

        public d(d dVar, AbstractC19264b abstractC19264b, Resources resources) {
            this.f56459i = false;
            this.f56462l = false;
            this.f56474x = true;
            this.f56442A = 0;
            this.f56443B = 0;
            this.f56451a = abstractC19264b;
            this.f56452b = resources != null ? resources : dVar != null ? dVar.f56452b : null;
            int iM61860e = AbstractC19264b.m61860e(resources, dVar != null ? dVar.f56453c : 0);
            this.f56453c = iM61860e;
            if (dVar == null) {
                this.f56457g = new Drawable[10];
                this.f56458h = 0;
                return;
            }
            this.f56454d = dVar.f56454d;
            this.f56455e = dVar.f56455e;
            this.f56472v = true;
            this.f56473w = true;
            this.f56459i = dVar.f56459i;
            this.f56462l = dVar.f56462l;
            this.f56474x = dVar.f56474x;
            this.f56475y = dVar.f56475y;
            this.f56476z = dVar.f56476z;
            this.f56442A = dVar.f56442A;
            this.f56443B = dVar.f56443B;
            this.f56444C = dVar.f56444C;
            this.f56445D = dVar.f56445D;
            this.f56446E = dVar.f56446E;
            this.f56447F = dVar.f56447F;
            this.f56448G = dVar.f56448G;
            this.f56449H = dVar.f56449H;
            this.f56450I = dVar.f56450I;
            if (dVar.f56453c == iM61860e) {
                if (dVar.f56460j) {
                    this.f56461k = dVar.f56461k != null ? new Rect(dVar.f56461k) : null;
                    this.f56460j = true;
                }
                if (dVar.f56463m) {
                    this.f56464n = dVar.f56464n;
                    this.f56465o = dVar.f56465o;
                    this.f56466p = dVar.f56466p;
                    this.f56467q = dVar.f56467q;
                    this.f56463m = true;
                }
            }
            if (dVar.f56468r) {
                this.f56469s = dVar.f56469s;
                this.f56468r = true;
            }
            if (dVar.f56470t) {
                this.f56471u = dVar.f56471u;
                this.f56470t = true;
            }
            Drawable[] drawableArr = dVar.f56457g;
            this.f56457g = new Drawable[drawableArr.length];
            this.f56458h = dVar.f56458h;
            SparseArray sparseArray = dVar.f56456f;
            if (sparseArray != null) {
                this.f56456f = sparseArray.clone();
            } else {
                this.f56456f = new SparseArray(this.f56458h);
            }
            int i11 = this.f56458h;
            for (int i12 = 0; i12 < i11; i12++) {
                Drawable drawable = drawableArr[i12];
                if (drawable != null) {
                    Drawable.ConstantState constantState = drawable.getConstantState();
                    if (constantState != null) {
                        this.f56456f.put(i12, constantState);
                    } else {
                        this.f56457g[i12] = drawableArr[i12];
                    }
                }
            }
        }

        /* renamed from: a */
        public final int m61871a(Drawable drawable) {
            int i11 = this.f56458h;
            if (i11 >= this.f56457g.length) {
                mo61885o(i11, i11 + 10);
            }
            drawable.mutate();
            drawable.setVisible(false, true);
            drawable.setCallback(this.f56451a);
            this.f56457g[i11] = drawable;
            this.f56458h++;
            this.f56455e = drawable.getChangingConfigurations() | this.f56455e;
            m61886p();
            this.f56461k = null;
            this.f56460j = false;
            this.f56463m = false;
            this.f56472v = false;
            return i11;
        }

        /* renamed from: b */
        public final void m61872b(Resources.Theme theme) {
            if (theme != null) {
                m61875e();
                int i11 = this.f56458h;
                Drawable[] drawableArr = this.f56457g;
                for (int i12 = 0; i12 < i11; i12++) {
                    Drawable drawable = drawableArr[i12];
                    if (drawable != null && AbstractC21672a.m69431b(drawable)) {
                        AbstractC21672a.m69430a(drawableArr[i12], theme);
                        this.f56455e |= drawableArr[i12].getChangingConfigurations();
                    }
                }
                m61894y(b.m61868c(theme));
            }
        }

        /* renamed from: c */
        public boolean m61873c() {
            if (this.f56472v) {
                return this.f56473w;
            }
            m61875e();
            this.f56472v = true;
            int i11 = this.f56458h;
            Drawable[] drawableArr = this.f56457g;
            for (int i12 = 0; i12 < i11; i12++) {
                if (drawableArr[i12].getConstantState() == null) {
                    this.f56473w = false;
                    return false;
                }
            }
            this.f56473w = true;
            return true;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public boolean canApplyTheme() {
            int i11 = this.f56458h;
            Drawable[] drawableArr = this.f56457g;
            for (int i12 = 0; i12 < i11; i12++) {
                Drawable drawable = drawableArr[i12];
                if (drawable == null) {
                    Drawable.ConstantState constantState = (Drawable.ConstantState) this.f56456f.get(i12);
                    if (constantState != null && b.m61866a(constantState)) {
                        return true;
                    }
                } else if (AbstractC21672a.m69431b(drawable)) {
                    return true;
                }
            }
            return false;
        }

        /* renamed from: d */
        public void m61874d() {
            this.f56463m = true;
            m61875e();
            int i11 = this.f56458h;
            Drawable[] drawableArr = this.f56457g;
            this.f56465o = -1;
            this.f56464n = -1;
            this.f56467q = 0;
            this.f56466p = 0;
            for (int i12 = 0; i12 < i11; i12++) {
                Drawable drawable = drawableArr[i12];
                int intrinsicWidth = drawable.getIntrinsicWidth();
                if (intrinsicWidth > this.f56464n) {
                    this.f56464n = intrinsicWidth;
                }
                int intrinsicHeight = drawable.getIntrinsicHeight();
                if (intrinsicHeight > this.f56465o) {
                    this.f56465o = intrinsicHeight;
                }
                int minimumWidth = drawable.getMinimumWidth();
                if (minimumWidth > this.f56466p) {
                    this.f56466p = minimumWidth;
                }
                int minimumHeight = drawable.getMinimumHeight();
                if (minimumHeight > this.f56467q) {
                    this.f56467q = minimumHeight;
                }
            }
        }

        /* renamed from: e */
        public final void m61875e() {
            SparseArray sparseArray = this.f56456f;
            if (sparseArray != null) {
                int size = sparseArray.size();
                for (int i11 = 0; i11 < size; i11++) {
                    this.f56457g[this.f56456f.keyAt(i11)] = m61888s(((Drawable.ConstantState) this.f56456f.valueAt(i11)).newDrawable(this.f56452b));
                }
                this.f56456f = null;
            }
        }

        /* renamed from: f */
        public final int m61876f() {
            return this.f56457g.length;
        }

        /* renamed from: g */
        public final Drawable m61877g(int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            int iIndexOfKey;
            Drawable drawable = this.f56457g[i11];
            if (drawable != null) {
                return drawable;
            }
            SparseArray sparseArray = this.f56456f;
            if (sparseArray == null || (iIndexOfKey = sparseArray.indexOfKey(i11)) < 0) {
                return null;
            }
            Drawable drawableM61888s = m61888s(((Drawable.ConstantState) this.f56456f.valueAt(iIndexOfKey)).newDrawable(this.f56452b));
            this.f56457g[i11] = drawableM61888s;
            this.f56456f.removeAt(iIndexOfKey);
            if (this.f56456f.size() == 0) {
                this.f56456f = null;
            }
            return drawableM61888s;
        }

        @Override // android.graphics.drawable.Drawable.ConstantState
        public int getChangingConfigurations() {
            return this.f56454d | this.f56455e;
        }

        /* renamed from: h */
        public final int m61878h() {
            return this.f56458h;
        }

        /* renamed from: i */
        public final int m61879i() {
            if (!this.f56463m) {
                m61874d();
            }
            return this.f56465o;
        }

        /* renamed from: j */
        public final int m61880j() {
            if (!this.f56463m) {
                m61874d();
            }
            return this.f56467q;
        }

        /* renamed from: k */
        public final int m61881k() {
            if (!this.f56463m) {
                m61874d();
            }
            return this.f56466p;
        }

        /* renamed from: l */
        public final Rect m61882l() {
            Rect rect = null;
            if (this.f56459i) {
                return null;
            }
            Rect rect2 = this.f56461k;
            if (rect2 != null || this.f56460j) {
                return rect2;
            }
            m61875e();
            Rect rect3 = new Rect();
            int i11 = this.f56458h;
            Drawable[] drawableArr = this.f56457g;
            for (int i12 = 0; i12 < i11; i12++) {
                if (drawableArr[i12].getPadding(rect3)) {
                    if (rect == null) {
                        rect = new Rect(0, 0, 0, 0);
                    }
                    int i13 = rect3.left;
                    if (i13 > rect.left) {
                        rect.left = i13;
                    }
                    int i14 = rect3.top;
                    if (i14 > rect.top) {
                        rect.top = i14;
                    }
                    int i15 = rect3.right;
                    if (i15 > rect.right) {
                        rect.right = i15;
                    }
                    int i16 = rect3.bottom;
                    if (i16 > rect.bottom) {
                        rect.bottom = i16;
                    }
                }
            }
            this.f56460j = true;
            this.f56461k = rect;
            return rect;
        }

        /* renamed from: m */
        public final int m61883m() {
            if (!this.f56463m) {
                m61874d();
            }
            return this.f56464n;
        }

        /* renamed from: n */
        public final int m61884n() {
            if (this.f56468r) {
                return this.f56469s;
            }
            m61875e();
            int i11 = this.f56458h;
            Drawable[] drawableArr = this.f56457g;
            int opacity = i11 > 0 ? drawableArr[0].getOpacity() : -2;
            for (int i12 = 1; i12 < i11; i12++) {
                opacity = Drawable.resolveOpacity(opacity, drawableArr[i12].getOpacity());
            }
            this.f56469s = opacity;
            this.f56468r = true;
            return opacity;
        }

        /* renamed from: o */
        public void mo61885o(int i11, int i12) {
            Drawable[] drawableArr = new Drawable[i12];
            Drawable[] drawableArr2 = this.f56457g;
            if (drawableArr2 != null) {
                System.arraycopy(drawableArr2, 0, drawableArr, 0, i11);
            }
            this.f56457g = drawableArr;
        }

        /* renamed from: p */
        public void m61886p() {
            this.f56468r = false;
            this.f56470t = false;
        }

        /* renamed from: q */
        public final boolean m61887q() {
            return this.f56462l;
        }

        /* renamed from: r */
        public abstract void mo61855r();

        /* renamed from: s */
        public final Drawable m61888s(Drawable drawable) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
            if (Build.VERSION.SDK_INT >= 23) {
                AbstractC21672a.m69442m(drawable, this.f56476z);
            }
            Drawable drawableMutate = drawable.mutate();
            drawableMutate.setCallback(this.f56451a);
            return drawableMutate;
        }

        /* renamed from: t */
        public final void m61889t(boolean z11) {
            this.f56462l = z11;
        }

        /* renamed from: u */
        public final void m61890u(int i11) {
            this.f56442A = i11;
        }

        /* renamed from: v */
        public final void m61891v(int i11) {
            this.f56443B = i11;
        }

        /* renamed from: w */
        public final boolean m61892w(int i11, int i12) {
            int i13 = this.f56458h;
            Drawable[] drawableArr = this.f56457g;
            boolean z11 = false;
            for (int i14 = 0; i14 < i13; i14++) {
                Drawable drawable = drawableArr[i14];
                if (drawable != null) {
                    boolean zM69442m = Build.VERSION.SDK_INT >= 23 ? AbstractC21672a.m69442m(drawable, i11) : false;
                    if (i14 == i12) {
                        z11 = zM69442m;
                    }
                }
            }
            this.f56476z = i11;
            return z11;
        }

        /* renamed from: x */
        public final void m61893x(boolean z11) {
            this.f56459i = z11;
        }

        /* renamed from: y */
        public final void m61894y(Resources resources) {
            if (resources != null) {
                this.f56452b = resources;
                int iM61860e = AbstractC19264b.m61860e(resources, this.f56453c);
                int i11 = this.f56453c;
                this.f56453c = iM61860e;
                if (i11 != iM61860e) {
                    this.f56463m = false;
                    this.f56460j = false;
                }
            }
        }
    }

    /* renamed from: e */
    public static int m61860e(Resources resources, int i11) {
        if (resources != null) {
            i11 = resources.getDisplayMetrics().densityDpi;
        }
        if (i11 == 0) {
            return 160;
        }
        return i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x006a A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[ADDED_TO_REGION, RETURN, SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void m61861a(boolean r14) {
        /*
            r13 = this;
            r0 = 1
            r13.f56433f = r0
            long r1 = android.os.SystemClock.uptimeMillis()
            android.graphics.drawable.Drawable r3 = r13.f56430c
            r4 = 255(0xff, double:1.26E-321)
            r6 = 0
            r8 = 0
            if (r3 == 0) goto L38
            long r9 = r13.f56437j
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 == 0) goto L3a
            int r11 = (r9 > r1 ? 1 : (r9 == r1 ? 0 : -1))
            if (r11 > 0) goto L22
            int r9 = r13.f56432e
            r3.setAlpha(r9)
            r13.f56437j = r6
            goto L3a
        L22:
            long r9 = r9 - r1
            long r9 = r9 * r4
            int r10 = (int) r9
            n0.b$d r9 = r13.f56428a
            int r9 = r9.f56442A
            int r10 = r10 / r9
            int r9 = 255 - r10
            int r10 = r13.f56432e
            int r9 = r9 * r10
            int r9 = r9 / 255
            r3.setAlpha(r9)
            r3 = 1
            goto L3b
        L38:
            r13.f56437j = r6
        L3a:
            r3 = 0
        L3b:
            android.graphics.drawable.Drawable r9 = r13.f56431d
            if (r9 == 0) goto L65
            long r10 = r13.f56438k
            int r12 = (r10 > r6 ? 1 : (r10 == r6 ? 0 : -1))
            if (r12 == 0) goto L67
            int r12 = (r10 > r1 ? 1 : (r10 == r1 ? 0 : -1))
            if (r12 > 0) goto L52
            r9.setVisible(r8, r8)
            r0 = 0
            r13.f56431d = r0
            r13.f56438k = r6
            goto L67
        L52:
            long r10 = r10 - r1
            long r10 = r10 * r4
            int r3 = (int) r10
            n0.b$d r4 = r13.f56428a
            int r4 = r4.f56443B
            int r3 = r3 / r4
            int r4 = r13.f56432e
            int r3 = r3 * r4
            int r3 = r3 / 255
            r9.setAlpha(r3)
            goto L68
        L65:
            r13.f56438k = r6
        L67:
            r0 = r3
        L68:
            if (r14 == 0) goto L74
            if (r0 == 0) goto L74
            java.lang.Runnable r14 = r13.f56436i
            r3 = 16
            long r1 = r1 + r3
            r13.scheduleSelf(r14, r1)
        L74:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: p419n0.AbstractC19264b.m61861a(boolean):void");
    }

    @Override // android.graphics.drawable.Drawable
    public void applyTheme(Resources.Theme theme) {
        this.f56428a.m61872b(theme);
    }

    /* renamed from: b */
    public abstract d mo61837b();

    /* renamed from: c */
    public final void m61862c(Drawable drawable) {
        if (this.f56439l == null) {
            this.f56439l = new c();
        }
        drawable.setCallback(this.f56439l.m61870b(drawable.getCallback()));
        try {
            if (this.f56428a.f56442A <= 0 && this.f56433f) {
                drawable.setAlpha(this.f56432e);
            }
            d dVar = this.f56428a;
            if (dVar.f56446E) {
                drawable.setColorFilter(dVar.f56445D);
            } else {
                if (dVar.f56449H) {
                    AbstractC21672a.m69444o(drawable, dVar.f56447F);
                }
                d dVar2 = this.f56428a;
                if (dVar2.f56450I) {
                    AbstractC21672a.m69445p(drawable, dVar2.f56448G);
                }
            }
            drawable.setVisible(isVisible(), true);
            drawable.setDither(this.f56428a.f56474x);
            drawable.setState(getState());
            drawable.setLevel(getLevel());
            drawable.setBounds(getBounds());
            if (Build.VERSION.SDK_INT >= 23) {
                AbstractC21672a.m69442m(drawable, AbstractC21672a.m69435f(this));
            }
            AbstractC21672a.m69439j(drawable, this.f56428a.f56444C);
            Rect rect = this.f56429b;
            if (rect != null) {
                AbstractC21672a.m69441l(drawable, rect.left, rect.top, rect.right, rect.bottom);
            }
            drawable.setCallback(this.f56439l.m61869a());
        } catch (Throwable th2) {
            drawable.setCallback(this.f56439l.m61869a());
            throw th2;
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean canApplyTheme() {
        return this.f56428a.canApplyTheme();
    }

    /* renamed from: d */
    public final boolean m61863d() {
        return isAutoMirrored() && AbstractC21672a.m69435f(this) == 1;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            drawable.draw(canvas);
        }
        Drawable drawable2 = this.f56431d;
        if (drawable2 != null) {
            drawable2.draw(canvas);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean m61864f(int r10) throws java.lang.IllegalAccessException, java.lang.NoSuchMethodException, java.lang.SecurityException, java.lang.IllegalArgumentException, java.lang.reflect.InvocationTargetException {
        /*
            r9 = this;
            int r0 = r9.f56434g
            r1 = 0
            if (r10 != r0) goto L6
            return r1
        L6:
            long r2 = android.os.SystemClock.uptimeMillis()
            n0.b$d r0 = r9.f56428a
            int r0 = r0.f56443B
            r4 = 0
            r5 = 0
            if (r0 <= 0) goto L2e
            android.graphics.drawable.Drawable r0 = r9.f56431d
            if (r0 == 0) goto L1a
            r0.setVisible(r1, r1)
        L1a:
            android.graphics.drawable.Drawable r0 = r9.f56430c
            if (r0 == 0) goto L29
            r9.f56431d = r0
            n0.b$d r0 = r9.f56428a
            int r0 = r0.f56443B
            long r0 = (long) r0
            long r0 = r0 + r2
            r9.f56438k = r0
            goto L35
        L29:
            r9.f56431d = r4
            r9.f56438k = r5
            goto L35
        L2e:
            android.graphics.drawable.Drawable r0 = r9.f56430c
            if (r0 == 0) goto L35
            r0.setVisible(r1, r1)
        L35:
            if (r10 < 0) goto L55
            n0.b$d r0 = r9.f56428a
            int r1 = r0.f56458h
            if (r10 >= r1) goto L55
            android.graphics.drawable.Drawable r0 = r0.m61877g(r10)
            r9.f56430c = r0
            r9.f56434g = r10
            if (r0 == 0) goto L5a
            n0.b$d r10 = r9.f56428a
            int r10 = r10.f56442A
            if (r10 <= 0) goto L51
            long r7 = (long) r10
            long r2 = r2 + r7
            r9.f56437j = r2
        L51:
            r9.m61862c(r0)
            goto L5a
        L55:
            r9.f56430c = r4
            r10 = -1
            r9.f56434g = r10
        L5a:
            long r0 = r9.f56437j
            r10 = 1
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 != 0) goto L67
            long r0 = r9.f56438k
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 == 0) goto L79
        L67:
            java.lang.Runnable r0 = r9.f56436i
            if (r0 != 0) goto L73
            n0.b$a r0 = new n0.b$a
            r0.<init>()
            r9.f56436i = r0
            goto L76
        L73:
            r9.unscheduleSelf(r0)
        L76:
            r9.m61861a(r10)
        L79:
            r9.invalidateSelf()
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: p419n0.AbstractC19264b.m61864f(int):boolean");
    }

    /* renamed from: g */
    public final void m61865g(Resources resources) {
        this.f56428a.m61894y(resources);
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f56432e;
    }

    @Override // android.graphics.drawable.Drawable
    public int getChangingConfigurations() {
        return super.getChangingConfigurations() | this.f56428a.getChangingConfigurations();
    }

    @Override // android.graphics.drawable.Drawable
    public final Drawable.ConstantState getConstantState() {
        if (!this.f56428a.m61873c()) {
            return null;
        }
        this.f56428a.f56454d = getChangingConfigurations();
        return this.f56428a;
    }

    @Override // android.graphics.drawable.Drawable
    @NonNull
    public Drawable getCurrent() {
        return this.f56430c;
    }

    public int getCurrentIndex() {
        return this.f56434g;
    }

    @Override // android.graphics.drawable.Drawable
    public void getHotspotBounds(Rect rect) {
        Rect rect2 = this.f56429b;
        if (rect2 != null) {
            rect.set(rect2);
        } else {
            super.getHotspotBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        if (this.f56428a.m61887q()) {
            return this.f56428a.m61879i();
        }
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            return drawable.getIntrinsicHeight();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        if (this.f56428a.m61887q()) {
            return this.f56428a.m61883m();
        }
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            return drawable.getIntrinsicWidth();
        }
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumHeight() {
        if (this.f56428a.m61887q()) {
            return this.f56428a.m61880j();
        }
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            return drawable.getMinimumHeight();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getMinimumWidth() {
        if (this.f56428a.m61887q()) {
            return this.f56428a.m61881k();
        }
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            return drawable.getMinimumWidth();
        }
        return 0;
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        Drawable drawable = this.f56430c;
        if (drawable == null || !drawable.isVisible()) {
            return -2;
        }
        return this.f56428a.m61884n();
    }

    @Override // android.graphics.drawable.Drawable
    public void getOutline(Outline outline) {
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            b.m61867b(drawable, outline);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean getPadding(Rect rect) {
        boolean padding;
        Rect rectM61882l = this.f56428a.m61882l();
        if (rectM61882l != null) {
            rect.set(rectM61882l);
            padding = (rectM61882l.right | ((rectM61882l.left | rectM61882l.top) | rectM61882l.bottom)) != 0;
        } else {
            Drawable drawable = this.f56430c;
            padding = drawable != null ? drawable.getPadding(rect) : super.getPadding(rect);
        }
        if (m61863d()) {
            int i11 = rect.left;
            rect.left = rect.right;
            rect.right = i11;
        }
        return padding;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void invalidateDrawable(Drawable drawable) {
        d dVar = this.f56428a;
        if (dVar != null) {
            dVar.m61886p();
        }
        if (drawable != this.f56430c || getCallback() == null) {
            return;
        }
        getCallback().invalidateDrawable(this);
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isAutoMirrored() {
        return this.f56428a.f56444C;
    }

    @Override // android.graphics.drawable.Drawable
    public void jumpToCurrentState() {
        boolean z11;
        Drawable drawable = this.f56431d;
        boolean z12 = true;
        if (drawable != null) {
            drawable.jumpToCurrentState();
            this.f56431d = null;
            z11 = true;
        } else {
            z11 = false;
        }
        Drawable drawable2 = this.f56430c;
        if (drawable2 != null) {
            drawable2.jumpToCurrentState();
            if (this.f56433f) {
                this.f56430c.setAlpha(this.f56432e);
            }
        }
        if (this.f56438k != 0) {
            this.f56438k = 0L;
            z11 = true;
        }
        if (this.f56437j != 0) {
            this.f56437j = 0L;
        } else {
            z12 = z11;
        }
        if (z12) {
            invalidateSelf();
        }
    }

    @Override // android.graphics.drawable.Drawable
    public Drawable mutate() throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        if (!this.f56435h && super.mutate() == this) {
            d dVarMo61837b = mo61837b();
            dVarMo61837b.mo61855r();
            setConstantState(dVarMo61837b);
            this.f56435h = true;
        }
        return this;
    }

    @Override // android.graphics.drawable.Drawable
    public void onBoundsChange(Rect rect) {
        Drawable drawable = this.f56431d;
        if (drawable != null) {
            drawable.setBounds(rect);
        }
        Drawable drawable2 = this.f56430c;
        if (drawable2 != null) {
            drawable2.setBounds(rect);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLayoutDirectionChanged(int i11) {
        return this.f56428a.m61892w(i11, getCurrentIndex());
    }

    @Override // android.graphics.drawable.Drawable
    public boolean onLevelChange(int i11) {
        Drawable drawable = this.f56431d;
        if (drawable != null) {
            return drawable.setLevel(i11);
        }
        Drawable drawable2 = this.f56430c;
        if (drawable2 != null) {
            return drawable2.setLevel(i11);
        }
        return false;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
        if (drawable != this.f56430c || getCallback() == null) {
            return;
        }
        getCallback().scheduleDrawable(this, runnable, j11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i11) {
        if (this.f56433f && this.f56432e == i11) {
            return;
        }
        this.f56433f = true;
        this.f56432e = i11;
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            if (this.f56437j == 0) {
                drawable.setAlpha(i11);
            } else {
                m61861a(false);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setAutoMirrored(boolean z11) {
        d dVar = this.f56428a;
        if (dVar.f56444C != z11) {
            dVar.f56444C = z11;
            Drawable drawable = this.f56430c;
            if (drawable != null) {
                AbstractC21672a.m69439j(drawable, z11);
            }
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
        d dVar = this.f56428a;
        dVar.f56446E = true;
        if (dVar.f56445D != colorFilter) {
            dVar.f56445D = colorFilter;
            Drawable drawable = this.f56430c;
            if (drawable != null) {
                drawable.setColorFilter(colorFilter);
            }
        }
    }

    public void setConstantState(d dVar) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        this.f56428a = dVar;
        int i11 = this.f56434g;
        if (i11 >= 0) {
            Drawable drawableM61877g = dVar.m61877g(i11);
            this.f56430c = drawableM61877g;
            if (drawableM61877g != null) {
                m61862c(drawableM61877g);
            }
        }
        this.f56431d = null;
    }

    public void setCurrentIndex(int i11) throws IllegalAccessException, NoSuchMethodException, SecurityException, IllegalArgumentException, InvocationTargetException {
        m61864f(i11);
    }

    @Override // android.graphics.drawable.Drawable
    public void setDither(boolean z11) {
        d dVar = this.f56428a;
        if (dVar.f56474x != z11) {
            dVar.f56474x = z11;
            Drawable drawable = this.f56430c;
            if (drawable != null) {
                drawable.setDither(z11);
            }
        }
    }

    public void setEnterFadeDuration(int i11) {
        this.f56428a.f56442A = i11;
    }

    public void setExitFadeDuration(int i11) {
        this.f56428a.f56443B = i11;
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspot(float f11, float f12) {
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            AbstractC21672a.m69440k(drawable, f11, f12);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setHotspotBounds(int i11, int i12, int i13, int i14) {
        Rect rect = this.f56429b;
        if (rect == null) {
            this.f56429b = new Rect(i11, i12, i13, i14);
        } else {
            rect.set(i11, i12, i13, i14);
        }
        Drawable drawable = this.f56430c;
        if (drawable != null) {
            AbstractC21672a.m69441l(drawable, i11, i12, i13, i14);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTint(@ColorInt int i11) {
        setTintList(ColorStateList.valueOf(i11));
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintList(ColorStateList colorStateList) {
        d dVar = this.f56428a;
        dVar.f56449H = true;
        if (dVar.f56447F != colorStateList) {
            dVar.f56447F = colorStateList;
            AbstractC21672a.m69444o(this.f56430c, colorStateList);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public void setTintMode(@NonNull PorterDuff.Mode mode) {
        d dVar = this.f56428a;
        dVar.f56450I = true;
        if (dVar.f56448G != mode) {
            dVar.f56448G = mode;
            AbstractC21672a.m69445p(this.f56430c, mode);
        }
    }

    @Override // android.graphics.drawable.Drawable
    public boolean setVisible(boolean z11, boolean z12) {
        boolean visible = super.setVisible(z11, z12);
        Drawable drawable = this.f56431d;
        if (drawable != null) {
            drawable.setVisible(z11, z12);
        }
        Drawable drawable2 = this.f56430c;
        if (drawable2 != null) {
            drawable2.setVisible(z11, z12);
        }
        return visible;
    }

    @Override // android.graphics.drawable.Drawable.Callback
    public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
        if (drawable != this.f56430c || getCallback() == null) {
            return;
        }
        getCallback().unscheduleDrawable(this, runnable);
    }

    /* renamed from: n0.b$c */
    public static class c implements Drawable.Callback {

        /* renamed from: a */
        public Drawable.Callback f56441a;

        /* renamed from: a */
        public Drawable.Callback m61869a() {
            Drawable.Callback callback = this.f56441a;
            this.f56441a = null;
            return callback;
        }

        /* renamed from: b */
        public c m61870b(Drawable.Callback callback) {
            this.f56441a = callback;
            return this;
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void scheduleDrawable(Drawable drawable, Runnable runnable, long j11) {
            Drawable.Callback callback = this.f56441a;
            if (callback != null) {
                callback.scheduleDrawable(drawable, runnable, j11);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void unscheduleDrawable(Drawable drawable, Runnable runnable) {
            Drawable.Callback callback = this.f56441a;
            if (callback != null) {
                callback.unscheduleDrawable(drawable, runnable);
            }
        }

        @Override // android.graphics.drawable.Drawable.Callback
        public void invalidateDrawable(Drawable drawable) {
        }
    }
}
