package com.google.android.gms.fido.u2f.api.common;

import android.os.Parcel;
import android.os.Parcelable;
import android.util.Base64;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import org.json.JSONException;
import org.json.JSONObject;
import t00.C21665h;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class RegisteredKey extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<RegisteredKey> CREATOR = new C21665h();

    /* renamed from: a */
    public final KeyHandle f28543a;

    /* renamed from: b */
    public final String f28544b;

    /* renamed from: c */
    public String f28545c;

    public RegisteredKey(KeyHandle keyHandle, String str, String str2) {
        this.f28543a = (KeyHandle) AbstractC13910m.m49335l(keyHandle);
        this.f28545c = str;
        this.f28544b = str2;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof RegisteredKey)) {
            return false;
        }
        RegisteredKey registeredKey = (RegisteredKey) obj;
        String str = this.f28545c;
        if (str == null) {
            if (registeredKey.f28545c != null) {
                return false;
            }
        } else if (!str.equals(registeredKey.f28545c)) {
            return false;
        }
        if (!this.f28543a.equals(registeredKey.f28543a)) {
            return false;
        }
        String str2 = this.f28544b;
        if (str2 == null) {
            if (registeredKey.f28544b != null) {
                return false;
            }
        } else if (!str2.equals(registeredKey.f28544b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        String str = this.f28545c;
        int iHashCode = (((str == null ? 0 : str.hashCode()) + 31) * 31) + this.f28543a.hashCode();
        String str2 = this.f28544b;
        return (iHashCode * 31) + (str2 != null ? str2.hashCode() : 0);
    }

    /* renamed from: i */
    public String m34321i() {
        return this.f28544b;
    }

    /* renamed from: k */
    public String m34322k() {
        return this.f28545c;
    }

    /* renamed from: t */
    public KeyHandle m34323t() {
        return this.f28543a;
    }

    public String toString() throws JSONException {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("keyHandle", Base64.encodeToString(this.f28543a.m34305O0(), 11));
            if (this.f28543a.m34306i() != ProtocolVersion.UNKNOWN) {
                jSONObject.put("version", this.f28543a.m34306i().toString());
            }
            if (this.f28543a.m34307k() != null) {
                jSONObject.put("transports", this.f28543a.m34307k().toString());
            }
            String str = this.f28545c;
            if (str != null) {
                jSONObject.put("challenge", str);
            }
            String str2 = this.f28544b;
            if (str2 != null) {
                jSONObject.put("appId", str2);
            }
            return jSONObject.toString();
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 2, m34323t(), i11, false);
        AbstractC14106a.m49853v(parcel, 3, m34322k(), false);
        AbstractC14106a.m49853v(parcel, 4, m34321i(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
