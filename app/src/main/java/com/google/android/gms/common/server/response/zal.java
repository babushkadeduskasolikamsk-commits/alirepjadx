package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.Map;
import l00.C18826b;

@ShowFirstParty
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class zal extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zal> CREATOR = new C18826b();

    /* renamed from: a */
    public final int f28338a;

    /* renamed from: b */
    public final String f28339b;

    /* renamed from: c */
    public final ArrayList f28340c;

    public zal(int i11, String str, ArrayList arrayList) {
        this.f28338a = i11;
        this.f28339b = str;
        this.f28340c = arrayList;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28338a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49853v(parcel, 2, this.f28339b, false);
        AbstractC14106a.m49857z(parcel, 3, this.f28340c, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public zal(String str, Map map) {
        ArrayList arrayList;
        this.f28338a = 1;
        this.f28339b = str;
        if (map == null) {
            arrayList = null;
        } else {
            arrayList = new ArrayList();
            for (String str2 : map.keySet()) {
                arrayList.add(new zam(str2, (FastJsonResponse.Field) map.get(str2)));
            }
        }
        this.f28340c = arrayList;
    }
}
