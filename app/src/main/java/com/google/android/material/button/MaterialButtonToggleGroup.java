package com.google.android.material.button;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityNodeInfo;
import android.widget.LinearLayout;
import android.widget.RadioButton;
import android.widget.ToggleButton;
import androidx.annotation.BoolRes;
import androidx.annotation.IdRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.view.AbstractC1682i;
import androidx.core.view.C1665a;
import androidx.core.view.ViewCompat;
import com.google.android.material.button.MaterialButton;
import com.google.android.material.internal.AbstractC10946e0;
import com.google.android.material.internal.AbstractC10968z;
import com.google.android.material.shape.C11020a;
import g20.C14692a;
import g20.InterfaceC14695d;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import k10.AbstractC17635c;
import k10.AbstractC17644l;
import k10.AbstractC17645m;
import k20.AbstractC17651a;
import p007a3.C0105y;

/* loaded from: classes5.dex */
public class MaterialButtonToggleGroup extends LinearLayout {

    /* renamed from: k */
    public static final int f33004k = AbstractC17644l.f51214J;

    /* renamed from: a */
    public final List f33005a;

    /* renamed from: b */
    public final C10833e f33006b;

    /* renamed from: c */
    public final LinkedHashSet f33007c;

    /* renamed from: d */
    public final Comparator f33008d;

    /* renamed from: e */
    public Integer[] f33009e;

    /* renamed from: f */
    public boolean f33010f;

    /* renamed from: g */
    public boolean f33011g;

    /* renamed from: h */
    public boolean f33012h;

    /* renamed from: i */
    public final int f33013i;

    /* renamed from: j */
    public Set f33014j;

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$a */
    public class C10829a implements Comparator {
        public C10829a() {
        }

        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(MaterialButton materialButton, MaterialButton materialButton2) {
            int iCompareTo = Boolean.valueOf(materialButton.isChecked()).compareTo(Boolean.valueOf(materialButton2.isChecked()));
            if (iCompareTo != 0) {
                return iCompareTo;
            }
            int iCompareTo2 = Boolean.valueOf(materialButton.isPressed()).compareTo(Boolean.valueOf(materialButton2.isPressed()));
            return iCompareTo2 != 0 ? iCompareTo2 : Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton)).compareTo(Integer.valueOf(MaterialButtonToggleGroup.this.indexOfChild(materialButton2)));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$b */
    public class C10830b extends C1665a {
        public C10830b() {
        }

        @Override // androidx.core.view.C1665a
        /* renamed from: g */
        public void mo7531g(View view, C0105y c0105y) {
            super.mo7531g(view, c0105y);
            c0105y.m336r0(C0105y.g.m367a(0, 1, MaterialButtonToggleGroup.this.m38276i(view), 1, false, ((MaterialButton) view).isChecked()));
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$c */
    public static class C10831c {

        /* renamed from: e */
        public static final InterfaceC14695d f33017e = new C14692a(0.0f);

        /* renamed from: a */
        public InterfaceC14695d f33018a;

        /* renamed from: b */
        public InterfaceC14695d f33019b;

        /* renamed from: c */
        public InterfaceC14695d f33020c;

        /* renamed from: d */
        public InterfaceC14695d f33021d;

        public C10831c(InterfaceC14695d interfaceC14695d, InterfaceC14695d interfaceC14695d2, InterfaceC14695d interfaceC14695d3, InterfaceC14695d interfaceC14695d4) {
            this.f33018a = interfaceC14695d;
            this.f33019b = interfaceC14695d3;
            this.f33020c = interfaceC14695d4;
            this.f33021d = interfaceC14695d2;
        }

        /* renamed from: a */
        public static C10831c m38288a(C10831c c10831c) {
            InterfaceC14695d interfaceC14695d = f33017e;
            return new C10831c(interfaceC14695d, c10831c.f33021d, interfaceC14695d, c10831c.f33020c);
        }

        /* renamed from: b */
        public static C10831c m38289b(C10831c c10831c, View view) {
            return AbstractC10946e0.m39128o(view) ? m38290c(c10831c) : m38291d(c10831c);
        }

        /* renamed from: c */
        public static C10831c m38290c(C10831c c10831c) {
            InterfaceC14695d interfaceC14695d = c10831c.f33018a;
            InterfaceC14695d interfaceC14695d2 = c10831c.f33021d;
            InterfaceC14695d interfaceC14695d3 = f33017e;
            return new C10831c(interfaceC14695d, interfaceC14695d2, interfaceC14695d3, interfaceC14695d3);
        }

        /* renamed from: d */
        public static C10831c m38291d(C10831c c10831c) {
            InterfaceC14695d interfaceC14695d = f33017e;
            return new C10831c(interfaceC14695d, interfaceC14695d, c10831c.f33019b, c10831c.f33020c);
        }

        /* renamed from: e */
        public static C10831c m38292e(C10831c c10831c, View view) {
            return AbstractC10946e0.m39128o(view) ? m38291d(c10831c) : m38290c(c10831c);
        }

        /* renamed from: f */
        public static C10831c m38293f(C10831c c10831c) {
            InterfaceC14695d interfaceC14695d = c10831c.f33018a;
            InterfaceC14695d interfaceC14695d2 = f33017e;
            return new C10831c(interfaceC14695d, interfaceC14695d2, c10831c.f33019b, interfaceC14695d2);
        }
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$d */
    public interface InterfaceC10832d {
        /* renamed from: a */
        void mo38294a(MaterialButtonToggleGroup materialButtonToggleGroup, int i11, boolean z11);
    }

    /* renamed from: com.google.android.material.button.MaterialButtonToggleGroup$e */
    public class C10833e implements MaterialButton.InterfaceC10828a {
        public C10833e() {
        }

        @Override // com.google.android.material.button.MaterialButton.InterfaceC10828a
        /* renamed from: a */
        public void mo38266a(MaterialButton materialButton, boolean z11) {
            MaterialButtonToggleGroup.this.invalidate();
        }

        public /* synthetic */ C10833e(MaterialButtonToggleGroup materialButtonToggleGroup, C10829a c10829a) {
            this();
        }
    }

    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, AbstractC17635c.f50836E);
    }

