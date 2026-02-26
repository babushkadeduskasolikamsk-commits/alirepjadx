package androidx.constraintlayout.widget;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import androidx.constraintlayout.solver.widgets.C1481d;
import androidx.constraintlayout.solver.widgets.ConstraintWidget;
import androidx.constraintlayout.widget.C1496a;
import androidx.constraintlayout.widget.ConstraintLayout;
import java.util.Arrays;
import java.util.HashMap;
import p319j2.C17384b;
import p319j2.InterfaceC17383a;
import p352k2.AbstractC17648c;
import p352k2.AbstractC17649d;

/* loaded from: classes.dex */
public abstract class ConstraintHelper extends View {

    /* renamed from: a */
    public int[] f5660a;

    /* renamed from: b */
    public int f5661b;

    /* renamed from: c */
    public Context f5662c;

    /* renamed from: d */
    public InterfaceC17383a f5663d;

    /* renamed from: e */
    public boolean f5664e;

    /* renamed from: f */
    public String f5665f;

    /* renamed from: g */
    public String f5666g;

    /* renamed from: h */
    public View[] f5667h;

    /* renamed from: i */
    public HashMap f5668i;

    public ConstraintHelper(Context context) {
        super(context);
        this.f5660a = new int[32];
        this.f5664e = false;
        this.f5667h = null;
        this.f5668i = new HashMap();
        this.f5662c = context;
        mo5641n(null);
    }

    /* renamed from: d */
    public final void m6380d(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        if (str == null || str.length() == 0 || this.f5662c == null) {
            return;
        }
        String strTrim = str.trim();
        if (getParent() instanceof ConstraintLayout) {
        }
        int iM6388l = m6388l(strTrim);
        if (iM6388l != 0) {
            this.f5668i.put(Integer.valueOf(iM6388l), strTrim);
            m6381e(iM6388l);
        }
    }

    /* renamed from: e */
    public final void m6381e(int i11) {
        if (i11 == getId()) {
            return;
        }
        int i12 = this.f5661b + 1;
        int[] iArr = this.f5660a;
        if (i12 > iArr.length) {
            this.f5660a = Arrays.copyOf(iArr, iArr.length * 2);
        }
        int[] iArr2 = this.f5660a;
        int i13 = this.f5661b;
        iArr2[i13] = i11;
        this.f5661b = i13 + 1;
    }

    /* renamed from: f */
    public final void m6382f(String str) {
        if (str == null || str.length() == 0 || this.f5662c == null) {
            return;
        }
        String strTrim = str.trim();
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        if (constraintLayout == null) {
            return;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            ViewGroup.LayoutParams layoutParams = childAt.getLayoutParams();
            if ((layoutParams instanceof ConstraintLayout.C1493b) && strTrim.equals(((ConstraintLayout.C1493b) layoutParams).f5714V) && childAt.getId() != -1) {
                m6381e(childAt.getId());
            }
        }
    }

    /* renamed from: g */
    public void m6383g(View view) {
        if (view == this) {
            return;
        }
        if (view.getId() == -1) {
            Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have an id");
        } else {
            if (view.getParent() == null) {
                Log.e("ConstraintHelper", "Views added to a ConstraintHelper need to have a parent");
                return;
            }
            this.f5665f = null;
            m6381e(view.getId());
            requestLayout();
        }
    }

    public int[] getReferencedIds() {
        return Arrays.copyOf(this.f5660a, this.f5661b);
    }

    /* renamed from: h */
    public void m6384h() {
        ViewParent parent = getParent();
        if (parent == null || !(parent instanceof ConstraintLayout)) {
            return;
        }
        m6385i((ConstraintLayout) parent);
    }

    /* renamed from: i */
    public void m6385i(ConstraintLayout constraintLayout) {
        int visibility = getVisibility();
        float elevation = getElevation();
        for (int i11 = 0; i11 < this.f5661b; i11++) {
            View viewM6402l = constraintLayout.m6402l(this.f5660a[i11]);
            if (viewM6402l != null) {
                viewM6402l.setVisibility(visibility);
                if (elevation > 0.0f) {
                    viewM6402l.setTranslationZ(viewM6402l.getTranslationZ() + elevation);
                }
            }
        }
    }

    /* renamed from: j */
    public final int[] m6386j(View view, String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        String[] strArrSplit = str.split(",");
        view.getContext();
        int[] iArr = new int[strArrSplit.length];
        int i11 = 0;
        for (String str2 : strArrSplit) {
            int iM6388l = m6388l(str2.trim());
            if (iM6388l != 0) {
                iArr[i11] = iM6388l;
                i11++;
            }
        }
        return i11 != strArrSplit.length ? Arrays.copyOf(iArr, i11) : iArr;
    }

