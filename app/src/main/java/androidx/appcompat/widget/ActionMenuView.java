package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.ContextThemeWrapper;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.RestrictTo;
import androidx.annotation.StyleRes;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.InterfaceC0550i;
import androidx.appcompat.widget.LinearLayoutCompat;
import com.p125uc.webview.export.extension.UCCore;

/* loaded from: classes3.dex */
public class ActionMenuView extends LinearLayoutCompat implements C0545d.b, InterfaceC0550i {

    /* renamed from: A */
    public InterfaceC0572e f1897A;

    /* renamed from: p */
    public C0545d f1898p;

    /* renamed from: q */
    public Context f1899q;

    /* renamed from: r */
    public int f1900r;

    /* renamed from: s */
    public boolean f1901s;

    /* renamed from: t */
    public ActionMenuPresenter f1902t;

    /* renamed from: u */
    public InterfaceC0549h.a f1903u;

    /* renamed from: v */
    public C0545d.a f1904v;

    /* renamed from: w */
    public boolean f1905w;

    /* renamed from: x */
    public int f1906x;

    /* renamed from: y */
    public int f1907y;

    /* renamed from: z */
    public int f1908z;

    /* renamed from: androidx.appcompat.widget.ActionMenuView$a */
    public interface InterfaceC0568a {
        /* renamed from: a */
        boolean mo1632a();

        /* renamed from: b */
        boolean mo1633b();
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$b */
    public static class C0569b implements InterfaceC0549h.a {
        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: a */
        public void mo1477a(C0545d c0545d, boolean z11) {
        }

