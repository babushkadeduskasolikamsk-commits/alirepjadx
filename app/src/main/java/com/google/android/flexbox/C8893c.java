package com.google.android.flexbox;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.ViewCompat;
import com.p125uc.webview.export.extension.UCCore;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

/* renamed from: com.google.android.flexbox.c */
/* loaded from: classes4.dex */
public class C8893c {

    /* renamed from: a */
    public final InterfaceC8891a f27829a;

    /* renamed from: b */
    public boolean[] f27830b;

    /* renamed from: c */
    public int[] f27831c;

    /* renamed from: d */
    public long[] f27832d;

    /* renamed from: e */
    public long[] f27833e;

    /* renamed from: com.google.android.flexbox.c$b */
    public static class b {

        /* renamed from: a */
        public List f27834a;

        /* renamed from: b */
        public int f27835b;

        /* renamed from: a */
        public void m33830a() {
            this.f27834a = null;
            this.f27835b = 0;
        }
    }

    /* renamed from: com.google.android.flexbox.c$c */
    public static class c implements Comparable {

        /* renamed from: a */
        public int f27836a;

        /* renamed from: b */
        public int f27837b;

        public c() {
        }

        @Override // java.lang.Comparable
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compareTo(c cVar) {
            int i11 = this.f27837b;
            int i12 = cVar.f27837b;
            return i11 != i12 ? i11 - i12 : this.f27836a - cVar.f27836a;
        }

        public String toString() {
            return "Order{order=" + this.f27837b + ", index=" + this.f27836a + '}';
        }
    }

    public C8893c(InterfaceC8891a interfaceC8891a) {
        this.f27829a = interfaceC8891a;
    }

    /* renamed from: A */
    public final int m33779A(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.mo33636k1() : flexItem.getMarginEnd();
    }

    /* renamed from: B */
    public final int m33780B(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.getMarginEnd() : flexItem.mo33636k1();
    }

    /* renamed from: C */
    public final int m33781C(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.mo33635i0() : flexItem.getMarginStart();
    }

    /* renamed from: D */
    public final int m33782D(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.getMarginStart() : flexItem.mo33635i0();
    }

    /* renamed from: E */
    public final int m33783E(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.mo33638q() : flexItem.mo33639r();
    }

    /* renamed from: F */
    public final int m33784F(FlexItem flexItem, boolean z11) {
        return z11 ? flexItem.mo33639r() : flexItem.mo33638q();
    }

    /* renamed from: G */
    public final int m33785G(boolean z11) {
        return z11 ? this.f27829a.getPaddingBottom() : this.f27829a.getPaddingEnd();
    }

    /* renamed from: H */
    public final int m33786H(boolean z11) {
        return z11 ? this.f27829a.getPaddingEnd() : this.f27829a.getPaddingBottom();
    }

    /* renamed from: I */
    public final int m33787I(boolean z11) {
        return z11 ? this.f27829a.getPaddingTop() : this.f27829a.getPaddingStart();
    }

    /* renamed from: J */
    public final int m33788J(boolean z11) {
        return z11 ? this.f27829a.getPaddingStart() : this.f27829a.getPaddingTop();
    }

    /* renamed from: K */
    public final int m33789K(View view, boolean z11) {
        return z11 ? view.getMeasuredHeight() : view.getMeasuredWidth();
    }

    /* renamed from: L */
    public final int m33790L(View view, boolean z11) {
        return z11 ? view.getMeasuredWidth() : view.getMeasuredHeight();
    }

    /* renamed from: M */
    public final boolean m33791M(int i11, int i12, C8892b c8892b) {
        return i11 == i12 - 1 && c8892b.m33777c() != 0;
    }

