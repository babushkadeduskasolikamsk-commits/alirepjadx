package com.google.android.gms.location;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import c10.AbstractC3536e0;
import c10.C3550l0;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.internal.location.AbstractC9169e0;
import com.google.android.gms.internal.location.zzd;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import kotlin.jvm.internal.LongCompanionObject;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class LastLocationRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<LastLocationRequest> CREATOR = new C3550l0();

    /* renamed from: a */
    public final long f31298a;

    /* renamed from: b */
    public final int f31299b;

    /* renamed from: c */
    public final boolean f31300c;

    /* renamed from: d */
    public final String f31301d;

    /* renamed from: e */
    public final zzd f31302e;

    public LastLocationRequest(long j11, int i11, boolean z11, String str, zzd zzdVar) {
        this.f31298a = j11;
        this.f31299b = i11;
        this.f31300c = z11;
        this.f31301d = str;
        this.f31302e = zzdVar;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof LastLocationRequest)) {
            return false;
        }
        LastLocationRequest lastLocationRequest = (LastLocationRequest) obj;
        return this.f31298a == lastLocationRequest.f31298a && this.f31299b == lastLocationRequest.f31299b && this.f31300c == lastLocationRequest.f31300c && AbstractC13904k.m49313a(this.f31301d, lastLocationRequest.f31301d) && AbstractC13904k.m49313a(this.f31302e, lastLocationRequest.f31302e);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Long.valueOf(this.f31298a), Integer.valueOf(this.f31299b), Boolean.valueOf(this.f31300c));
    }

    /* renamed from: i */
    public int m36625i() {
        return this.f31299b;
    }

    /* renamed from: k */
    public long m36626k() {
        return this.f31298a;
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("LastLocationRequest[");
        if (this.f31298a != LongCompanionObject.MAX_VALUE) {
            sb2.append("maxAge=");
            AbstractC9169e0.m34668b(this.f31298a, sb2);
        }
        if (this.f31299b != 0) {
            sb2.append(AVFSCacheConstants.COMMA_SEP);
            sb2.append(AbstractC3536e0.m15513b(this.f31299b));
        }
        if (this.f31300c) {
            sb2.append(", bypass");
        }
        if (this.f31301d != null) {
            sb2.append(", moduleId=");
            sb2.append(this.f31301d);
        }
        if (this.f31302e != null) {
            sb2.append(", impersonation=");
            sb2.append(this.f31302e);
        }
        sb2.append(']');
        return sb2.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49848q(parcel, 1, m36626k());
        AbstractC14106a.m49844m(parcel, 2, m36625i());
        AbstractC14106a.m49834c(parcel, 3, this.f31300c);
        AbstractC14106a.m49853v(parcel, 4, this.f31301d, false);
        AbstractC14106a.m49851t(parcel, 5, this.f31302e, i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
