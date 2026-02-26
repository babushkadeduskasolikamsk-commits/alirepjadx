package com.google.android.gms.auth.api.signin;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.android.gms.auth.api.signin.internal.GoogleSignInOptionsExtensionParcelable;
import com.google.android.gms.common.api.C8907a;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import p726wz.C22849e;
import p726wz.C22850f;
import p763xz.C23053a;

@SafeParcelable.Class
@Deprecated
/* loaded from: classes5.dex */
public class GoogleSignInOptions extends AbstractSafeParcelable implements C8907a.d, ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<GoogleSignInOptions> CREATOR;

    /* renamed from: l */
    public static final GoogleSignInOptions f28056l;

    /* renamed from: m */
    public static final GoogleSignInOptions f28057m;

    /* renamed from: n */
    public static final Scope f28058n = new Scope("profile");

    /* renamed from: o */
    public static final Scope f28059o = new Scope("email");

    /* renamed from: p */
    public static final Scope f28060p = new Scope("openid");

    /* renamed from: q */
    public static final Scope f28061q;

    /* renamed from: r */
    public static final Scope f28062r;

    /* renamed from: s */
    public static final Comparator f28063s;

    /* renamed from: a */
    public final int f28064a;

    /* renamed from: b */
    public final ArrayList f28065b;

    /* renamed from: c */
    public Account f28066c;

    /* renamed from: d */
    public boolean f28067d;

    /* renamed from: e */
    public final boolean f28068e;

    /* renamed from: f */
    public final boolean f28069f;

    /* renamed from: g */
    public String f28070g;

    /* renamed from: h */
    public String f28071h;

    /* renamed from: i */
    public ArrayList f28072i;

    /* renamed from: j */
    public String f28073j;

    /* renamed from: k */
    public Map f28074k;

    static {
        Scope scope = new Scope("https://www.googleapis.com/auth/games_lite");
        f28061q = scope;
        f28062r = new Scope("https://www.googleapis.com/auth/games");
        C8903a c8903a = new C8903a();
        c8903a.m33962b();
        c8903a.m33963c();
        f28056l = c8903a.m33961a();
        C8903a c8903a2 = new C8903a();
        c8903a2.m33964d(scope, new Scope[0]);
        f28057m = c8903a2.m33961a();
        CREATOR = new C22850f();
        f28063s = new C22849e();
    }

    public /* synthetic */ GoogleSignInOptions(int i11, ArrayList arrayList, Account account, boolean z11, boolean z12, boolean z13, String str, String str2, Map map, String str3, byte[] bArr) {
        this(3, arrayList, account, z11, z12, z13, str, str2, map, str3);
    }

    /* renamed from: B1 */
    public static GoogleSignInOptions m33940B1(String str) throws JSONException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        JSONObject jSONObject = new JSONObject(str);
        HashSet hashSet = new HashSet();
        JSONArray jSONArray = jSONObject.getJSONArray("scopes");
        int length = jSONArray.length();
        for (int i11 = 0; i11 < length; i11++) {
            hashSet.add(new Scope(jSONArray.getString(i11)));
        }
        String strOptString = jSONObject.has("accountName") ? jSONObject.optString("accountName") : null;
        return new GoogleSignInOptions(3, new ArrayList(hashSet), !TextUtils.isEmpty(strOptString) ? new Account(strOptString, "com.google") : null, jSONObject.getBoolean("idTokenRequested"), jSONObject.getBoolean("serverAuthRequested"), jSONObject.getBoolean("forceCodeForRefreshToken"), jSONObject.has("serverClientId") ? jSONObject.optString("serverClientId") : null, jSONObject.has("hostedDomain") ? jSONObject.optString("hostedDomain") : null, new HashMap(), (String) null);
    }

    /* renamed from: o2 */
    public static Map m33942o2(List list) {
        HashMap map = new HashMap();
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                GoogleSignInOptionsExtensionParcelable googleSignInOptionsExtensionParcelable = (GoogleSignInOptionsExtensionParcelable) it.next();
                map.put(Integer.valueOf(googleSignInOptionsExtensionParcelable.m33968i()), googleSignInOptionsExtensionParcelable);
            }
        }
        return map;
    }

    /* renamed from: Q0 */
    public boolean m33943Q0() {
        return this.f28069f;
    }

    /* renamed from: Y0 */
    public boolean m33944Y0() {
        return this.f28067d;
    }

    /* renamed from: Y1 */
    public final String m33945Y1() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONArray jSONArray = new JSONArray();
            ArrayList arrayList = this.f28065b;
            Collections.sort(arrayList, f28063s);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                jSONArray.put(((Scope) it.next()).m34006i());
            }
            jSONObject.put("scopes", jSONArray);
            Account account = this.f28066c;
            if (account != null) {
                jSONObject.put("accountName", account.name);
            }
            jSONObject.put("idTokenRequested", this.f28067d);
            jSONObject.put("forceCodeForRefreshToken", this.f28069f);
            jSONObject.put("serverAuthRequested", this.f28068e);
            if (!TextUtils.isEmpty(this.f28070g)) {
                jSONObject.put("serverClientId", this.f28070g);
            }
            if (!TextUtils.isEmpty(this.f28071h)) {
                jSONObject.put("hostedDomain", this.f28071h);
            }
            return jSONObject.toString();
        } catch (JSONException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* renamed from: d0 */
    public ArrayList m33946d0() {
        return new ArrayList(this.f28065b);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0050 A[Catch: ClassCastException -> 0x008e, TryCatch #0 {ClassCastException -> 0x008e, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0033, B:17:0x0037, B:22:0x0048, B:24:0x0050, B:30:0x0068, B:32:0x0070, B:34:0x0078, B:36:0x0080, B:27:0x005b, B:20:0x003e), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:27:0x005b A[Catch: ClassCastException -> 0x008e, TryCatch #0 {ClassCastException -> 0x008e, blocks: (B:5:0x0004, B:7:0x000e, B:10:0x0018, B:12:0x0028, B:15:0x0033, B:17:0x0037, B:22:0x0048, B:24:0x0050, B:30:0x0068, B:32:0x0070, B:34:0x0078, B:36:0x0080, B:27:0x005b, B:20:0x003e), top: B:42:0x0004 }] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x008c A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean equals(java.lang.Object r5) {
        /*
            r4 = this;
            r0 = 0
            if (r5 != 0) goto L4
            return r0
        L4:
            com.google.android.gms.auth.api.signin.GoogleSignInOptions r5 = (com.google.android.gms.auth.api.signin.GoogleSignInOptions) r5     // Catch: java.lang.ClassCastException -> L8e
            java.util.ArrayList r1 = r4.f28072i     // Catch: java.lang.ClassCastException -> L8e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L8e
            if (r1 == 0) goto L8e
            java.util.ArrayList r1 = r5.f28072i     // Catch: java.lang.ClassCastException -> L8e
            boolean r1 = r1.isEmpty()     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != 0) goto L18
            goto L8e
        L18:
            java.util.ArrayList r1 = r4.f28065b     // Catch: java.lang.ClassCastException -> L8e
            int r2 = r1.size()     // Catch: java.lang.ClassCastException -> L8e
            java.util.ArrayList r3 = r5.m33946d0()     // Catch: java.lang.ClassCastException -> L8e
            int r3 = r3.size()     // Catch: java.lang.ClassCastException -> L8e
            if (r2 != r3) goto L8e
            java.util.ArrayList r2 = r5.m33946d0()     // Catch: java.lang.ClassCastException -> L8e
            boolean r1 = r1.containsAll(r2)     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != 0) goto L33
            goto L8e
        L33:
            android.accounts.Account r1 = r4.f28066c     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != 0) goto L3e
            android.accounts.Account r1 = r5.m33950i()     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != 0) goto L8e
            goto L48
        L3e:
            android.accounts.Account r2 = r5.m33950i()     // Catch: java.lang.ClassCastException -> L8e
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L8e
            if (r1 == 0) goto L8e
        L48:
            java.lang.String r1 = r4.f28070g     // Catch: java.lang.ClassCastException -> L8e
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L8e
            if (r1 == 0) goto L5b
            java.lang.String r1 = r5.m33960x0()     // Catch: java.lang.ClassCastException -> L8e
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch: java.lang.ClassCastException -> L8e
            if (r1 == 0) goto L8e
            goto L68
        L5b:
            java.lang.String r1 = r4.f28070g     // Catch: java.lang.ClassCastException -> L8e
            java.lang.String r2 = r5.m33960x0()     // Catch: java.lang.ClassCastException -> L8e
            boolean r1 = r1.equals(r2)     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != 0) goto L68
            goto L8e
        L68:
            boolean r1 = r4.f28069f     // Catch: java.lang.ClassCastException -> L8e
            boolean r2 = r5.m33943Q0()     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != r2) goto L8e
            boolean r1 = r4.f28067d     // Catch: java.lang.ClassCastException -> L8e
            boolean r2 = r5.m33944Y0()     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != r2) goto L8e
            boolean r1 = r4.f28068e     // Catch: java.lang.ClassCastException -> L8e
            boolean r2 = r5.m33959u1()     // Catch: java.lang.ClassCastException -> L8e
            if (r1 != r2) goto L8e
            java.lang.String r1 = r4.f28073j     // Catch: java.lang.ClassCastException -> L8e
            java.lang.String r5 = r5.m33958t()     // Catch: java.lang.ClassCastException -> L8e
            boolean r5 = android.text.TextUtils.equals(r1, r5)     // Catch: java.lang.ClassCastException -> L8e
            if (r5 == 0) goto L8e
            r5 = 1
            return r5
        L8e:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.auth.api.signin.GoogleSignInOptions.equals(java.lang.Object):boolean");
    }

    /* renamed from: f2 */
    public final /* synthetic */ ArrayList m33947f2() {
        return this.f28065b;
    }

    /* renamed from: g2 */
    public final /* synthetic */ Account m33948g2() {
        return this.f28066c;
    }

    /* renamed from: h2 */
    public final /* synthetic */ boolean m33949h2() {
        return this.f28067d;
    }

    public int hashCode() {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = this.f28065b;
        int size = arrayList2.size();
        for (int i11 = 0; i11 < size; i11++) {
            arrayList.add(((Scope) arrayList2.get(i11)).m34006i());
        }
        Collections.sort(arrayList);
        C23053a c23053a = new C23053a();
        c23053a.m73024a(arrayList);
        c23053a.m73024a(this.f28066c);
        c23053a.m73024a(this.f28070g);
        c23053a.m73026c(this.f28069f);
        c23053a.m73026c(this.f28067d);
        c23053a.m73026c(this.f28068e);
        c23053a.m73024a(this.f28073j);
        return c23053a.m73025b();
    }

    /* renamed from: i */
    public Account m33950i() {
        return this.f28066c;
    }

    /* renamed from: i2 */
    public final /* synthetic */ boolean m33951i2() {
        return this.f28068e;
    }

    /* renamed from: j2 */
    public final /* synthetic */ boolean m33952j2() {
        return this.f28069f;
    }

    /* renamed from: k */
    public ArrayList m33953k() {
        return this.f28072i;
    }

    /* renamed from: k2 */
    public final /* synthetic */ String m33954k2() {
        return this.f28070g;
    }

    /* renamed from: l2 */
    public final /* synthetic */ String m33955l2() {
        return this.f28071h;
    }

    /* renamed from: m2 */
    public final /* synthetic */ ArrayList m33956m2() {
        return this.f28072i;
    }

    /* renamed from: n2 */
    public final /* synthetic */ String m33957n2() {
        return this.f28073j;
    }

    /* renamed from: t */
    public String m33958t() {
        return this.f28073j;
    }

    /* renamed from: u1 */
    public boolean m33959u1() {
        return this.f28068e;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int i12 = this.f28064a;
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, i12);
        AbstractC14106a.m49857z(parcel, 2, m33946d0(), false);
        AbstractC14106a.m49851t(parcel, 3, m33950i(), i11, false);
        AbstractC14106a.m49834c(parcel, 4, m33944Y0());
        AbstractC14106a.m49834c(parcel, 5, m33959u1());
        AbstractC14106a.m49834c(parcel, 6, m33943Q0());
        AbstractC14106a.m49853v(parcel, 7, m33960x0(), false);
        AbstractC14106a.m49853v(parcel, 8, this.f28071h, false);
        AbstractC14106a.m49857z(parcel, 9, m33953k(), false);
        AbstractC14106a.m49853v(parcel, 10, m33958t(), false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public String m33960x0() {
        return this.f28070g;
    }

    /* renamed from: com.google.android.gms.auth.api.signin.GoogleSignInOptions$a */
    public static final class C8903a {

        /* renamed from: a */
        public Set f28075a;

        /* renamed from: b */
        public boolean f28076b;

        /* renamed from: c */
        public boolean f28077c;

        /* renamed from: d */
        public boolean f28078d;

        /* renamed from: e */
        public String f28079e;

        /* renamed from: f */
        public Account f28080f;

        /* renamed from: g */
        public String f28081g;

        /* renamed from: h */
        public Map f28082h;

        /* renamed from: i */
        public String f28083i;

        public C8903a() {
            this.f28075a = new HashSet();
            this.f28082h = new HashMap();
        }

        /* renamed from: a */
        public GoogleSignInOptions m33961a() {
            if (this.f28075a.contains(GoogleSignInOptions.f28062r)) {
                Set set = this.f28075a;
                Scope scope = GoogleSignInOptions.f28061q;
                if (set.contains(scope)) {
                    this.f28075a.remove(scope);
                }
            }
            if (this.f28078d && (this.f28080f == null || !this.f28075a.isEmpty())) {
                m33962b();
            }
            return new GoogleSignInOptions(3, new ArrayList(this.f28075a), this.f28080f, this.f28078d, this.f28076b, this.f28077c, this.f28079e, this.f28081g, this.f28082h, this.f28083i, null);
        }

        /* renamed from: b */
        public C8903a m33962b() {
            this.f28075a.add(GoogleSignInOptions.f28060p);
            return this;
        }

        /* renamed from: c */
        public C8903a m33963c() {
            this.f28075a.add(GoogleSignInOptions.f28058n);
            return this;
        }

        /* renamed from: d */
        public C8903a m33964d(Scope scope, Scope... scopeArr) {
            this.f28075a.add(scope);
            this.f28075a.addAll(Arrays.asList(scopeArr));
            return this;
        }

        /* renamed from: e */
        public C8903a m33965e(String str) {
            this.f28083i = str;
            return this;
        }

        public C8903a(GoogleSignInOptions googleSignInOptions) {
            this.f28075a = new HashSet();
            this.f28082h = new HashMap();
            AbstractC13910m.m49335l(googleSignInOptions);
            this.f28075a = new HashSet(googleSignInOptions.m33947f2());
            this.f28076b = googleSignInOptions.m33951i2();
            this.f28077c = googleSignInOptions.m33952j2();
            this.f28078d = googleSignInOptions.m33949h2();
            this.f28079e = googleSignInOptions.m33954k2();
            this.f28080f = googleSignInOptions.m33948g2();
            this.f28081g = googleSignInOptions.m33955l2();
            this.f28082h = GoogleSignInOptions.m33942o2(googleSignInOptions.m33956m2());
            this.f28083i = googleSignInOptions.m33957n2();
        }
    }

    public GoogleSignInOptions(int i11, ArrayList arrayList, Account account, boolean z11, boolean z12, boolean z13, String str, String str2, ArrayList arrayList2, String str3) {
        this(i11, arrayList, account, z11, z12, z13, str, str2, m33942o2(arrayList2), str3);
    }

    public GoogleSignInOptions(int i11, ArrayList arrayList, Account account, boolean z11, boolean z12, boolean z13, String str, String str2, Map map, String str3) {
        this.f28064a = i11;
        this.f28065b = arrayList;
        this.f28066c = account;
        this.f28067d = z11;
        this.f28068e = z12;
        this.f28069f = z13;
        this.f28070g = str;
        this.f28071h = str2;
        this.f28072i = new ArrayList(map.values());
        this.f28074k = map;
        this.f28073j = str3;
    }
}
