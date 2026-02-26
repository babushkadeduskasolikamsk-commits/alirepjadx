package com.google.android.gms.common.moduleinstall.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.moduleinstall.internal.ApiFeatureRequest;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import i00.C15236b;
import java.util.Comparator;
import java.util.List;

@KeepForSdk
@SafeParcelable.Class
/* loaded from: classes5.dex */
public class ApiFeatureRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ApiFeatureRequest> CREATOR = new C15236b();

    /* renamed from: e */
    public static final Comparator f28304e = new Comparator() { // from class: i00.a
        @Override // java.util.Comparator
        public final /* synthetic */ int compare(Object obj, Object obj2) {
            Feature feature = (Feature) obj2;
            Feature feature2 = (Feature) obj;
            Parcelable.Creator<ApiFeatureRequest> creator = ApiFeatureRequest.CREATOR;
            return !feature2.getName().equals(feature.getName()) ? feature2.getName().compareTo(feature.getName()) : Long.compare(feature2.m33990i(), feature.m33990i());
        }
    };

    /* renamed from: a */
    public final List f28305a;

    /* renamed from: b */
    public final boolean f28306b;

    /* renamed from: c */
    public final String f28307c;

    /* renamed from: d */
    public final String f28308d;

    public ApiFeatureRequest(List list, boolean z11, String str, String str2) {
        AbstractC13910m.m49335l(list);
        this.f28305a = list;
        this.f28306b = z11;
        this.f28307c = str;
        this.f28308d = str2;
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof ApiFeatureRequest)) {
            return false;
        }
        ApiFeatureRequest apiFeatureRequest = (ApiFeatureRequest) obj;
        return this.f28306b == apiFeatureRequest.f28306b && AbstractC13904k.m49313a(this.f28305a, apiFeatureRequest.f28305a) && AbstractC13904k.m49313a(this.f28307c, apiFeatureRequest.f28307c) && AbstractC13904k.m49313a(this.f28308d, apiFeatureRequest.f28308d);
    }

    public final int hashCode() {
        return AbstractC13904k.m49314b(Boolean.valueOf(this.f28306b), this.f28305a, this.f28307c, this.f28308d);
    }

    /* renamed from: i */
    public List m34168i() {
        return this.f28305a;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49857z(parcel, 1, m34168i(), false);
        AbstractC14106a.m49834c(parcel, 2, this.f28306b);
        AbstractC14106a.m49853v(parcel, 3, this.f28307c, false);
        AbstractC14106a.m49853v(parcel, 4, this.f28308d, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
