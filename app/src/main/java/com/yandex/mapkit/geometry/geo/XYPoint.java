package com.yandex.mapkit.geometry.geo;

import com.yandex.runtime.bindings.Archive;
import com.yandex.runtime.bindings.Serializable;

/* loaded from: classes5.dex */
public class XYPoint implements Serializable {

    /* renamed from: x */
    private double f40099x;

    /* renamed from: y */
    private double f40100y;

    public XYPoint(double d11, double d12) {
        this.f40099x = d11;
        this.f40100y = d12;
    }

    public double getX() {
        return this.f40099x;
    }

    public double getY() {
        return this.f40100y;
    }

    @Override // com.yandex.runtime.bindings.Serializable
    public void serialize(Archive archive) {
        this.f40099x = archive.add(this.f40099x);
        this.f40100y = archive.add(this.f40100y);
    }

    public XYPoint() {
    }
}
