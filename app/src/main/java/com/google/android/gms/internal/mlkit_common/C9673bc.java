package com.google.android.gms.internal.mlkit_common;

import com.google.mlkit.common.sdkinternal.ModelType;

/* renamed from: com.google.android.gms.internal.mlkit_common.bc */
/* loaded from: classes5.dex */
public final class C9673bc extends AbstractC9865oc {

    /* renamed from: a */
    public zzkb f29582a;

    /* renamed from: b */
    public String f29583b;

    /* renamed from: c */
    public boolean f29584c;

    /* renamed from: d */
    public boolean f29585d;

    /* renamed from: e */
    public ModelType f29586e;

    /* renamed from: f */
    public zzkh f29587f;

    /* renamed from: g */
    public int f29588g;

    /* renamed from: h */
    public byte f29589h;

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9865oc
    /* renamed from: a */
    public final AbstractC9865oc mo36285a(zzkh zzkhVar) {
        if (zzkhVar == null) {
            throw new NullPointerException("Null downloadStatus");
        }
        this.f29587f = zzkhVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9865oc
    /* renamed from: b */
    public final AbstractC9865oc mo36286b(zzkb zzkbVar) {
        if (zzkbVar == null) {
            throw new NullPointerException("Null errorCode");
        }
        this.f29582a = zzkbVar;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9865oc
    /* renamed from: c */
    public final AbstractC9865oc mo36287c(int i11) {
        this.f29588g = i11;
        this.f29589h = (byte) (this.f29589h | 4);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9865oc
    /* renamed from: d */
    public final AbstractC9865oc mo36288d(ModelType modelType) {
        if (modelType == null) {
            throw new NullPointerException("Null modelType");
        }
        this.f29586e = modelType;
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9865oc
    /* renamed from: e */
    public final AbstractC9865oc mo36289e(boolean z11) {
        this.f29585d = z11;
        this.f29589h = (byte) (this.f29589h | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9865oc
    /* renamed from: f */
    public final AbstractC9865oc mo36290f(boolean z11) {
        this.f29584c = z11;
        this.f29589h = (byte) (this.f29589h | 1);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_common.AbstractC9865oc
    /* renamed from: g */
    public final AbstractC9879pc mo36291g() {
        zzkb zzkbVar;
        String str;
        ModelType modelType;
        zzkh zzkhVar;
        if (this.f29589h == 7 && (zzkbVar = this.f29582a) != null && (str = this.f29583b) != null && (modelType = this.f29586e) != null && (zzkhVar = this.f29587f) != null) {
            return new C9703dc(zzkbVar, str, this.f29584c, this.f29585d, modelType, zzkhVar, this.f29588g, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f29582a == null) {
            sb2.append(" errorCode");
        }
        if (this.f29583b == null) {
            sb2.append(" tfliteSchemaVersion");
        }
        if ((this.f29589h & 1) == 0) {
            sb2.append(" shouldLogRoughDownloadTime");
        }
        if ((this.f29589h & 2) == 0) {
            sb2.append(" shouldLogExactDownloadTime");
        }
        if (this.f29586e == null) {
            sb2.append(" modelType");
        }
        if (this.f29587f == null) {
            sb2.append(" downloadStatus");
        }
        if ((this.f29589h & 4) == 0) {
            sb2.append(" failureStatusCode");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    /* renamed from: h */
    public final AbstractC9865oc m36292h(String str) {
        this.f29583b = "NA";
        return this;
    }
}