    private int getFirstVisibleChildIndex() {
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            if (m38278k(i11)) {
                return i11;
            }
        }
        return -1;
    }

    private int getLastVisibleChildIndex() {
        for (int childCount = getChildCount() - 1; childCount >= 0; childCount--) {
            if (m38278k(childCount)) {
                return childCount;
            }
        }
        return -1;
    }

    private int getVisibleButtonCount() {
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if ((getChildAt(i12) instanceof MaterialButton) && m38278k(i12)) {
                i11++;
            }
        }
        return i11;
    }

    /* renamed from: p */
    public static void m38268p(C11020a.b bVar, C10831c c10831c) {
        if (c10831c == null) {
            bVar.m39542o(0.0f);
        } else {
            bVar.m39536F(c10831c.f33018a).m39550w(c10831c.f33021d).m39540J(c10831c.f33019b).m39531A(c10831c.f33020c);
        }
    }

    private void setGeneratedIdIfNeeded(@NonNull MaterialButton materialButton) {
        if (materialButton.getId() == -1) {
            materialButton.setId(ViewCompat.m7283p());
        }
    }

    private void setupButtonChild(@NonNull MaterialButton materialButton) {
        materialButton.setMaxLines(1);
        materialButton.setEllipsize(TextUtils.TruncateAt.END);
        materialButton.setCheckable(true);
        materialButton.setOnPressedChangeListenerInternal(this.f33006b);
        materialButton.setShouldDrawSurfaceColorStroke(true);
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i11, ViewGroup.LayoutParams layoutParams) {
        if (!(view instanceof MaterialButton)) {
            Log.e("MButtonToggleGroup", "Child views must be of type MaterialButton.");
            return;
        }
        super.addView(view, i11, layoutParams);
        MaterialButton materialButton = (MaterialButton) view;
        setGeneratedIdIfNeeded(materialButton);
        setupButtonChild(materialButton);
        m38272e(materialButton.getId(), materialButton.isChecked());
        C11020a shapeAppearanceModel = materialButton.getShapeAppearanceModel();
        this.f33005a.add(new C10831c(shapeAppearanceModel.m39510r(), shapeAppearanceModel.m39503j(), shapeAppearanceModel.m39512t(), shapeAppearanceModel.m39505l()));
        materialButton.setEnabled(isEnabled());
        ViewCompat.m7196A0(materialButton, new C10830b());
    }

    /* renamed from: b */
    public void m38269b(InterfaceC10832d interfaceC10832d) {
        this.f33007c.add(interfaceC10832d);
    }

    /* renamed from: c */
    public final void m38270c() {
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        if (firstVisibleChildIndex == -1) {
            return;
        }
        for (int i11 = firstVisibleChildIndex + 1; i11 < getChildCount(); i11++) {
            MaterialButton materialButtonM38275h = m38275h(i11);
            int iMin = Math.min(materialButtonM38275h.getStrokeWidth(), m38275h(i11 - 1).getStrokeWidth());
            LinearLayout.LayoutParams layoutParamsM38271d = m38271d(materialButtonM38275h);
            if (getOrientation() == 0) {
                AbstractC1682i.m7614d(layoutParamsM38271d, 0);
                AbstractC1682i.m7615e(layoutParamsM38271d, -iMin);
                layoutParamsM38271d.topMargin = 0;
            } else {
                layoutParamsM38271d.bottomMargin = 0;
                layoutParamsM38271d.topMargin = -iMin;
                AbstractC1682i.m7615e(layoutParamsM38271d, 0);
            }
            materialButtonM38275h.setLayoutParams(layoutParamsM38271d);
        }
        m38281n(firstVisibleChildIndex);
    }

    /* renamed from: d */
    public final LinearLayout.LayoutParams m38271d(View view) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        return layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : new LinearLayout.LayoutParams(layoutParams.width, layoutParams.height);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        m38284r();
        super.dispatchDraw(canvas);
    }

    /* renamed from: e */
    public final void m38272e(int i11, boolean z11) {
        if (i11 == -1) {
            Log.e("MButtonToggleGroup", "Button ID is not valid: " + i11);
            return;
        }
        HashSet hashSet = new HashSet(this.f33014j);
        if (z11 && !hashSet.contains(Integer.valueOf(i11))) {
            if (this.f33011g && !hashSet.isEmpty()) {
                hashSet.clear();
            }
            hashSet.add(Integer.valueOf(i11));
        } else {
            if (z11 || !hashSet.contains(Integer.valueOf(i11))) {
                return;
            }
            if (!this.f33012h || hashSet.size() > 1) {
                hashSet.remove(Integer.valueOf(i11));
            }
        }
        m38283q(hashSet);
    }

    /* renamed from: f */
    public void m38273f() {
        m38283q(new HashSet());
    }

    /* renamed from: g */
    public final void m38274g(int i11, boolean z11) {
        Iterator it = this.f33007c.iterator();
        while (it.hasNext()) {
            ((InterfaceC10832d) it.next()).mo38294a(this, i11, z11);
        }
    }

    @IdRes
    public int getCheckedButtonId() {
        if (!this.f33011g || this.f33014j.isEmpty()) {
            return -1;
        }
        return ((Integer) this.f33014j.iterator().next()).intValue();
    }

    @NonNull
    public List<Integer> getCheckedButtonIds() {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            int id2 = m38275h(i11).getId();
            if (this.f33014j.contains(Integer.valueOf(id2))) {
                arrayList.add(Integer.valueOf(id2));
            }
        }
        return arrayList;
    }

    @Override // android.view.ViewGroup
    public int getChildDrawingOrder(int i11, int i12) {
        Integer[] numArr = this.f33009e;
        return (numArr == null || i12 >= numArr.length) ? i12 : numArr[i12].intValue();
    }

    /* renamed from: h */
    public final MaterialButton m38275h(int i11) {
        return (MaterialButton) getChildAt(i11);
    }

    /* renamed from: i */
    public final int m38276i(View view) {
        if (!(view instanceof MaterialButton)) {
            return -1;
        }
        int i11 = 0;
        for (int i12 = 0; i12 < getChildCount(); i12++) {
            if (getChildAt(i12) == view) {
                return i11;
            }
            if ((getChildAt(i12) instanceof MaterialButton) && m38278k(i12)) {
                i11++;
            }
        }
        return -1;
    }

    /* renamed from: j */
    public final C10831c m38277j(int i11, int i12, int i13) {
        C10831c c10831c = (C10831c) this.f33005a.get(i11);
        if (i12 == i13) {
            return c10831c;
        }
        boolean z11 = getOrientation() == 0;
        if (i11 == i12) {
            return z11 ? C10831c.m38292e(c10831c, this) : C10831c.m38293f(c10831c);
        }
        if (i11 == i13) {
            return z11 ? C10831c.m38289b(c10831c, this) : C10831c.m38288a(c10831c);
        }
        return null;
    }

    /* renamed from: k */
    public final boolean m38278k(int i11) {
        return getChildAt(i11).getVisibility() != 8;
    }

    /* renamed from: l */
    public boolean m38279l() {
        return this.f33011g;
    }

    /* renamed from: m */
    public void m38280m(MaterialButton materialButton, boolean z11) {
        if (this.f33010f) {
            return;
        }
        m38272e(materialButton.getId(), z11);
    }

    /* renamed from: n */
    public final void m38281n(int i11) {
        if (getChildCount() == 0 || i11 == -1) {
            return;
        }
        LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) m38275h(i11).getLayoutParams();
        if (getOrientation() == 1) {
            layoutParams.topMargin = 0;
            layoutParams.bottomMargin = 0;
        } else {
            AbstractC1682i.m7614d(layoutParams, 0);
            AbstractC1682i.m7615e(layoutParams, 0);
            layoutParams.leftMargin = 0;
            layoutParams.rightMargin = 0;
        }
    }

    /* renamed from: o */
    public final void m38282o(int i11, boolean z11) {
        View viewFindViewById = findViewById(i11);
        if (viewFindViewById instanceof MaterialButton) {
            this.f33010f = true;
            ((MaterialButton) viewFindViewById).setChecked(z11);
            this.f33010f = false;
        }
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        int i11 = this.f33013i;
        if (i11 != -1) {
            m38283q(Collections.singleton(Integer.valueOf(i11)));
        }
    }

    @Override // android.view.View
    public void onInitializeAccessibilityNodeInfo(AccessibilityNodeInfo accessibilityNodeInfo) {
        super.onInitializeAccessibilityNodeInfo(accessibilityNodeInfo);
        C0105y.m252W0(accessibilityNodeInfo).m335q0(C0105y.f.m366b(1, getVisibleButtonCount(), false, m38279l() ? 1 : 2));
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i11, int i12) {
        m38285s();
        m38270c();
        super.onMeasure(i11, i12);
    }

    @Override // android.view.ViewGroup
    public void onViewRemoved(View view) {
        super.onViewRemoved(view);
        if (view instanceof MaterialButton) {
            ((MaterialButton) view).setOnPressedChangeListenerInternal(null);
        }
        int iIndexOfChild = indexOfChild(view);
        if (iIndexOfChild >= 0) {
            this.f33005a.remove(iIndexOfChild);
        }
        m38285s();
        m38270c();
    }

    /* renamed from: q */
    public final void m38283q(Set set) {
        Set set2 = this.f33014j;
        this.f33014j = new HashSet(set);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            int id2 = m38275h(i11).getId();
            m38282o(id2, set.contains(Integer.valueOf(id2)));
            if (set2.contains(Integer.valueOf(id2)) != set.contains(Integer.valueOf(id2))) {
                m38274g(id2, set.contains(Integer.valueOf(id2)));
            }
        }
        invalidate();
    }

    /* renamed from: r */
    public final void m38284r() {
        TreeMap treeMap = new TreeMap(this.f33008d);
        int childCount = getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            treeMap.put(m38275h(i11), Integer.valueOf(i11));
        }
        this.f33009e = (Integer[]) treeMap.values().toArray(new Integer[0]);
    }

    /* renamed from: s */
    public void m38285s() {
        int childCount = getChildCount();
        int firstVisibleChildIndex = getFirstVisibleChildIndex();
        int lastVisibleChildIndex = getLastVisibleChildIndex();
        for (int i11 = 0; i11 < childCount; i11++) {
            MaterialButton materialButtonM38275h = m38275h(i11);
            if (materialButtonM38275h.getVisibility() != 8) {
                C11020a.b bVarM39514v = materialButtonM38275h.getShapeAppearanceModel().m39514v();
                m38268p(bVarM39514v, m38277j(i11, firstVisibleChildIndex, lastVisibleChildIndex));
                materialButtonM38275h.setShapeAppearanceModel(bVarM39514v.m39541m());
            }
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z11) {
        super.setEnabled(z11);
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            m38275h(i11).setEnabled(z11);
        }
    }

    public void setSelectionRequired(boolean z11) {
        this.f33012h = z11;
    }

    public void setSingleSelection(boolean z11) {
        if (this.f33011g != z11) {
            this.f33011g = z11;
            m38273f();
        }
        m38286t();
    }

    /* renamed from: t */
    public final void m38286t() {
        for (int i11 = 0; i11 < getChildCount(); i11++) {
            m38275h(i11).setA11yClassName((this.f33011g ? RadioButton.class : ToggleButton.class).getName());
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public MaterialButtonToggleGroup(@NonNull Context context, @Nullable AttributeSet attributeSet, int i11) {
        int i12 = f33004k;
        super(AbstractC17651a.m57529c(context, attributeSet, i11, i12), attributeSet, i11);
        this.f33005a = new ArrayList();
        this.f33006b = new C10833e(this, null);
        this.f33007c = new LinkedHashSet();
        this.f33008d = new C10829a();
        this.f33010f = false;
        this.f33014j = new HashSet();
        TypedArray typedArrayM39242i = AbstractC10968z.m39242i(getContext(), attributeSet, AbstractC17645m.f51587Y4, i11, i12, new int[0]);
        setSingleSelection(typedArrayM39242i.getBoolean(AbstractC17645m.f51642c5, false));
        this.f33013i = typedArrayM39242i.getResourceId(AbstractC17645m.f51614a5, -1);
        this.f33012h = typedArrayM39242i.getBoolean(AbstractC17645m.f51628b5, false);
        setChildrenDrawingOrderEnabled(true);
        setEnabled(typedArrayM39242i.getBoolean(AbstractC17645m.f51600Z4, true));
        typedArrayM39242i.recycle();
        ViewCompat.m7220M0(this, 1);
    }

    public void setSingleSelection(@BoolRes int i11) {
        setSingleSelection(getResources().getBoolean(i11));
    }
}
