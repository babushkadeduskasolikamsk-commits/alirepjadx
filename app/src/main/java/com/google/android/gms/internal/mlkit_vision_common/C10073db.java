package com.google.android.gms.internal.mlkit_vision_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.db */
/* loaded from: classes5.dex */
public final class C10073db extends AbstractC10125hb {

    /* renamed from: a */
    public final String f30523a;

    /* renamed from: b */
    public final boolean f30524b;

    /* renamed from: c */
    public final int f30525c;

    public /* synthetic */ C10073db(String str, boolean z11, int i11, AbstractC10046bb abstractC10046bb) {
        this.f30523a = str;
        this.f30524b = z11;
        this.f30525c = i11;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.AbstractC10125hb
    /* renamed from: a */
    public final int mo36522a() {
        return this.f30525c;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.AbstractC10125hb
    /* renamed from: b */
    public final String mo36523b() {
        return this.f30523a;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.AbstractC10125hb
    /* renamed from: c */
    public final boolean mo36524c() {
        return this.f30524b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC10125hb) {
            AbstractC10125hb abstractC10125hb = (AbstractC10125hb) obj;
            if (this.f30523a.equals(abstractC10125hb.mo36523b()) && this.f30524b == abstractC10125hb.mo36524c() && this.f30525c == abstractC10125hb.mo36522a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f30523a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f30524b ? 1237 : 1231)) * 1000003) ^ this.f30525c;
    }

    public final String toString() {
        return "MLKitLoggingOptions{libraryName=" + this.f30523a + ", enableFirelog=" + this.f30524b + ", firelogEventType=" + this.f30525c + "}";
    }
}