    /* renamed from: k */
    public final int m6387k(ConstraintLayout constraintLayout, String str) throws Resources.NotFoundException {
        Resources resources;
        String resourceEntryName;
        if (str == null || constraintLayout == null || (resources = this.f5662c.getResources()) == null) {
            return 0;
        }
        int childCount = constraintLayout.getChildCount();
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = constraintLayout.getChildAt(i11);
            if (childAt.getId() != -1) {
                try {
                    resourceEntryName = resources.getResourceEntryName(childAt.getId());
                } catch (Resources.NotFoundException unused) {
                    resourceEntryName = null;
                }
                if (str.equals(resourceEntryName)) {
                    return childAt.getId();
                }
            }
        }
        return 0;
    }

    /* renamed from: l */
    public final int m6388l(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        ConstraintLayout constraintLayout = getParent() instanceof ConstraintLayout ? (ConstraintLayout) getParent() : null;
        int iM6387k = 0;
        if (isInEditMode() && constraintLayout != null) {
            Object objM6400h = constraintLayout.m6400h(0, str);
            if (objM6400h instanceof Integer) {
                iM6387k = ((Integer) objM6400h).intValue();
            }
        }
        if (iM6387k == 0 && constraintLayout != null) {
            iM6387k = m6387k(constraintLayout, str);
        }
        if (iM6387k == 0) {
            try {
                iM6387k = AbstractC17648c.class.getField(str).getInt(null);
            } catch (Exception unused) {
            }
        }
        return iM6387k == 0 ? this.f5662c.getResources().getIdentifier(str, "id", this.f5662c.getPackageName()) : iM6387k;
    }

    /* renamed from: m */
    public View[] m6389m(ConstraintLayout constraintLayout) {
        View[] viewArr = this.f5667h;
        if (viewArr == null || viewArr.length != this.f5661b) {
            this.f5667h = new View[this.f5661b];
        }
        for (int i11 = 0; i11 < this.f5661b; i11++) {
            this.f5667h[i11] = constraintLayout.m6402l(this.f5660a[i11]);
        }
        return this.f5667h;
    }

    /* renamed from: n */
    public void mo5641n(AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = getContext().obtainStyledAttributes(attributeSet, AbstractC17649d.f52185a1);
            int indexCount = typedArrayObtainStyledAttributes.getIndexCount();
            for (int i11 = 0; i11 < indexCount; i11++) {
                int index = typedArrayObtainStyledAttributes.getIndex(i11);
                if (index == AbstractC17649d.f52337t1) {
                    String string = typedArrayObtainStyledAttributes.getString(index);
                    this.f5665f = string;
                    setIds(string);
                } else if (index == AbstractC17649d.f52345u1) {
                    String string2 = typedArrayObtainStyledAttributes.getString(index);
                    this.f5666g = string2;
                    setReferenceTags(string2);
                }
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    /* renamed from: o */
    public void mo5642o(C1496a.a aVar, C17384b c17384b, ConstraintLayout.C1493b c1493b, SparseArray sparseArray) {
        C1496a.b bVar = aVar.f5797d;
        int[] iArr = bVar.f5836e0;
        if (iArr != null) {
            setReferencedIds(iArr);
        } else {
            String str = bVar.f5838f0;
            if (str != null && str.length() > 0) {
                C1496a.b bVar2 = aVar.f5797d;
                bVar2.f5836e0 = m6386j(this, bVar2.f5838f0);
            }
        }
        c17384b.mo56580b();
        if (aVar.f5797d.f5836e0 == null) {
            return;
        }
        int i11 = 0;
        while (true) {
            int[] iArr2 = aVar.f5797d.f5836e0;
            if (i11 >= iArr2.length) {
                return;
            }
            ConstraintWidget constraintWidget = (ConstraintWidget) sparseArray.get(iArr2[i11]);
            if (constraintWidget != null) {
                c17384b.mo56579a(constraintWidget);
            }
            i11++;
        }
    }

    @Override // android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        String str = this.f5665f;
        if (str != null) {
            setIds(str);
        }
        String str2 = this.f5666g;
        if (str2 != null) {
            setReferenceTags(str2);
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
    }

    @Override // android.view.View
    public void onMeasure(int i11, int i12) {
        if (this.f5664e) {
            super.onMeasure(i11, i12);
        } else {
            setMeasuredDimension(0, 0);
        }
    }

    /* renamed from: p */
    public void m6390p(View view) {
        int i11;
        int id2 = view.getId();
        if (id2 == -1) {
            return;
        }
        this.f5665f = null;
        int i12 = 0;
        while (true) {
            if (i12 >= this.f5661b) {
                break;
            }
            if (this.f5660a[i12] == id2) {
                while (true) {
                    i11 = this.f5661b;
                    if (i12 >= i11 - 1) {
                        break;
                    }
                    int[] iArr = this.f5660a;
                    int i13 = i12 + 1;
                    iArr[i12] = iArr[i13];
                    i12 = i13;
                }
                this.f5660a[i11 - 1] = 0;
                this.f5661b = i11 - 1;
            } else {
                i12++;
            }
        }
        requestLayout();
    }

    /* renamed from: q */
    public void mo5643q(ConstraintWidget constraintWidget, boolean z11) {
    }

    /* renamed from: r */
    public void mo5645r(ConstraintLayout constraintLayout) {
    }

    /* renamed from: s */
    public void m6391s(ConstraintLayout constraintLayout) {
    }

    public void setIds(String str) throws IllegalAccessException, Resources.NotFoundException, IllegalArgumentException {
        this.f5665f = str;
        if (str == null) {
            return;
        }
        int i11 = 0;
        this.f5661b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf == -1) {
                m6380d(str.substring(i11));
                return;
            } else {
                m6380d(str.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    public void setReferenceTags(String str) {
        this.f5666g = str;
        if (str == null) {
            return;
        }
        int i11 = 0;
        this.f5661b = 0;
        while (true) {
            int iIndexOf = str.indexOf(44, i11);
            if (iIndexOf == -1) {
                m6382f(str.substring(i11));
                return;
            } else {
                m6382f(str.substring(i11, iIndexOf));
                i11 = iIndexOf + 1;
            }
        }
    }

    public void setReferencedIds(int[] iArr) {
        this.f5665f = null;
        this.f5661b = 0;
        for (int i11 : iArr) {
            m6381e(i11);
        }
    }

    @Override // android.view.View
    public void setTag(int i11, Object obj) {
        super.setTag(i11, obj);
        if (obj == null && this.f5665f == null) {
            m6381e(i11);
        }
    }

    /* renamed from: t */
    public void mo5646t(ConstraintLayout constraintLayout) {
    }

    /* renamed from: u */
    public void m6392u(C1481d c1481d, InterfaceC17383a interfaceC17383a, SparseArray sparseArray) {
        interfaceC17383a.mo56580b();
        for (int i11 = 0; i11 < this.f5661b; i11++) {
            interfaceC17383a.mo56579a((ConstraintWidget) sparseArray.get(this.f5660a[i11]));
        }
    }

    /* renamed from: v */
    public void m6393v(ConstraintLayout constraintLayout) {
        String str;
        int iM6387k;
        if (isInEditMode()) {
            setIds(this.f5665f);
        }
        InterfaceC17383a interfaceC17383a = this.f5663d;
        if (interfaceC17383a == null) {
            return;
        }
        interfaceC17383a.mo56580b();
        for (int i11 = 0; i11 < this.f5661b; i11++) {
            int i12 = this.f5660a[i11];
            View viewM6402l = constraintLayout.m6402l(i12);
            if (viewM6402l == null && (iM6387k = m6387k(constraintLayout, (str = (String) this.f5668i.get(Integer.valueOf(i12))))) != 0) {
                this.f5660a[i11] = iM6387k;
                this.f5668i.put(Integer.valueOf(iM6387k), str);
                viewM6402l = constraintLayout.m6402l(iM6387k);
            }
            if (viewM6402l != null) {
                this.f5663d.mo56579a(constraintLayout.m6403p(viewM6402l));
            }
        }
        this.f5663d.mo6336c(constraintLayout.f5671c);
    }

    /* renamed from: w */
    public void m6394w() {
        if (this.f5663d == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams instanceof ConstraintLayout.C1493b) {
            ((ConstraintLayout.C1493b) layoutParams).f5746n0 = (ConstraintWidget) this.f5663d;
        }
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f5660a = new int[32];
        this.f5664e = false;
        this.f5667h = null;
        this.f5668i = new HashMap();
        this.f5662c = context;
        mo5641n(attributeSet);
    }

    public ConstraintHelper(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f5660a = new int[32];
        this.f5664e = false;
        this.f5667h = null;
        this.f5668i = new HashMap();
        this.f5662c = context;
        mo5641n(attributeSet);
    }
}
