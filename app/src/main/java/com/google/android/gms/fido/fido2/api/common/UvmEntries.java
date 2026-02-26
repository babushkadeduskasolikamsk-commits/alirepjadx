package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.HashSet;
import java.util.List;
import s00.C21356q;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class UvmEntries extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<UvmEntries> CREATOR = new C21356q();

    /* renamed from: a */
    public final List f28494a;

    public UvmEntries(List list) {
        this.f28494a = list;
    }

    public boolean equals(Object obj) {
        List list;
        if (!(obj instanceof UvmEntries)) {
            return false;
        }
        UvmEntries uvmEntries = (UvmEntries) obj;
        List list2 = this.f28494a;
        if (list2 == null && uvmEntries.f28494a == null) {
            return true;
        }
        return list2 != null && (list = uvmEntries.f28494a) != null && list2.containsAll(list) && uvmEntries.f28494a.containsAll(this.f28494a);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(new HashSet(this.f28494a));
    }

    /* renamed from: i */
    public List m34295i() {
        return this.f28494a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, m34295i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
