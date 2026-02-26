package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.graphics.Rect;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import com.alibaba.felin.core.recycler.ExtendedRecyclerView;
import java.util.ArrayList;
import java.util.List;
import p243g8.AbstractC14774a;
import p261h8.AbstractC15061f;
import p292i8.AbstractC15328a;
import p358k8.AbstractC17697a;
import p412m8.AbstractC19052c;
import p412m8.AbstractC19054e;
import p725wy.C22844b;

/* loaded from: classes4.dex */
public class HorizontalScrollSectionView extends BaseSectionView {
    public static final String TAG = "ae.section.common.scroll";
    private C4136d decoration;
    protected C4135c mAdapter;
    int mItemHeightParentPermit;
    protected int mItemSpacing;
    int mItemWidthParentPermit;
    ExtendedRecyclerView mRecyclerView;

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.HorizontalScrollSectionView$b */
    public static class C4134b extends RecyclerView.AbstractC2584z {
    }

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.HorizontalScrollSectionView$c */
    public class C4135c extends RecyclerView.Adapter {

        /* renamed from: d */
        public final List f14108d;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: M */
        public void m17387M(List list) {
            if (list == null || list.size() == 0) {
                return;
            }
            this.f14108d.clear();
            this.f14108d.addAll(list);
            AbstractC0272a.m854a(HorizontalScrollSectionView.this.serviceManager.mo52606a(AbstractC17697a.class));
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: K, reason: merged with bridge method [inline-methods] */
        public void mo11318x(C4134b c4134b, int i11) {
            String string;
            if (this.f14108d.size() == 0) {
                return;
            }
            ((BaseAreaView) c4134b.f9228a).setIsAddContainerView(true);
            ((BaseAreaView) c4134b.f9228a).preBind((Area) this.f14108d.get(i11), (((Area) this.f14108d.get(i11)).getStyle() == null || (string = ((Area) this.f14108d.get(i11)).getStyle().getString("width")) == null || string.length() <= 0 || string.charAt(string.length() - 1) != '%') ? -2 : HorizontalScrollSectionView.this.mItemWidthParentPermit, HorizontalScrollSectionView.this.mItemHeightParentPermit, false);
            ((BaseAreaView) c4134b.f9228a).bindDataToView((Area) this.f14108d.get(i11));
            ((BaseAreaView) c4134b.f9228a).postBind();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: L, reason: merged with bridge method [inline-methods] */
        public C4134b mo11319z(ViewGroup viewGroup, int i11) {
            AbstractC15328a.m53318a(i11);
            throw null;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: g */
        public int mo11122g() {
            return this.f14108d.size();
        }

        @Override // androidx.recyclerview.widget.RecyclerView.Adapter
        /* renamed from: i */
        public int mo11317i(int i11) {
            throw null;
        }

        public C4135c() {
            this.f14108d = new ArrayList();
        }
    }

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.HorizontalScrollSectionView$d */
    public class C4136d extends RecyclerView.AbstractC2570l {

        /* renamed from: a */
        public int f14110a;

        @Override // androidx.recyclerview.widget.RecyclerView.AbstractC2570l
        /* renamed from: e */
        public void mo11979e(Rect rect, View view, RecyclerView recyclerView, RecyclerView.C2581w c2581w) {
            int iM11840l0 = recyclerView.m11840l0(view);
            if (HorizontalScrollSectionView.this.isRtl()) {
                if (iM11840l0 == 0) {
                    rect.set(0, 0, this.f14110a, 0);
                    return;
                } else if (iM11840l0 != recyclerView.getLayoutManager().getItemCount() - 1) {
                    rect.set(0, 0, this.f14110a, 0);
                    return;
                } else {
                    int i11 = this.f14110a;
                    rect.set(i11, 0, i11, 0);
                    return;
                }
            }
            if (iM11840l0 == 0) {
                rect.set(this.f14110a, 0, 0, 0);
            } else if (iM11840l0 != recyclerView.getLayoutManager().getItemCount() - 1) {
                rect.set(this.f14110a, 0, 0, 0);
            } else {
                int i12 = this.f14110a;
                rect.set(i12, 0, i12, 0);
            }
        }

        public C4136d(int i11) {
            this.f14110a = i11;
        }
    }

    public HorizontalScrollSectionView(Context context) {
        super(context);
        this.mItemSpacing = 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean isRtl() {
        try {
            if (getContext() != null) {
                return getContext().getResources().getBoolean(AbstractC14774a.f43679a);
            }
        } catch (Exception e11) {
            AbstractC15061f.m52609b(TAG, e11, new Object[0]);
        }
        return false;
    }

    private void parseStyle(Section section) {
        try {
            this.mItemSpacing = AbstractC19052c.m61088b(getContext(), AbstractC19054e.m61093d(section.style, "column-gap"), 0);
        } catch (Exception e11) {
            AbstractC15061f.m52609b(TAG, e11, new Object[0]);
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public int calculateItemHeight(int i11) {
        if (this.mLayoutAttributes.m17358d() > 0) {
            return this.mLayoutAttributes.m17358d() - this.mLayoutAttributes.m17363l();
        }
        return -2;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public int calculateItemWidth(int i11) {
        if (this.mLayoutAttributes.m17359e() > 0) {
            return this.mLayoutAttributes.m17359e() - this.mLayoutAttributes.m17361h();
        }
        return -2;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public boolean checkHostViewValid(Area area) {
        return true;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void createChildren(Section section) {
    }

    public C4135c getAdapter() {
        return new C4135c();
    }

    public RecyclerView.AbstractC2570l getItemDecoration(int i11) {
        if (this.decoration == null) {
            this.decoration = new C4136d(this.mItemSpacing);
        }
        this.decoration.f14110a = i11;
        return this.decoration;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void layoutChildrenByAttribute(boolean z11) {
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public ViewGroup onInflateView(LayoutInflater layoutInflater) {
        setDescendantFocusability(393216);
        ExtendedRecyclerView extendedRecyclerView = new ExtendedRecyclerView(getContext());
        this.mRecyclerView = extendedRecyclerView;
        extendedRecyclerView.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        this.mRecyclerView.setBackgroundColor(0);
        this.mRecyclerView.setNestedScrollingEnabled(false);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(getContext());
        linearLayoutManager.setOrientation(0);
        this.mRecyclerView.setLayoutManager(linearLayoutManager);
        C4135c adapter = getAdapter();
        this.mAdapter = adapter;
        this.mRecyclerView.setAdapter(adapter);
        this.mRecyclerView.setClipToPadding(false);
        new C22844b(8388611).mo12503b(this.mRecyclerView);
        return this.mRecyclerView;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) {
        parseStyle((Section) this.mArea);
        for (int i11 = 0; i11 < this.mRecyclerView.getItemDecorationCount(); i11++) {
            this.mRecyclerView.m11834i1(i11);
        }
        this.mRecyclerView.m11829h(getItemDecoration(this.mItemSpacing));
        this.mItemHeightParentPermit = calculateItemHeight(0);
        this.mItemWidthParentPermit = calculateItemWidth(0);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public boolean shouldCreateChildrenView() {
        return super.shouldCreateChildrenView();
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void bindDataItSelf(Section section) {
        this.mAdapter.m17387M(section.tiles);
        this.mAdapter.m11887m();
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public boolean contentCanbeReused(Section section) {
        T t11;
        return (section == null || (t11 = this.mArea) == 0 || ((Section) t11).getSimpleTemplateId() == null || !((Section) this.mArea).getSimpleTemplateId().equals(section.getSimpleTemplateId())) ? false : true;
    }

    public HorizontalScrollSectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.mItemSpacing = 0;
    }

    public HorizontalScrollSectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.mItemSpacing = 0;
    }
}
