package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.SparseArray;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.server.response.FastJsonResponse;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.HashMap;
import k00.C17627b;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class StringToIntConverter extends AbstractSafeParcelable implements FastJsonResponse.InterfaceC8932a {

    @NonNull
    public static final Parcelable.Creator<StringToIntConverter> CREATOR = new C17627b();

    /* renamed from: a */
    public final int f28312a;

    /* renamed from: b */
    public final HashMap f28313b;

    /* renamed from: c */
    public final SparseArray f28314c;

    @KeepForSdk
    public StringToIntConverter() {
        this.f28312a = 1;
        this.f28313b = new HashMap();
        this.f28314c = new SparseArray();
    }

    @Override // com.google.android.gms.common.server.response.FastJsonResponse.InterfaceC8932a
    /* renamed from: b */
    public final /* bridge */ /* synthetic */ Object mo34169b(Object obj) {
        String str = (String) this.f28314c.get(((Integer) obj).intValue());
        return (str == null && this.f28313b.containsKey("gms_unknown")) ? "gms_unknown" : str;
    }

    /* renamed from: i */
    public StringToIntConverter m34170i(String str, int i11) {
        this.f28313b.put(str, Integer.valueOf(i11));
        this.f28314c.put(i11, str);
        return this;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28312a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        ArrayList arrayList = new ArrayList();
        HashMap map = this.f28313b;
        for (String str : map.keySet()) {
            arrayList.add(new zac(str, ((Integer) map.get(str)).intValue()));
        }
        AbstractC14106a.m49857z(parcel, 2, arrayList, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    public StringToIntConverter(int i11, ArrayList arrayList) {
        this.f28312a = i11;
        this.f28313b = new HashMap();
        this.f28314c = new SparseArray();
        int size = arrayList.size();
        for (int i12 = 0; i12 < size; i12++) {
            zac zacVar = (zac) arrayList.get(i12);
            m34170i(zacVar.f28318b, zacVar.f28319c);
        }
    }
}
