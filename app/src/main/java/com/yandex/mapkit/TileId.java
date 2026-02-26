package com.yandex.mapkit;

import com.yandex.runtime.bindings.Archive;
import com.yandex.runtime.bindings.Serializable;

/* loaded from: classes5.dex */
public class TileId implements Serializable {

    /* renamed from: x */
    private int f40096x;

    /* renamed from: y */
    private int f40097y;

    /* renamed from: z */
    private int f40098z;

    public TileId(int i11, int i12, int i13) {
        this.f40096x = i11;
        this.f40097y = i12;
        this.f40098z = i13;
    }

    public int getX() {
        return this.f40096x;
    }

    public int getY() {
        return this.f40097y;
    }

    public int getZ() {
        return this.f40098z;
    }

    @Override // com.yandex.runtime.bindings.Serializable
    public void serialize(Archive archive) {
        this.f40096x = archive.add(this.f40096x);
        this.f40097y = archive.add(this.f40097y);
        this.f40098z = archive.add(this.f40098z);
    }

    public TileId() {
    }
}
