package com.google.android.flexbox;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.Nullable;
import androidx.core.view.ViewCompat;
import com.google.android.flexbox.C8893c;
import com.p125uc.webview.export.extension.UCExtension;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes4.dex */
public class FlexboxLayout extends ViewGroup implements InterfaceC8891a {

    /* renamed from: a */
    public int f27732a;

    /* renamed from: b */
    public int f27733b;

    /* renamed from: c */
    public int f27734c;

    /* renamed from: d */
    public int f27735d;

    /* renamed from: e */
    public int f27736e;

    /* renamed from: f */
    public Drawable f27737f;

    /* renamed from: g */
    public Drawable f27738g;

    /* renamed from: h */
    public int f27739h;

    /* renamed from: i */
    public int f27740i;

    /* renamed from: j */
    public int f27741j;

    /* renamed from: k */
    public int f27742k;

    /* renamed from: l */
    public int[] f27743l;

    /* renamed from: m */
    public SparseIntArray f27744m;

    /* renamed from: n */
    public C8893c f27745n;

    /* renamed from: o */
    public List f27746o;

    /* renamed from: p */
    public C8893c.b f27747p;

    @Retention(RetentionPolicy.SOURCE)
    public @interface DividerMode {
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* renamed from: A */
    public final void m33642A() {
        if (this.f27737f == null && this.f27738g == null) {
            setWillNotDraw(true);
        } else {
            setWillNotDraw(false);
        }
    }

