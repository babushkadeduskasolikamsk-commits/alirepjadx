package com.alibaba.felin.core.recycler;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;

/* loaded from: classes4.dex */
public class ExtendedStaggeredGridLayoutManager extends StaggeredGridLayoutManager {

    /* renamed from: y */
    public RecyclerView f14990y;

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager
    /* renamed from: m0 */
    public void mo12166m0(int i11) {
        try {
            super.mo12166m0(i11);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onItemsAdded(RecyclerView recyclerView, int i11, int i12) {
        try {
            super.onItemsAdded(recyclerView, i11, i12);
        } catch (Exception unused) {
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public void onLayoutChildren(RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        RecyclerView.Adapter adapter;
        try {
            super.onLayoutChildren(c2577s, c2581w);
        } catch (IndexOutOfBoundsException unused) {
            if (this.f14990y == null || (adapter = this.f14990y.getAdapter()) == null) {
                return;
            }
            adapter.m11887m();
        }
    }

    @Override // androidx.recyclerview.widget.StaggeredGridLayoutManager, androidx.recyclerview.widget.RecyclerView.LayoutManager
    public int scrollVerticallyBy(int i11, RecyclerView.C2577s c2577s, RecyclerView.C2581w c2581w) {
        try {
            return super.scrollVerticallyBy(i11, c2577s, c2581w);
        } catch (Exception unused) {
            return 0;
        }
    }
}
