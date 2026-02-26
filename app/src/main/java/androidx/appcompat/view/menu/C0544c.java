package androidx.appcompat.view.menu;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.InterfaceC0550i;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.view.menu.c */
/* loaded from: classes3.dex */
public class C0544c extends BaseAdapter {

    /* renamed from: a */
    public C0545d f1698a;

    /* renamed from: b */
    public int f1699b = -1;

    /* renamed from: c */
    public boolean f1700c;

    /* renamed from: d */
    public final boolean f1701d;

    /* renamed from: e */
    public final LayoutInflater f1702e;

    /* renamed from: f */
    public final int f1703f;

    public C0544c(C0545d c0545d, LayoutInflater layoutInflater, boolean z11, int i11) {
        this.f1701d = z11;
        this.f1702e = layoutInflater;
        this.f1698a = c0545d;
        this.f1703f = i11;
        m1694a();
    }

    /* renamed from: a */
    public void m1694a() {
        C0547f c0547fM1756x = this.f1698a.m1756x();
        if (c0547fM1756x != null) {
            ArrayList arrayListM1701B = this.f1698a.m1701B();
            int size = arrayListM1701B.size();
            for (int i11 = 0; i11 < size; i11++) {
                if (((C0547f) arrayListM1701B.get(i11)) == c0547fM1756x) {
                    this.f1699b = i11;
                    return;
                }
            }
        }
        this.f1699b = -1;
    }

    /* renamed from: b */
    public C0545d m1695b() {
        return this.f1698a;
    }

    @Override // android.widget.Adapter
    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public C0547f getItem(int i11) {
        ArrayList arrayListM1701B = this.f1701d ? this.f1698a.m1701B() : this.f1698a.m1705G();
        int i12 = this.f1699b;
        if (i12 >= 0 && i11 >= i12) {
            i11++;
        }
        return (C0547f) arrayListM1701B.get(i11);
    }

    /* renamed from: d */
    public void m1697d(boolean z11) {
        this.f1700c = z11;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.f1699b < 0 ? (this.f1701d ? this.f1698a.m1701B() : this.f1698a.m1705G()).size() : r0.size() - 1;
    }

    @Override // android.widget.Adapter
    public long getItemId(int i11) {
        return i11;
    }

    @Override // android.widget.Adapter
    public View getView(int i11, View view, ViewGroup viewGroup) {
        if (view == null) {
            view = this.f1702e.inflate(this.f1703f, viewGroup, false);
        }
        int groupId = getItem(i11).getGroupId();
        int i12 = i11 - 1;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        listMenuItemView.setGroupDividerEnabled(this.f1698a.mo1707I() && groupId != (i12 >= 0 ? getItem(i12).getGroupId() : groupId));
        InterfaceC0550i.a aVar = (InterfaceC0550i.a) view;
        if (this.f1700c) {
            listMenuItemView.setForceShowIcon(true);
        }
        aVar.initialize(getItem(i11), 0);
        return view;
    }

    @Override // android.widget.BaseAdapter
    public void notifyDataSetChanged() {
        m1694a();
        super.notifyDataSetChanged();
    }
}
