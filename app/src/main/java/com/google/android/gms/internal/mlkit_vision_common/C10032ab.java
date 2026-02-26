package com.google.android.gms.internal.mlkit_vision_common;

/* renamed from: com.google.android.gms.internal.mlkit_vision_common.ab */
/* loaded from: classes5.dex */
public final class C10032ab extends AbstractC10112gb {

    /* renamed from: a */
    public String f30436a;

    /* renamed from: b */
    public boolean f30437b;

    /* renamed from: c */
    public int f30438c;

    /* renamed from: d */
    public byte f30439d;

    @Override // com.google.android.gms.internal.mlkit_vision_common.AbstractC10112gb
    /* renamed from: a */
    public final AbstractC10112gb mo36479a(boolean z11) {
        this.f30437b = true;
        this.f30439d = (byte) (1 | this.f30439d);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.AbstractC10112gb
    /* renamed from: b */
    public final AbstractC10112gb mo36480b(int i11) {
        this.f30438c = 1;
        this.f30439d = (byte) (this.f30439d | 2);
        return this;
    }

    @Override // com.google.android.gms.internal.mlkit_vision_common.AbstractC10112gb
    /* renamed from: c */
    public final AbstractC10125hb mo36481c() {
        String str;
        if (this.f30439d == 3 && (str = this.f30436a) != null) {
            return new C10073db(str, this.f30437b, this.f30438c, null);
        }
        StringBuilder sb2 = new StringBuilder();
        if (this.f30436a == null) {
            sb2.append(" libraryName");
        }
        if ((this.f30439d & 1) == 0) {
            sb2.append(" enableFirelog");
        }
        if ((this.f30439d & 2) == 0) {
            sb2.append(" firelogEventType");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb2.toString()));
    }

    /* renamed from: d */
    public final AbstractC10112gb m36482d(String str) {
        this.f30436a = "vision-common";
        return this;
    }
}
