package androidx.appcompat.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.AdapterView;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.core.view.C1683i0;
import androidx.core.widget.C1729f;
import com.p125uc.webview.export.extension.UCCore;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import p378l0.AbstractC18815a;
import p419n0.AbstractC19265c;
import p613t2.AbstractC21672a;

/* renamed from: androidx.appcompat.widget.a0 */
/* loaded from: classes3.dex */
public class C0635a0 extends ListView {

    /* renamed from: a */
    public final Rect f2289a;

    /* renamed from: b */
    public int f2290b;

    /* renamed from: c */
    public int f2291c;

    /* renamed from: d */
    public int f2292d;

    /* renamed from: e */
    public int f2293e;

    /* renamed from: f */
    public int f2294f;

    /* renamed from: g */
    public d f2295g;

    /* renamed from: h */
    public boolean f2296h;

    /* renamed from: i */
    public boolean f2297i;

    /* renamed from: j */
    public boolean f2298j;

    /* renamed from: k */
    public C1683i0 f2299k;

    /* renamed from: l */
    public C1729f f2300l;

    /* renamed from: m */
    public f f2301m;

    /* renamed from: androidx.appcompat.widget.a0$a */
    public static class a {
        /* renamed from: a */
        public static void m2163a(View view, float f11, float f12) {
            view.drawableHotspotChanged(f11, f12);
        }
    }

    /* renamed from: androidx.appcompat.widget.a0$b */
    public static class b {

        /* renamed from: a */
        public static Method f2302a;

        /* renamed from: b */
        public static Method f2303b;

        /* renamed from: c */
        public static Method f2304c;

        /* renamed from: d */
        public static boolean f2305d;

        static {
            try {
                Class cls = Integer.TYPE;
                Class cls2 = Float.TYPE;
                Method declaredMethod = AbsListView.class.getDeclaredMethod("positionSelector", cls, View.class, Boolean.TYPE, cls2, cls2);
                f2302a = declaredMethod;
                declaredMethod.setAccessible(true);
                Method declaredMethod2 = AdapterView.class.getDeclaredMethod("setSelectedPositionInt", cls);
                f2303b = declaredMethod2;
                declaredMethod2.setAccessible(true);
                Method declaredMethod3 = AdapterView.class.getDeclaredMethod("setNextSelectedPositionInt", cls);
                f2304c = declaredMethod3;
                declaredMethod3.setAccessible(true);
                f2305d = true;
            } catch (NoSuchMethodException e11) {
                e11.printStackTrace();
            }
        }

        /* renamed from: a */
        public static boolean m2164a() {
            return f2305d;
        }

