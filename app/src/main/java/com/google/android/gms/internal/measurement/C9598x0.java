package com.google.android.gms.internal.measurement;

/* renamed from: com.google.android.gms.internal.measurement.x0 */
/* loaded from: classes.dex */
public final class C9598x0 extends AbstractC9280e1 {

    /* renamed from: b */
    public final String f29374b;

    /* renamed from: c */
    public final int f29375c;

    /* renamed from: d */
    public final int f29376d;

    public /* synthetic */ C9598x0(String str, boolean z11, int i11, InterfaceC9550u0 interfaceC9550u0, InterfaceC9566v0 interfaceC9566v0, int i12, byte[] bArr) {
        this.f29374b = str;
        this.f29375c = i11;
        this.f29376d = i12;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9280e1
    /* renamed from: a */
    public final String mo34877a() {
        return this.f29374b;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9280e1
    /* renamed from: b */
    public final boolean mo34878b() {
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9280e1
    /* renamed from: c */
    public final InterfaceC9550u0 mo34879c() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9280e1
    /* renamed from: d */
    public final InterfaceC9566v0 mo34880d() {
        return null;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9280e1
    /* renamed from: e */
    public final int mo34881e() {
        return this.f29375c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC9280e1) {
            AbstractC9280e1 abstractC9280e1 = (AbstractC9280e1) obj;
            if (this.f29374b.equals(abstractC9280e1.mo34877a())) {
                abstractC9280e1.mo34878b();
                int i11 = this.f29375c;
                int iMo34881e = abstractC9280e1.mo34881e();
                if (i11 == 0) {
                    throw null;
                }
                if (i11 == iMo34881e) {
                    abstractC9280e1.mo34879c();
                    abstractC9280e1.mo34880d();
                    int i12 = this.f29376d;
                    int iMo34882f = abstractC9280e1.mo34882f();
                    if (i12 == 0) {
                        throw null;
                    }
                    if (iMo34882f == 1) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    @Override // com.google.android.gms.internal.measurement.AbstractC9280e1
    /* renamed from: f */
    public final int mo34882f() {
        return this.f29376d;
    }

    public final int hashCode() {
        int iHashCode = this.f29374b.hashCode() ^ 1000003;
        int i11 = this.f29375c;
        if (i11 == 0) {
            throw null;
        }
        int i12 = (((iHashCode * 1000003) ^ 1237) * 1000003) ^ i11;
        if (this.f29376d != 0) {
            return (i12 * 583896283) ^ 1;
        }
        throw null;
    }

    public final String toString() {
        int i11 = this.f29375c;
        String str = i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 != 4 ? "null" : "NO_CHECKS" : "SKIP_SECURITY_CHECK" : "SKIP_COMPLIANCE_CHECK" : "ALL_CHECKS";
        String str2 = this.f29376d == 1 ? "READ_AND_WRITE" : "null";
        String str3 = this.f29374b;
        StringBuilder sb2 = new StringBuilder(String.valueOf(str3).length() + 73 + str.length() + 91 + str2.length() + 1);
        sb2.append("FileComplianceOptions{fileOwner=");
        sb2.append(str3);
        sb2.append(", hasDifferentDmaOwner=false, fileChecks=");
        sb2.append(str);
        sb2.append(", dataForwardingNotAllowedResolver=null, multipleProductIdGroupsResolver=null, filePurpose=");
        sb2.append(str2);
        sb2.append("}");
        return sb2.toString();
    }
}
