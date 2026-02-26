package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class ComplianceOptions extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ComplianceOptions> CREATOR;

    /* renamed from: e */
    public static final ComplianceOptions f28120e;

    /* renamed from: a */
    public final int f28121a;

    /* renamed from: b */
    public final int f28122b;

    /* renamed from: c */
    public final int f28123c;

    /* renamed from: d */
    public final boolean f28124d;

    /* renamed from: com.google.android.gms.common.api.ComplianceOptions$a */
    public static final class C8906a {

        /* renamed from: a */
        public int f28125a = -1;

        /* renamed from: b */
        public int f28126b = -1;

        /* renamed from: c */
        public int f28127c = 0;

        /* renamed from: d */
        public boolean f28128d = true;

        /* renamed from: a */
        public ComplianceOptions m33999a() {
            return new ComplianceOptions(this.f28125a, this.f28126b, this.f28127c, this.f28128d);
        }

        /* renamed from: b */
        public C8906a m34000b(int i11) {
            this.f28125a = i11;
            return this;
        }

        /* renamed from: c */
        public C8906a m34001c(int i11) {
            this.f28126b = i11;
            return this;
        }

        /* renamed from: d */
        public C8906a m34002d(boolean z11) {
            this.f28128d = z11;
            return this;
        }

        /* renamed from: e */
        public C8906a m34003e(int i11) {
            this.f28127c = i11;
            return this;
        }
    }

    static {
        C8906a c8906aM33998i = m33998i();
        c8906aM33998i.m34000b(-1);
        c8906aM33998i.m34001c(-1);
        c8906aM33998i.m34003e(0);
        c8906aM33998i.m34002d(true);
        f28120e = c8906aM33998i.m33999a();
        CREATOR = new C8920l();
    }

    public ComplianceOptions(int i11, int i12, int i13, boolean z11) {
        this.f28121a = i11;
        this.f28122b = i12;
        this.f28123c = i13;
        this.f28124d = z11;
    }

    /* renamed from: i */
    public static C8906a m33998i() {
        return new C8906a();
    }

    public final boolean equals(Object obj) {
        if (!(obj instanceof ComplianceOptions)) {
            return false;
        }
        ComplianceOptions complianceOptions = (ComplianceOptions) obj;
        return this.f28121a == complianceOptions.f28121a && this.f28122b == complianceOptions.f28122b && this.f28123c == complianceOptions.f28123c && this.f28124d == complianceOptions.f28124d;
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f28121a), Integer.valueOf(this.f28122b), Integer.valueOf(this.f28123c), Boolean.valueOf(this.f28124d));
    }

    public final String toString() {
        int i11 = this.f28121a;
        int length = String.valueOf(i11).length();
        int i12 = this.f28122b;
        int length2 = String.valueOf(i12).length();
        int i13 = this.f28123c;
        int length3 = String.valueOf(i13).length();
        boolean z11 = this.f28124d;
        StringBuilder sb2 = new StringBuilder(length + 55 + length2 + 19 + length3 + 13 + String.valueOf(z11).length() + 1);
        sb2.append("ComplianceOptions{callerProductId=");
        sb2.append(i11);
        sb2.append(", dataOwnerProductId=");
        sb2.append(i12);
        sb2.append(", processingReason=");
        sb2.append(i13);
        sb2.append(", isUserData=");
        sb2.append(z11);
        sb2.append("}");
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28121a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49844m(parcel, 2, this.f28122b);
        AbstractC14106a.m49844m(parcel, 3, this.f28123c);
        AbstractC14106a.m49834c(parcel, 4, this.f28124d);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
