package com.google.android.gms.common.moduleinstall;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import h00.C14985a;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class ModuleAvailabilityResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleAvailabilityResponse> CREATOR = new C14985a();

    /* renamed from: a */
    public final boolean f28291a;

    /* renamed from: b */
    public final int f28292b;

    @Retention(RetentionPolicy.CLASS)
    public @interface AvailabilityStatus {
    }

    public ModuleAvailabilityResponse(boolean z11, int i11) {
        this.f28291a = z11;
        this.f28292b = i11;
    }

    /* renamed from: i */
    public boolean m34161i() {
        return this.f28291a;
    }

    /* renamed from: k */
    public int m34162k() {
        return this.f28292b;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49834c(parcel, 1, m34161i());
        AbstractC14106a.m49844m(parcel, 2, m34162k());
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
