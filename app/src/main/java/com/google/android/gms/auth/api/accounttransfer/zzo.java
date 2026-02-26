package com.google.android.gms.auth.api.accounttransfer;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import com.google.android.gms.internal.auth.zzbz;
import com.p125uc.webview.export.extension.UCCore;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import p594rz.C21319a;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zzo extends zzbz {
    public static final Parcelable.Creator<zzo> CREATOR = new C21319a();

    /* renamed from: f */
    public static final HashMap f27891f;

    /* renamed from: a */
    public final Set f27892a;

    /* renamed from: b */
    public final int f27893b;

    /* renamed from: c */
    public ArrayList f27894c;

    /* renamed from: d */
    public int f27895d;

    /* renamed from: e */
    public zzs f27896e;

    static {
        HashMap map = new HashMap();
        f27891f = map;
        map.put("authenticatorData", FastJsonResponse.Field.m34181t("authenticatorData", 2, zzu.class));
        map.put(UCCore.EVENT_PROGRESS, FastJsonResponse.Field.m34180k(UCCore.EVENT_PROGRESS, 4, zzs.class));
    }

    public zzo() {
        this.f27892a = new HashSet(1);
        this.f27893b = 1;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: a */
    public final /* synthetic */ Map mo33841a() {
        return f27891f;
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: b */
    public final Object mo33842b(FastJsonResponse.Field field) {
        int iM34184Y0 = field.m34184Y0();
        if (iM34184Y0 == 1) {
            return Integer.valueOf(this.f27893b);
        }
        if (iM34184Y0 == 2) {
            return this.f27894c;
        }
        if (iM34184Y0 == 4) {
            return this.f27896e;
        }
        throw new IllegalStateException("Unknown SafeParcelable id=" + field.m34184Y0());
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse
    /* renamed from: d */
    public final boolean mo33843d(FastJsonResponse.Field field) {
        return this.f27892a.contains(Integer.valueOf(field.m34184Y0()));
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        Set set = this.f27892a;
        if (set.contains(1)) {
            AbstractC14106a.m49844m(parcel, 1, this.f27893b);
        }
        if (set.contains(2)) {
            AbstractC14106a.m49857z(parcel, 2, this.f27894c, true);
        }
        if (set.contains(3)) {
            AbstractC14106a.m49844m(parcel, 3, this.f27895d);
        }
        if (set.contains(4)) {
            AbstractC14106a.m49851t(parcel, 4, this.f27896e, i11, true);
        }
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zzo(Set set, int i11, ArrayList arrayList, int i12, zzs zzsVar) {
        this.f27892a = set;
        this.f27893b = i11;
        this.f27894c = arrayList;
        this.f27895d = i12;
        this.f27896e = zzsVar;
    }
}
