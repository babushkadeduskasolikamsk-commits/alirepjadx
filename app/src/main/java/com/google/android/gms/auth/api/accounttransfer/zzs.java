package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.C1377a;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import e00.AbstractC14106a;
import java.util.List;
import java.util.Map;
import p594rz.C21320b;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzs extends zzbz {
    public static final Parcelable.Creator<zzs> CREATOR = new C21320b();

    /* renamed from: g */
    public static final C1377a f27897g;

    /* renamed from: a */
    public final int f27898a;

    /* renamed from: b */
    public List f27899b;

    /* renamed from: c */
    public List f27900c;

    /* renamed from: d */
    public List f27901d;

    /* renamed from: e */
    public List f27902e;

    /* renamed from: f */
    public List f27903f;

    static {
        C1377a c1377a = new C1377a();
        f27897g = c1377a;
        c1377a.put("registered", FastJsonResponse.Field.m34177Q0("registered", 2));
        c1377a.put("in_progress", FastJsonResponse.Field.m34177Q0("in_progress", 3));
        c1377a.put("success", FastJsonResponse.Field.m34177Q0("success", 4));
        c1377a.put("failed", FastJsonResponse.Field.m34177Q0("failed", 5));
        c1377a.put("escrowed", FastJsonResponse.Field.m34177Q0("escrowed", 6));
    }

    public zzs() {
        this.f27898a = 1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public final Map mo33841a() {
        return f27897g;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    public final Object mo33842b(FastJsonResponse.Field field) {
        switch (field.m34184Y0()) {
            case 1:
                return Integer.valueOf(this.f27898a);
            case 2:
                return this.f27899b;
            case 3:
                return this.f27900c;
            case 4:
                return this.f27901d;
            case 5:
                return this.f27902e;
            case 6:
                return this.f27903f;
            default:
                throw new IllegalStateException("Unknown SafeParcelable id=" + field.m34184Y0());
        }
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: d */
    public final boolean mo33843d(FastJsonResponse.Field field) {
        return true;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, this.f27898a);
        AbstractC14106a.m49855x(parcel, 2, this.f27899b, false);
        AbstractC14106a.m49855x(parcel, 3, this.f27900c, false);
        AbstractC14106a.m49855x(parcel, 4, this.f27901d, false);
        AbstractC14106a.m49855x(parcel, 5, this.f27902e, false);
        AbstractC14106a.m49855x(parcel, 6, this.f27903f, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzs(int i11, List list, List list2, List list3, List list4, List list5) {
        this.f27898a = i11;
        this.f27899b = list;
        this.f27900c = list2;
        this.f27901d = list3;
        this.f27902e = list4;
        this.f27903f = list5;
    }
}
