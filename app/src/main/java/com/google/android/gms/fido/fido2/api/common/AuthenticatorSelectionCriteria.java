package com.google.android.gms.fido.fido2.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.fido.fido2.api.common.Attachment;
import com.google.android.gms.fido.fido2.api.common.ResidentKeyRequirement;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import s00.C21333a0;

@SafeParcelable.Class
@SafeParcelable.Reserved
/* loaded from: classes5.dex */
public class AuthenticatorSelectionCriteria extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<AuthenticatorSelectionCriteria> CREATOR = new C21333a0();

    /* renamed from: a */
    public final Attachment f28429a;

    /* renamed from: b */
    public final Boolean f28430b;

    /* renamed from: c */
    public final zzay f28431c;

    /* renamed from: d */
    public final ResidentKeyRequirement f28432d;

    public AuthenticatorSelectionCriteria(String str, Boolean bool, String str2, String str3) {
        Attachment attachmentFromString;
        ResidentKeyRequirement residentKeyRequirementFromString = null;
        if (str == null) {
            attachmentFromString = null;
        } else {
            try {
                attachmentFromString = Attachment.fromString(str);
            } catch (Attachment.UnsupportedAttachmentException | ResidentKeyRequirement.UnsupportedResidentKeyRequirementException | zzax e11) {
                throw new IllegalArgumentException(e11);
            }
        }
        this.f28429a = attachmentFromString;
        this.f28430b = bool;
        this.f28431c = str2 == null ? null : zzay.zza(str2);
        if (str3 != null) {
            residentKeyRequirementFromString = ResidentKeyRequirement.fromString(str3);
        }
        this.f28432d = residentKeyRequirementFromString;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof AuthenticatorSelectionCriteria)) {
            return false;
        }
        AuthenticatorSelectionCriteria authenticatorSelectionCriteria = (AuthenticatorSelectionCriteria) obj;
        return AbstractC13904k.m49313a(this.f28429a, authenticatorSelectionCriteria.f28429a) && AbstractC13904k.m49313a(this.f28430b, authenticatorSelectionCriteria.f28430b) && AbstractC13904k.m49313a(this.f28431c, authenticatorSelectionCriteria.f28431c) && AbstractC13904k.m49313a(this.f28432d, authenticatorSelectionCriteria.f28432d);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28429a, this.f28430b, this.f28431c, this.f28432d);
    }

    /* renamed from: i */
    public String m34237i() {
        Attachment attachment = this.f28429a;
        if (attachment == null) {
            return null;
        }
        return attachment.toString();
    }

    /* renamed from: k */
    public Boolean m34238k() {
        return this.f28430b;
    }

    /* renamed from: t */
    public String m34239t() {
        ResidentKeyRequirement residentKeyRequirement = this.f28432d;
        if (residentKeyRequirement == null) {
            return null;
        }
        return residentKeyRequirement.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, m34237i(), false);
        AbstractC14106a.m49835d(parcel, 3, m34238k(), false);
        zzay zzayVar = this.f28431c;
        AbstractC14106a.m49853v(parcel, 4, zzayVar == null ? null : zzayVar.toString(), false);
        AbstractC14106a.m49853v(parcel, 5, m34239t(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
