package com.google.android.play.core.appupdate;

import com.google.android.play.core.appupdate.AbstractC11129d;

/* renamed from: com.google.android.play.core.appupdate.x */
/* loaded from: classes5.dex */
public final class C11149x extends AbstractC11129d.a {

    /* renamed from: a */
    public int f34819a;

    /* renamed from: b */
    public boolean f34820b;

    /* renamed from: c */
    public byte f34821c;

    @Override // com.google.android.play.core.appupdate.AbstractC11129d.a
    /* renamed from: a */
    public final AbstractC11129d mo40398a() {
        if (this.f34821c == 3) {
            return new C11151z(this.f34819a, this.f34820b, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if ((this.f34821c & 1) == 0) {
            sb2.append(" appUpdateType");
        }
        if ((this.f34821c & 2) == 0) {
            sb2.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    @Override // com.google.android.play.core.appupdate.AbstractC11129d.a
    /* renamed from: b */
    public final AbstractC11129d.a mo40399b(boolean z11) {
        this.f34820b = z11;
        this.f34821c = (byte) (this.f34821c | 2);
        return this;
    }

    /* renamed from: c */
    public final AbstractC11129d.a m40420c(int i11) {
        this.f34819a = i11;
        this.f34821c = (byte) (this.f34821c | 1);
        return this;
    }
}
