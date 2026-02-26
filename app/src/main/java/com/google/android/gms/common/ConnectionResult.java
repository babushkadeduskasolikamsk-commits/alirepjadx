package com.google.android.gms.common;

import a00.C0026l;
import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class ConnectionResult extends AbstractSafeParcelable {
    public static final int SUCCESS = 0;

    /* renamed from: a */
    public final int f28103a;

    /* renamed from: b */
    public final int f28104b;

    /* renamed from: c */
    public final PendingIntent f28105c;

    /* renamed from: d */
    public final String f28106d;

    /* renamed from: e */
    public static final ConnectionResult f28102e = new ConnectionResult(0);

    @NonNull
    public static final Parcelable.Creator<ConnectionResult> CREATOR = new C0026l();

    public ConnectionResult(int i11, int i12, PendingIntent pendingIntent, String str) {
        this.f28103a = i11;
        this.f28104b = i12;
        this.f28105c = pendingIntent;
        this.f28106d = str;
    }

    /* renamed from: Q0 */
    public static String m33984Q0(int i11) {
        if (i11 == 99) {
            return "UNFINISHED";
        }
        if (i11 == 1500) {
            return "DRIVE_EXTERNAL_STORAGE_REQUIRED";
        }
        switch (i11) {
            case -1:
                return "UNKNOWN";
            case 0:
                return "SUCCESS";
            case 1:
                return "SERVICE_MISSING";
            case 2:
                return "SERVICE_VERSION_UPDATE_REQUIRED";
            case 3:
                return "SERVICE_DISABLED";
            case 4:
                return "SIGN_IN_REQUIRED";
            case 5:
                return "INVALID_ACCOUNT";
            case 6:
                return "RESOLUTION_REQUIRED";
            case 7:
                return "NETWORK_ERROR";
            case 8:
                return "INTERNAL_ERROR";
            case 9:
                return "SERVICE_INVALID";
            case 10:
                return "DEVELOPER_ERROR";
            case 11:
                return "LICENSE_CHECK_FAILED";
            default:
                switch (i11) {
                    case 13:
                        return "CANCELED";
                    case 14:
                        return "TIMEOUT";
                    case 15:
                        return "INTERRUPTED";
                    case 16:
                        return "API_UNAVAILABLE";
                    case 17:
                        return "SIGN_IN_FAILED";
                    case 18:
                        return "SERVICE_UPDATING";
                    case 19:
                        return "SERVICE_MISSING_PERMISSION";
                    case 20:
                        return "RESTRICTED_PROFILE";
                    case 21:
                        return "API_VERSION_UPDATE_REQUIRED";
                    case 22:
                        return "RESOLUTION_ACTIVITY_NOT_FOUND";
                    case 23:
                        return "API_DISABLED";
                    case 24:
                        return "API_DISABLED_FOR_CONNECTION";
                    case 25:
                        return "API_INSTALL_REQUIRED";
                    default:
                        StringBuilder sb2 = new StringBuilder(String.valueOf(i11).length() + 20);
                        sb2.append("UNKNOWN_ERROR_CODE(");
                        sb2.append(i11);
                        sb2.append(")");
                        return sb2.toString();
                }
        }
    }

    /* renamed from: d0 */
    public boolean m33985d0() {
        return (this.f28104b == 0 || this.f28105c == null) ? false : true;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ConnectionResult)) {
            return false;
        }
        ConnectionResult connectionResult = (ConnectionResult) obj;
        return this.f28104b == connectionResult.f28104b && AbstractC13904k.m49313a(this.f28105c, connectionResult.f28105c) && AbstractC13904k.m49313a(this.f28106d, connectionResult.f28106d);
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f28104b), this.f28105c, this.f28106d);
    }

    /* renamed from: i */
    public int m33986i() {
        return this.f28104b;
    }

    /* renamed from: k */
    public String m33987k() {
        return this.f28106d;
    }

    /* renamed from: t */
    public PendingIntent m33988t() {
        return this.f28105c;
    }

    public String toString() {
        AbstractC13904k.a aVarM49315c = AbstractC13904k.m49315c(this);
        aVarM49315c.m49316a("statusCode", m33984Q0(this.f28104b));
        aVarM49315c.m49316a("resolution", this.f28105c);
        aVarM49315c.m49316a("message", this.f28106d);
        return aVarM49315c.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28103a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49844m(parcel, 2, m33986i());
        AbstractC14106a.m49851t(parcel, 3, m33988t(), i11, false);
        AbstractC14106a.m49853v(parcel, 4, m33987k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public boolean m33989x0() {
        return this.f28104b == 0;
    }

    public ConnectionResult(int i11) {
        this(i11, null, null);
    }

    public ConnectionResult(int i11, PendingIntent pendingIntent) {
        this(i11, pendingIntent, null);
    }

    public ConnectionResult(int i11, PendingIntent pendingIntent, String str) {
        this(1, i11, pendingIntent, str);
    }
}
