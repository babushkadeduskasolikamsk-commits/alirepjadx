package com.yandex.mapkit.map;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.yandex.runtime.bindings.Archive;
import com.yandex.runtime.bindings.Serializable;

/* loaded from: classes5.dex */
public final class TextStyle implements Serializable {
    private Integer color;
    private float offset;
    private boolean offsetFromIcon;
    private Integer outlineColor;
    private float outlineWidth;
    private Placement placement;
    private float size;
    private boolean textOptional;

    public enum Placement {
        CENTER,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        TOP_LEFT,
        TOP_RIGHT,
        BOTTOM_LEFT,
        BOTTOM_RIGHT
    }

    public TextStyle(float f11, @Nullable Integer num, float f12, @Nullable Integer num2, @NonNull Placement placement, float f13, boolean z11, boolean z12) {
        this.size = 8.0f;
        this.outlineWidth = 1.0f;
        this.placement = Placement.CENTER;
        this.offset = 0.0f;
        this.offsetFromIcon = true;
        this.textOptional = false;
        if (placement == null) {
            throw new IllegalArgumentException("Required field \"placement\" cannot be null");
        }
        this.size = f11;
        this.color = num;
        this.outlineWidth = f12;
        this.outlineColor = num2;
        this.placement = placement;
        this.offset = f13;
        this.offsetFromIcon = z11;
        this.textOptional = z12;
    }

    @Nullable
    public Integer getColor() {
        return this.color;
    }

    public float getOffset() {
        return this.offset;
    }

    public boolean getOffsetFromIcon() {
        return this.offsetFromIcon;
    }

    @Nullable
    public Integer getOutlineColor() {
        return this.outlineColor;
    }

    public float getOutlineWidth() {
        return this.outlineWidth;
    }

    @NonNull
    public Placement getPlacement() {
        return this.placement;
    }

    public float getSize() {
        return this.size;
    }

    public boolean getTextOptional() {
        return this.textOptional;
    }

    @Override // com.yandex.runtime.bindings.Serializable
    public void serialize(Archive archive) {
        this.size = archive.add(this.size);
        this.color = archive.add(this.color, true);
        this.outlineWidth = archive.add(this.outlineWidth);
        this.outlineColor = archive.add(this.outlineColor, true);
        this.placement = (Placement) archive.add((Archive) this.placement, false, (Class<Archive>) Placement.class);
        this.offset = archive.add(this.offset);
        this.offsetFromIcon = archive.add(this.offsetFromIcon);
        this.textOptional = archive.add(this.textOptional);
    }

    public TextStyle setColor(@Nullable Integer num) {
        this.color = num;
        return this;
    }

    public TextStyle setOffset(float f11) {
        this.offset = f11;
        return this;
    }

    public TextStyle setOffsetFromIcon(boolean z11) {
        this.offsetFromIcon = z11;
        return this;
    }

    public TextStyle setOutlineColor(@Nullable Integer num) {
        this.outlineColor = num;
        return this;
    }

    public TextStyle setOutlineWidth(float f11) {
        this.outlineWidth = f11;
        return this;
    }

    public TextStyle setPlacement(@NonNull Placement placement) {
        if (placement == null) {
            throw new IllegalArgumentException("Required field \"placement\" cannot be null");
        }
        this.placement = placement;
        return this;
    }

    public TextStyle setSize(float f11) {
        this.size = f11;
        return this;
    }

    public TextStyle setTextOptional(boolean z11) {
        this.textOptional = z11;
        return this;
    }

    public TextStyle() {
        this.size = 8.0f;
        this.outlineWidth = 1.0f;
        this.placement = Placement.CENTER;
        this.offset = 0.0f;
        this.offsetFromIcon = true;
        this.textOptional = false;
    }
}
