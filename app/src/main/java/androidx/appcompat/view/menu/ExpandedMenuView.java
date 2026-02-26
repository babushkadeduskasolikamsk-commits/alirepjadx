package androidx.appcompat.view.menu;

import android.R;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import androidx.annotation.RestrictTo;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.widget.C0663o0;

@RestrictTo
/* loaded from: classes3.dex */
public final class ExpandedMenuView extends ListView implements C0545d.b, InterfaceC0550i, AdapterView.OnItemClickListener {

    /* renamed from: c */
    public static final int[] f1656c = {R.attr.background, R.attr.divider};

    /* renamed from: a */
    public C0545d f1657a;

    /* renamed from: b */
    public int f1658b;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.listViewStyle);
    }

    @Override // androidx.appcompat.view.menu.C0545d.b
    /* renamed from: a */
    public boolean mo1669a(C0547f c0547f) {
        return this.f1657a.m1713O(c0547f, 0);
    }

    public int getWindowAnimations() {
        return this.f1658b;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0550i
    public void initialize(C0545d c0545d) {
        this.f1657a = c0545d;
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        mo1669a((C0547f) getAdapter().getItem(i11));
    }

    public ExpandedMenuView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0663o0 c0663o0M2346v = C0663o0.m2346v(context, attributeSet, f1656c, i11, 0);
        if (c0663o0M2346v.m2365s(0)) {
            setBackgroundDrawable(c0663o0M2346v.m2353g(0));
        }
        if (c0663o0M2346v.m2365s(1)) {
            setDivider(c0663o0M2346v.m2353g(1));
        }
        c0663o0M2346v.m2367x();
    }
}
