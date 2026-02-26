package com.google.android.gms.common.moduleinstall;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import e00.AbstractC14106a;
import h00.C14986b;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class ModuleInstallIntentResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ModuleInstallIntentResponse> CREATOR = new C14986b();

    /* renamed from: a */
    public final PendingIntent f28293a;

    public ModuleInstallIntentResponse(PendingIntent pendingIntent) {
        this.f28293a = pendingIntent;
    }

    /* renamed from: i */
    public PendingIntent m34163i() {
        return this.f28293a;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m34163i(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
