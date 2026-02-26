package com.alibaba.aliexpress.tile.bricks.core.widget.floorv2;

import android.content.Context;
import android.support.v4.media.AbstractC0272a;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.alibaba.aliexpress.tile.bricks.core.event.EventHandler;
import com.alibaba.aliexpress.tile.bricks.core.pojo.Area;
import com.alibaba.aliexpress.tile.bricks.core.pojo.FloorV2;
import com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView;
import com.alibaba.fastjson.JSONObject;
import java.util.ArrayList;
import java.util.Map;
import p243g8.AbstractC14776c;
import p261h8.AbstractC15057b;

/* loaded from: classes4.dex */
public abstract class BaseFloorV2View extends BaseAreaView<FloorV2> {

    @Nullable
    protected AbstractC15057b.a bindCallBack;

    @NonNull
    protected View mContainerView;

    public BaseFloorV2View(Context context) {
        super(context);
    }

    private AbstractC15057b.a getBindFieldCallBack() {
        createBindFieldCallBack();
        return null;
    }

    public AbstractC15057b.a createBindFieldCallBack() {
        return null;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    @NonNull
    public View getContainerView() {
        return this.mContainerView;
    }

    @EventHandler
    public void handleJump(Object[] objArr) {
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void init() {
        this.mContainerView = onInflateView((LayoutInflater) getContext().getSystemService("layout_inflater"));
    }

    public abstract View onInflateView(LayoutInflater layoutInflater);

    public void setFieldViewIndex(View view, int i11) {
        view.setTag(AbstractC14776c.f43688g, Integer.valueOf(i11));
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void setLayoutAttributeInContainer() {
        if (this.mIsAddContainerView || checkHostViewValid(this.mArea) || getContainerView() == null) {
            return;
        }
        getContainerView().setTag(AbstractC14776c.f43690i, this.mLayoutAttributes);
        getContainerView().setTag(AbstractC14776c.f43689h, this);
    }

    public BaseFloorV2View(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void bindDataItSelf(FloorV2 floorV2) {
        AbstractC0272a.m854a(this.serviceManager.mo52606a(AbstractC15057b.class));
        getBindFieldCallBack();
        throw null;
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void preBind(FloorV2 floorV2, int i11, int i12, boolean z11) {
        super.preBind((Area) floorV2, i11, i12, z11);
    }

    @Override // com.alibaba.aliexpress.tile.bricks.core.widget.BaseAreaView
    public void renderStyle(FloorV2 floorV2) {
        JSONObject jSONObject = floorV2.style;
        if (jSONObject != null && jSONObject.get("background-image") == null && checkHasBackgroundView()) {
            getChildAt(0).setVisibility(8);
        }
        ArrayList<String> arrayList = new ArrayList();
        T t11 = this.oldArea;
        if (t11 != 0 && ((FloorV2) t11).style != null) {
            for (Map.Entry<String, Object> entry : ((FloorV2) t11).style.entrySet()) {
                JSONObject jSONObject2 = floorV2.style;
                if (jSONObject2 != null && !jSONObject2.containsKey(entry.getKey())) {
                    arrayList.add(entry.getKey());
                }
            }
        }
        for (String str : arrayList) {
            JSONObject jSONObject3 = floorV2.style;
            if (jSONObject3 != null) {
                jSONObject3.put(str, (Object) "android_style_back_to_origin");
            }
        }
        AbstractC0272a.m854a(this.serviceManager.mo52606a(AbstractC15057b.class));
        getHostView();
        throw null;
    }

    public BaseFloorV2View(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
