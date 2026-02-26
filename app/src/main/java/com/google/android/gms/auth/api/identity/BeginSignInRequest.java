package com.google.android.gms.auth.api.identity;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public final class BeginSignInRequest extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<BeginSignInRequest> CREATOR = new C8898a();

    /* renamed from: a */
    public final PasswordRequestOptions f27967a;

    /* renamed from: b */
    public final GoogleIdTokenRequestOptions f27968b;

    /* renamed from: c */
    public final String f27969c;

    /* renamed from: d */
    public final boolean f27970d;

    /* renamed from: e */
    public final int f27971e;

    /* renamed from: f */
    public final PasskeysRequestOptions f27972f;

    /* renamed from: g */
    public final PasskeyJsonRequestOptions f27973g;

    @SafeParcelable.Class
    public static final class GoogleIdTokenRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<GoogleIdTokenRequestOptions> CREATOR = new C8899b();

        /* renamed from: a */
        public final boolean f27974a;

        /* renamed from: b */
        public final String f27975b;

        /* renamed from: c */
        public final String f27976c;

        /* renamed from: d */
        public final boolean f27977d;

        /* renamed from: e */
        public final String f27978e;

        /* renamed from: f */
        public final List f27979f;

        /* renamed from: g */
        public final boolean f27980g;

        public GoogleIdTokenRequestOptions(boolean z11, String str, String str2, boolean z12, String str3, List list, boolean z13) {
            boolean z14 = true;
            if (z12 && z13) {
                z14 = false;
            }
            AbstractC13910m.m49325b(z14, "filterByAuthorizedAccounts and requestVerifiedPhoneNumber must not both be true; the Verified Phone Number feature only works in sign-ups.");
            this.f27974a = z11;
            if (z11) {
                AbstractC13910m.m49336m(str, "serverClientId must be provided if Google ID tokens are requested");
            }
            this.f27975b = str;
            this.f27976c = str2;
            this.f27977d = z12;
            Parcelable.Creator<BeginSignInRequest> creator = BeginSignInRequest.CREATOR;
            ArrayList arrayList = null;
            if (list != null && !list.isEmpty()) {
                arrayList = new ArrayList(list);
                Collections.sort(arrayList);
            }
            this.f27979f = arrayList;
            this.f27978e = str3;
            this.f27980g = z13;
        }

        /* renamed from: Q0 */
        public boolean m33886Q0() {
            return this.f27974a;
        }

        /* renamed from: Y0 */
        public boolean m33887Y0() {
            return this.f27980g;
        }

        /* renamed from: d0 */
        public String m33888d0() {
            return this.f27976c;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof GoogleIdTokenRequestOptions)) {
                return false;
            }
            GoogleIdTokenRequestOptions googleIdTokenRequestOptions = (GoogleIdTokenRequestOptions) obj;
            return this.f27974a == googleIdTokenRequestOptions.f27974a && AbstractC13904k.m49313a(this.f27975b, googleIdTokenRequestOptions.f27975b) && AbstractC13904k.m49313a(this.f27976c, googleIdTokenRequestOptions.f27976c) && this.f27977d == googleIdTokenRequestOptions.f27977d && AbstractC13904k.m49313a(this.f27978e, googleIdTokenRequestOptions.f27978e) && AbstractC13904k.m49313a(this.f27979f, googleIdTokenRequestOptions.f27979f) && this.f27980g == googleIdTokenRequestOptions.f27980g;
        }

        public int hashCode() {
            return AbstractC13904k.m49314b(Boolean.valueOf(this.f27974a), this.f27975b, this.f27976c, Boolean.valueOf(this.f27977d), this.f27978e, this.f27979f, Boolean.valueOf(this.f27980g));
        }

        /* renamed from: i */
        public boolean m33889i() {
            return this.f27977d;
        }

        /* renamed from: k */
        public List m33890k() {
            return this.f27979f;
        }

        /* renamed from: t */
        public String m33891t() {
            return this.f27978e;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            int iM49832a = AbstractC14106a.m49832a(parcel);
            AbstractC14106a.m49834c(parcel, 1, m33886Q0());
            AbstractC14106a.m49853v(parcel, 2, m33892x0(), false);
            AbstractC14106a.m49853v(parcel, 3, m33888d0(), false);
            AbstractC14106a.m49834c(parcel, 4, m33889i());
            AbstractC14106a.m49853v(parcel, 5, m33891t(), false);
            AbstractC14106a.m49855x(parcel, 6, m33890k(), false);
            AbstractC14106a.m49834c(parcel, 7, m33887Y0());
            AbstractC14106a.m49833b(parcel, iM49832a);
        }

        /* renamed from: x0 */
        public String m33892x0() {
            return this.f27975b;
        }
    }

    @SafeParcelable.Class
    public static final class PasskeyJsonRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeyJsonRequestOptions> CREATOR = new C8900c();

        /* renamed from: a */
        public final boolean f27981a;

        /* renamed from: b */
        public final String f27982b;

        /* renamed from: com.google.android.gms.auth.api.identity.BeginSignInRequest$PasskeyJsonRequestOptions$a */
        public static final class C8896a {

            /* renamed from: a */
            public boolean f27983a = false;

            /* renamed from: b */
            public String f27984b;

            /* renamed from: a */
            public PasskeyJsonRequestOptions m33896a() {
                return new PasskeyJsonRequestOptions(this.f27983a, this.f27984b);
            }

            /* renamed from: b */
            public C8896a m33897b(boolean z11) {
                this.f27983a = z11;
                return this;
            }
        }

        public PasskeyJsonRequestOptions(boolean z11, String str) {
            if (z11) {
                AbstractC13910m.m49335l(str);
            }
            this.f27981a = z11;
            this.f27982b = str;
        }

        /* renamed from: i */
        public static C8896a m33893i() {
            return new C8896a();
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeyJsonRequestOptions)) {
                return false;
            }
            PasskeyJsonRequestOptions passkeyJsonRequestOptions = (PasskeyJsonRequestOptions) obj;
            return this.f27981a == passkeyJsonRequestOptions.f27981a && AbstractC13904k.m49313a(this.f27982b, passkeyJsonRequestOptions.f27982b);
        }

        public int hashCode() {
            return AbstractC13904k.m49314b(Boolean.valueOf(this.f27981a), this.f27982b);
        }

        /* renamed from: k */
        public String m33894k() {
            return this.f27982b;
        }

        /* renamed from: t */
        public boolean m33895t() {
            return this.f27981a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            int iM49832a = AbstractC14106a.m49832a(parcel);
            AbstractC14106a.m49834c(parcel, 1, m33895t());
            AbstractC14106a.m49853v(parcel, 2, m33894k(), false);
            AbstractC14106a.m49833b(parcel, iM49832a);
        }
    }

    @SafeParcelable.Class
    @Deprecated
    public static final class PasskeysRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasskeysRequestOptions> CREATOR = new C8901d();

        /* renamed from: a */
        public final boolean f27985a;

        /* renamed from: b */
        public final byte[] f27986b;

        /* renamed from: c */
        public final String f27987c;

        /* renamed from: com.google.android.gms.auth.api.identity.BeginSignInRequest$PasskeysRequestOptions$a */
        public static final class C8897a {

            /* renamed from: a */
            public boolean f27988a = false;

            /* renamed from: b */
            public byte[] f27989b;

            /* renamed from: c */
            public String f27990c;

            /* renamed from: a */
            public PasskeysRequestOptions m33902a() {
                return new PasskeysRequestOptions(this.f27988a, this.f27989b, this.f27990c);
            }

            /* renamed from: b */
            public C8897a m33903b(boolean z11) {
                this.f27988a = z11;
                return this;
            }
        }

        public PasskeysRequestOptions(boolean z11, byte[] bArr, String str) {
            if (z11) {
                AbstractC13910m.m49335l(bArr);
                AbstractC13910m.m49335l(str);
            }
            this.f27985a = z11;
            this.f27986b = bArr;
            this.f27987c = str;
        }

        /* renamed from: i */
        public static C8897a m33898i() {
            return new C8897a();
        }

        /* renamed from: d0 */
        public boolean m33899d0() {
            return this.f27985a;
        }

        public boolean equals(Object obj) {
            String str;
            String str2;
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof PasskeysRequestOptions)) {
                return false;
            }
            PasskeysRequestOptions passkeysRequestOptions = (PasskeysRequestOptions) obj;
            return this.f27985a == passkeysRequestOptions.f27985a && Arrays.equals(this.f27986b, passkeysRequestOptions.f27986b) && ((str = this.f27987c) == (str2 = passkeysRequestOptions.f27987c) || (str != null && str.equals(str2)));
        }

        public int hashCode() {
            return (Arrays.hashCode(new Object[]{Boolean.valueOf(this.f27985a), this.f27987c}) * 31) + Arrays.hashCode(this.f27986b);
        }

        /* renamed from: k */
        public byte[] m33900k() {
            return this.f27986b;
        }

        /* renamed from: t */
        public String m33901t() {
            return this.f27987c;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            int iM49832a = AbstractC14106a.m49832a(parcel);
            AbstractC14106a.m49834c(parcel, 1, m33899d0());
            AbstractC14106a.m49837f(parcel, 2, m33900k(), false);
            AbstractC14106a.m49853v(parcel, 3, m33901t(), false);
            AbstractC14106a.m49833b(parcel, iM49832a);
        }
    }

    @SafeParcelable.Class
    public static final class PasswordRequestOptions extends AbstractSafeParcelable {

        @NonNull
        public static final Parcelable.Creator<PasswordRequestOptions> CREATOR = new C8902e();

        /* renamed from: a */
        public final boolean f27991a;

        public PasswordRequestOptions(boolean z11) {
            this.f27991a = z11;
        }

        public boolean equals(Object obj) {
            return (obj instanceof PasswordRequestOptions) && this.f27991a == ((PasswordRequestOptions) obj).f27991a;
        }

        public int hashCode() {
            return AbstractC13904k.m49314b(Boolean.valueOf(this.f27991a));
        }

        /* renamed from: i */
        public boolean m33904i() {
            return this.f27991a;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i11) {
            int iM49832a = AbstractC14106a.m49832a(parcel);
            AbstractC14106a.m49834c(parcel, 1, m33904i());
            AbstractC14106a.m49833b(parcel, iM49832a);
        }
    }

    public BeginSignInRequest(PasswordRequestOptions passwordRequestOptions, GoogleIdTokenRequestOptions googleIdTokenRequestOptions, String str, boolean z11, int i11, PasskeysRequestOptions passkeysRequestOptions, PasskeyJsonRequestOptions passkeyJsonRequestOptions) {
        this.f27967a = (PasswordRequestOptions) AbstractC13910m.m49335l(passwordRequestOptions);
        this.f27968b = (GoogleIdTokenRequestOptions) AbstractC13910m.m49335l(googleIdTokenRequestOptions);
        this.f27969c = str;
        this.f27970d = z11;
        this.f27971e = i11;
        if (passkeysRequestOptions == null) {
            PasskeysRequestOptions.C8897a c8897aM33898i = PasskeysRequestOptions.m33898i();
            c8897aM33898i.m33903b(false);
            passkeysRequestOptions = c8897aM33898i.m33902a();
        }
        this.f27972f = passkeysRequestOptions;
        if (passkeyJsonRequestOptions == null) {
            PasskeyJsonRequestOptions.C8896a c8896aM33893i = PasskeyJsonRequestOptions.m33893i();
            c8896aM33893i.m33897b(false);
            passkeyJsonRequestOptions = c8896aM33893i.m33896a();
        }
        this.f27973g = passkeyJsonRequestOptions;
    }

    /* renamed from: d0 */
    public PasswordRequestOptions m33881d0() {
        return this.f27967a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof BeginSignInRequest)) {
            return false;
        }
        BeginSignInRequest beginSignInRequest = (BeginSignInRequest) obj;
        return AbstractC13904k.m49313a(this.f27967a, beginSignInRequest.f27967a) && AbstractC13904k.m49313a(this.f27968b, beginSignInRequest.f27968b) && AbstractC13904k.m49313a(this.f27972f, beginSignInRequest.f27972f) && AbstractC13904k.m49313a(this.f27973g, beginSignInRequest.f27973g) && AbstractC13904k.m49313a(this.f27969c, beginSignInRequest.f27969c) && this.f27970d == beginSignInRequest.f27970d && this.f27971e == beginSignInRequest.f27971e;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f27967a, this.f27968b, this.f27972f, this.f27973g, this.f27969c, Boolean.valueOf(this.f27970d));
    }

    /* renamed from: i */
    public GoogleIdTokenRequestOptions m33882i() {
        return this.f27968b;
    }

    /* renamed from: k */
    public PasskeyJsonRequestOptions m33883k() {
        return this.f27973g;
    }

    /* renamed from: t */
    public PasskeysRequestOptions m33884t() {
        return this.f27972f;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m33881d0(), i11, false);
        AbstractC14106a.m49851t(parcel, 2, m33882i(), i11, false);
        AbstractC14106a.m49853v(parcel, 3, this.f27969c, false);
        AbstractC14106a.m49834c(parcel, 4, m33885x0());
        AbstractC14106a.m49844m(parcel, 5, this.f27971e);
        AbstractC14106a.m49851t(parcel, 6, m33884t(), i11, false);
        AbstractC14106a.m49851t(parcel, 7, m33883k(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public boolean m33885x0() {
        return this.f27970d;
    }
}
