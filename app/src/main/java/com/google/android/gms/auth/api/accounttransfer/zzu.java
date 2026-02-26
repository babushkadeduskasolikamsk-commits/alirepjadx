package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import e00.AbstractC14106a;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p594rz.C21321c;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzu extends zzbz {
    public static final Parcelable.Creator<zzu> CREATOR = new C21321c();

    /* renamed from: g */
    public static final HashMap f27904g;

    /* renamed from: a */
    public final Set f27905a;

    /* renamed from: b */
    public final int f27906b;

    /* renamed from: c */
    public zzw f27907c;

    /* renamed from: d */
    public String f27908d;

    /* renamed from: e */
    public String f27909e;

    /* renamed from: f */
    public String f27910f;

    static {
        HashMap map = new HashMap();
        f27904g = map;
        map.put("authenticatorInfo", FastJsonResponse.Field.m34180k("authenticatorInfo", 2, zzw.class));
        map.put("signature", FastJsonResponse.Field.m34182x0("signature", 3));
        map.put("package", FastJsonResponse.Field.m34182x0("package", 4));
    }

    public zzu() {
        this.f27905a = new HashSet(3);
        this.f27906b = 1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public final /* synthetic */ Map mo33841a() {
        return f27904g;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    public final Object mo33842b(FastJsonResponse.Field field) {
        int iM34184Y0 = field.m34184Y0();
        if (iM34184Y0 == 1) {
            return Integer.valueOf(this.f27906b);
        }
        if (iM34184Y0 == 2) {
            return this.f27907c;
        }
        if (iM34184Y0 == 3) {
            return this.f27908d;
        }
        if (iM34184Y0 == 4) {
            return this.f27909e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.m34184Y0());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: d */
    public final boolean mo33843d(FastJsonResponse.Field field) {
        return this.f27905a.contains(Integer.valueOf(field.m34184Y0()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        Set set = this.f27905a;
        if (set.contains(1)) {
            AbstractC14106a.m49844m(parcel, 1, this.f27906b);
        }
        if (set.contains(2)) {
            AbstractC14106a.m49851t(parcel, 2, this.f27907c, i11, true);
        }
        if (set.contains(3)) {
            AbstractC14106a.m49853v(parcel, 3, this.f27908d, true);
        }
        if (set.contains(4)) {
            AbstractC14106a.m49853v(parcel, 4, this.f27909e, true);
        }
        if (set.contains(5)) {
            AbstractC14106a.m49853v(parcel, 5, this.f27910f, true);
        }
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzu(Set set, int i11, zzw zzwVar, String str, String str2, String str3) {
        this.f27905a = set;
        this.f27906b = i11;
        this.f27907c = zzwVar;
        this.f27908d = str;
        this.f27909e = str2;
        this.f27910f = str3;
    }
}