        @Override // androidx.appcompat.view.menu.InterfaceC0549h.a
        /* renamed from: b */
        public boolean mo1478b(C0545d c0545d) {
            return false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$c */
    public static class C0570c extends LinearLayoutCompat.C0594a {

        /* renamed from: a */
        public boolean f1909a;

        /* renamed from: b */
        public int f1910b;

        /* renamed from: c */
        public int f1911c;

        /* renamed from: d */
        public boolean f1912d;

        /* renamed from: e */
        public boolean f1913e;

        /* renamed from: f */
        public boolean f1914f;

        public C0570c(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
        }

        public C0570c(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
        }

        public C0570c(C0570c c0570c) {
            super((ViewGroup.LayoutParams) c0570c);
            this.f1909a = c0570c.f1909a;
        }

        public C0570c(int i11, int i12) {
            super(i11, i12);
            this.f1909a = false;
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$d */
    public class C0571d implements C0545d.a {
        public C0571d() {
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: a */
        public boolean mo1432a(C0545d c0545d, MenuItem menuItem) {
            InterfaceC0572e interfaceC0572e = ActionMenuView.this.f1897A;
            return interfaceC0572e != null && interfaceC0572e.onMenuItemClick(menuItem);
        }

        @Override // androidx.appcompat.view.menu.C0545d.a
        /* renamed from: b */
        public void mo1435b(C0545d c0545d) {
            C0545d.a aVar = ActionMenuView.this.f1904v;
            if (aVar != null) {
                aVar.mo1435b(c0545d);
            }
        }
    }

    /* renamed from: androidx.appcompat.widget.ActionMenuView$e */
    public interface InterfaceC0572e {
        boolean onMenuItemClick(MenuItem menuItem);
    }

    public ActionMenuView(Context context) {
        this(context, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004d  */
    /* renamed from: G */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static int m1868G(android.view.View r5, int r6, int r7, int r8, int r9) {
        /*
            android.view.ViewGroup$LayoutParams r0 = r5.getLayoutParams()
            androidx.appcompat.widget.ActionMenuView$c r0 = (androidx.appcompat.widget.ActionMenuView.C0570c) r0
            int r1 = android.view.View.MeasureSpec.getSize(r8)
            int r1 = r1 - r9
            int r8 = android.view.View.MeasureSpec.getMode(r8)
            int r8 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r8)
            boolean r9 = r5 instanceof androidx.appcompat.view.menu.ActionMenuItemView
            if (r9 == 0) goto L1b
            r9 = r5
            androidx.appcompat.view.menu.ActionMenuItemView r9 = (androidx.appcompat.view.menu.ActionMenuItemView) r9
            goto L1c
        L1b:
            r9 = 0
        L1c:
            r1 = 0
            r2 = 1
            if (r9 == 0) goto L28
            boolean r9 = r9.m1634q()
            if (r9 == 0) goto L28
            r9 = 1
            goto L29
        L28:
            r9 = 0
        L29:
            if (r7 <= 0) goto L4d
            r3 = 2
            if (r9 == 0) goto L30
            if (r7 < r3) goto L4d
        L30:
            int r7 = r7 * r6
            r4 = -2147483648(0xffffffff80000000, float:-0.0)
            int r7 = android.view.View.MeasureSpec.makeMeasureSpec(r7, r4)
            r5.measure(r7, r8)
            int r7 = r5.getMeasuredWidth()
            int r4 = r7 / r6
            int r7 = r7 % r6
            if (r7 == 0) goto L46
            int r4 = r4 + 1
        L46:
            if (r9 == 0) goto L4b
            if (r4 >= r3) goto L4b
            goto L4e
        L4b:
            r3 = r4
            goto L4e
        L4d:
            r3 = 0
        L4e:
            boolean r7 = r0.f1909a
            if (r7 != 0) goto L55
            if (r9 == 0) goto L55
            r1 = 1
        L55:
            r0.f1912d = r1
            r0.f1910b = r3
            int r6 = r6 * r3
            r7 = 1073741824(0x40000000, float:2.0)
            int r6 = android.view.View.MeasureSpec.makeMeasureSpec(r6, r7)
            r5.measure(r6, r8)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.ActionMenuView.m1868G(android.view.View, int, int, int, int):int");
    }

    /* renamed from: A */
    public C0570c m1869A() {
        C0570c c0570cGenerateDefaultLayoutParams = generateDefaultLayoutParams();
        c0570cGenerateDefaultLayoutParams.f1909a = true;
        return c0570cGenerateDefaultLayoutParams;
    }

    /* renamed from: B */
    public boolean m1870B(int i11) {
        boolean zMo1632a = false;
        if (i11 == 0) {
            return false;
        }
        KeyEvent.Callback childAt = getChildAt(i11 - 1);
        KeyEvent.Callback childAt2 = getChildAt(i11);
        if (i11 < getChildCount() && (childAt instanceof InterfaceC0568a)) {
            zMo1632a = ((InterfaceC0568a) childAt).mo1632a();
        }
        return (i11 <= 0 || !(childAt2 instanceof InterfaceC0568a)) ? zMo1632a : ((InterfaceC0568a) childAt2).mo1633b() | zMo1632a;
    }

    /* renamed from: C */
    public boolean m1871C() {
        ActionMenuPresenter actionMenuPresenter = this.f1902t;
        return actionMenuPresenter != null && actionMenuPresenter.m1854E();
    }

    /* renamed from: D */
    public boolean m1872D() {
        ActionMenuPresenter actionMenuPresenter = this.f1902t;
        return actionMenuPresenter != null && actionMenuPresenter.m1856G();
    }

    /* renamed from: E */
    public boolean m1873E() {
        ActionMenuPresenter actionMenuPresenter = this.f1902t;
        return actionMenuPresenter != null && actionMenuPresenter.m1857H();
    }

    /* renamed from: F */
    public boolean m1874F() {
        return this.f1901s;
    }

    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v33, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r3v47 */
    /* renamed from: H */
    public final void m1875H(int i11, int i12) {
        long j11;
        int i13;
        int i14;
        boolean z11;
        ?? r32;
        int i15;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i11);
        int size2 = View.MeasureSpec.getSize(i12);
        int paddingLeft = getPaddingLeft() + getPaddingRight();
        int paddingTop = getPaddingTop() + getPaddingBottom();
        int childMeasureSpec = ViewGroup.getChildMeasureSpec(i12, paddingTop, -2);
        int i16 = size - paddingLeft;
        int i17 = this.f1907y;
        int i18 = i16 / i17;
        int i19 = i16 % i17;
        if (i18 == 0) {
            setMeasuredDimension(i16, 0);
            return;
        }
        int i21 = i17 + (i19 / i18);
        int childCount = getChildCount();
        int iMax = 0;
        int i22 = 0;
        boolean z12 = false;
        int i23 = 0;
        int iMax2 = 0;
        int i24 = 0;
        long j12 = 0;
        while (i22 < childCount) {
            View childAt = getChildAt(i22);
            int i25 = size2;
            if (childAt.getVisibility() == 8) {
                i15 = i21;
            } else {
                boolean z13 = childAt instanceof ActionMenuItemView;
                i23++;
                if (z13) {
                    int i26 = this.f1908z;
                    z11 = z13;
                    r32 = 0;
                    childAt.setPadding(i26, 0, i26, 0);
                } else {
                    z11 = z13;
                    r32 = 0;
                }
                C0570c c0570c = (C0570c) childAt.getLayoutParams();
                c0570c.f1914f = r32;
                c0570c.f1911c = r32;
                c0570c.f1910b = r32;
                c0570c.f1912d = r32;
                ((LinearLayout.LayoutParams) c0570c).leftMargin = r32;
                ((LinearLayout.LayoutParams) c0570c).rightMargin = r32;
                c0570c.f1913e = z11 && ((ActionMenuItemView) childAt).m1634q();
                int iM1868G = m1868G(childAt, i21, c0570c.f1909a ? 1 : i18, childMeasureSpec, paddingTop);
                iMax2 = Math.max(iMax2, iM1868G);
                i15 = i21;
                if (c0570c.f1912d) {
                    i24++;
                }
                if (c0570c.f1909a) {
                    z12 = true;
                }
                i18 -= iM1868G;
                iMax = Math.max(iMax, childAt.getMeasuredHeight());
                if (iM1868G == 1) {
                    j12 |= 1 << i22;
                }
            }
            i22++;
            size2 = i25;
            i21 = i15;
        }
        int i27 = size2;
        int i28 = i21;
        boolean z14 = z12 && i23 == 2;
        boolean z15 = false;
        while (i24 > 0 && i18 > 0) {
            int i29 = Integer.MAX_VALUE;
            long j13 = 0;
            int i31 = 0;
            int i32 = 0;
            j11 = 1;
            while (i32 < childCount) {
                C0570c c0570c2 = (C0570c) getChildAt(i32).getLayoutParams();
                boolean z16 = z14;
                if (c0570c2.f1912d) {
                    int i33 = c0570c2.f1910b;
                    if (i33 < i29) {
                        j13 = 1 << i32;
                        i29 = i33;
                        i31 = 1;
                    } else if (i33 == i29) {
                        j13 |= 1 << i32;
                        i31++;
                    }
                }
                i32++;
                z14 = z16;
            }
            boolean z17 = z14;
            j12 |= j13;
            if (i31 > i18) {
                break;
            }
            int i34 = i29 + 1;
            int i35 = 0;
            while (i35 < childCount) {
                View childAt2 = getChildAt(i35);
                C0570c c0570c3 = (C0570c) childAt2.getLayoutParams();
                long j14 = 1 << i35;
                if ((j13 & j14) == 0) {
                    if (c0570c3.f1910b == i34) {
                        j12 |= j14;
                    }
                    i14 = i35;
                } else {
                    if (z17 && c0570c3.f1913e && i18 == 1) {
                        int i36 = this.f1908z;
                        i14 = i35;
                        childAt2.setPadding(i36 + i28, 0, i36, 0);
                    } else {
                        i14 = i35;
                    }
                    c0570c3.f1910b++;
                    c0570c3.f1914f = true;
                    i18--;
                }
                i35 = i14 + 1;
            }
            z14 = z17;
            z15 = true;
        }
        j11 = 1;
        boolean z18 = !z12 && i23 == 1;
        if (i18 <= 0 || j12 == 0 || (i18 >= i23 - 1 && !z18 && iMax2 <= 1)) {
            i13 = 0;
        } else {
            float fBitCount = Long.bitCount(j12);
            if (z18) {
                i13 = 0;
            } else {
                if ((j12 & j11) != 0) {
                    i13 = 0;
                    if (!((C0570c) getChildAt(0).getLayoutParams()).f1913e) {
                        fBitCount -= 0.5f;
                    }
                } else {
                    i13 = 0;
                }
                int i37 = childCount - 1;
                if ((j12 & (1 << i37)) != 0 && !((C0570c) getChildAt(i37).getLayoutParams()).f1913e) {
                    fBitCount -= 0.5f;
                }
            }
            int i38 = fBitCount > 0.0f ? (int) ((i18 * i28) / fBitCount) : 0;
            for (int i39 = 0; i39 < childCount; i39++) {
                if ((j12 & (1 << i39)) != 0) {
                    View childAt3 = getChildAt(i39);
                    C0570c c0570c4 = (C0570c) childAt3.getLayoutParams();
                    if (childAt3 instanceof ActionMenuItemView) {
                        c0570c4.f1911c = i38;
                        c0570c4.f1914f = true;
                        if (i39 == 0 && !c0570c4.f1913e) {
                            ((LinearLayout.LayoutParams) c0570c4).leftMargin = (-i38) / 2;
                        }
                        z15 = true;
                    } else if (c0570c4.f1909a) {
                        c0570c4.f1911c = i38;
                        c0570c4.f1914f = true;
                        ((LinearLayout.LayoutParams) c0570c4).rightMargin = (-i38) / 2;
                        z15 = true;
                    } else {
                        if (i39 != 0) {
                            ((LinearLayout.LayoutParams) c0570c4).leftMargin = i38 / 2;
                        }
                        if (i39 != childCount - 1) {
                            ((LinearLayout.LayoutParams) c0570c4).rightMargin = i38 / 2;
                        }
                    }
                }
            }
        }
        if (z15) {
            while (i13 < childCount) {
                View childAt4 = getChildAt(i13);
                C0570c c0570c5 = (C0570c) childAt4.getLayoutParams();
                if (c0570c5.f1914f) {
                    childAt4.measure(View.MeasureSpec.makeMeasureSpec((c0570c5.f1910b * i28) + c0570c5.f1911c, UCCore.VERIFY_POLICY_QUICK), childMeasureSpec);
                }
                i13++;
            }
        }
        setMeasuredDimension(i16, mode != 1073741824 ? iMax : i27);
    }

    /* renamed from: I */
    public C0545d m1876I() {
        return this.f1898p;
    }

    /* renamed from: J */
    public void m1877J(InterfaceC0549h.a aVar, C0545d.a aVar2) {
        this.f1903u = aVar;
        this.f1904v = aVar2;
    }

    /* renamed from: K */
    public boolean m1878K() {
        ActionMenuPresenter actionMenuPresenter = this.f1902t;
        return actionMenuPresenter != null && actionMenuPresenter.m1863N();
    }

    @Override // androidx.appcompat.view.menu.C0545d.b
    /* renamed from: a */
    public boolean mo1669a(C0547f c0547f) {
        return this.f1898p.m1713O(c0547f, 0);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof C0570c;
    }

    @Override // android.view.View
    public boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        return false;
    }

    public Menu getMenu() {
        if (this.f1898p == null) {
            Context context = getContext();
            C0545d c0545d = new C0545d(context);
            this.f1898p = c0545d;
            c0545d.mo1721W(new C0571d());
            ActionMenuPresenter actionMenuPresenter = new ActionMenuPresenter(context);
            this.f1902t = actionMenuPresenter;
            actionMenuPresenter.m1862M(true);
            ActionMenuPresenter actionMenuPresenter2 = this.f1902t;
            InterfaceC0549h.a c0569b = this.f1903u;
            if (c0569b == null) {
                c0569b = new C0569b();
            }
            actionMenuPresenter2.mo1650e(c0569b);
            this.f1898p.m1729c(this.f1902t, this.f1899q);
            this.f1902t.m1860K(this);
        }
        return this.f1898p;
    }

    @Nullable
    public Drawable getOverflowIcon() {
        getMenu();
        return this.f1902t.m1853D();
    }

    public int getPopupTheme() {
        return this.f1900r;
    }

    @RestrictTo
    public int getWindowAnimations() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i
    public void initialize(C0545d c0545d) {
        this.f1898p = c0545d;
    }

    @Override // android.view.View
    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        ActionMenuPresenter actionMenuPresenter = this.f1902t;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.mo1654i(false);
            if (this.f1902t.m1857H()) {
                this.f1902t.m1854E();
                this.f1902t.m1863N();
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m1882w();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        int width;
        int paddingLeft;
        if (!this.f1905w) {
            super.onLayout(z11, i11, i12, i13, i14);
            return;
        }
        int childCount = getChildCount();
        int i15 = (i14 - i12) / 2;
        int dividerWidth = getDividerWidth();
        int i16 = i13 - i11;
        int paddingRight = (i16 - getPaddingRight()) - getPaddingLeft();
        boolean zM2506b = AbstractC0685z0.m2506b(this);
        int i17 = 0;
        int i18 = 0;
        for (int i19 = 0; i19 < childCount; i19++) {
            View childAt = getChildAt(i19);
            if (childAt.getVisibility() != 8) {
                C0570c c0570c = (C0570c) childAt.getLayoutParams();
                if (c0570c.f1909a) {
                    int measuredWidth = childAt.getMeasuredWidth();
                    if (m1870B(i19)) {
                        measuredWidth += dividerWidth;
                    }
                    int measuredHeight = childAt.getMeasuredHeight();
                    if (zM2506b) {
                        paddingLeft = getPaddingLeft() + ((LinearLayout.LayoutParams) c0570c).leftMargin;
                        width = paddingLeft + measuredWidth;
                    } else {
                        width = (getWidth() - getPaddingRight()) - ((LinearLayout.LayoutParams) c0570c).rightMargin;
                        paddingLeft = width - measuredWidth;
                    }
                    int i21 = i15 - (measuredHeight / 2);
                    childAt.layout(paddingLeft, i21, width, measuredHeight + i21);
                    paddingRight -= measuredWidth;
                    i17 = 1;
                } else {
                    paddingRight -= (childAt.getMeasuredWidth() + ((LinearLayout.LayoutParams) c0570c).leftMargin) + ((LinearLayout.LayoutParams) c0570c).rightMargin;
                    m1870B(i19);
                    i18++;
                }
            }
        }
        if (childCount == 1 && i17 == 0) {
            View childAt2 = getChildAt(0);
            int measuredWidth2 = childAt2.getMeasuredWidth();
            int measuredHeight2 = childAt2.getMeasuredHeight();
            int i22 = (i16 / 2) - (measuredWidth2 / 2);
            int i23 = i15 - (measuredHeight2 / 2);
            childAt2.layout(i22, i23, measuredWidth2 + i22, measuredHeight2 + i23);
            return;
        }
        int i24 = i18 - (i17 ^ 1);
        int iMax = Math.max(0, i24 > 0 ? paddingRight / i24 : 0);
        if (zM2506b) {
            int width2 = getWidth() - getPaddingRight();
            for (int i25 = 0; i25 < childCount; i25++) {
                View childAt3 = getChildAt(i25);
                C0570c c0570c2 = (C0570c) childAt3.getLayoutParams();
                if (childAt3.getVisibility() != 8 && !c0570c2.f1909a) {
                    int i26 = width2 - ((LinearLayout.LayoutParams) c0570c2).rightMargin;
                    int measuredWidth3 = childAt3.getMeasuredWidth();
                    int measuredHeight3 = childAt3.getMeasuredHeight();
                    int i27 = i15 - (measuredHeight3 / 2);
                    childAt3.layout(i26 - measuredWidth3, i27, i26, measuredHeight3 + i27);
                    width2 = i26 - ((measuredWidth3 + ((LinearLayout.LayoutParams) c0570c2).leftMargin) + iMax);
                }
            }
            return;
        }
        int paddingLeft2 = getPaddingLeft();
        for (int i28 = 0; i28 < childCount; i28++) {
            View childAt4 = getChildAt(i28);
            C0570c c0570c3 = (C0570c) childAt4.getLayoutParams();
            if (childAt4.getVisibility() != 8 && !c0570c3.f1909a) {
                int i29 = paddingLeft2 + ((LinearLayout.LayoutParams) c0570c3).leftMargin;
                int measuredWidth4 = childAt4.getMeasuredWidth();
                int measuredHeight4 = childAt4.getMeasuredHeight();
                int i31 = i15 - (measuredHeight4 / 2);
                childAt4.layout(i29, i31, i29 + measuredWidth4, measuredHeight4 + i31);
                paddingLeft2 = i29 + measuredWidth4 + ((LinearLayout.LayoutParams) c0570c3).rightMargin + iMax;
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i11, int i12) {
        C0545d c0545d;
        boolean z11 = this.f1905w;
        boolean z12 = View.MeasureSpec.getMode(i11) == 1073741824;
        this.f1905w = z12;
        if (z11 != z12) {
            this.f1906x = 0;
        }
        int size = View.MeasureSpec.getSize(i11);
        if (this.f1905w && (c0545d = this.f1898p) != null && size != this.f1906x) {
            this.f1906x = size;
            c0545d.mo1712N(true);
        }
        int childCount = getChildCount();
        if (this.f1905w && childCount > 0) {
            m1875H(i11, i12);
            return;
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            C0570c c0570c = (C0570c) getChildAt(i13).getLayoutParams();
            ((LinearLayout.LayoutParams) c0570c).rightMargin = 0;
            ((LinearLayout.LayoutParams) c0570c).leftMargin = 0;
        }
        super.onMeasure(i11, i12);
    }

    @RestrictTo
    public void setExpandedActionViewsExclusive(boolean z11) {
        this.f1902t.m1859J(z11);
    }

    public void setOnMenuItemClickListener(InterfaceC0572e interfaceC0572e) {
        this.f1897A = interfaceC0572e;
    }

    public void setOverflowIcon(@Nullable Drawable drawable) {
        getMenu();
        this.f1902t.m1861L(drawable);
    }

    @RestrictTo
    public void setOverflowReserved(boolean z11) {
        this.f1901s = z11;
    }

    public void setPopupTheme(@StyleRes int i11) {
        if (this.f1900r != i11) {
            this.f1900r = i11;
            if (i11 == 0) {
                this.f1899q = getContext();
            } else {
                this.f1899q = new ContextThemeWrapper(getContext(), i11);
            }
        }
    }

    @RestrictTo
    public void setPresenter(ActionMenuPresenter actionMenuPresenter) {
        this.f1902t = actionMenuPresenter;
        actionMenuPresenter.m1860K(this);
    }

    /* renamed from: w */
    public void m1882w() {
        ActionMenuPresenter actionMenuPresenter = this.f1902t;
        if (actionMenuPresenter != null) {
            actionMenuPresenter.m1851B();
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: x, reason: merged with bridge method [inline-methods] */
    public C0570c generateDefaultLayoutParams() {
        C0570c c0570c = new C0570c(-2, -2);
        ((LinearLayout.LayoutParams) c0570c).gravity = 16;
        return c0570c;
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: y, reason: merged with bridge method [inline-methods] */
    public C0570c generateLayoutParams(AttributeSet attributeSet) {
        return new C0570c(getContext(), attributeSet);
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat
    /* renamed from: z, reason: merged with bridge method [inline-methods] */
    public C0570c generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        if (layoutParams == null) {
            return generateDefaultLayoutParams();
        }
        C0570c c0570c = layoutParams instanceof C0570c ? new C0570c((C0570c) layoutParams) : new C0570c(layoutParams);
        if (((LinearLayout.LayoutParams) c0570c).gravity <= 0) {
            ((LinearLayout.LayoutParams) c0570c).gravity = 16;
        }
        return c0570c;
    }

    public ActionMenuView(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        setBaselineAligned(false);
        float f11 = context.getResources().getDisplayMetrics().density;
        this.f1907y = (int) (56.0f * f11);
        this.f1908z = (int) (f11 * 4.0f);
        this.f1899q = context;
        this.f1900r = 0;
    }
}
