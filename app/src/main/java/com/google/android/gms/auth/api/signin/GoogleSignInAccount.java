package com.google.android.gms.auth.api.signin;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import n00.C19275i;
import n00.InterfaceC19272f;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p726wz.C22848d;

@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public class GoogleSignInAccount extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInAccount> CREATOR = new C22848d();

    /* renamed from: m */
    public static final InterfaceC19272f f28043m = C19275i.m61918b();

    /* renamed from: a */
    public final String f28044a;

    /* renamed from: b */
    public final String f28045b;

    /* renamed from: c */
    public final String f28046c;

    /* renamed from: d */
    public final String f28047d;

    /* renamed from: e */
    public final Uri f28048e;

    /* renamed from: f */
    public String f28049f;

    /* renamed from: g */
    public final long f28050g;

    /* renamed from: h */
    public final String f28051h;

    /* renamed from: i */
    public final List f28052i;

    /* renamed from: j */
    public final String f28053j;

    /* renamed from: k */
    public final String f28054k;

    /* renamed from: l */
    public final Set f28055l = new HashSet();

    public GoogleSignInAccount(String str, String str2, String str3, String str4, Uri uri, String str5, long j11, String str6, List list, String str7, String str8) {
        this.f28044a = str;
        this.f28045b = str2;
        this.f28046c = str3;
        this.f28047d = str4;
        this.f28048e = uri;
        this.f28049f = str5;
        this.f28050g = j11;
        this.f28051h = str6;
        this.f28052i = list;
        this.f28053j = str7;
        this.f28054k = str8;
    }

    /* renamed from: Y1 */
    public static GoogleSignInAccount m33927Y1(String str) throws JSONException, NumberFormatException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        String strOptString = jSONObject.optString("photoUrl");
        Uri uri = !TextUtils.isEmpty(strOptString) ? Uri.parse(strOptString) : null;
        long j11 = Long.parseLong(jSONObject.getString("expirationTime"));
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("grantedScopes");
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            hashSet.add(new Scope(jSONArray.getString(i11)));
        }
        GoogleSignInAccount googleSignInAccountM33928e2 = m33928e2(jSONObject.optString("id"), jSONObject.has("tokenId") ? jSONObject.optString("tokenId") : null, jSONObject.has("email") ? jSONObject.optString("email") : null, jSONObject.has("displayName") ? jSONObject.optString("displayName") : null, jSONObject.has("givenName") ? jSONObject.optString("givenName") : null, jSONObject.has("familyName") ? jSONObject.optString("familyName") : null, uri, Long.valueOf(j11), jSONObject.getString("obfuscatedIdentifier"), hashSet);
        googleSignInAccountM33928e2.f28049f = jSONObject.has("serverAuthCode") ? jSONObject.optString("serverAuthCode") : null;
        return googleSignInAccountM33928e2;
    }

    /* renamed from: e2 */
    public static GoogleSignInAccount m33928e2(String str, String str2, String str3, String str4, String str5, String str6, Uri uri, Long l11, String str7, Set set) {
        return new GoogleSignInAccount(str, str2, str3, str4, uri, null, l11.longValue(), AbstractC13910m.m49329f(str7), new ArrayList((Collection) AbstractC13910m.m49335l(set)), str5, str6);
    }

    /* renamed from: B1 */
    public String m33929B1() {
        return this.f28049f;
    }

    /* renamed from: Q0 */
    public String m33930Q0() {
        return this.f28045b;
    }

    /* renamed from: Y0 */
    public Uri m33931Y0() {
        return this.f28048e;
    }

    /* renamed from: d0 */
    public String m33932d0() {
        return this.f28053j;
    }

    public boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof GoogleSignInAccount)) {
            return false;
        }
        GoogleSignInAccount googleSignInAccount = (GoogleSignInAccount) obj;
        return googleSignInAccount.f28051h.equals(this.f28051h) && googleSignInAccount.m33938u1().equals(m33938u1());
    }

    /* renamed from: f2 */
    public final String m33933f2() {
        return this.f28051h;
    }

    /* renamed from: g2 */
    public final String m33934g2() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            if (m33939x0() != null) {
                jSONObject.put("id", m33939x0());
            }
            if (m33930Q0() != null) {
                jSONObject.put("tokenId", m33930Q0());
            }
            if (m33936k() != null) {
                jSONObject.put("email", m33936k());
            }
            if (m33935i() != null) {
                jSONObject.put("displayName", m33935i());
            }
            if (m33932d0() != null) {
                jSONObject.put("givenName", m33932d0());
            }
            if (m33937t() != null) {
                jSONObject.put("familyName", m33937t());
            }
            Uri uriM33931Y0 = m33931Y0();
            if (uriM33931Y0 != null) {
                jSONObject.put("photoUrl", uriM33931Y0.toString());
            }
            if (m33929B1() != null) {
                jSONObject.put("serverAuthCode", m33929B1());
            }
            jSONObject.put("expirationTime", this.f28050g);
            jSONObject.put("obfuscatedIdentifier", this.f28051h);
            JSONArray jSONArray = new JSONArray();
            List list = this.f28052i;
            Scope[] scopeArr = (Scope[]) list.toArray(new Scope[list.size()]);
            Arrays.sort(scopeArr, new Comparator() { // from class: wz.c
                @Override // java.util.Comparator
                public final /* synthetic */ int compare(Object obj, Object obj2) {
                    Parcelable.Creator<GoogleSignInAccount> creator = GoogleSignInAccount.CREATOR;
                    return ((Scope) obj).m34006i().compareTo(((Scope) obj2).m34006i());
                }
            });
            for (Scope scope : scopeArr) {
                jSONArray.put(scope.m34006i());
            }
            jSONObject.put("grantedScopes", jSONArray);
            jSONObject.remove("serverAuthCode");
            return jSONObject.toString();
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    public int hashCode() {
        return ((this.f28051h.hashCode() + 527) * 31) + m33938u1().hashCode();
    }

    /* renamed from: i */
    public String m33935i() {
        return this.f28047d;
    }

    /* renamed from: k */
    public String m33936k() {
        return this.f28046c;
    }

    /* renamed from: t */
    public String m33937t() {
        return this.f28054k;
    }

    /* renamed from: u1 */
    public Set m33938u1() {
        HashSet hashSet = new HashSet(this.f28052i);
        hashSet.addAll(this.f28055l);
        return hashSet;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49853v(parcel, 2, m33939x0(), false);
        AbstractC14106a.m49853v(parcel, 3, m33930Q0(), false);
        AbstractC14106a.m49853v(parcel, 4, m33936k(), false);
        AbstractC14106a.m49853v(parcel, 5, m33935i(), false);
        AbstractC14106a.m49851t(parcel, 6, m33931Y0(), i11, false);
        AbstractC14106a.m49853v(parcel, 7, m33929B1(), false);
        AbstractC14106a.m49848q(parcel, 8, this.f28050g);
        AbstractC14106a.m49853v(parcel, 9, this.f28051h, false);
        AbstractC14106a.m49857z(parcel, 10, this.f28052i, false);
        AbstractC14106a.m49853v(parcel, 11, m33932d0(), false);
        AbstractC14106a.m49853v(parcel, 12, m33937t(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public String m33939x0() {
        return this.f28044a;
    }
}
