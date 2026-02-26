package com.google.android.gms.auth.api.credentials;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.taobao.orange.OConstant;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.Collections;
import java.util.List;
import sz.C21648b;

@SafeParcelable.Class
@SafeParcelable.Reserved
@Deprecated
/* loaded from: classes5.dex */
public class Credential extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<Credential> CREATOR = new C21648b();

    /* renamed from: a */
    public final String f27919a;

    /* renamed from: b */
    public final String f27920b;

    /* renamed from: c */
    public final Uri f27921c;

    /* renamed from: d */
    public final List f27922d;

    /* renamed from: e */
    public final String f27923e;

    /* renamed from: f */
    public final String f27924f;

    /* renamed from: g */
    public final String f27925g;

    /* renamed from: h */
    public final String f27926h;

    public Credential(String str, String str2, Uri uri, List list, String str3, String str4, String str5, String str6) {
        Boolean boolValueOf;
        String strTrim = ((String) AbstractC13910m.m49336m(str, "credential identifier cannot be null")).trim();
        AbstractC13910m.m49330g(strTrim, "credential identifier cannot be empty");
        if (str3 != null && TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password must not be empty if set");
        }
        if (str4 != null) {
            if (TextUtils.isEmpty(str4)) {
                boolValueOf = Boolean.FALSE;
            } else {
                Uri uri2 = Uri.parse(str4);
                if (!uri2.isAbsolute() || !uri2.isHierarchical() || TextUtils.isEmpty(uri2.getScheme()) || TextUtils.isEmpty(uri2.getAuthority())) {
                    boolValueOf = Boolean.FALSE;
                } else {
                    boolean z11 = true;
                    if (!OConstant.HTTP.equalsIgnoreCase(uri2.getScheme()) && !"https".equalsIgnoreCase(uri2.getScheme())) {
                        z11 = false;
                    }
                    boolValueOf = Boolean.valueOf(z11);
                }
            }
            if (!boolValueOf.booleanValue()) {
                throw new IllegalArgumentException("Account type must be a valid Http/Https URI");
            }
        }
        if (!TextUtils.isEmpty(str4) && !TextUtils.isEmpty(str3)) {
            throw new IllegalArgumentException("Password and AccountType are mutually exclusive");
        }
        if (str2 != null && TextUtils.isEmpty(str2.trim())) {
            str2 = null;
        }
        this.f27920b = str2;
        this.f27921c = uri;
        this.f27922d = list == null ? Collections.EMPTY_LIST : Collections.unmodifiableList(list);
        this.f27919a = strTrim;
        this.f27923e = str3;
        this.f27924f = str4;
        this.f27925g = str5;
        this.f27926h = str6;
    }

    /* renamed from: Q0 */
    public String m33844Q0() {
        return this.f27923e;
    }

    /* renamed from: Y0 */
    public Uri m33845Y0() {
        return this.f27921c;
    }

    /* renamed from: d0 */
    public String m33846d0() {
        return this.f27919a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Credential)) {
            return false;
        }
        Credential credential = (Credential) obj;
        return TextUtils.equals(this.f27919a, credential.f27919a) && TextUtils.equals(this.f27920b, credential.f27920b) && AbstractC13904k.m49313a(this.f27921c, credential.f27921c) && TextUtils.equals(this.f27923e, credential.f27923e) && TextUtils.equals(this.f27924f, credential.f27924f);
    }

    public String getName() {
        return this.f27920b;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f27919a, this.f27920b, this.f27921c, this.f27923e, this.f27924f);
    }

    /* renamed from: i */
    public String m33847i() {
        return this.f27924f;
    }

    /* renamed from: k */
    public String m33848k() {
        return this.f27926h;
    }

    /* renamed from: t */
    public String m33849t() {
        return this.f27925g;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 1, m33846d0(), false);
        AbstractC14106a.m49853v(parcel, 2, getName(), false);
        AbstractC14106a.m49851t(parcel, 3, m33845Y0(), i11, false);
        AbstractC14106a.m49857z(parcel, 4, m33850x0(), false);
        AbstractC14106a.m49853v(parcel, 5, m33844Q0(), false);
        AbstractC14106a.m49853v(parcel, 6, m33847i(), false);
        AbstractC14106a.m49853v(parcel, 9, m33849t(), false);
        AbstractC14106a.m49853v(parcel, 10, m33848k(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public List m33850x0() {
        return this.f27922d;
    }
}