        /* renamed from: b */
        public static void m2165b(C0635a0 c0635a0, int i11, View view) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            try {
                f2302a.invoke(c0635a0, Integer.valueOf(i11), view, Boolean.FALSE, -1, -1);
                f2303b.invoke(c0635a0, Integer.valueOf(i11));
                f2304c.invoke(c0635a0, Integer.valueOf(i11));
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
            } catch (InvocationTargetException e12) {
                e12.printStackTrace();
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.a0$c */
    public static class c {
        /* renamed from: a */
        public static boolean m2166a(AbsListView absListView) {
            return absListView.isSelectedChildViewEnabled();
        }

        /* renamed from: b */
        public static void m2167b(AbsListView absListView, boolean z11) {
            absListView.setSelectedChildViewEnabled(z11);
        }
    }

    /* renamed from: androidx.appcompat.widget.a0$d */
    public static class d extends AbstractC19265c {

        /* renamed from: b */
        public boolean f2306b;

        public d(Drawable drawable) {
            super(drawable);
            this.f2306b = true;
        }

        /* renamed from: a */
        public void m2168a(boolean z11) {
            this.f2306b = z11;
        }

        @Override // p419n0.AbstractC19265c, android.graphics.drawable.Drawable
        public void draw(Canvas canvas) {
            if (this.f2306b) {
                super.draw(canvas);
            }
        }

        @Override // p419n0.AbstractC19265c, android.graphics.drawable.Drawable
        public void setHotspot(float f11, float f12) {
            if (this.f2306b) {
                super.setHotspot(f11, f12);
            }
        }

        @Override // p419n0.AbstractC19265c, android.graphics.drawable.Drawable
        public void setHotspotBounds(int i11, int i12, int i13, int i14) {
            if (this.f2306b) {
                super.setHotspotBounds(i11, i12, i13, i14);
            }
        }

        @Override // p419n0.AbstractC19265c, android.graphics.drawable.Drawable
        public boolean setState(int[] iArr) {
            if (this.f2306b) {
                return super.setState(iArr);
            }
            return false;
        }

        @Override // p419n0.AbstractC19265c, android.graphics.drawable.Drawable
        public boolean setVisible(boolean z11, boolean z12) {
            if (this.f2306b) {
                return super.setVisible(z11, z12);
            }
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.a0$e */
    public static class e {

        /* renamed from: a */
        public static final Field f2307a;

        static {
            Field declaredField = null;
            try {
                declaredField = AbsListView.class.getDeclaredField("mIsChildViewEnabled");
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException e11) {
                e11.printStackTrace();
            }
            f2307a = declaredField;
        }

        /* renamed from: a */
        public static boolean m2169a(AbsListView absListView) {
            Field field = f2307a;
            if (field == null) {
                return false;
            }
            try {
                return field.getBoolean(absListView);
            } catch (IllegalAccessException e11) {
                e11.printStackTrace();
                return false;
            }
        }

        /* renamed from: b */
        public static void m2170b(AbsListView absListView, boolean z11) throws IllegalAccessException, IllegalArgumentException {
            Field field = f2307a;
            if (field != null) {
                try {
                    field.set(absListView, Boolean.valueOf(z11));
                } catch (IllegalAccessException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.a0$f */
    public class f implements Runnable {
        public f() {
        }

        /* renamed from: a */
        public void m2171a() {
            C0635a0 c0635a0 = C0635a0.this;
            c0635a0.f2301m = null;
            c0635a0.removeCallbacks(this);
        }

        /* renamed from: b */
        public void m2172b() {
            C0635a0.this.post(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            C0635a0 c0635a0 = C0635a0.this;
            c0635a0.f2301m = null;
            c0635a0.drawableStateChanged();
        }
    }

    public C0635a0(Context context, boolean z11) {
        super(context, null, AbstractC18815a.f54485z);
        this.f2289a = new Rect();
        this.f2290b = 0;
        this.f2291c = 0;
        this.f2292d = 0;
        this.f2293e = 0;
        this.f2297i = z11;
        setCacheColorHint(0);
    }

    /* renamed from: a */
    public final void m2149a() {
        this.f2298j = false;
        setPressed(false);
        drawableStateChanged();
        View childAt = getChildAt(this.f2294f - getFirstVisiblePosition());
        if (childAt != null) {
            childAt.setPressed(false);
        }
        C1683i0 c1683i0 = this.f2299k;
        if (c1683i0 != null) {
            c1683i0.m7623c();
            this.f2299k = null;
        }
    }

    /* renamed from: b */
    public final void m2150b(View view, int i11) {
        performItemClick(view, i11, getItemIdAtPosition(i11));
    }

    /* renamed from: c */
    public final void m2151c(Canvas canvas) {
        Drawable selector;
        if (this.f2289a.isEmpty() || (selector = getSelector()) == null) {
            return;
        }
        selector.setBounds(this.f2289a);
        selector.draw(canvas);
    }

    /* renamed from: d */
    public int mo2152d(int i11, int i12, int i13, int i14, int i15) {
        int listPaddingTop = getListPaddingTop();
        int listPaddingBottom = getListPaddingBottom();
        int dividerHeight = getDividerHeight();
        Drawable divider = getDivider();
        ListAdapter adapter = getAdapter();
        if (adapter == null) {
            return listPaddingTop + listPaddingBottom;
        }
        int measuredHeight = listPaddingTop + listPaddingBottom;
        if (dividerHeight <= 0 || divider == null) {
            dividerHeight = 0;
        }
        int count = adapter.getCount();
        View view = null;
        int i16 = 0;
        int i17 = 0;
        int i18 = 0;
        while (i16 < count) {
            int itemViewType = adapter.getItemViewType(i16);
            if (itemViewType != i17) {
                view = null;
                i17 = itemViewType;
            }
            view = adapter.getView(i16, view, this);
            ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = generateDefaultLayoutParams();
                view.setLayoutParams(layoutParams);
            }
            int i19 = layoutParams.height;
            view.measure(i11, i19 > 0 ? View.MeasureSpec.makeMeasureSpec(i19, UCCore.VERIFY_POLICY_QUICK) : View.MeasureSpec.makeMeasureSpec(0, 0));
            view.forceLayout();
            if (i16 > 0) {
                measuredHeight += dividerHeight;
            }
            measuredHeight += view.getMeasuredHeight();
            if (measuredHeight >= i14) {
                return (i15 < 0 || i16 <= i15 || i18 <= 0 || measuredHeight == i14) ? i14 : i18;
            }
            if (i15 >= 0 && i16 >= i15) {
                i18 = measuredHeight;
            }
            i16++;
        }
        return measuredHeight;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m2151c(canvas);
        super.dispatchDraw(canvas);
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        if (this.f2301m != null) {
            return;
        }
        super.drawableStateChanged();
        m2158j(true);
        m2162n();
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0011  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean mo2153e(android.view.MotionEvent r8, int r9) throws java.lang.IllegalAccessException, java.lang.IllegalArgumentException {
        /*
            r7 = this;
            int r0 = r8.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L16
            r3 = 2
            if (r0 == r3) goto L14
            r9 = 3
            if (r0 == r9) goto L11
        Le:
            r9 = 0
            r3 = 1
            goto L46
        L11:
            r9 = 0
            r3 = 0
            goto L46
        L14:
            r3 = 1
            goto L17
        L16:
            r3 = 0
        L17:
            int r9 = r8.findPointerIndex(r9)
            if (r9 >= 0) goto L1e
            goto L11
        L1e:
            float r4 = r8.getX(r9)
            int r4 = (int) r4
            float r9 = r8.getY(r9)
            int r9 = (int) r9
            int r5 = r7.pointToPosition(r4, r9)
            r6 = -1
            if (r5 != r6) goto L31
            r9 = 1
            goto L46
        L31:
            int r3 = r7.getFirstVisiblePosition()
            int r3 = r5 - r3
            android.view.View r3 = r7.getChildAt(r3)
            float r4 = (float) r4
            float r9 = (float) r9
            r7.m2157i(r3, r5, r4, r9)
            if (r0 != r1) goto Le
            r7.m2150b(r3, r5)
            goto Le
        L46:
            if (r3 == 0) goto L4a
            if (r9 == 0) goto L4d
        L4a:
            r7.m2149a()
        L4d:
            if (r3 == 0) goto L65
            androidx.core.widget.f r9 = r7.f2300l
            if (r9 != 0) goto L5a
            androidx.core.widget.f r9 = new androidx.core.widget.f
            r9.<init>(r7)
            r7.f2300l = r9
        L5a:
            androidx.core.widget.f r9 = r7.f2300l
            r9.m7842m(r1)
            androidx.core.widget.f r9 = r7.f2300l
            r9.onTouch(r7, r8)
            return r3
        L65:
            androidx.core.widget.f r8 = r7.f2300l
            if (r8 == 0) goto L6c
            r8.m7842m(r2)
        L6c:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.C0635a0.mo2153e(android.view.MotionEvent, int):boolean");
    }

    /* renamed from: f */
    public final void m2154f(int i11, View view) throws IllegalAccessException, IllegalArgumentException {
        Rect rect = this.f2289a;
        rect.set(view.getLeft(), view.getTop(), view.getRight(), view.getBottom());
        rect.left -= this.f2290b;
        rect.top -= this.f2291c;
        rect.right += this.f2292d;
        rect.bottom += this.f2293e;
        boolean zM2159k = m2159k();
        if (view.isEnabled() != zM2159k) {
            m2160l(!zM2159k);
            if (i11 != -1) {
                refreshDrawableState();
            }
        }
    }

    /* renamed from: g */
    public final void m2155g(int i11, View view) throws IllegalAccessException, IllegalArgumentException {
        Drawable selector = getSelector();
        boolean z11 = (selector == null || i11 == -1) ? false : true;
        if (z11) {
            selector.setVisible(false, false);
        }
        m2154f(i11, view);
        if (z11) {
            Rect rect = this.f2289a;
            float fExactCenterX = rect.exactCenterX();
            float fExactCenterY = rect.exactCenterY();
            selector.setVisible(getVisibility() == 0, false);
            AbstractC21672a.m69440k(selector, fExactCenterX, fExactCenterY);
        }
    }

    /* renamed from: h */
    public final void m2156h(int i11, View view, float f11, float f12) throws IllegalAccessException, IllegalArgumentException {
        m2155g(i11, view);
        Drawable selector = getSelector();
        if (selector == null || i11 == -1) {
            return;
        }
        AbstractC21672a.m69440k(selector, f11, f12);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean hasFocus() {
        return this.f2297i || super.hasFocus();
    }

    @Override // android.view.View
    public boolean hasWindowFocus() {
        return this.f2297i || super.hasWindowFocus();
    }

    /* renamed from: i */
    public final void m2157i(View view, int i11, float f11, float f12) throws IllegalAccessException, IllegalArgumentException {
        View childAt;
        this.f2298j = true;
        a.m2163a(this, f11, f12);
        if (!isPressed()) {
            setPressed(true);
        }
        layoutChildren();
        int i12 = this.f2294f;
        if (i12 != -1 && (childAt = getChildAt(i12 - getFirstVisiblePosition())) != null && childAt != view && childAt.isPressed()) {
            childAt.setPressed(false);
        }
        this.f2294f = i11;
        a.m2163a(view, f11 - view.getLeft(), f12 - view.getTop());
        if (!view.isPressed()) {
            view.setPressed(true);
        }
        m2156h(i11, view, f11, f12);
        m2158j(false);
        refreshDrawableState();
    }

    @Override // android.view.View
    public boolean isFocused() {
        return this.f2297i || super.isFocused();
    }

    @Override // android.view.View
    public boolean isInTouchMode() {
        return (this.f2297i && this.f2296h) || super.isInTouchMode();
    }

    /* renamed from: j */
    public final void m2158j(boolean z11) {
        d dVar = this.f2295g;
        if (dVar != null) {
            dVar.m2168a(z11);
        }
    }

    /* renamed from: k */
    public final boolean m2159k() {
        return Build.VERSION.SDK_INT >= 33 ? c.m2166a(this) : e.m2169a(this);
    }

    /* renamed from: l */
    public final void m2160l(boolean z11) throws IllegalAccessException, IllegalArgumentException {
        if (Build.VERSION.SDK_INT >= 33) {
            c.m2167b(this, z11);
        } else {
            e.m2170b(this, z11);
        }
    }

    /* renamed from: m */
    public final boolean m2161m() {
        return this.f2298j;
    }

    /* renamed from: n */
    public final void m2162n() {
        Drawable selector = getSelector();
        if (selector != null && m2161m() && isPressed()) {
            selector.setState(getDrawableState());
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.f2301m = null;
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public boolean onHoverEvent(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        int i11 = Build.VERSION.SDK_INT;
        if (i11 < 26) {
            return super.onHoverEvent(motionEvent);
        }
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 10 && this.f2301m == null) {
            f fVar = new f();
            this.f2301m = fVar;
            fVar.m2172b();
        }
        boolean zOnHoverEvent = super.onHoverEvent(motionEvent);
        if (actionMasked != 9 && actionMasked != 7) {
            setSelection(-1);
            return zOnHoverEvent;
        }
        int iPointToPosition = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        if (iPointToPosition != -1 && iPointToPosition != getSelectedItemPosition()) {
            View childAt = getChildAt(iPointToPosition - getFirstVisiblePosition());
            if (childAt.isEnabled()) {
                requestFocus();
                if (i11 < 30 || !b.m2164a()) {
                    setSelectionFromTop(iPointToPosition, childAt.getTop() - getTop());
                } else {
                    b.m2165b(this, iPointToPosition, childAt);
                }
            }
            m2162n();
        }
        return zOnHoverEvent;
    }

    @Override // android.widget.AbsListView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.f2294f = pointToPosition((int) motionEvent.getX(), (int) motionEvent.getY());
        }
        f fVar = this.f2301m;
        if (fVar != null) {
            fVar.m2171a();
        }
        return super.onTouchEvent(motionEvent);
    }

    public void setListSelectionHidden(boolean z11) {
        this.f2296h = z11;
    }

    @Override // android.widget.AbsListView
    public void setSelector(Drawable drawable) {
        d dVar = drawable != null ? new d(drawable) : null;
        this.f2295g = dVar;
        super.setSelector(dVar);
        Rect rect = new Rect();
        if (drawable != null) {
            drawable.getPadding(rect);
        }
        this.f2290b = rect.left;
        this.f2291c = rect.top;
        this.f2292d = rect.right;
        this.f2293e = rect.bottom;
    }
}