    /* renamed from: N */
    public boolean m33792N(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f27829a.getFlexItemCount();
        if (sparseIntArray.size() != flexItemCount) {
            return true;
        }
        for (int i11 = 0; i11 < flexItemCount; i11++) {
            View viewMo33647e = this.f27829a.mo33647e(i11);
            if (viewMo33647e != null && ((FlexItem) viewMo33647e.getLayoutParams()).getOrder() != sparseIntArray.get(i11)) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: O */
    public final boolean m33793O(View view, int i11, int i12, int i13, int i14, FlexItem flexItem, int i15, int i16) {
        if (this.f27829a.getFlexWrap() == 0) {
            return false;
        }
        if (flexItem.mo33627D0()) {
            return true;
        }
        if (i11 == 0) {
            return false;
        }
        int iMo33655m = this.f27829a.mo33655m(view, i15, i16);
        if (iMo33655m > 0) {
            i14 += iMo33655m;
        }
        return i12 < i13 + i14;
    }

    /* renamed from: P */
    public void m33794P(View view, C8892b c8892b, int i11, int i12, int i13, int i14) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f27829a.getAlignItems();
        if (flexItem.mo33628I() != -1) {
            alignItems = flexItem.mo33628I();
        }
        int i15 = c8892b.f27819g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (this.f27829a.getFlexWrap() == 2) {
                    view.layout(i11, (i12 - i15) + view.getMeasuredHeight() + flexItem.mo33635i0(), i13, (i14 - i15) + view.getMeasuredHeight() + flexItem.mo33635i0());
                    return;
                } else {
                    int i16 = i12 + i15;
                    view.layout(i11, (i16 - view.getMeasuredHeight()) - flexItem.mo33636k1(), i13, i16 - flexItem.mo33636k1());
                    return;
                }
            }
            if (alignItems == 2) {
                int measuredHeight = (((i15 - view.getMeasuredHeight()) + flexItem.mo33635i0()) - flexItem.mo33636k1()) / 2;
                if (this.f27829a.getFlexWrap() != 2) {
                    int i17 = i12 + measuredHeight;
                    view.layout(i11, i17, i13, view.getMeasuredHeight() + i17);
                    return;
                } else {
                    int i18 = i12 - measuredHeight;
                    view.layout(i11, i18, i13, view.getMeasuredHeight() + i18);
                    return;
                }
            }
            if (alignItems == 3) {
                if (this.f27829a.getFlexWrap() != 2) {
                    int iMax = Math.max(c8892b.f27824l - view.getBaseline(), flexItem.mo33635i0());
                    view.layout(i11, i12 + iMax, i13, i14 + iMax);
                    return;
                } else {
                    int iMax2 = Math.max((c8892b.f27824l - view.getMeasuredHeight()) + view.getBaseline(), flexItem.mo33636k1());
                    view.layout(i11, i12 - iMax2, i13, i14 - iMax2);
                    return;
                }
            }
            if (alignItems != 4) {
                return;
            }
        }
        if (this.f27829a.getFlexWrap() != 2) {
            view.layout(i11, i12 + flexItem.mo33635i0(), i13, i14 + flexItem.mo33635i0());
        } else {
            view.layout(i11, i12 - flexItem.mo33636k1(), i13, i14 - flexItem.mo33636k1());
        }
    }

    /* renamed from: Q */
    public void m33795Q(View view, C8892b c8892b, boolean z11, int i11, int i12, int i13, int i14) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int alignItems = this.f27829a.getAlignItems();
        if (flexItem.mo33628I() != -1) {
            alignItems = flexItem.mo33628I();
        }
        int i15 = c8892b.f27819g;
        if (alignItems != 0) {
            if (alignItems == 1) {
                if (z11) {
                    view.layout((i11 - i15) + view.getMeasuredWidth() + flexItem.mo33637n1(), i12, (i13 - i15) + view.getMeasuredWidth() + flexItem.mo33637n1(), i14);
                    return;
                } else {
                    view.layout(((i11 + i15) - view.getMeasuredWidth()) - flexItem.mo33631L1(), i12, ((i13 + i15) - view.getMeasuredWidth()) - flexItem.mo33631L1(), i14);
                    return;
                }
            }
            if (alignItems == 2) {
                ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) view.getLayoutParams();
                int measuredWidth = (((i15 - view.getMeasuredWidth()) + AbstractC1682i.m7612b(marginLayoutParams)) - AbstractC1682i.m7611a(marginLayoutParams)) / 2;
                if (z11) {
                    view.layout(i11 - measuredWidth, i12, i13 - measuredWidth, i14);
                    return;
                } else {
                    view.layout(i11 + measuredWidth, i12, i13 + measuredWidth, i14);
                    return;
                }
            }
            if (alignItems != 3 && alignItems != 4) {
                return;
            }
        }
        if (z11) {
            view.layout(i11 - flexItem.mo33631L1(), i12, i13 - flexItem.mo33631L1(), i14);
        } else {
            view.layout(i11 + flexItem.mo33637n1(), i12, i13 + flexItem.mo33637n1(), i14);
        }
    }

    /* renamed from: R */
    public long m33796R(int i11, int i12) {
        return (i11 & 4294967295L) | (i12 << 32);
    }

    /* renamed from: S */
    public final void m33797S(int i11, int i12, C8892b c8892b, int i13, int i14, boolean z11) {
        float f11;
        int iMax;
        int iMo33632N;
        int i15 = c8892b.f27817e;
        float f12 = c8892b.f27823k;
        if (f12 <= 0.0f || i13 > i15) {
            return;
        }
        float f13 = (i15 - i13) / f12;
        c8892b.f27817e = i14 + c8892b.f27818f;
        if (!z11) {
            c8892b.f27819g = Integer.MIN_VALUE;
        }
        int i16 = 0;
        boolean z12 = false;
        int i17 = 0;
        float f14 = 0.0f;
        while (i16 < c8892b.f27820h) {
            int i18 = c8892b.f27827o + i16;
            View viewMo33653k = this.f27829a.mo33653k(i18);
            if (viewMo33653k == null || viewMo33653k.getVisibility() == 8) {
                f11 = f13;
            } else {
                FlexItem flexItem = (FlexItem) viewMo33653k.getLayoutParams();
                int flexDirection = this.f27829a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    int measuredWidth = viewMo33653k.getMeasuredWidth();
                    long[] jArr = this.f27833e;
                    if (jArr != null) {
                        measuredWidth = m33827x(jArr[i18]);
                    }
                    int measuredHeight = viewMo33653k.getMeasuredHeight();
                    long[] jArr2 = this.f27833e;
                    f11 = f13;
                    if (jArr2 != null) {
                        measuredHeight = m33826w(jArr2[i18]);
                    }
                    if (!this.f27830b[i18] && flexItem.mo33629K() > 0.0f) {
                        float fMo33629K = measuredWidth - (f11 * flexItem.mo33629K());
                        if (i16 == c8892b.f27820h - 1) {
                            fMo33629K += f14;
                            f14 = 0.0f;
                        }
                        int iRound = Math.round(fMo33629K);
                        if (iRound < flexItem.mo33632N()) {
                            iMo33632N = flexItem.mo33632N();
                            this.f27830b[i18] = true;
                            c8892b.f27823k -= flexItem.mo33629K();
                            z12 = true;
                        } else {
                            f14 += fMo33629K - iRound;
                            double d11 = f14;
                            if (d11 > 1.0d) {
                                iMo33632N = iRound + 1;
                                f14 -= 1.0f;
                            } else if (d11 < -1.0d) {
                                iMo33632N = iRound - 1;
                                f14 += 1.0f;
                            } else {
                                iMo33632N = iRound;
                            }
                        }
                        int iM33828y = m33828y(i12, flexItem, c8892b.f27825m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iMo33632N, UCCore.VERIFY_POLICY_QUICK);
                        viewMo33653k.measure(iMakeMeasureSpec, iM33828y);
                        int measuredWidth2 = viewMo33653k.getMeasuredWidth();
                        int measuredHeight2 = viewMo33653k.getMeasuredHeight();
                        m33803Y(i18, iMakeMeasureSpec, iM33828y, viewMo33653k);
                        this.f27829a.mo33654l(i18, viewMo33653k);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i17, measuredHeight + flexItem.mo33635i0() + flexItem.mo33636k1() + this.f27829a.mo33651i(viewMo33653k));
                    c8892b.f27817e += measuredWidth + flexItem.mo33637n1() + flexItem.mo33631L1();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo33653k.getMeasuredHeight();
                    long[] jArr3 = this.f27833e;
                    if (jArr3 != null) {
                        measuredHeight3 = m33826w(jArr3[i18]);
                    }
                    int measuredWidth3 = viewMo33653k.getMeasuredWidth();
                    long[] jArr4 = this.f27833e;
                    if (jArr4 != null) {
                        measuredWidth3 = m33827x(jArr4[i18]);
                    }
                    if (!this.f27830b[i18] && flexItem.mo33629K() > 0.0f) {
                        float fMo33629K2 = measuredHeight3 - (flexItem.mo33629K() * f13);
                        if (i16 == c8892b.f27820h - 1) {
                            fMo33629K2 += f14;
                            f14 = 0.0f;
                        }
                        int iRound2 = Math.round(fMo33629K2);
                        if (iRound2 < flexItem.mo33633O1()) {
                            iRound2 = flexItem.mo33633O1();
                            this.f27830b[i18] = true;
                            c8892b.f27823k -= flexItem.mo33629K();
                            z12 = true;
                        } else {
                            f14 += fMo33629K2 - iRound2;
                            double d12 = f14;
                            if (d12 > 1.0d) {
                                iRound2++;
                                f14 -= 1.0f;
                            } else if (d12 < -1.0d) {
                                iRound2--;
                                f14 += 1.0f;
                            }
                        }
                        int iM33829z = m33829z(i11, flexItem, c8892b.f27825m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, UCCore.VERIFY_POLICY_QUICK);
                        viewMo33653k.measure(iM33829z, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo33653k.getMeasuredWidth();
                        int measuredHeight4 = viewMo33653k.getMeasuredHeight();
                        m33803Y(i18, iM33829z, iMakeMeasureSpec2, viewMo33653k);
                        this.f27829a.mo33654l(i18, viewMo33653k);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i17, measuredWidth3 + flexItem.mo33637n1() + flexItem.mo33631L1() + this.f27829a.mo33651i(viewMo33653k));
                    c8892b.f27817e += measuredHeight3 + flexItem.mo33635i0() + flexItem.mo33636k1();
                    f11 = f13;
                }
                c8892b.f27819g = Math.max(c8892b.f27819g, iMax);
                i17 = iMax;
            }
            i16++;
            f13 = f11;
        }
        if (!z12 || i15 == c8892b.f27817e) {
            return;
        }
        m33797S(i11, i12, c8892b, i13, i14, true);
    }

    /* renamed from: T */
    public final int[] m33798T(int i11, List list, SparseIntArray sparseIntArray) {
        Collections.sort(list);
        sparseIntArray.clear();
        int[] iArr = new int[i11];
        Iterator it = list.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            c cVar = (c) it.next();
            int i13 = cVar.f27836a;
            iArr[i12] = i13;
            sparseIntArray.append(i13, cVar.f27837b);
            i12++;
        }
        return iArr;
    }

    /* renamed from: U */
    public final void m33799U(View view, int i11, int i12) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i11 - flexItem.mo33637n1()) - flexItem.mo33631L1()) - this.f27829a.mo33651i(view), flexItem.mo33632N()), flexItem.mo33630L0());
        long[] jArr = this.f27833e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m33826w(jArr[i12]) : view.getMeasuredHeight(), UCCore.VERIFY_POLICY_QUICK);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, UCCore.VERIFY_POLICY_QUICK);
        view.measure(iMakeMeasureSpec2, iMakeMeasureSpec);
        m33803Y(i12, iMakeMeasureSpec2, iMakeMeasureSpec, view);
        this.f27829a.mo33654l(i12, view);
    }

    /* renamed from: V */
    public final void m33800V(View view, int i11, int i12) {
        FlexItem flexItem = (FlexItem) view.getLayoutParams();
        int iMin = Math.min(Math.max(((i11 - flexItem.mo33635i0()) - flexItem.mo33636k1()) - this.f27829a.mo33651i(view), flexItem.mo33633O1()), flexItem.mo33634V1());
        long[] jArr = this.f27833e;
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(jArr != null ? m33827x(jArr[i12]) : view.getMeasuredWidth(), UCCore.VERIFY_POLICY_QUICK);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iMin, UCCore.VERIFY_POLICY_QUICK);
        view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
        m33803Y(i12, iMakeMeasureSpec, iMakeMeasureSpec2, view);
        this.f27829a.mo33654l(i12, view);
    }

    /* renamed from: W */
    public void m33801W() {
        m33802X(0);
    }

    /* renamed from: X */
    public void m33802X(int i11) {
        View viewMo33653k;
        if (i11 >= this.f27829a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f27829a.getFlexDirection();
        if (this.f27829a.getAlignItems() != 4) {
            for (C8892b c8892b : this.f27829a.getFlexLinesInternal()) {
                for (Integer num : c8892b.f27826n) {
                    View viewMo33653k2 = this.f27829a.mo33653k(num.intValue());
                    if (flexDirection == 0 || flexDirection == 1) {
                        m33800V(viewMo33653k2, c8892b.f27819g, num.intValue());
                    } else {
                        if (flexDirection != 2 && flexDirection != 3) {
                            throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                        }
                        m33799U(viewMo33653k2, c8892b.f27819g, num.intValue());
                    }
                }
            }
            return;
        }
        int[] iArr = this.f27831c;
        List flexLinesInternal = this.f27829a.getFlexLinesInternal();
        int size = flexLinesInternal.size();
        for (int i12 = iArr != null ? iArr[i11] : 0; i12 < size; i12++) {
            C8892b c8892b2 = (C8892b) flexLinesInternal.get(i12);
            int i13 = c8892b2.f27820h;
            for (int i14 = 0; i14 < i13; i14++) {
                int i15 = c8892b2.f27827o + i14;
                if (i14 < this.f27829a.getFlexItemCount() && (viewMo33653k = this.f27829a.mo33653k(i15)) != null && viewMo33653k.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewMo33653k.getLayoutParams();
                    if (flexItem.mo33628I() == -1 || flexItem.mo33628I() == 4) {
                        if (flexDirection == 0 || flexDirection == 1) {
                            m33800V(viewMo33653k, c8892b2.f27819g, i15);
                        } else {
                            if (flexDirection != 2 && flexDirection != 3) {
                                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
                            }
                            m33799U(viewMo33653k, c8892b2.f27819g, i15);
                        }
                    }
                }
            }
        }
    }

    /* renamed from: Y */
    public final void m33803Y(int i11, int i12, int i13, View view) {
        long[] jArr = this.f27832d;
        if (jArr != null) {
            jArr[i11] = m33796R(i12, i13);
        }
        long[] jArr2 = this.f27833e;
        if (jArr2 != null) {
            jArr2[i11] = m33796R(view.getMeasuredWidth(), view.getMeasuredHeight());
        }
    }

    /* renamed from: a */
    public final void m33804a(List list, C8892b c8892b, int i11, int i12) {
        c8892b.f27825m = i12;
        this.f27829a.mo33652j(c8892b);
        c8892b.f27828p = i11;
        list.add(c8892b);
    }

    /* renamed from: b */
    public void m33805b(b bVar, int i11, int i12, int i13, int i14, int i15, List list) {
        int i16;
        b bVar2;
        int i17;
        int i18;
        int i19;
        int i21;
        int iMo33649g;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int i28 = i11;
        boolean zMo33656n = this.f27829a.mo33656n();
        int mode = View.MeasureSpec.getMode(i28);
        int size = View.MeasureSpec.getSize(i28);
        List arrayList = list == null ? new ArrayList() : list;
        bVar.f27834a = arrayList;
        boolean z11 = i15 == -1;
        int iM33788J = m33788J(zMo33656n);
        int iM33786H = m33786H(zMo33656n);
        int iM33787I = m33787I(zMo33656n);
        int iM33785G = m33785G(zMo33656n);
        C8892b c8892b = new C8892b();
        int i29 = i14;
        c8892b.f27827o = i29;
        int i31 = iM33788J + iM33786H;
        c8892b.f27817e = i31;
        int flexItemCount = this.f27829a.getFlexItemCount();
        boolean z12 = z11;
        C8892b c8892b2 = c8892b;
        int i32 = 0;
        int iM7267h = 0;
        int i33 = 0;
        int i34 = Integer.MIN_VALUE;
        while (true) {
            if (i29 >= flexItemCount) {
                i16 = iM7267h;
                bVar2 = bVar;
                break;
            }
            View viewMo33653k = this.f27829a.mo33653k(i29);
            if (viewMo33653k != null) {
                i17 = i31;
                if (viewMo33653k.getVisibility() != 8) {
                    FlexItem flexItem = (FlexItem) viewMo33653k.getLayoutParams();
                    int i35 = flexItemCount;
                    if (flexItem.mo33628I() == 4) {
                        c8892b2.f27826n.add(Integer.valueOf(i29));
                    }
                    int iM33784F = m33784F(flexItem, zMo33656n);
                    if (flexItem.mo33641w0() != -1.0f && mode == 1073741824) {
                        iM33784F = Math.round(size * flexItem.mo33641w0());
                    }
                    if (zMo33656n) {
                        i18 = mode;
                        iMo33649g = this.f27829a.mo33646d(i28, i17 + m33782D(flexItem, true) + m33780B(flexItem, true), iM33784F);
                        i19 = size;
                        i21 = i32;
                        int iMo33649g2 = this.f27829a.mo33649g(i12, iM33787I + iM33785G + m33781C(flexItem, true) + m33779A(flexItem, true) + i32, m33783E(flexItem, true));
                        viewMo33653k.measure(iMo33649g, iMo33649g2);
                        m33803Y(i29, iMo33649g, iMo33649g2, viewMo33653k);
                    } else {
                        i18 = mode;
                        i19 = size;
                        i21 = i32;
                        int iMo33646d = this.f27829a.mo33646d(i12, iM33787I + iM33785G + m33781C(flexItem, false) + m33779A(flexItem, false) + i21, m33783E(flexItem, false));
                        iMo33649g = this.f27829a.mo33649g(i28, i17 + m33782D(flexItem, false) + m33780B(flexItem, false), iM33784F);
                        viewMo33653k.measure(iMo33646d, iMo33649g);
                        m33803Y(i29, iMo33646d, iMo33649g, viewMo33653k);
                    }
                    this.f27829a.mo33654l(i29, viewMo33653k);
                    m33812i(viewMo33653k, i29);
                    iM7267h = ViewCompat.m7267h(iM7267h, ViewCompat.m7211I(viewMo33653k));
                    int i36 = iMo33649g;
                    C8892b c8892b3 = c8892b2;
                    i22 = i29;
                    int i37 = i33;
                    i23 = i17;
                    i24 = i35;
                    int i38 = i21;
                    int i39 = i19;
                    i25 = i39;
                    if (m33793O(viewMo33653k, i18, i39, c8892b2.f27817e, m33790L(viewMo33653k, zMo33656n) + m33782D(flexItem, zMo33656n) + m33780B(flexItem, zMo33656n), flexItem, i22, i37)) {
                        if (c8892b3.m33777c() > 0) {
                            m33804a(arrayList, c8892b3, i22 > 0 ? i22 - 1 : 0, i38);
                            i32 = i38 + c8892b3.f27819g;
                        } else {
                            i32 = i38;
                        }
                        if (zMo33656n) {
                            if (flexItem.mo33638q() == -1) {
                                InterfaceC8891a interfaceC8891a = this.f27829a;
                                viewMo33653k.measure(i36, interfaceC8891a.mo33649g(i12, interfaceC8891a.getPaddingTop() + this.f27829a.getPaddingBottom() + flexItem.mo33635i0() + flexItem.mo33636k1() + i32, flexItem.mo33638q()));
                                m33812i(viewMo33653k, i22);
                            }
                        } else if (flexItem.mo33639r() == -1) {
                            InterfaceC8891a interfaceC8891a2 = this.f27829a;
                            viewMo33653k.measure(interfaceC8891a2.mo33646d(i12, interfaceC8891a2.getPaddingLeft() + this.f27829a.getPaddingRight() + flexItem.mo33637n1() + flexItem.mo33631L1() + i32, flexItem.mo33639r()), i36);
                            m33812i(viewMo33653k, i22);
                        }
                        c8892b2 = new C8892b();
                        c8892b2.f27820h = 1;
                        c8892b2.f27817e = i23;
                        c8892b2.f27827o = i22;
                        i27 = Integer.MIN_VALUE;
                        i26 = 0;
                    } else {
                        c8892b3.f27820h++;
                        i26 = i37 + 1;
                        c8892b2 = c8892b3;
                        i32 = i38;
                        i27 = i34;
                    }
                    int[] iArr = this.f27831c;
                    if (iArr != null) {
                        iArr[i22] = arrayList.size();
                    }
                    c8892b2.f27817e += m33790L(viewMo33653k, zMo33656n) + m33782D(flexItem, zMo33656n) + m33780B(flexItem, zMo33656n);
                    c8892b2.f27822j += flexItem.mo33640r0();
                    c8892b2.f27823k += flexItem.mo33629K();
                    this.f27829a.mo33645c(viewMo33653k, i22, i26, c8892b2);
                    int iMax = Math.max(i27, m33789K(viewMo33653k, zMo33656n) + m33781C(flexItem, zMo33656n) + m33779A(flexItem, zMo33656n) + this.f27829a.mo33651i(viewMo33653k));
                    c8892b2.f27819g = Math.max(c8892b2.f27819g, iMax);
                    if (zMo33656n) {
                        if (this.f27829a.getFlexWrap() != 2) {
                            c8892b2.f27824l = Math.max(c8892b2.f27824l, viewMo33653k.getBaseline() + flexItem.mo33635i0());
                        } else {
                            c8892b2.f27824l = Math.max(c8892b2.f27824l, (viewMo33653k.getMeasuredHeight() - viewMo33653k.getBaseline()) + flexItem.mo33636k1());
                        }
                    }
                    if (m33791M(i22, i24, c8892b2)) {
                        m33804a(arrayList, c8892b2, i22, i32);
                        i32 += c8892b2.f27819g;
                    }
                    if (i15 != -1 && arrayList.size() > 0) {
                        if (((C8892b) arrayList.get(arrayList.size() - 1)).f27828p >= i15 && i22 >= i15 && !z12) {
                            i32 = -c8892b2.m33775a();
                            z12 = true;
                        }
                    }
                    if (i32 > i13 && z12) {
                        bVar2 = bVar;
                        i16 = iM7267h;
                        break;
                    }
                    i34 = iMax;
                    i33 = i26;
                    i29 = i22 + 1;
                    size = i25;
                    flexItemCount = i24;
                    i31 = i23;
                    mode = i18;
                    i28 = i11;
                } else {
                    c8892b2.f27821i++;
                    c8892b2.f27820h++;
                    if (m33791M(i29, flexItemCount, c8892b2)) {
                        m33804a(arrayList, c8892b2, i29, i32);
                    }
                }
            } else {
                if (m33791M(i29, flexItemCount, c8892b2)) {
                    m33804a(arrayList, c8892b2, i29, i32);
                }
                i17 = i31;
            }
            i18 = mode;
            i25 = size;
            i24 = flexItemCount;
            i22 = i29;
            i23 = i17;
            i29 = i22 + 1;
            size = i25;
            flexItemCount = i24;
            i31 = i23;
            mode = i18;
            i28 = i11;
        }
        bVar2.f27835b = i16;
    }

    /* renamed from: c */
    public void m33806c(b bVar, int i11, int i12) {
        m33805b(bVar, i11, i12, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: d */
    public void m33807d(b bVar, int i11, int i12, int i13, int i14, List list) {
        m33805b(bVar, i11, i12, i13, i14, -1, list);
    }

    /* renamed from: e */
    public void m33808e(b bVar, int i11, int i12, int i13, int i14, List list) {
        m33805b(bVar, i11, i12, i13, 0, i14, list);
    }

    /* renamed from: f */
    public void m33809f(b bVar, int i11, int i12) {
        m33805b(bVar, i12, i11, Integer.MAX_VALUE, 0, -1, null);
    }

    /* renamed from: g */
    public void m33810g(b bVar, int i11, int i12, int i13, int i14, List list) {
        m33805b(bVar, i12, i11, i13, i14, -1, list);
    }

    /* renamed from: h */
    public void m33811h(b bVar, int i11, int i12, int i13, int i14, List list) {
        m33805b(bVar, i12, i11, i13, 0, i14, list);
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002d  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:20:? A[RETURN, SYNTHETIC] */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m33812i(android.view.View r7, int r8) {
        /*
            r6 = this;
            android.view.ViewGroup$LayoutParams r0 = r7.getLayoutParams()
            com.google.android.flexbox.FlexItem r0 = (com.google.android.flexbox.FlexItem) r0
            int r1 = r7.getMeasuredWidth()
            int r2 = r7.getMeasuredHeight()
            int r3 = r0.mo33632N()
            r4 = 1
            if (r1 >= r3) goto L1b
            int r1 = r0.mo33632N()
        L19:
            r3 = 1
            goto L27
        L1b:
            int r3 = r0.mo33630L0()
            if (r1 <= r3) goto L26
            int r1 = r0.mo33630L0()
            goto L19
        L26:
            r3 = 0
        L27:
            int r5 = r0.mo33633O1()
            if (r2 >= r5) goto L32
            int r2 = r0.mo33633O1()
            goto L3e
        L32:
            int r5 = r0.mo33634V1()
            if (r2 <= r5) goto L3d
            int r2 = r0.mo33634V1()
            goto L3e
        L3d:
            r4 = r3
        L3e:
            if (r4 == 0) goto L55
            r0 = 1073741824(0x40000000, float:2.0)
            int r1 = android.view.View.MeasureSpec.makeMeasureSpec(r1, r0)
            int r0 = android.view.View.MeasureSpec.makeMeasureSpec(r2, r0)
            r7.measure(r1, r0)
            r6.m33803Y(r8, r1, r0, r7)
            com.google.android.flexbox.a r0 = r6.f27829a
            r0.mo33654l(r8, r7)
        L55:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.flexbox.C8893c.m33812i(android.view.View, int):void");
    }

    /* renamed from: j */
    public void m33813j(List list, int i11) {
        int i12 = this.f27831c[i11];
        if (i12 == -1) {
            i12 = 0;
        }
        for (int size = list.size() - 1; size >= i12; size--) {
            list.remove(size);
        }
        int[] iArr = this.f27831c;
        int length = iArr.length - 1;
        if (i11 > length) {
            Arrays.fill(iArr, -1);
        } else {
            Arrays.fill(iArr, i11, length, -1);
        }
        long[] jArr = this.f27832d;
        int length2 = jArr.length - 1;
        if (i11 > length2) {
            Arrays.fill(jArr, 0L);
        } else {
            Arrays.fill(jArr, i11, length2, 0L);
        }
    }

    /* renamed from: k */
    public final List m33814k(List list, int i11, int i12) {
        int i13 = (i11 - i12) / 2;
        ArrayList arrayList = new ArrayList();
        C8892b c8892b = new C8892b();
        c8892b.f27819g = i13;
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            if (i14 == 0) {
                arrayList.add(c8892b);
            }
            arrayList.add((C8892b) list.get(i14));
            if (i14 == list.size() - 1) {
                arrayList.add(c8892b);
            }
        }
        return arrayList;
    }

    /* renamed from: l */
    public final List m33815l(int i11) {
        ArrayList arrayList = new ArrayList(i11);
        for (int i12 = 0; i12 < i11; i12++) {
            FlexItem flexItem = (FlexItem) this.f27829a.mo33647e(i12).getLayoutParams();
            c cVar = new c();
            cVar.f27837b = flexItem.getOrder();
            cVar.f27836a = i12;
            arrayList.add(cVar);
        }
        return arrayList;
    }

    /* renamed from: m */
    public int[] m33816m(SparseIntArray sparseIntArray) {
        int flexItemCount = this.f27829a.getFlexItemCount();
        return m33798T(flexItemCount, m33815l(flexItemCount), sparseIntArray);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: n */
    public int[] m33817n(View view, int i11, ViewGroup.LayoutParams layoutParams, SparseIntArray sparseIntArray) {
        int flexItemCount = this.f27829a.getFlexItemCount();
        List listM33815l = m33815l(flexItemCount);
        c cVar = new c();
        if (view == null || !(layoutParams instanceof FlexItem)) {
            cVar.f27837b = 1;
        } else {
            cVar.f27837b = ((FlexItem) layoutParams).getOrder();
        }
        if (i11 == -1 || i11 == flexItemCount || i11 >= this.f27829a.getFlexItemCount()) {
            cVar.f27836a = flexItemCount;
        } else {
            cVar.f27836a = i11;
            while (i11 < flexItemCount) {
                ((c) listM33815l.get(i11)).f27836a++;
                i11++;
            }
        }
        listM33815l.add(cVar);
        return m33798T(flexItemCount + 1, listM33815l, sparseIntArray);
    }

    /* renamed from: o */
    public void m33818o(int i11, int i12, int i13) {
        int mode;
        int size;
        int flexDirection = this.f27829a.getFlexDirection();
        if (flexDirection == 0 || flexDirection == 1) {
            int mode2 = View.MeasureSpec.getMode(i12);
            int size2 = View.MeasureSpec.getSize(i12);
            mode = mode2;
            size = size2;
        } else {
            if (flexDirection != 2 && flexDirection != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
        }
        List<C8892b> flexLinesInternal = this.f27829a.getFlexLinesInternal();
        if (mode == 1073741824) {
            int sumOfCrossSize = this.f27829a.getSumOfCrossSize() + i13;
            int i14 = 0;
            if (flexLinesInternal.size() == 1) {
                ((C8892b) flexLinesInternal.get(0)).f27819g = size - i13;
                return;
            }
            if (flexLinesInternal.size() >= 2) {
                int alignContent = this.f27829a.getAlignContent();
                if (alignContent == 1) {
                    int i15 = size - sumOfCrossSize;
                    C8892b c8892b = new C8892b();
                    c8892b.f27819g = i15;
                    flexLinesInternal.add(0, c8892b);
                    return;
                }
                if (alignContent == 2) {
                    this.f27829a.setFlexLines(m33814k(flexLinesInternal, size, sumOfCrossSize));
                    return;
                }
                if (alignContent == 3) {
                    if (sumOfCrossSize >= size) {
                        return;
                    }
                    float size3 = (size - sumOfCrossSize) / (flexLinesInternal.size() - 1);
                    ArrayList arrayList = new ArrayList();
                    int size4 = flexLinesInternal.size();
                    float f11 = 0.0f;
                    while (i14 < size4) {
                        arrayList.add((C8892b) flexLinesInternal.get(i14));
                        if (i14 != flexLinesInternal.size() - 1) {
                            C8892b c8892b2 = new C8892b();
                            if (i14 == flexLinesInternal.size() - 2) {
                                c8892b2.f27819g = Math.round(f11 + size3);
                                f11 = 0.0f;
                            } else {
                                c8892b2.f27819g = Math.round(size3);
                            }
                            int i16 = c8892b2.f27819g;
                            f11 += size3 - i16;
                            if (f11 > 1.0f) {
                                c8892b2.f27819g = i16 + 1;
                                f11 -= 1.0f;
                            } else if (f11 < -1.0f) {
                                c8892b2.f27819g = i16 - 1;
                                f11 += 1.0f;
                            }
                            arrayList.add(c8892b2);
                        }
                        i14++;
                    }
                    this.f27829a.setFlexLines(arrayList);
                    return;
                }
                if (alignContent == 4) {
                    if (sumOfCrossSize >= size) {
                        this.f27829a.setFlexLines(m33814k(flexLinesInternal, size, sumOfCrossSize));
                        return;
                    }
                    int size5 = (size - sumOfCrossSize) / (flexLinesInternal.size() * 2);
                    ArrayList arrayList2 = new ArrayList();
                    C8892b c8892b3 = new C8892b();
                    c8892b3.f27819g = size5;
                    for (C8892b c8892b4 : flexLinesInternal) {
                        arrayList2.add(c8892b3);
                        arrayList2.add(c8892b4);
                        arrayList2.add(c8892b3);
                    }
                    this.f27829a.setFlexLines(arrayList2);
                    return;
                }
                if (alignContent == 5 && sumOfCrossSize < size) {
                    float size6 = (size - sumOfCrossSize) / flexLinesInternal.size();
                    int size7 = flexLinesInternal.size();
                    float f12 = 0.0f;
                    while (i14 < size7) {
                        C8892b c8892b5 = (C8892b) flexLinesInternal.get(i14);
                        float f13 = c8892b5.f27819g + size6;
                        if (i14 == flexLinesInternal.size() - 1) {
                            f13 += f12;
                            f12 = 0.0f;
                        }
                        int iRound = Math.round(f13);
                        f12 += f13 - iRound;
                        if (f12 > 1.0f) {
                            iRound++;
                            f12 -= 1.0f;
                        } else if (f12 < -1.0f) {
                            iRound--;
                            f12 += 1.0f;
                        }
                        c8892b5.f27819g = iRound;
                        i14++;
                    }
                }
            }
        }
    }

    /* renamed from: p */
    public void m33819p(int i11, int i12) {
        m33820q(i11, i12, 0);
    }

    /* renamed from: q */
    public void m33820q(int i11, int i12, int i13) {
        int size;
        int paddingLeft;
        int paddingRight;
        int i14;
        int i15;
        m33821r(this.f27829a.getFlexItemCount());
        if (i13 >= this.f27829a.getFlexItemCount()) {
            return;
        }
        int flexDirection = this.f27829a.getFlexDirection();
        int flexDirection2 = this.f27829a.getFlexDirection();
        if (flexDirection2 == 0 || flexDirection2 == 1) {
            int mode = View.MeasureSpec.getMode(i11);
            size = View.MeasureSpec.getSize(i11);
            if (mode != 1073741824) {
                size = this.f27829a.getLargestMainSize();
            }
            paddingLeft = this.f27829a.getPaddingLeft();
            paddingRight = this.f27829a.getPaddingRight();
        } else {
            if (flexDirection2 != 2 && flexDirection2 != 3) {
                throw new IllegalArgumentException("Invalid flex direction: " + flexDirection);
            }
            int mode2 = View.MeasureSpec.getMode(i12);
            size = View.MeasureSpec.getSize(i12);
            if (mode2 != 1073741824) {
                size = this.f27829a.getLargestMainSize();
            }
            paddingLeft = this.f27829a.getPaddingTop();
            paddingRight = this.f27829a.getPaddingBottom();
        }
        int i16 = paddingLeft + paddingRight;
        int i17 = size;
        int[] iArr = this.f27831c;
        int i18 = iArr != null ? iArr[i13] : 0;
        List flexLinesInternal = this.f27829a.getFlexLinesInternal();
        int size2 = flexLinesInternal.size();
        while (i18 < size2) {
            C8892b c8892b = (C8892b) flexLinesInternal.get(i18);
            if (c8892b.f27817e < i17) {
                i14 = i11;
                i15 = i12;
                m33825v(i14, i15, c8892b, i17, i16, false);
            } else {
                i14 = i11;
                i15 = i12;
                m33797S(i14, i15, c8892b, i17, i16, false);
            }
            i18++;
            i11 = i14;
            i12 = i15;
        }
    }

    /* renamed from: r */
    public final void m33821r(int i11) {
        boolean[] zArr = this.f27830b;
        if (zArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f27830b = new boolean[i11];
        } else {
            if (zArr.length >= i11) {
                Arrays.fill(zArr, false);
                return;
            }
            int length = zArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f27830b = new boolean[i11];
        }
    }

    /* renamed from: s */
    public void m33822s(int i11) {
        int[] iArr = this.f27831c;
        if (iArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f27831c = new int[i11];
        } else if (iArr.length < i11) {
            int length = iArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f27831c = Arrays.copyOf(iArr, i11);
        }
    }

    /* renamed from: t */
    public void m33823t(int i11) {
        long[] jArr = this.f27832d;
        if (jArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f27832d = new long[i11];
        } else if (jArr.length < i11) {
            int length = jArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f27832d = Arrays.copyOf(jArr, i11);
        }
    }

    /* renamed from: u */
    public void m33824u(int i11) {
        long[] jArr = this.f27833e;
        if (jArr == null) {
            if (i11 < 10) {
                i11 = 10;
            }
            this.f27833e = new long[i11];
        } else if (jArr.length < i11) {
            int length = jArr.length * 2;
            if (length >= i11) {
                i11 = length;
            }
            this.f27833e = Arrays.copyOf(jArr, i11);
        }
    }

    /* renamed from: v */
    public final void m33825v(int i11, int i12, C8892b c8892b, int i13, int i14, boolean z11) {
        int i15;
        float f11;
        int iMax;
        double d11;
        double d12;
        float f12 = c8892b.f27822j;
        if (f12 <= 0.0f || i13 < (i15 = c8892b.f27817e)) {
            return;
        }
        float f13 = (i13 - i15) / f12;
        c8892b.f27817e = i14 + c8892b.f27818f;
        if (!z11) {
            c8892b.f27819g = Integer.MIN_VALUE;
        }
        int i16 = 0;
        boolean z12 = false;
        int i17 = 0;
        float f14 = 0.0f;
        while (i16 < c8892b.f27820h) {
            int i18 = c8892b.f27827o + i16;
            View viewMo33653k = this.f27829a.mo33653k(i18);
            if (viewMo33653k == null || viewMo33653k.getVisibility() == 8) {
                f11 = f13;
                z12 = z12;
            } else {
                FlexItem flexItem = (FlexItem) viewMo33653k.getLayoutParams();
                int flexDirection = this.f27829a.getFlexDirection();
                if (flexDirection == 0 || flexDirection == 1) {
                    f11 = f13;
                    boolean z13 = z12;
                    int measuredWidth = viewMo33653k.getMeasuredWidth();
                    long[] jArr = this.f27833e;
                    if (jArr != null) {
                        measuredWidth = m33827x(jArr[i18]);
                    }
                    int measuredHeight = viewMo33653k.getMeasuredHeight();
                    long[] jArr2 = this.f27833e;
                    if (jArr2 != null) {
                        measuredHeight = m33826w(jArr2[i18]);
                    }
                    if (this.f27830b[i18] || flexItem.mo33640r0() <= 0.0f) {
                        z12 = z13;
                    } else {
                        float fMo33640r0 = measuredWidth + (flexItem.mo33640r0() * f11);
                        if (i16 == c8892b.f27820h - 1) {
                            fMo33640r0 += f14;
                            f14 = 0.0f;
                        }
                        int iRound = Math.round(fMo33640r0);
                        if (iRound > flexItem.mo33630L0()) {
                            iRound = flexItem.mo33630L0();
                            this.f27830b[i18] = true;
                            c8892b.f27822j -= flexItem.mo33640r0();
                            z12 = true;
                        } else {
                            f14 += fMo33640r0 - iRound;
                            double d13 = f14;
                            if (d13 > 1.0d) {
                                iRound++;
                                d11 = d13 - 1.0d;
                            } else {
                                if (d13 < -1.0d) {
                                    iRound--;
                                    d11 = d13 + 1.0d;
                                }
                                z12 = z13;
                            }
                            f14 = (float) d11;
                            z12 = z13;
                        }
                        int iM33828y = m33828y(i12, flexItem, c8892b.f27825m);
                        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(iRound, UCCore.VERIFY_POLICY_QUICK);
                        viewMo33653k.measure(iMakeMeasureSpec, iM33828y);
                        int measuredWidth2 = viewMo33653k.getMeasuredWidth();
                        int measuredHeight2 = viewMo33653k.getMeasuredHeight();
                        m33803Y(i18, iMakeMeasureSpec, iM33828y, viewMo33653k);
                        this.f27829a.mo33654l(i18, viewMo33653k);
                        measuredWidth = measuredWidth2;
                        measuredHeight = measuredHeight2;
                    }
                    int iMax2 = Math.max(i17, measuredHeight + flexItem.mo33635i0() + flexItem.mo33636k1() + this.f27829a.mo33651i(viewMo33653k));
                    c8892b.f27817e += measuredWidth + flexItem.mo33637n1() + flexItem.mo33631L1();
                    iMax = iMax2;
                } else {
                    int measuredHeight3 = viewMo33653k.getMeasuredHeight();
                    long[] jArr3 = this.f27833e;
                    if (jArr3 != null) {
                        measuredHeight3 = m33826w(jArr3[i18]);
                    }
                    int measuredWidth3 = viewMo33653k.getMeasuredWidth();
                    long[] jArr4 = this.f27833e;
                    f11 = f13;
                    boolean z14 = z12;
                    if (jArr4 != null) {
                        measuredWidth3 = m33827x(jArr4[i18]);
                    }
                    if (this.f27830b[i18] || flexItem.mo33640r0() <= 0.0f) {
                        z12 = z14;
                    } else {
                        float fMo33640r02 = measuredHeight3 + (flexItem.mo33640r0() * f11);
                        if (i16 == c8892b.f27820h - 1) {
                            fMo33640r02 += f14;
                            f14 = 0.0f;
                        }
                        int iRound2 = Math.round(fMo33640r02);
                        if (iRound2 > flexItem.mo33634V1()) {
                            iRound2 = flexItem.mo33634V1();
                            this.f27830b[i18] = true;
                            c8892b.f27822j -= flexItem.mo33640r0();
                            z12 = true;
                        } else {
                            f14 += fMo33640r02 - iRound2;
                            double d14 = f14;
                            if (d14 > 1.0d) {
                                iRound2++;
                                d12 = d14 - 1.0d;
                            } else {
                                if (d14 < -1.0d) {
                                    iRound2--;
                                    d12 = d14 + 1.0d;
                                }
                                z12 = z14;
                            }
                            f14 = (float) d12;
                            z12 = z14;
                        }
                        int iM33829z = m33829z(i11, flexItem, c8892b.f27825m);
                        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(iRound2, UCCore.VERIFY_POLICY_QUICK);
                        viewMo33653k.measure(iM33829z, iMakeMeasureSpec2);
                        int measuredWidth4 = viewMo33653k.getMeasuredWidth();
                        int measuredHeight4 = viewMo33653k.getMeasuredHeight();
                        m33803Y(i18, iM33829z, iMakeMeasureSpec2, viewMo33653k);
                        this.f27829a.mo33654l(i18, viewMo33653k);
                        measuredWidth3 = measuredWidth4;
                        measuredHeight3 = measuredHeight4;
                    }
                    iMax = Math.max(i17, measuredWidth3 + flexItem.mo33637n1() + flexItem.mo33631L1() + this.f27829a.mo33651i(viewMo33653k));
                    c8892b.f27817e += measuredHeight3 + flexItem.mo33635i0() + flexItem.mo33636k1();
                }
                c8892b.f27819g = Math.max(c8892b.f27819g, iMax);
                i17 = iMax;
            }
            i16++;
            f13 = f11;
        }
        if (!z12 || i15 == c8892b.f27817e) {
            return;
        }
        m33825v(i11, i12, c8892b, i13, i14, true);
    }

    /* renamed from: w */
    public int m33826w(long j11) {
        return (int) (j11 >> 32);
    }

    /* renamed from: x */
    public int m33827x(long j11) {
        return (int) j11;
    }

    /* renamed from: y */
    public final int m33828y(int i11, FlexItem flexItem, int i12) {
        InterfaceC8891a interfaceC8891a = this.f27829a;
        int iMo33649g = interfaceC8891a.mo33649g(i11, interfaceC8891a.getPaddingTop() + this.f27829a.getPaddingBottom() + flexItem.mo33635i0() + flexItem.mo33636k1() + i12, flexItem.mo33638q());
        int size = View.MeasureSpec.getSize(iMo33649g);
        return size > flexItem.mo33634V1() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo33634V1(), View.MeasureSpec.getMode(iMo33649g)) : size < flexItem.mo33633O1() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo33633O1(), View.MeasureSpec.getMode(iMo33649g)) : iMo33649g;
    }

    /* renamed from: z */
    public final int m33829z(int i11, FlexItem flexItem, int i12) {
        InterfaceC8891a interfaceC8891a = this.f27829a;
        int iMo33646d = interfaceC8891a.mo33646d(i11, interfaceC8891a.getPaddingLeft() + this.f27829a.getPaddingRight() + flexItem.mo33637n1() + flexItem.mo33631L1() + i12, flexItem.mo33639r());
        int size = View.MeasureSpec.getSize(iMo33646d);
        return size > flexItem.mo33630L0() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo33630L0(), View.MeasureSpec.getMode(iMo33646d)) : size < flexItem.mo33632N() ? View.MeasureSpec.makeMeasureSpec(flexItem.mo33632N(), View.MeasureSpec.getMode(iMo33646d)) : iMo33646d;
    }
}
