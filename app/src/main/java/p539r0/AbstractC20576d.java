package p539r0;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import androidx.appcompat.view.menu.C0544c;
import androidx.appcompat.view.menu.C0545d;
import androidx.appcompat.view.menu.C0547f;
import androidx.appcompat.view.menu.InterfaceC0549h;

/* renamed from: r0.d */
/* loaded from: classes3.dex */
public abstract class AbstractC20576d implements InterfaceC20578f, InterfaceC0549h, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Rect f60635a;

    /* renamed from: A */
    public static C0544c m65784A(ListAdapter listAdapter) {
        return listAdapter instanceof HeaderViewListAdapter ? (C0544c) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (C0544c) listAdapter;
    }

    /* renamed from: q */
    public static int m65785q(ListAdapter listAdapter, ViewGroup viewGroup, Context context, int i11) {
        int iMakeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int iMakeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        View view = null;
        int i12 = 0;
        int i13 = 0;
        for (int i14 = 0; i14 < count; i14++) {
            int itemViewType = listAdapter.getItemViewType(i14);
            if (itemViewType != i13) {
                view = null;
                i13 = itemViewType;
            }
            if (viewGroup == null) {
                viewGroup = new FrameLayout(context);
            }
            view = listAdapter.getView(i14, view, viewGroup);
            view.measure(iMakeMeasureSpec, iMakeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i11) {
                return i11;
            }
            if (measuredWidth > i12) {
                i12 = measuredWidth;
            }
        }
        return i12;
    }

    /* renamed from: z */
    public static boolean m65786z(C0545d c0545d) {
        int size = c0545d.size();
        for (int i11 = 0; i11 < size; i11++) {
            MenuItem item = c0545d.getItem(i11);
            if (item.isVisible() && item.getIcon() != null) {
                return true;
            }
        }
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: c */
    public boolean mo1676c(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    public int getId() {
        return 0;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: k */
    public boolean mo1678k(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    /* renamed from: m */
    public abstract void mo1656m(C0545d c0545d);

    /* renamed from: n */
    public boolean mo1657n() {
        return true;
    }

    /* renamed from: o */
    public Rect m65787o() {
        return this.f60635a;
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        m65784A(listAdapter).f1698a.m1714P((MenuItem) listAdapter.getItem(i11), this, mo1657n() ? 0 : 4);
    }

    /* renamed from: r */
    public abstract void mo1659r(View view);

    /* renamed from: s */
    public void m65788s(Rect rect) {
        this.f60635a = rect;
    }

    /* renamed from: t */
    public abstract void mo1660t(boolean z11);

    /* renamed from: u */
    public abstract void mo1661u(int i11);

    /* renamed from: v */
    public abstract void mo1662v(int i11);

    /* renamed from: w */
    public abstract void mo1663w(PopupWindow.OnDismissListener onDismissListener);

    /* renamed from: x */
    public abstract void mo1664x(boolean z11);

    /* renamed from: y */
    public abstract void mo1665y(int i11);

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: l */
    public void mo1679l(Context context, C0545d c0545d) {
    }
}
