package com.alibaba.aliexpress.tile.bricks.core.widget.container;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Field;
import com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV2;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Section;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.aliexpress.tile.bricks.core.widget.C4127c;
import com.alibaba.aliexpress.tile.bricks.core.widget.floorv2.SimpleImageFloorV2;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import p261h8.AbstractC15057b;
import p261h8.AbstractC15061f;
import p358k8.AbstractC17697a;
import p412m8.AbstractC19051b;
import p412m8.AbstractC19054e;

/* loaded from: classes4.dex */
public abstract class BaseSectionView extends BaseAreaView<Section> {
    protected ViewGroup mContainerView;

    public BaseSectionView(Context context) {
        super(context);
    }

    public void addChildView(int i11, BaseAreaView baseAreaView, C4127c c4127c) {
        if (baseAreaView.getHostView().getParent() == null) {
            this.mContainerView.addView(baseAreaView.getHostView());
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void attachContentToParentAndSetAttribute() {
        ViewGroup viewGroup;
        if (getHostView() != getContainerView() && (viewGroup = this.mContainerView) != this && viewGroup != null && viewGroup.getParent() == null) {
            if (this.mContainerView.getLayoutParams() == null) {
                addView(this.mContainerView, -1, -1);
            } else {
                addView(this.mContainerView);
            }
        }
        setLayoutAttributeInContainer();
        Iterator<BaseAreaView> it = this.childrenViews.iterator();
        while (it.hasNext()) {
            it.next().attachContentToParentAndSetAttribute();
        }
    }

    public int calculateItemHeight(int i11) {
        return 0;
    }

    public int calculateItemWidth(int i11) {
        return 0;
    }

    public boolean checkChildHostShouldRefresh(@NonNull Section section, @NonNull Section section2) {
        List<Area> list = section.tiles;
        if (list != null && section2.tiles != null && list.size() == section2.tiles.size()) {
            int i11 = 0;
            while (true) {
                if (i11 >= section.tiles.size()) {
                    break;
                }
                Area area = section2.tiles.get(i11);
                Area area2 = section.tiles.get(i11);
                if (!SimpleImageFloorV2.TAG.equals(area.getTemplateId())) {
                    if ((checkHostViewValid(section.tiles.get(i11)) || extShouldHostExist(section.tiles.get(i11))) != (checkHostViewValid(section2.tiles.get(i11)) || extShouldHostExist(section2.tiles.get(i11)))) {
                        return true;
                    }
                    i11++;
                } else if (hasMaskField(area) != hasMaskField(area2)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void clear() {
        Iterator<BaseAreaView> it = this.childrenViews.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
        this.childrenViews.clear();
    }

    public void clearBeforeAddChildView() {
        this.mContainerView.removeAllViews();
    }

    public void createChildren(Section section) {
        List<Area> list;
        if (section == null || (list = section.tiles) == null || list.size() == 0) {
            return;
        }
        if (shouldCreateChildrenView()) {
            clear();
            this.childrenViews.ensureCapacity(section.tiles.size());
            AbstractC0272a.m854a(this.serviceManager.mo52606a(AbstractC17697a.class));
            return;
        }
        Iterator<BaseAreaView> it = this.childrenViews.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            BaseAreaView next = it.next();
            if (i11 >= section.tiles.size()) {
                return;
            }
            Area area = section.tiles.get(i11);
            next.setArea(area);
            i11++;
            if (next instanceof BaseSectionView) {
                ((BaseSectionView) next).createChildren((Section) area);
            }
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void doPause() {
        super.doPause();
        ArrayList<BaseAreaView> arrayList = this.childrenViews;
        if (arrayList != null) {
            Iterator<BaseAreaView> it = arrayList.iterator();
            while (it.hasNext()) {
                BaseAreaView next = it.next();
                if (next != null && next.state != 1) {
                    next.onPause();
                }
            }
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void doResume() {
        super.doResume();
        ArrayList<BaseAreaView> arrayList = this.childrenViews;
        if (arrayList != null) {
            Iterator<BaseAreaView> it = arrayList.iterator();
            while (it.hasNext()) {
                BaseAreaView next = it.next();
                if (next != null && next.state != 0) {
                    next.onResume();
                }
            }
        }
    }

    public int generateDefaultChildHeight(BaseAreaView baseAreaView) {
        if (this.mLayoutAttributes.f14086d <= 0 || !AbstractC19054e.m61090a(baseAreaView.getArea().getStyle())) {
            return -2;
        }
        C4127c c4127c = this.mLayoutAttributes;
        return c4127c.f14086d - c4127c.m17363l();
    }

    public int generateDefaultChildWidth(BaseAreaView baseAreaView) {
        C4127c c4127c = this.mLayoutAttributes;
        int i11 = c4127c.f14084b;
        return i11 > 0 ? i11 - c4127c.m17361h() : i11;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    @NonNull
    public View getContainerView() {
        return this.mContainerView;
    }

    public boolean hasMaskField(Area area) {
        Field fieldM61086b;
        JSONObject jSONObject;
        try {
            if ((area instanceof FloorV2) && ((FloorV2) area).fields != null && ((FloorV2) area).fields.size() > 0 && (fieldM61086b = AbstractC19051b.m61086b(((FloorV2) area).fields, 1)) != null && (jSONObject = fieldM61086b.style) != null) {
                if (jSONObject.get("background-color") instanceof String) {
                    return true;
                }
            }
        } catch (Exception e11) {
            AbstractC15061f.m52609b("BaseSectionView", e11, new Object[0]);
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void init() {
        this.mContainerView = onInflateView((LayoutInflater) getContext().getSystemService("layout_inflater"));
    }

    public boolean isFloorV2(Area area) {
        return area != null && TextUtils.equals(area.getType(), Area.FLOORV2_TYPE);
    }

    public boolean isSection(Area area) {
        return area != null && TextUtils.equals(area.getType(), Area.SECTION_TYPE);
    }

    public void layoutChildrenByAttribute(boolean z11) {
        if (!shouldCreateChildrenView()) {
            if (this.childrenViews.size() > 0) {
                Iterator<BaseAreaView> it = this.childrenViews.iterator();
                while (it.hasNext()) {
                    BaseAreaView next = it.next();
                    if (next instanceof BaseSectionView) {
                        ((BaseSectionView) next).layoutChildrenByAttribute(z11);
                    }
                }
                return;
            }
            return;
        }
        clearBeforeAddChildView();
        int size = this.childrenViews.size();
        for (int i11 = 0; i11 < size; i11++) {
            addChildView(i11, this.childrenViews.get(i11), this.childrenViews.get(i11).mLayoutAttributes);
            if (this.childrenViews.get(i11) instanceof BaseSectionView) {
                ((BaseSectionView) this.childrenViews.get(i11)).layoutChildrenByAttribute(z11);
            }
        }
    }

    public void measureChildAttributes(@NonNull BaseAreaView baseAreaView, int i11, @Nullable C4127c c4127c, boolean z11) {
        if (c4127c == null) {
            baseAreaView.measureAttribute(generateDefaultChildWidth(baseAreaView), generateDefaultChildHeight(baseAreaView), z11);
        } else {
            measureChildAttributesWithExt(baseAreaView, i11, c4127c, z11);
        }
    }

    public void measureChildAttributesWithExt(BaseAreaView baseAreaView, int i11, C4127c c4127c, boolean z11) {
        baseAreaView.measureAttribute(c4127c, z11);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onCreate() {
        super.onCreate();
        ArrayList<BaseAreaView> arrayList = this.childrenViews;
        if (arrayList != null) {
            Iterator<BaseAreaView> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onCreate();
            }
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onDestroy() {
        super.onDestroy();
        ArrayList<BaseAreaView> arrayList = this.childrenViews;
        if (arrayList != null) {
            Iterator<BaseAreaView> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().onDestroy();
            }
        }
    }

    public abstract ViewGroup onInflateView(LayoutInflater layoutInflater);

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void onMeasureAttribute(C4127c c4127c, boolean z11) {
        super.onMeasureAttribute(c4127c, z11);
        for (int i11 = 0; i11 < this.childrenViews.size(); i11++) {
            measureChildAttributes(this.childrenViews.get(i11), i11, null, z11);
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void postBind() {
        super.postBind();
        Iterator<BaseAreaView> it = this.childrenViews.iterator();
        while (it.hasNext()) {
            it.next().postBind();
        }
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void reset() {
        super.reset();
        Iterator<BaseAreaView> it = this.childrenViews.iterator();
        while (it.hasNext()) {
            it.next().reset();
        }
    }

    public boolean shouldCreateChildrenView() {
        T t11;
        T t12 = this.mArea;
        if (t12 == 0) {
            return false;
        }
        T t13 = this.oldArea;
        if (t13 == 0) {
            return true;
        }
        if (((Section) t13).tiles != null && t12 != 0 && ((Section) t12).tiles != null && ((Section) t13).tiles.size() != ((Section) this.mArea).tiles.size()) {
            return true;
        }
        ArrayList<BaseAreaView> arrayList = this.childrenViews;
        return !(arrayList == null || (t11 = this.mArea) == 0 || ((Section) t11).tiles == null || arrayList.size() == ((Section) this.mArea).tiles.size()) || checkChildHostShouldRefresh((Section) this.oldArea, (Section) this.mArea);
    }

    public BaseSectionView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void bindDataItSelf(Section section) {
        if (section == null) {
            return;
        }
        AbstractC0272a.m854a(this.serviceManager.mo52606a(AbstractC15057b.class));
        getHostView();
        throw null;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public boolean contentCanbeReused(Section section) {
        T t11;
        int i11 = 0;
        if (section == null || (t11 = this.mArea) == 0 || ((((Section) t11).tiles == null && section.tiles != null) || (((Section) t11).tiles != null && section.tiles == null))) {
            return false;
        }
        if (((Section) t11).getTemplateId() != null && ((Section) this.mArea).getTemplateId().equals(section.getTemplateId())) {
            return true;
        }
        boolean zEquals = ((Section) this.mArea).getSimpleTemplateId().equals(section.getSimpleTemplateId());
        if (zEquals && ((Section) this.mArea).tiles == null && section.tiles == null) {
            return true;
        }
        if (this.childrenViews.size() != 0 && (section.tiles == null || this.childrenViews.size() == section.tiles.size())) {
            Iterator<BaseAreaView> it = this.childrenViews.iterator();
            while (it.hasNext()) {
                zEquals &= it.next().contentCanbeReused(section.tiles.get(i11));
                i11++;
            }
            return zEquals;
        }
        return false;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void preBind(Section section, int i11, int i12, boolean z11) {
        if (section == null || this.mArea == section) {
            return;
        }
        this.mArea = section;
        createChildren(section);
        measureAttribute(i11, i12, z11);
        attachContentToParentAndSetAttribute();
        layoutChildrenByAttribute(z11);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void renderStyle(Section section) {
        JSONObject jSONObject;
        JSONObject jSONObject2 = section.style;
        if (jSONObject2 != null && jSONObject2.get("background-image") == null && checkHasBackgroundView()) {
            getChildAt(0).setVisibility(8);
        }
        AbstractC0272a.m854a(this.serviceManager.mo52606a(AbstractC15057b.class));
        ArrayList<String> arrayList = new ArrayList();
        T t11 = this.oldArea;
        if (t11 != 0 && ((Section) t11).style != null) {
            for (Map.Entry<String, Object> entry : ((Section) t11).style.entrySet()) {
                JSONObject jSONObject3 = section.style;
                if (jSONObject3 != null && !jSONObject3.containsKey(entry.getKey())) {
                    arrayList.add(entry.getKey());
                }
            }
        }
        for (String str : arrayList) {
            JSONObject jSONObject4 = section.style;
            if (jSONObject4 != null) {
                jSONObject4.put(str, (Object) "android_style_back_to_origin");
            }
        }
        JSONObject jSONObject5 = section.style;
        if (jSONObject5 == null || !jSONObject5.containsKey("padding")) {
            T t12 = this.oldArea;
            if (t12 != 0 && ((Section) t12).style != null && ((Section) t12).style.containsKey("padding") && ((jSONObject = section.style) == null || !jSONObject.containsKey("padding"))) {
                new JSONObject().put("padding", (Object) "android_style_back_to_origin");
                getContainerView();
                throw null;
            }
        } else {
            JSONObject jSONObject6 = new JSONObject();
            if (section.style.containsKey("padding")) {
                jSONObject6.put("padding", section.style.remove("padding"));
                getContainerView();
                throw null;
            }
        }
        getHostView();
        throw null;
    }

    public BaseSectionView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
