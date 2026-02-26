package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV2;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import com.alibaba.aliexpress.tile.bricks.core.widget.floorv2.BaseFloorV2View;
import com.alibaba.aliexpress.tile.bricks.core.widget.floorv2.TabItemFloorV2;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import p243g8.AbstractC14776c;
import p243g8.AbstractC14778e;
import p261h8.AbstractC15061f;
import p358k8.AbstractC17697a;

/* loaded from: classes4.dex */
public class TabSectionView extends BaseSectionView {
    public static final String TAB_SECTION_TEMPLATEID = "ae.section.common.tab";
    private static final String TAG = "TabSectionView";
    Map<Integer, BaseAreaView> mBaseAreaViewMap;
    private int mSelectedIndex;
    FloorV2 mTabFloor;
    TabItemFloorV2 mTabItemFloorV2View;
    private TabItemFloorV2.InterfaceC4142a tabSelectListener;
    FrameLayout tab_child_container;
    FrameLayout tab_container;

    /* renamed from: com.alibaba.aliexpress.tile.bricks.core.widget.container.TabSectionView$a */
    public class C4141a implements TabItemFloorV2.InterfaceC4142a {
        public C4141a() {
        }

        @Override // com.alibaba.aliexpress.tile.bricks.core.widget.floorv2.TabItemFloorV2.InterfaceC4142a
        /* renamed from: a */
        public void mo17395a(int i11) {
            TabSectionView.this.mSelectedIndex = i11;
            if (!(TabSectionView.this.tab_child_container.getChildAt(0) instanceof BaseAreaView) || TabSectionView.this.mBaseAreaViewMap.get(Integer.valueOf(i11)) == null) {
                return;
            }
            BaseAreaView baseAreaView = (BaseAreaView) TabSectionView.this.tab_child_container.getChildAt(0);
            TabSectionView tabSectionView = TabSectionView.this;
            BaseAreaView baseAreaView2 = tabSectionView.mBaseAreaViewMap.get(Integer.valueOf(tabSectionView.mSelectedIndex));
            if (baseAreaView.equals(baseAreaView2)) {
                TabSectionView tabSectionView2 = TabSectionView.this;
                Area area = ((Section) tabSectionView2.mArea).tiles.get(tabSectionView2.mSelectedIndex + 1);
                C4127c c4127c = TabSectionView.this.mLayoutAttributes;
                baseAreaView.preBind(area, c4127c.f14084b, c4127c.f14086d, false);
                TabSectionView tabSectionView3 = TabSectionView.this;
                baseAreaView.bindDataToView(((Section) tabSectionView3.mArea).tiles.get(tabSectionView3.mSelectedIndex + 1));
                baseAreaView.postBind();
                return;
            }
            TabSectionView.this.tab_child_container.removeAllViews();
            if (baseAreaView2.getParent() != null) {
                AbstractC15061f.m52610c(TabSectionView.TAG, "this view:" + baseAreaView2.toString() + " does not release completely", new Object[0]);
                ViewGroup viewGroup = (ViewGroup) baseAreaView2.getParent();
                TabSectionView tabSectionView4 = TabSectionView.this;
                viewGroup.removeView(tabSectionView4.mBaseAreaViewMap.get(Integer.valueOf(tabSectionView4.mSelectedIndex)));
            }
            TabSectionView.this.tab_child_container.addView(baseAreaView2, -1, -1);
            TabSectionView tabSectionView5 = TabSectionView.this;
            Area area2 = ((Section) tabSectionView5.mArea).tiles.get(tabSectionView5.mSelectedIndex + 1);
            C4127c c4127c2 = TabSectionView.this.mLayoutAttributes;
            baseAreaView2.preBind(area2, c4127c2.f14084b, c4127c2.f14086d, false);
            TabSectionView tabSectionView6 = TabSectionView.this;
            baseAreaView2.bindDataToView(((Section) tabSectionView6.mArea).tiles.get(tabSectionView6.mSelectedIndex + 1));
            baseAreaView2.postBind();
        }
    }

    public TabSectionView(Context context) {
        super(context);
        this.mBaseAreaViewMap = new TreeMap();
        this.mSelectedIndex = 0;
        this.tabSelectListener = new C4141a();
    }

    private void createAllChild(Section section) {
        List<Area> list = section.tiles;
        if (list == null || list.size() <= 1) {
            return;
        }
        for (int i11 = 1; i11 < section.tiles.size(); i11++) {
            BaseAreaView baseAreaView = null;
            for (BaseAreaView baseAreaView2 : this.mBaseAreaViewMap.values()) {
                if (!(baseAreaView2 instanceof BaseSectionView) || Area.SECTION_TYPE.equals(section.tiles.get(i11).getType())) {
                    if (!(baseAreaView2 instanceof BaseFloorV2View) || Area.FLOORV2_TYPE.equals(section.tiles.get(i11).getType())) {
                        if (baseAreaView2.contentCanbeReused(section.tiles.get(i11))) {
                            baseAreaView = baseAreaView2;
                        }
                    }
                }
            }
            if (baseAreaView != null) {
                this.mBaseAreaViewMap.put(Integer.valueOf(i11 - 1), baseAreaView);
            } else {
                BaseAreaView baseAreaViewCreateAreaView = createAreaView(section.tiles.get(i11));
                baseAreaViewCreateAreaView.setIsAddContainerView(true);
                baseAreaViewCreateAreaView.setArea(section.tiles.get(i11));
                this.mBaseAreaViewMap.put(Integer.valueOf(i11 - 1), baseAreaViewCreateAreaView);
                if (baseAreaViewCreateAreaView instanceof BaseSectionView) {
                    ((BaseSectionView) baseAreaViewCreateAreaView).createChildren((Section) section.tiles.get(i11));
                }
            }
        }
    }

