package com.google.android.gms.auth.api.identity;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import e00.AbstractC14106a;
import java.util.List;
import tz.C21959f;

@SafeParcelable.Class
/* loaded from: classes5.dex */
public class SaveAccountLinkingTokenRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<SaveAccountLinkingTokenRequest> CREATOR = new C21959f();

    /* renamed from: a */
    public final PendingIntent f28000a;

    /* renamed from: b */
    public final String f28001b;

    /* renamed from: c */
    public final String f28002c;

    /* renamed from: d */
    public final List f28003d;

    /* renamed from: e */
    public final String f28004e;

    /* renamed from: f */
    public final int f28005f;

    public SaveAccountLinkingTokenRequest(PendingIntent pendingIntent, String str, String str2, List list, String str3, int i11) {
        this.f28000a = pendingIntent;
        this.f28001b = str;
        this.f28002c = str2;
        this.f28003d = list;
        this.f28004e = str3;
        this.f28005f = i11;
    }

    /* renamed from: d0 */
    public String m33910d0() {
        return this.f28001b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof SaveAccountLinkingTokenRequest)) {
            return false;
        }
        SaveAccountLinkingTokenRequest saveAccountLinkingTokenRequest = (SaveAccountLinkingTokenRequest) obj;
        return this.f28003d.size() == saveAccountLinkingTokenRequest.f28003d.size() && this.f28003d.containsAll(saveAccountLinkingTokenRequest.f28003d) && AbstractC13904k.m49313a(this.f28000a, saveAccountLinkingTokenRequest.f28000a) && AbstractC13904k.m49313a(this.f28001b, saveAccountLinkingTokenRequest.f28001b) && AbstractC13904k.m49313a(this.f28002c, saveAccountLinkingTokenRequest.f28002c) && AbstractC13904k.m49313a(this.f28004e, saveAccountLinkingTokenRequest.f28004e) && this.f28005f == saveAccountLinkingTokenRequest.f28005f;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(this.f28000a, this.f28001b, this.f28002c, this.f28003d, this.f28004e);
    }

    /* renamed from: i */
    public PendingIntent m33911i() {
        return this.f28000a;
    }

    /* renamed from: k */
    public List m33912k() {
        return this.f28003d;
    }

    /* renamed from: t */
    public String m33913t() {
        return this.f28002c;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49851t(parcel, 1, m33911i(), i11, false);
        AbstractC14106a.m49853v(parcel, 2, m33910d0(), false);
        AbstractC14106a.m49853v(parcel, 3, m33913t(), false);
        AbstractC14106a.m49855x(parcel, 4, m33912k(), false);
        AbstractC14106a.m49853v(parcel, 5, this.f28004e, false);
        AbstractC14106a.m49844m(parcel, 6, this.f28005f);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }
}
