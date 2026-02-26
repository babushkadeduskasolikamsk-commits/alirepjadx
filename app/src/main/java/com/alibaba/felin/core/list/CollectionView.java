package com.alibaba.felin.core.list;

import android.R;
import android.content.Context;
import android.content.res.TypedArray;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AbsListView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import p152da.InterfaceC13993a;
import p620t9.AbstractC21819l;

/* loaded from: classes4.dex */
public class CollectionView extends ListView {

    /* renamed from: a */
    public C4299b f14748a;

    /* renamed from: b */
    public int f14749b;

    /* renamed from: c */
    public int f14750c;

    /* renamed from: d */
    public C4301d f14751d;

    /* renamed from: e */
    public C4303f f14752e;

    /* renamed from: com.alibaba.felin.core.list.CollectionView$b */
    public static class C4299b {

        /* renamed from: a */
        public ArrayList f14753a = new ArrayList();

        /* renamed from: b */
        public int m18145b(int i11) {
            for (int i12 = 0; i12 < this.f14753a.size(); i12++) {
                AbstractC0272a.m854a(this.f14753a.get(i12));
                if (C4300c.m18147c(null) == i11) {
                    return i12;
                }
            }
            return -1;
        }
    }

    /* renamed from: com.alibaba.felin.core.list.CollectionView$c */
    public static class C4300c implements Cloneable {
        /* renamed from: a */
        public static /* synthetic */ boolean m18146a(C4300c c4300c) {
            throw null;
        }

        /* renamed from: c */
        public static /* synthetic */ int m18147c(C4300c c4300c) {
            throw null;
        }

        /* renamed from: d */
        public static /* synthetic */ int m18148d(C4300c c4300c) {
            throw null;
        }

        /* renamed from: e */
        public static /* synthetic */ int m18149e(C4300c c4300c) {
            throw null;
        }
    }

    /* renamed from: com.alibaba.felin.core.list.CollectionView$d */
    public static class C4301d implements AbsListView.OnScrollListener {

        /* renamed from: a */
        public final Set f14754a;

        public C4301d() {
            this.f14754a = new HashSet();
        }

        /* renamed from: a */
        public void m18150a(AbsListView.OnScrollListener onScrollListener) {
            this.f14754a.add(onScrollListener);
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScroll(AbsListView absListView, int i11, int i12, int i13) {
            Iterator it = this.f14754a.iterator();
            while (it.hasNext()) {
                ((AbsListView.OnScrollListener) it.next()).onScroll(absListView, i11, i12, i13);
            }
        }

        @Override // android.widget.AbsListView.OnScrollListener
        public void onScrollStateChanged(AbsListView absListView, int i11) {
            Iterator it = this.f14754a.iterator();
            while (it.hasNext()) {
                ((AbsListView.OnScrollListener) it.next()).onScrollStateChanged(absListView, i11);
            }
        }
    }

    /* renamed from: com.alibaba.felin.core.list.CollectionView$e */
    public class C4302e extends BaseAdapter {
        public C4302e() {
        }

        @Override // android.widget.Adapter
        public int getCount() {
            Iterator it = CollectionView.this.f14748a.f14753a.iterator();
            if (!it.hasNext()) {
                return 0;
            }
            AbstractC0272a.m854a(it.next());
            throw null;
        }

        @Override // android.widget.Adapter
        public Object getItem(int i11) {
            return Integer.valueOf(i11);
        }

        @Override // android.widget.Adapter
        public long getItemId(int i11) {
            return i11;
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getItemViewType(int i11) {
            return CollectionView.this.m18141f(i11);
        }

        @Override // android.widget.Adapter
        public View getView(int i11, View view, ViewGroup viewGroup) {
            return CollectionView.this.m18140e(i11, view, viewGroup);
        }

        @Override // android.widget.BaseAdapter, android.widget.Adapter
        public int getViewTypeCount() {
            return CollectionView.this.f14748a.f14753a.size() + 1;
        }
    }

    /* renamed from: com.alibaba.felin.core.list.CollectionView$f */
    public class C4303f {

        /* renamed from: a */
        public int f14756a;

        /* renamed from: b */
        public boolean f14757b;

        /* renamed from: c */
        public int f14758c;

        /* renamed from: d */
        public int f14759d;

        public C4303f() {
        }
    }

    public CollectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f14748a = new C4299b();
        this.f14749b = 0;
        this.f14752e = new C4303f();
        setAdapter((ListAdapter) new C4302e());
        setDivider(null);
        setDividerHeight(0);
        setItemsCanFocus(false);
        setChoiceMode(0);
        setSelector(R.color.transparent);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, AbstractC21819l.f64612W, i11, 0);
            this.f14750c = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64624Y, 0);
            this.f14749b = typedArrayObtainStyledAttributes.getDimensionPixelSize(AbstractC21819l.f64618X, 0);
        }
    }

    /* renamed from: d */
    public final boolean m18139d(int i11, C4303f c4303f) {
        Iterator it = this.f14748a.f14753a.iterator();
        int i12 = 0;
        while (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            if (C4300c.m18146a(null)) {
                if (i12 == i11) {
                    c4303f.f14756a = i11;
                    c4303f.f14757b = true;
                    c4303f.f14758c = C4300c.m18147c(null);
                    c4303f.f14759d = -1;
                    return true;
                }
                i12++;
            }
            int iM18149e = 0;
            while (iM18149e < C4300c.m18148d(null)) {
                if (i12 == i11) {
                    c4303f.f14756a = i11;
                    c4303f.f14757b = false;
                    c4303f.f14758c = C4300c.m18147c(null);
                    c4303f.f14759d = iM18149e;
                    return true;
                }
                iM18149e += C4300c.m18149e(null);
                i12++;
            }
        }
        return false;
    }

    /* renamed from: e */
    public final View m18140e(int i11, View view, ViewGroup viewGroup) {
        if (m18139d(i11, this.f14752e)) {
            return m18142g(view, this.f14752e, viewGroup);
        }
        Log.e("CollectionView", "Invalid row passed to getView: " + i11);
        return view != null ? view : new View(getContext());
    }

    /* renamed from: f */
    public final int m18141f(int i11) {
        if (m18139d(i11, this.f14752e)) {
            C4303f c4303f = this.f14752e;
            if (c4303f.f14757b) {
                return 0;
            }
            return this.f14748a.m18145b(c4303f.f14758c) + 1;
        }
        Log.e("CollectionView", "Invalid row passed to getItemViewType: " + i11);
        return 0;
    }

    /* renamed from: g */
    public final View m18142g(View view, C4303f c4303f, ViewGroup viewGroup) {
        Log.e("CollectionView", "Call to makeRow without an adapter installed");
        return view != null ? view : new View(getContext());
    }

    /* renamed from: h */
    public final void m18143h() {
        setAdapter((ListAdapter) new C4302e());
    }

    public void setContentTopClearance(int i11) {
        if (this.f14749b != i11) {
            this.f14749b = i11;
            setPadding(getPaddingLeft(), this.f14749b, getPaddingRight(), getPaddingBottom());
            m18143h();
        }
    }

    @Override // android.widget.AbsListView
    public void setOnScrollListener(AbsListView.OnScrollListener onScrollListener) {
        if (this.f14751d == null) {
            C4301d c4301d = new C4301d();
            this.f14751d = c4301d;
            super.setOnScrollListener(c4301d);
        }
        this.f14751d.m18150a(onScrollListener);
    }

    public void setCollectionAdapter(InterfaceC13993a interfaceC13993a) {
    }
}
