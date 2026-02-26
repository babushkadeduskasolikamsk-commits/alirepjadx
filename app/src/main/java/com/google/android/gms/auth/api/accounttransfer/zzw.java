package com.google.android.gms.auth.api.accounttransfer;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.collection.C1379b;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import e00.AbstractC14106a;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
import p594rz.C21322d;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzw extends zzbz {
    public static final Parcelable.Creator<zzw> CREATOR = new C21322d();

    /* renamed from: h */
    public static final HashMap f27911h;

    /* renamed from: a */
    public final Set f27912a;

    /* renamed from: b */
    public final int f27913b;

    /* renamed from: c */
    public String f27914c;

    /* renamed from: d */
    public int f27915d;

    /* renamed from: e */
    public byte[] f27916e;

    /* renamed from: f */
    public PendingIntent f27917f;

    /* renamed from: g */
    public DeviceMetaData f27918g;

    static {
        HashMap map = new HashMap();
        f27911h = map;
        map.put("accountType", FastJsonResponse.Field.m34182x0("accountType", 2));
        map.put("status", FastJsonResponse.Field.m34178d0("status", 3));
        map.put("transferBytes", FastJsonResponse.Field.m34179i("transferBytes", 4));
    }

    public zzw() {
        this.f27912a = new C1379b(3);
        this.f27913b = 1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public final /* synthetic */ Map mo33841a() {
        return f27911h;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    public final Object mo33842b(FastJsonResponse.Field field) {
        int iM34184Y0 = field.m34184Y0();
        if (iM34184Y0 == 1) {
            return Integer.valueOf(this.f27913b);
        }
        if (iM34184Y0 == 2) {
            return this.f27914c;
        }
        if (iM34184Y0 == 3) {
            return Integer.valueOf(this.f27915d);
        }
        if (iM34184Y0 == 4) {
            return this.f27916e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.m34184Y0());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: d */
    public final boolean mo33843d(FastJsonResponse.Field field) {
        return this.f27912a.contains(Integer.valueOf(field.m34184Y0()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        Set set = this.f27912a;
        if (set.contains(1)) {
            AbstractC14106a.m49844m(parcel, 1, this.f27913b);
        }
        if (set.contains(2)) {
            AbstractC14106a.m49853v(parcel, 2, this.f27914c, true);
        }
        if (set.contains(3)) {
            AbstractC14106a.m49844m(parcel, 3, this.f27915d);
        }
        if (set.contains(4)) {
            AbstractC14106a.m49837f(parcel, 4, this.f27916e, true);
        }
        if (set.contains(5)) {
            AbstractC14106a.m49851t(parcel, 5, this.f27917f, i11, true);
        }
        if (set.contains(6)) {
            AbstractC14106a.m49851t(parcel, 6, this.f27918g, i11, true);
        }
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzw(Set set, int i11, String str, int i12, byte[] bArr, PendingIntent pendingIntent, DeviceMetaData deviceMetaData) {
        this.f27912a = set;
        this.f27913b = i11;
        this.f27914c = str;
        this.f27915d = i12;
        this.f27916e = bArr;
        this.f27917f = pendingIntent;
        this.f27918g = deviceMetaData;
    }
}
