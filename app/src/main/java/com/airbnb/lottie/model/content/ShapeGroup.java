package com.airbnb.lottie.model.content;

import com.airbnb.lottie.C3983i;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.Arrays;
import java.util.List;
import p486p6.C20069d;
import p486p6.InterfaceC20068c;

/* loaded from: classes3.dex */
public class ShapeGroup implements ContentModel {
    private final boolean hidden;
    private final List<ContentModel> items;
    private final String name;

    public ShapeGroup(String str, List<ContentModel> list, boolean z11) {
        this.name = str;
        this.items = list;
        this.hidden = z11;
    }

    public List<ContentModel> getItems() {
        return this.items;
    }

    public String getName() {
        return this.name;
    }

    public boolean isHidden() {
        return this.hidden;
    }

    @Override // com.airbnb.lottie.model.content.ContentModel
    public InterfaceC20068c toContent(LottieDrawable lottieDrawable, C3983i c3983i, BaseLayer baseLayer) {
        return new C20069d(lottieDrawable, baseLayer, this, c3983i);
    }

    public String toString() {
        return "ShapeGroup{name='" + this.name + "' Shapes: " + Arrays.toString(this.items.toArray()) + '}';
    }
}
