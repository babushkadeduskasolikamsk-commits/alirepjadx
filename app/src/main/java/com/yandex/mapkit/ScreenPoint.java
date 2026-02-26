package com.yandex.mapkit;

import com.yandex.runtime.bindings.Archive;
import com.yandex.runtime.bindings.Serializable;

/* loaded from: classes5.dex */
public class ScreenPoint implements Serializable {

    /* renamed from: x */
    private float f40094x;

    /* renamed from: y */
    private float f40095y;

    public ScreenPoint(float f11, float f12) {
        this.f40094x = f11;
        this.f40095y = f12;
    }

    public float getX() {
        return this.f40094x;
    }

    public float getY() {
        return this.f40095y;
    }

    @Override // com.yandex.runtime.bindings.Serializable
    public void serialize(Archive archive) {
        this.f40094x = archive.add(this.f40094x);
        this.f40095y = archive.add(this.f40095y);
    }

    public ScreenPoint() {
    }
}
