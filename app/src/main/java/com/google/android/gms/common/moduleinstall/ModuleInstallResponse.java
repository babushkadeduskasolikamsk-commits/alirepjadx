package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import h00.C14987c;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class ModuleInstallResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallResponse> CREATOR = new C14987c();

    /* renamed from: a */
    public final int f28294a;

    /* renamed from: b */
    public final boolean f28295b;

    public ModuleInstallResponse(int i11, boolean z11) {
        this.f28294a = i11;
        this.f28295b = z11;
    }

    /* renamed from: i */
    public int m34164i() {
        return this.f28294a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m34164i());
        AbstractC14106a.m49834c(parcel, 2, this.f28295b);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