    private BaseAreaView createAreaView(Area area) {
        AbstractC0272a.m854a(this.serviceManager.mo52606a(AbstractC17697a.class));
        throw null;
    }

    private FloorV2 findTabFloor(Section section) {
        List<Area> list;
        if (section == null || (list = section.tiles) == null || list.size() == 0 || !(section.tiles.get(0) instanceof FloorV2) || !TabItemFloorV2.TAG_ITEM_TEMPLATEID.equals(section.tiles.get(0).getTemplateId())) {
            return null;
        }
        return (FloorV2) section.tiles.get(0);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void attachContentToParentAndSetAttribute() {
        super.attachContentToParentAndSetAttribute();
        Iterator<BaseAreaView> it = this.mBaseAreaViewMap.values().iterator();
        while (it.hasNext()) {
            it.next().attachContentToParentAndSetAttribute();
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void createChildren(Section section) {
        FloorV2 floorV2FindTabFloor = findTabFloor(section);
        this.mTabFloor = floorV2FindTabFloor;
        BaseAreaView baseAreaViewCreateAreaView = createAreaView(floorV2FindTabFloor);
        baseAreaViewCreateAreaView.setIsAddContainerView(true);
        if (baseAreaViewCreateAreaView instanceof TabItemFloorV2) {
            TabItemFloorV2 tabItemFloorV2 = (TabItemFloorV2) baseAreaViewCreateAreaView;
            this.mTabItemFloorV2View = tabItemFloorV2;
            tabItemFloorV2.setOnTabSelectListener(this.tabSelectListener);
        }
        createAllChild(section);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void doPause() {
        super.doPause();
        Iterator<BaseAreaView> it = this.mBaseAreaViewMap.values().iterator();
        while (it.hasNext()) {
            it.next().onPause();
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void doResume() {
        super.doResume();
        Iterator<BaseAreaView> it = this.mBaseAreaViewMap.values().iterator();
        while (it.hasNext()) {
            it.next().onResume();
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public void layoutChildrenByAttribute(boolean z11) {
        this.tab_container.addView(this.mTabItemFloorV2View, new ViewGroup.LayoutParams(this.mLayoutAttributes.f14084b, -2));
        int selectedIndex = this.mTabItemFloorV2View.getSelectedIndex();
        this.mSelectedIndex = selectedIndex;
        if (this.mBaseAreaViewMap.get(Integer.valueOf(selectedIndex)).getHostView().getParent() == null) {
            this.tab_child_container.addView(this.mBaseAreaViewMap.get(Integer.valueOf(this.mSelectedIndex)).getHostView());
        }
        for (BaseAreaView baseAreaView : this.mBaseAreaViewMap.values()) {
            if (baseAreaView instanceof BaseSectionView) {
                ((BaseSectionView) baseAreaView).layoutChildrenByAttribute(z11);
            }
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onCreate() {
        super.onCreate();
        Iterator<BaseAreaView> it = this.mBaseAreaViewMap.values().iterator();
        while (it.hasNext()) {
            it.next().onCreate();
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onDestroy() {
        super.onDestroy();
        Iterator<BaseAreaView> it = this.mBaseAreaViewMap.values().iterator();
        while (it.hasNext()) {
            it.next().onDestroy();
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView
    public ViewGroup onInflateView(LayoutInflater layoutInflater) {
        ViewGroup viewGroup = (ViewGroup) layoutInflater.inflate(AbstractC14778e.f43693a, (ViewGroup) this, false);
        this.tab_container = (FrameLayout) viewGroup.findViewById(AbstractC14776c.f43686e);
        this.tab_child_container = (FrameLayout) viewGroup.findViewById(AbstractC14776c.f43685d);
        return viewGroup;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) {
        super.onMeasureAttribute(c4127c, z11);
        Iterator<BaseAreaView> it = this.mBaseAreaViewMap.values().iterator();
        while (it.hasNext()) {
            measureChildAttributes(it.next(), 0, null, z11);
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void postBind() {
        this.mBaseAreaViewMap.get(Integer.valueOf(this.mSelectedIndex)).postBind();
        this.mTabItemFloorV2View.postBind();
        super.postBind();
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.container.BaseSectionView, com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void bindDataItSelf(Section section) {
        super.bindDataItSelf(section);
        TabItemFloorV2 tabItemFloorV2 = this.mTabItemFloorV2View;
        FloorV2 floorV2 = this.mTabFloor;
        C4127c c4127c = this.mLayoutAttributes;
        tabItemFloorV2.preBind(floorV2, c4127c.f14084b, c4127c.f14086d, false);
        this.mTabItemFloorV2View.bindDataToView(this.mTabFloor);
        int selectedIndex = this.mTabItemFloorV2View.getSelectedIndex();
        this.mSelectedIndex = selectedIndex;
        this.mBaseAreaViewMap.get(Integer.valueOf(selectedIndex)).bindDataToView(section.tiles.get(this.mSelectedIndex + 1));
    }
}
