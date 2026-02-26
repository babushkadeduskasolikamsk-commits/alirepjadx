package androidx.appcompat.view.menu;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.ContextThemeWrapper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.InterfaceC0549h;
import androidx.appcompat.view.menu.InterfaceC0550i;
import java.util.ArrayList;
import p378l0.AbstractC18821g;

/* renamed from: androidx.appcompat.view.menu.b */
/* loaded from: classes3.dex */
public class C0543b implements InterfaceC0549h, AdapterView.OnItemClickListener {

    /* renamed from: a */
    public Context f1686a;

    /* renamed from: b */
    public LayoutInflater f1687b;

    /* renamed from: c */
    public C0545d f1688c;

    /* renamed from: d */
    public ExpandedMenuView f1689d;

    /* renamed from: e */
    public int f1690e;

    /* renamed from: f */
    public int f1691f;

    /* renamed from: g */
    public int f1692g;

    /* renamed from: h */
    public InterfaceC0549h.a f1693h;

    /* renamed from: i */
    public a f1694i;

    /* renamed from: j */
    public int f1695j;

    /* renamed from: androidx.appcompat.view.menu.b$a */
    public class a extends BaseAdapter {

        /* renamed from: a */
        public int f1696a = -1;

        public a() {
            m1692a();
        }

        /* renamed from: a */
        public void m1692a() {
            C0547f c0547fM1756x = C0543b.this.f1688c.m1756x();
            if (c0547fM1756x != null) {
                ArrayList arrayListM1701B = C0543b.this.f1688c.m1701B();
                int size = arrayListM1701B.size();
                for (int i11 = 0; i11 < size; i11++) {
                    if (((C0547f) arrayListM1701B.get(i11)) == c0547fM1756x) {
                        this.f1696a = i11;
                        return;
                    }
                }
            }
            this.f1696a = -1;
        }

        @Override // android.widget.Adapter
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public C0547f getItem(int i11) {
            ArrayList arrayListM1701B = C0543b.this.f1688c.m1701B();
            int i12 = i11 + C0543b.this.f1690e;
            int i13 = this.f1696a;
            if (i13 >= 0 && i12 >= i13) {
                i12++;
            }
            return (C0547f) arrayListM1701B.get(i12);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            int size = C0543b.this.f1688c.m1701B().size() - C0543b.this.f1690e;
            return this.f1696a < 0 ? size : size - 1;
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            if (view == null) {
                C0543b c0543b = C0543b.this;
                view = c0543b.f1687b.inflate(c0543b.f1692g, viewGroup, false);
            }
            ((InterfaceC0550i.a) view).initialize(getItem(i11), 0);
            return view;
        }

        @Override // android.widget.BaseAdapter
        public void notifyDataSetChanged() {
            m1692a();
            super.notifyDataSetChanged();
        }
    }

    public C0543b(Context context, int i11) {
        this(i11, 0);
        this.f1686a = context;
        this.f1687b = LayoutInflater.from(context);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: a */
    public void mo1647a(C0545d c0545d, boolean z11) {
        InterfaceC0549h.a aVar = this.f1693h;
        if (aVar != null) {
            aVar.mo1477a(c0545d, z11);
        }
    }

    /* renamed from: b */
    public ListAdapter m1688b() {
        if (this.f1694i == null) {
            this.f1694i = new a();
        }
        return this.f1694i;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: c */
    public boolean mo1676c(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    /* renamed from: d */
    public InterfaceC0550i m1689d(ViewGroup viewGroup) {
        if (this.f1689d == null) {
            this.f1689d = (ExpandedMenuView) this.f1687b.inflate(AbstractC18821g.f54609i, viewGroup, false);
            if (this.f1694i == null) {
                this.f1694i = new a();
            }
            this.f1689d.setAdapter((ListAdapter) this.f1694i);
            this.f1689d.setOnItemClickListener(this);
        }
        return this.f1689d;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: e */
    public void mo1650e(InterfaceC0549h.a aVar) {
        this.f1693h = aVar;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: f */
    public void mo1651f(Parcelable parcelable) {
        m1690m((Bundle) parcelable);
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: g */
    public boolean mo1652g(SubMenuC0552k subMenuC0552k) {
        if (!subMenuC0552k.hasVisibleItems()) {
            return false;
        }
        new DialogInterfaceOnKeyListenerC0546e(subMenuC0552k).m1760d(null);
        InterfaceC0549h.a aVar = this.f1693h;
        if (aVar == null) {
            return true;
        }
        aVar.mo1478b(subMenuC0552k);
        return true;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    public int getId() {
        return this.f1695j;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: h */
    public Parcelable mo1653h() {
        if (this.f1689d == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        m1691n(bundle);
        return bundle;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: i */
    public void mo1654i(boolean z11) {
        a aVar = this.f1694i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: j */
    public boolean mo1655j() {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: k */
    public boolean mo1678k(C0545d c0545d, C0547f c0547f) {
        return false;
    }

    @Override // androidx.appcompat.view.menu.InterfaceC0549h
    /* renamed from: l */
    public void mo1679l(Context context, C0545d c0545d) {
        if (this.f1691f != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, this.f1691f);
            this.f1686a = contextThemeWrapper;
            this.f1687b = LayoutInflater.from(contextThemeWrapper);
        } else if (this.f1686a != null) {
            this.f1686a = context;
            if (this.f1687b == null) {
                this.f1687b = LayoutInflater.from(context);
            }
        }
        this.f1688c = c0545d;
        a aVar = this.f1694i;
        if (aVar != null) {
            aVar.notifyDataSetChanged();
        }
    }

    /* renamed from: m */
    public void m1690m(Bundle bundle) {
        SparseArray<Parcelable> sparseParcelableArray = bundle.getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.f1689d.restoreHierarchyState(sparseParcelableArray);
        }
    }

    /* renamed from: n */
    public void m1691n(Bundle bundle) {
        SparseArray<Parcelable> sparseArray = new SparseArray<>();
        ExpandedMenuView expandedMenuView = this.f1689d;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
    }

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView adapterView, View view, int i11, long j11) {
        this.f1688c.m1714P(this.f1694i.getItem(i11), this, 0);
    }

    public C0543b(int i11, int i12) {
        this.f1692g = i11;
        this.f1691f = i12;
    }
}
