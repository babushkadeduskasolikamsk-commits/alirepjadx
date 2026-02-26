package com.google.android.material.tabs;

import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayout;
import java.lang.ref.WeakReference;

/* renamed from: com.google.android.material.tabs.b */
/* loaded from: classes.dex */
public final class C11066b {

    /* renamed from: a */
    public final TabLayout f34433a;

    /* renamed from: b */
    public final ViewPager2 f34434b;

    /* renamed from: c */
    public final boolean f34435c;

    /* renamed from: d */
    public final boolean f34436d;

    /* renamed from: e */
    public final b f34437e;

    /* renamed from: f */
    public RecyclerView.Adapter f34438f;

    /* renamed from: g */
    public boolean f34439g;

    /* renamed from: h */
    public c f34440h;

    /* renamed from: i */
    public TabLayout.InterfaceC11058d f34441i;

    /* renamed from: j */
    public RecyclerView.AbstractC2567i f34442j;

    /* renamed from: com.google.android.material.tabs.b$a */
    public class a extends RecyclerView.AbstractC2567i {
        public a() {
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: a */
        public void mo11972a() {
            C11066b.this.m39980c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: b */
        public void mo11973b(int i11, int i12) {
            C11066b.this.m39980c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: c */
        public void mo11974c(int i11, int i12, Object obj) {
            C11066b.this.m39980c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: d */
        public void mo11124d(int i11, int i12) {
            C11066b.this.m39980c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: e */
        public void mo11975e(int i11, int i12, int i13) {
            C11066b.this.m39980c();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2567i
        /* renamed from: f */
        public void mo11976f(int i11, int i12) {
            C11066b.this.m39980c();
        }
    }

    /* renamed from: com.google.android.material.tabs.b$b */
    public interface b {
        /* renamed from: a */
        void mo22325a(TabLayout.C11061g c11061g, int i11);
    }

    /* renamed from: com.google.android.material.tabs.b$c */
    public static class c extends ViewPager2.AbstractC2861i {

        /* renamed from: a */
        public final WeakReference f34444a;

        /* renamed from: b */
        public int f34445b;

        /* renamed from: c */
        public int f34446c;

        public c(TabLayout tabLayout) {
            this.f34444a = new WeakReference(tabLayout);
            m39981d();
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: a */
        public void mo13501a(int i11) {
            this.f34445b = this.f34446c;
            this.f34446c = i11;
            TabLayout tabLayout = (TabLayout) this.f34444a.get();
            if (tabLayout != null) {
                tabLayout.m39900V(this.f34446c);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: b */
        public void mo13522b(int i11, float f11, int i12) {
            TabLayout tabLayout = (TabLayout) this.f34444a.get();
            if (tabLayout != null) {
                int i13 = this.f34446c;
                boolean z11 = true;
                if (i13 == 2 && this.f34445b != 1) {
                    z11 = false;
                }
                boolean z12 = true;
                if (i13 == 2 && this.f34445b == 0) {
                    z12 = false;
                }
                tabLayout.m39893O(i11, f11, z11, z12, false);
            }
        }

        @Override // androidx.viewpager2.widget.ViewPager2.AbstractC2861i
        /* renamed from: c */
        public void mo13502c(int i11) {
            TabLayout tabLayout = (TabLayout) this.f34444a.get();
            if (tabLayout == null || tabLayout.getSelectedTabPosition() == i11 || i11 >= tabLayout.getTabCount()) {
                return;
            }
            int i12 = this.f34446c;
            tabLayout.m39889K(tabLayout.m39919z(i11), i12 == 0 || (i12 == 2 && this.f34445b == 0));
        }

        /* renamed from: d */
        public void m39981d() {
            this.f34446c = 0;
            this.f34445b = 0;
        }
    }

    /* renamed from: com.google.android.material.tabs.b$d */
    public static class d implements TabLayout.InterfaceC11058d {

        /* renamed from: a */
        public final ViewPager2 f34447a;

        /* renamed from: b */
        public final boolean f34448b;

        public d(ViewPager2 viewPager2, boolean z11) {
            this.f34447a = viewPager2;
            this.f34448b = z11;
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC11057c
        /* renamed from: a */
        public void mo39921a(TabLayout.C11061g c11061g) {
            this.f34447a.m13491j(c11061g.m39941g(), this.f34448b);
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC11057c
        /* renamed from: b */
        public void mo39922b(TabLayout.C11061g c11061g) {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC11057c
        /* renamed from: c */
        public void mo39923c(TabLayout.C11061g c11061g) {
        }
    }

    public C11066b(TabLayout tabLayout, ViewPager2 viewPager2, b bVar) {
        this(tabLayout, viewPager2, true, bVar);
    }

    /* renamed from: a */
    public void m39978a() {
        if (this.f34439g) {
            throw new IllegalStateException("TabLayoutMediator is already attached");
        }
        RecyclerView.Adapter adapter = this.f34434b.getAdapter();
        this.f34438f = adapter;
        if (adapter == null) {
            throw new IllegalStateException("TabLayoutMediator attached before ViewPager2 has an adapter");
        }
        this.f34439g = true;
        c cVar = new c(this.f34433a);
        this.f34440h = cVar;
        this.f34434b.m13488g(cVar);
        d dVar = new d(this.f34434b, this.f34436d);
        this.f34441i = dVar;
        this.f34433a.m39902h(dVar);
        if (this.f34435c) {
            a aVar = new a();
            this.f34442j = aVar;
            this.f34438f.mo11878F(aVar);
        }
        m39980c();
        this.f34433a.m39891M(this.f34434b.getCurrentItem(), 0.0f, true);
    }

    /* renamed from: b */
    public void m39979b() {
        RecyclerView.Adapter adapter;
        if (this.f34435c && (adapter = this.f34438f) != null) {
            adapter.mo11880I(this.f34442j);
            this.f34442j = null;
        }
        this.f34433a.m39886H(this.f34441i);
        this.f34434b.m13495n(this.f34440h);
        this.f34441i = null;
        this.f34440h = null;
        this.f34438f = null;
        this.f34439g = false;
    }

    /* renamed from: c */
    public void m39980c() {
        this.f34433a.m39884F();
        RecyclerView.Adapter adapter = this.f34438f;
        if (adapter != null) {
            int iMo11122g = adapter.mo11122g();
            for (int i11 = 0; i11 < iMo11122g; i11++) {
                TabLayout.C11061g c11061gM39881C = this.f34433a.m39881C();
                this.f34437e.mo22325a(c11061gM39881C, i11);
                this.f34433a.m39904j(c11061gM39881C, false);
            }
            if (iMo11122g > 0) {
                int iMin = Math.min(this.f34434b.getCurrentItem(), this.f34433a.getTabCount() - 1);
                if (iMin != this.f34433a.getSelectedTabPosition()) {
                    TabLayout tabLayout = this.f34433a;
                    tabLayout.m39888J(tabLayout.m39919z(iMin));
                }
            }
        }
    }

    public C11066b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z11, b bVar) {
        this(tabLayout, viewPager2, z11, true, bVar);
    }

    public C11066b(TabLayout tabLayout, ViewPager2 viewPager2, boolean z11, boolean z12, b bVar) {
        this.f34433a = tabLayout;
        this.f34434b = viewPager2;
        this.f34435c = z11;
        this.f34436d = z12;
        this.f34437e = bVar;
    }
}