    /* renamed from: a */
    public final boolean m33643a(int i11) {
        for (int i12 = 0; i12 < i11; i12++) {
            if (((C8892b) this.f27746o.get(i12)).m33777c() > 0) {
                return false;
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (this.f27744m == null) {
            this.f27744m = new SparseIntArray(getChildCount());
        }
        this.f27743l = this.f27745n.m33817n(view, i11, layoutParams, this.f27744m);
        super.addView(view, i11, layoutParams);
    }

    /* renamed from: b */
    public final boolean m33644b(int i11, int i12) {
        for (int i13 = 1; i13 <= i12; i13++) {
            View viewM33660r = m33660r(i11 - i13);
            if (viewM33660r != null && viewM33660r.getVisibility() != 8) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: c */
    public void mo33645c(View view, int i11, int i12, C8892b c8892b) {
        if (m33661s(i11, i12)) {
            if (mo33656n()) {
                int i13 = c8892b.f27817e;
                int i14 = this.f27742k;
                c8892b.f27817e = i13 + i14;
                c8892b.f27818f += i14;
                return;
            }
            int i15 = c8892b.f27817e;
            int i16 = this.f27741j;
            c8892b.f27817e = i15 + i16;
            c8892b.f27818f += i16;
        }
    }

    @Override // android.view.ViewGroup
    public boolean checkLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return layoutParams instanceof LayoutParams;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: d */
    public int mo33646d(int i11, int i12, int i13) {
        return ViewGroup.getChildMeasureSpec(i11, i12, i13);
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: e */
    public View mo33647e(int i11) {
        return getChildAt(i11);
    }

    /* renamed from: f */
    public final void m33648f(Canvas canvas, boolean z11, boolean z12) {
        int paddingLeft = getPaddingLeft();
        int iMax = Math.max(0, (getWidth() - getPaddingRight()) - paddingLeft);
        int size = this.f27746o.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C8892b c8892b = (C8892b) this.f27746o.get(i12);
            for (int i13 = 0; i13 < c8892b.f27820h; i13++) {
                View viewM33660r = m33660r(i11);
                if (viewM33660r != null && viewM33660r.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM33660r.getLayoutParams();
                    if (m33661s(i11, i13)) {
                        m33658p(canvas, z11 ? viewM33660r.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin : (viewM33660r.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f27742k, c8892b.f27814b, c8892b.f27819g);
                    }
                    if (i13 == c8892b.f27820h - 1 && (this.f27740i & 4) > 0) {
                        m33658p(canvas, z11 ? (viewM33660r.getLeft() - ((ViewGroup.MarginLayoutParams) layoutParams).leftMargin) - this.f27742k : viewM33660r.getRight() + ((ViewGroup.MarginLayoutParams) layoutParams).rightMargin, c8892b.f27814b, c8892b.f27819g);
                    }
                    i11++;
                }
            }
            if (m33662t(i12)) {
                m33657o(canvas, paddingLeft, z12 ? c8892b.f27816d : c8892b.f27814b - this.f27741j, iMax);
            }
            if (m33663u(i12) && (this.f27739h & 4) > 0) {
                m33657o(canvas, paddingLeft, z12 ? c8892b.f27814b - this.f27741j : c8892b.f27816d, iMax);
            }
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: g */
    public int mo33649g(int i11, int i12, int i13) {
        return ViewGroup.getChildMeasureSpec(i11, i12, i13);
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getAlignContent() {
        return this.f27736e;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getAlignItems() {
        return this.f27735d;
    }

    @Nullable
    public Drawable getDividerDrawableHorizontal() {
        return this.f27737f;
    }

    @Nullable
    public Drawable getDividerDrawableVertical() {
        return this.f27738g;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getFlexDirection() {
        return this.f27732a;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getFlexItemCount() {
        return getChildCount();
    }

    public List<C8892b> getFlexLines() {
        ArrayList arrayList = new ArrayList(this.f27746o.size());
        for (C8892b c8892b : this.f27746o) {
            if (c8892b.m33777c() != 0) {
                arrayList.add(c8892b);
            }
        }
        return arrayList;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public List<C8892b> getFlexLinesInternal() {
        return this.f27746o;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getFlexWrap() {
        return this.f27733b;
    }

    public int getJustifyContent() {
        return this.f27734c;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getLargestMainSize() {
        Iterator it = this.f27746o.iterator();
        int iMax = Integer.MIN_VALUE;
        while (it.hasNext()) {
            iMax = Math.max(iMax, ((C8892b) it.next()).f27817e);
        }
        return iMax;
    }

    public int getShowDividerHorizontal() {
        return this.f27739h;
    }

    public int getShowDividerVertical() {
        return this.f27740i;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public int getSumOfCrossSize() {
        int size = this.f27746o.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C8892b c8892b = (C8892b) this.f27746o.get(i12);
            if (m33662t(i12)) {
                i11 += mo33656n() ? this.f27741j : this.f27742k;
            }
            if (m33663u(i12)) {
                i11 += mo33656n() ? this.f27741j : this.f27742k;
            }
            i11 += c8892b.f27819g;
        }
        return i11;
    }

    /* renamed from: h */
    public final void m33650h(Canvas canvas, boolean z11, boolean z12) {
        int paddingTop = getPaddingTop();
        int iMax = Math.max(0, (getHeight() - getPaddingBottom()) - paddingTop);
        int size = this.f27746o.size();
        int i11 = 0;
        for (int i12 = 0; i12 < size; i12++) {
            C8892b c8892b = (C8892b) this.f27746o.get(i12);
            for (int i13 = 0; i13 < c8892b.f27820h; i13++) {
                View viewM33660r = m33660r(i11);
                if (viewM33660r != null && viewM33660r.getVisibility() != 8) {
                    LayoutParams layoutParams = (LayoutParams) viewM33660r.getLayoutParams();
                    if (m33661s(i11, i13)) {
                        m33657o(canvas, c8892b.f27813a, z12 ? viewM33660r.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin : (viewM33660r.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f27741j, c8892b.f27819g);
                    }
                    if (i13 == c8892b.f27820h - 1 && (this.f27739h & 4) > 0) {
                        m33657o(canvas, c8892b.f27813a, z12 ? (viewM33660r.getTop() - ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) - this.f27741j : viewM33660r.getBottom() + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin, c8892b.f27819g);
                    }
                    i11++;
                }
            }
            if (m33662t(i12)) {
                m33658p(canvas, z11 ? c8892b.f27815c : c8892b.f27813a - this.f27742k, paddingTop, iMax);
            }
            if (m33663u(i12) && (this.f27740i & 4) > 0) {
                m33658p(canvas, z11 ? c8892b.f27813a - this.f27742k : c8892b.f27815c, paddingTop, iMax);
            }
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: i */
    public int mo33651i(View view) {
        return 0;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: j */
    public void mo33652j(C8892b c8892b) {
        if (mo33656n()) {
            if ((this.f27740i & 4) > 0) {
                int i11 = c8892b.f27817e;
                int i12 = this.f27742k;
                c8892b.f27817e = i11 + i12;
                c8892b.f27818f += i12;
                return;
            }
            return;
        }
        if ((this.f27739h & 4) > 0) {
            int i13 = c8892b.f27817e;
            int i14 = this.f27741j;
            c8892b.f27817e = i13 + i14;
            c8892b.f27818f += i14;
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: k */
    public View mo33653k(int i11) {
        return m33660r(i11);
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: l */
    public void mo33654l(int i11, View view) {
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: m */
    public int mo33655m(View view, int i11, int i12) {
        int i13;
        int i14;
        if (mo33656n()) {
            i13 = m33661s(i11, i12) ? this.f27742k : 0;
            if ((this.f27740i & 4) <= 0) {
                return i13;
            }
            i14 = this.f27742k;
        } else {
            i13 = m33661s(i11, i12) ? this.f27741j : 0;
            if ((this.f27739h & 4) <= 0) {
                return i13;
            }
            i14 = this.f27741j;
        }
        return i13 + i14;
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    /* renamed from: n */
    public boolean mo33656n() {
        int i11 = this.f27732a;
        return i11 == 0 || i11 == 1;
    }

    /* renamed from: o */
    public final void m33657o(Canvas canvas, int i11, int i12, int i13) {
        Drawable drawable = this.f27737f;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i11, i12, i13 + i11, this.f27741j + i12);
        this.f27737f.draw(canvas);
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        if (this.f27738g == null && this.f27737f == null) {
            return;
        }
        if (this.f27739h == 0 && this.f27740i == 0) {
            return;
        }
        int iM7209H = ViewCompat.m7209H(this);
        int i11 = this.f27732a;
        if (i11 == 0) {
            m33648f(canvas, iM7209H == 1, this.f27733b == 2);
            return;
        }
        if (i11 == 1) {
            m33648f(canvas, iM7209H != 1, this.f27733b == 2);
            return;
        }
        if (i11 == 2) {
            boolean z11 = iM7209H == 1;
            if (this.f27733b == 2) {
                z11 = !z11;
            }
            m33650h(canvas, z11, false);
            return;
        }
        if (i11 != 3) {
            return;
        }
        boolean z12 = iM7209H == 1;
        if (this.f27733b == 2) {
            z12 = !z12;
        }
        m33650h(canvas, z12, true);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onLayout(boolean z11, int i11, int i12, int i13, int i14) {
        boolean z12;
        int iM7209H = ViewCompat.m7209H(this);
        int i15 = this.f27732a;
        if (i15 == 0) {
            m33664v(iM7209H == 1, i11, i12, i13, i14);
            return;
        }
        if (i15 == 1) {
            m33664v(iM7209H != 1, i11, i12, i13, i14);
            return;
        }
        if (i15 == 2) {
            z12 = iM7209H == 1;
            if (this.f27733b == 2) {
                z12 = !z12;
            }
            m33665w(z12, false, i11, i12, i13, i14);
            return;
        }
        if (i15 != 3) {
            throw new IllegalStateException("Invalid flex direction is set: " + this.f27732a);
        }
        z12 = iM7209H == 1;
        if (this.f27733b == 2) {
            z12 = !z12;
        }
        m33665w(z12, true, i11, i12, i13, i14);
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        super.onMeasure(i11, i12);
        if (this.f27744m == null) {
            this.f27744m = new SparseIntArray(getChildCount());
        }
        if (this.f27745n.m33792N(this.f27744m)) {
            this.f27743l = this.f27745n.m33816m(this.f27744m);
        }
        int i13 = this.f27732a;
        if (i13 == 0 || i13 == 1) {
            m33666x(i11, i12);
            return;
        }
        if (i13 == 2 || i13 == 3) {
            m33667y(i11, i12);
            return;
        }
        throw new IllegalStateException("Invalid value for the flex direction is set: " + this.f27732a);
    }

    /* renamed from: p */
    public final void m33658p(Canvas canvas, int i11, int i12, int i13) {
        Drawable drawable = this.f27738g;
        if (drawable == null) {
            return;
        }
        drawable.setBounds(i11, i12, this.f27742k + i11, i13 + i12);
        this.f27738g.draw(canvas);
    }

    @Override // android.view.ViewGroup
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public LayoutParams generateLayoutParams(AttributeSet attributeSet) {
        return new LayoutParams(getContext(), attributeSet);
    }

    /* renamed from: r */
    public View m33660r(int i11) {
        if (i11 < 0) {
            return null;
        }
        int[] iArr = this.f27743l;
        if (i11 >= iArr.length) {
            return null;
        }
        return getChildAt(iArr[i11]);
    }

    /* renamed from: s */
    public final boolean m33661s(int i11, int i12) {
        return m33644b(i11, i12) ? mo33656n() ? (this.f27740i & 1) != 0 : (this.f27739h & 1) != 0 : mo33656n() ? (this.f27740i & 2) != 0 : (this.f27739h & 2) != 0;
    }

    public void setAlignContent(int i11) {
        if (this.f27736e != i11) {
            this.f27736e = i11;
            requestLayout();
        }
    }

    public void setAlignItems(int i11) {
        if (this.f27735d != i11) {
            this.f27735d = i11;
            requestLayout();
        }
    }

    public void setDividerDrawable(Drawable drawable) {
        setDividerDrawableHorizontal(drawable);
        setDividerDrawableVertical(drawable);
    }

    public void setDividerDrawableHorizontal(@Nullable Drawable drawable) {
        if (drawable == this.f27737f) {
            return;
        }
        this.f27737f = drawable;
        if (drawable != null) {
            this.f27741j = drawable.getIntrinsicHeight();
        } else {
            this.f27741j = 0;
        }
        m33642A();
        requestLayout();
    }

    public void setDividerDrawableVertical(@Nullable Drawable drawable) {
        if (drawable == this.f27738g) {
            return;
        }
        this.f27738g = drawable;
        if (drawable != null) {
            this.f27742k = drawable.getIntrinsicWidth();
        } else {
            this.f27742k = 0;
        }
        m33642A();
        requestLayout();
    }

    public void setFlexDirection(int i11) {
        if (this.f27732a != i11) {
            this.f27732a = i11;
            requestLayout();
        }
    }

    @Override // com.google.android.flexbox.InterfaceC8891a
    public void setFlexLines(List<C8892b> list) {
        this.f27746o = list;
    }

    public void setFlexWrap(int i11) {
        if (this.f27733b != i11) {
            this.f27733b = i11;
            requestLayout();
        }
    }

    public void setJustifyContent(int i11) {
        if (this.f27734c != i11) {
            this.f27734c = i11;
            requestLayout();
        }
    }

    public void setShowDivider(int i11) {
        setShowDividerVertical(i11);
        setShowDividerHorizontal(i11);
    }

    public void setShowDividerHorizontal(int i11) {
        if (i11 != this.f27739h) {
            this.f27739h = i11;
            requestLayout();
        }
    }

    public void setShowDividerVertical(int i11) {
        if (i11 != this.f27740i) {
            this.f27740i = i11;
            requestLayout();
        }
    }

    /* renamed from: t */
    public final boolean m33662t(int i11) {
        if (i11 >= 0 && i11 < this.f27746o.size()) {
            if (m33643a(i11)) {
                return mo33656n() ? (this.f27739h & 1) != 0 : (this.f27740i & 1) != 0;
            }
            if (mo33656n()) {
                return (this.f27739h & 2) != 0;
            }
            if ((this.f27740i & 2) != 0) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: u */
    public final boolean m33663u(int i11) {
        if (i11 >= 0 && i11 < this.f27746o.size()) {
            for (int i12 = i11 + 1; i12 < this.f27746o.size(); i12++) {
                if (((C8892b) this.f27746o.get(i12)).m33777c() > 0) {
                    return false;
                }
            }
            if (mo33656n()) {
                return (this.f27739h & 4) != 0;
            }
            if ((this.f27740i & 4) != 0) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00be  */
    /* renamed from: v */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m33664v(boolean r25, int r26, int r27, int r28, int r29) {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m33664v(boolean, int, int, int, int):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00bb  */
    /* renamed from: w */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m33665w(boolean r25, boolean r26, int r27, int r28, int r29, int r30) {
        /*
            Method dump skipped, instructions count: 474
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.FlexboxLayout.m33665w(boolean, boolean, int, int, int, int):void");
    }

    /* renamed from: x */
    public final void m33666x(int i11, int i12) {
        int i13;
        this.f27746o.clear();
        this.f27747p.m33830a();
        this.f27745n.m33806c(this.f27747p, i11, i12);
        this.f27746o = this.f27747p.f27834a;
        this.f27745n.m33819p(i11, i12);
        if (this.f27735d == 3) {
            int i14 = 0;
            for (C8892b c8892b : this.f27746o) {
                int iMax = Integer.MIN_VALUE;
                int i15 = i14;
                while (true) {
                    i13 = c8892b.f27820h;
                    if (i15 < i14 + i13) {
                        View viewM33660r = m33660r(i15);
                        LayoutParams layoutParams = (LayoutParams) viewM33660r.getLayoutParams();
                        iMax = this.f27733b != 2 ? Math.max(iMax, viewM33660r.getHeight() + Math.max(c8892b.f27824l - viewM33660r.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).topMargin) + ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin) : Math.max(iMax, viewM33660r.getHeight() + ((ViewGroup.MarginLayoutParams) layoutParams).topMargin + Math.max((c8892b.f27824l - viewM33660r.getMeasuredHeight()) + viewM33660r.getBaseline(), ((ViewGroup.MarginLayoutParams) layoutParams).bottomMargin));
                        i15++;
                    }
                }
                c8892b.f27819g = iMax;
                i14 += i13;
            }
        }
        this.f27745n.m33818o(i11, i12, getPaddingTop() + getPaddingBottom());
        this.f27745n.m33801W();
        m33668z(this.f27732a, i11, i12, this.f27747p.f27835b);
    }

    /* renamed from: y */
    public final void m33667y(int i11, int i12) {
        this.f27746o.clear();
        this.f27747p.m33830a();
        this.f27745n.m33809f(this.f27747p, i11, i12);
        this.f27746o = this.f27747p.f27834a;
        this.f27745n.m33819p(i11, i12);
        this.f27745n.m33818o(i11, i12, getPaddingLeft() + getPaddingRight());
        this.f27745n.m33801W();
        m33668z(this.f27732a, i11, i12, this.f27747p.f27835b);
    }

    /* renamed from: z */
    public final void m33668z(int i11, int i12, int i13, int i14) {
        int sumOfCrossSize;
        int largestMainSize;
        int iM7300x0;
        int iM7300x02;
        int mode = View.MeasureSpec.getMode(i12);
        int size = View.MeasureSpec.getSize(i12);
        int mode2 = View.MeasureSpec.getMode(i13);
        int size2 = View.MeasureSpec.getSize(i13);
        if (i11 == 0 || i11 == 1) {
            sumOfCrossSize = getSumOfCrossSize() + getPaddingTop() + getPaddingBottom();
            largestMainSize = getLargestMainSize();
        } else {
            if (i11 != 2 && i11 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + i11);
            }
            sumOfCrossSize = getLargestMainSize();
            largestMainSize = getSumOfCrossSize() + getPaddingLeft() + getPaddingRight();
        }
        if (mode == Integer.MIN_VALUE) {
            if (size < largestMainSize) {
                i14 = ViewCompat.m7267h(i14, UCExtension.EXTEND_INPUT_TYPE_DIGIT);
            } else {
                size = largestMainSize;
            }
            iM7300x0 = ViewCompat.m7300x0(size, i12, i14);
        } else if (mode == 0) {
            iM7300x0 = ViewCompat.m7300x0(largestMainSize, i12, i14);
        } else {
            if (mode != 1073741824) {
                throw new IllegalStateException("Unknown width mode is set: " + mode);
            }
            if (size < largestMainSize) {
                i14 = ViewCompat.m7267h(i14, UCExtension.EXTEND_INPUT_TYPE_DIGIT);
            }
            iM7300x0 = ViewCompat.m7300x0(size, i12, i14);
        }
        if (mode2 == Integer.MIN_VALUE) {
            if (size2 < sumOfCrossSize) {
                i14 = ViewCompat.m7267h(i14, 256);
            } else {
                size2 = sumOfCrossSize;
            }
            iM7300x02 = ViewCompat.m7300x0(size2, i13, i14);
        } else if (mode2 == 0) {
            iM7300x02 = ViewCompat.m7300x0(sumOfCrossSize, i13, i14);
        } else {
            if (mode2 != 1073741824) {
                throw new IllegalStateException("Unknown height mode is set: " + mode2);
            }
            if (size2 < sumOfCrossSize) {
                i14 = ViewCompat.m7267h(i14, 256);
            }
            iM7300x02 = ViewCompat.m7300x0(size2, i13, i14);
        }
        setMeasuredDimension(iM7300x0, iM7300x02);
    }

    public FlexboxLayout(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f27745n = new C8893c(this);
        this.f27746o = new ArrayList();
        this.f27747p = new C8893c.b();
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8894d.f27838a, i11, 0);
        this.f27732a = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27844g, 0);
        this.f27733b = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27845h, 0);
        this.f27734c = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27846i, 0);
        this.f27735d = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27840c, 4);
        this.f27736e = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27839b, 5);
        Drawable drawable = typedArrayObtainStyledAttributes.getDrawable(AbstractC8894d.f27841d);
        if (drawable != null) {
            setDividerDrawableHorizontal(drawable);
            setDividerDrawableVertical(drawable);
        }
        Drawable drawable2 = typedArrayObtainStyledAttributes.getDrawable(AbstractC8894d.f27842e);
        if (drawable2 != null) {
            setDividerDrawableHorizontal(drawable2);
        }
        Drawable drawable3 = typedArrayObtainStyledAttributes.getDrawable(AbstractC8894d.f27843f);
        if (drawable3 != null) {
            setDividerDrawableVertical(drawable3);
        }
        int i12 = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27847j, 0);
        if (i12 != 0) {
            this.f27740i = i12;
            this.f27739h = i12;
        }
        int i13 = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27849l, 0);
        if (i13 != 0) {
            this.f27740i = i13;
        }
        int i14 = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27848k, 0);
        if (i14 != 0) {
            this.f27739h = i14;
        }
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup
    public ViewGroup.LayoutParams generateLayoutParams(ViewGroup.LayoutParams layoutParams) {
        return new LayoutParams(layoutParams);
    }

    public static class LayoutParams extends ViewGroup.MarginLayoutParams implements FlexItem {
        public static final Parcelable.Creator<LayoutParams> CREATOR = new C8885a();

        /* renamed from: a */
        public int f27748a;

        /* renamed from: b */
        public float f27749b;

        /* renamed from: c */
        public float f27750c;

        /* renamed from: d */
        public int f27751d;

        /* renamed from: e */
        public float f27752e;

        /* renamed from: f */
        public int f27753f;

        /* renamed from: g */
        public int f27754g;

        /* renamed from: h */
        public int f27755h;

        /* renamed from: i */
        public int f27756i;

        /* renamed from: j */
        public boolean f27757j;

        /* renamed from: com.google.android.flexbox.FlexboxLayout$LayoutParams$a */
        public static class C8885a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public LayoutParams createFromParcel(Parcel parcel) {
                return new LayoutParams(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public LayoutParams[] newArray(int i11) {
                return new LayoutParams[i11];
            }
        }

        public LayoutParams(Context context, AttributeSet attributeSet) {
            super(context, attributeSet);
            this.f27748a = 1;
            this.f27749b = 0.0f;
            this.f27750c = 1.0f;
            this.f27751d = -1;
            this.f27752e = -1.0f;
            this.f27755h = 16777215;
            this.f27756i = 16777215;
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC8894d.f27850m);
            this.f27748a = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27859v, 1);
            this.f27749b = typedArrayObtainStyledAttributes.getFloat(AbstractC8894d.f27853p, 0.0f);
            this.f27750c = typedArrayObtainStyledAttributes.getFloat(AbstractC8894d.f27854q, 1.0f);
            this.f27751d = typedArrayObtainStyledAttributes.getInt(AbstractC8894d.f27851n, -1);
            this.f27752e = typedArrayObtainStyledAttributes.getFraction(AbstractC8894d.f27852o, 1, 1, -1.0f);
            this.f27753f = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8894d.f27858u, 0);
            this.f27754g = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8894d.f27857t, 0);
            this.f27755h = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8894d.f27856s, 16777215);
            this.f27756i = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC8894d.f27855r, 16777215);
            this.f27757j = typedArrayObtainStyledAttributes.getBoolean(AbstractC8894d.f27860w, false);
            typedArrayObtainStyledAttributes.recycle();
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: D0 */
        public boolean mo33627D0() {
            return this.f27757j;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: I */
        public int mo33628I() {
            return this.f27751d;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: K */
        public float mo33629K() {
            return this.f27750c;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: L0 */
        public int mo33630L0() {
            return this.f27755h;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: L1 */
        public int mo33631L1() {
            return ((ViewGroup.MarginLayoutParams) this).rightMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: N */
        public int mo33632N() {
            return this.f27753f;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: O1 */
        public int mo33633O1() {
            return this.f27754g;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: V1 */
        public int mo33634V1() {
            return this.f27756i;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // com.google.android.flexbox.FlexItem
        public int getOrder() {
            return this.f27748a;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: i0 */
        public int mo33635i0() {
            return ((ViewGroup.MarginLayoutParams) this).topMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: k1 */
        public int mo33636k1() {
            return ((ViewGroup.MarginLayoutParams) this).bottomMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: n1 */
        public int mo33637n1() {
            return ((ViewGroup.MarginLayoutParams) this).leftMargin;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: q */
        public int mo33638q() {
            return ((ViewGroup.MarginLayoutParams) this).height;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: r */
        public int mo33639r() {
            return ((ViewGroup.MarginLayoutParams) this).width;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: r0 */
        public float mo33640r0() {
            return this.f27749b;
        }

        @Override // com.google.android.flexbox.FlexItem
        /* renamed from: w0 */
        public float mo33641w0() {
            return this.f27752e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            parcel.writeInt(this.f27748a);
            parcel.writeFloat(this.f27749b);
            parcel.writeFloat(this.f27750c);
            parcel.writeInt(this.f27751d);
            parcel.writeFloat(this.f27752e);
            parcel.writeInt(this.f27753f);
            parcel.writeInt(this.f27754g);
            parcel.writeInt(this.f27755h);
            parcel.writeInt(this.f27756i);
            parcel.writeByte(this.f27757j ? (byte) 1 : (byte) 0);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).bottomMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).leftMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).rightMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).topMargin);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).height);
            parcel.writeInt(((ViewGroup.MarginLayoutParams) this).width);
        }

        public LayoutParams(ViewGroup.LayoutParams layoutParams) {
            super(layoutParams);
            this.f27748a = 1;
            this.f27749b = 0.0f;
            this.f27750c = 1.0f;
            this.f27751d = -1;
            this.f27752e = -1.0f;
            this.f27755h = 16777215;
            this.f27756i = 16777215;
        }

        public LayoutParams(int i11, int i12) {
            super(new ViewGroup.LayoutParams(i11, i12));
            this.f27748a = 1;
            this.f27749b = 0.0f;
            this.f27750c = 1.0f;
            this.f27751d = -1;
            this.f27752e = -1.0f;
            this.f27755h = 16777215;
            this.f27756i = 16777215;
        }

        public LayoutParams(Parcel parcel) {
            super(0, 0);
            this.f27748a = 1;
            this.f27749b = 0.0f;
            this.f27750c = 1.0f;
            this.f27751d = -1;
            this.f27752e = -1.0f;
            this.f27755h = 16777215;
            this.f27756i = 16777215;
            this.f27748a = parcel.readInt();
            this.f27749b = parcel.readFloat();
            this.f27750c = parcel.readFloat();
            this.f27751d = parcel.readInt();
            this.f27752e = parcel.readFloat();
            this.f27753f = parcel.readInt();
            this.f27754g = parcel.readInt();
            this.f27755h = parcel.readInt();
            this.f27756i = parcel.readInt();
            this.f27757j = parcel.readByte() != 0;
            ((ViewGroup.MarginLayoutParams) this).bottomMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).leftMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).rightMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).topMargin = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).height = parcel.readInt();
            ((ViewGroup.MarginLayoutParams) this).width = parcel.readInt();
        }
    }
}
