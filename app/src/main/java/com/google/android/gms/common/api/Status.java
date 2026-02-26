package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.ActivityOptions;
import android.app.PendingIntent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import d00.AbstractC13904k;
import d00.AbstractC13910m;
import e00.AbstractC14106a;
import n00.AbstractC19281o;

@SafeParcelable.Class
/* loaded from: classes.dex */
public final class Status extends AbstractSafeParcelable implements InterfaceC8914h, ReflectedParcelable {

    /* renamed from: a */
    public final int f28140a;

    /* renamed from: b */
    public final String f28141b;

    /* renamed from: c */
    public final PendingIntent f28142c;

    /* renamed from: d */
    public final ConnectionResult f28143d;

    /* renamed from: e */
    public static final Status f28132e = new Status(-1);

    /* renamed from: f */
    public static final Status f28133f = new Status(0);

    /* renamed from: g */
    public static final Status f28134g = new Status(14);

    /* renamed from: h */
    public static final Status f28135h = new Status(8);

    /* renamed from: i */
    public static final Status f28136i = new Status(15);

    /* renamed from: j */
    public static final Status f28137j = new Status(16);

    /* renamed from: k */
    public static final Status f28138k = new Status(17);

    /* renamed from: l */
    public static final Status f28139l = new Status(18);

    @NonNull
    public static final Parcelable.Creator<Status> CREATOR = new C8922n();

    public Status(int i11, String str, PendingIntent pendingIntent, ConnectionResult connectionResult) {
        this.f28140a = i11;
        this.f28141b = str;
        this.f28142c = pendingIntent;
        this.f28143d = connectionResult;
    }

    /* renamed from: Q0 */
    public boolean m34007Q0() {
        return this.f28140a <= 0;
    }

    /* renamed from: Y0 */
    public void m34008Y0(Activity activity, int i11) throws IntentSender.SendIntentException {
        if (m34014x0()) {
            Bundle bundle = AbstractC19281o.m61941j() ? ActivityOptions.makeBasic().setPendingIntentBackgroundActivityStartMode(1).toBundle() : null;
            PendingIntent pendingIntent = this.f28142c;
            AbstractC13910m.m49335l(pendingIntent);
            activity.startIntentSenderForResult(pendingIntent.getIntentSender(), i11, null, 0, 0, 0, bundle);
        }
    }

    /* renamed from: d0 */
    public String m34009d0() {
        return this.f28141b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof Status)) {
            return false;
        }
        Status status = (Status) obj;
        return this.f28140a == status.f28140a && AbstractC13904k.m49313a(this.f28141b, status.f28141b) && AbstractC13904k.m49313a(this.f28142c, status.f28142c) && AbstractC13904k.m49313a(this.f28143d, status.f28143d);
    }

    @Override // com.google.android.gms.common.api.InterfaceC8914h
    public Status getStatus() {
        return this;
    }

    public int hashCode() {
        return AbstractC13904k.m49314b(Integer.valueOf(this.f28140a), this.f28141b, this.f28142c, this.f28143d);
    }

    /* renamed from: i */
    public ConnectionResult m34010i() {
        return this.f28143d;
    }

    /* renamed from: k */
    public PendingIntent m34011k() {
        return this.f28142c;
    }

    /* renamed from: t */
    public int m34012t() {
        return this.f28140a;
    }

    public String toString() {
        AbstractC13904k.a aVarM49315c = AbstractC13904k.m49315c(this);
        aVarM49315c.m49316a("statusCode", m34013u1());
        aVarM49315c.m49316a("resolution", this.f28142c);
        return aVarM49315c.toString();
    }

    /* renamed from: u1 */
    public final String m34013u1() {
        String str = this.f28141b;
        return str != null ? str : AbstractC8908b.m34039a(this.f28140a);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i11) {
        int iM49832a = AbstractC14106a.m49832a(parcel);
        AbstractC14106a.m49844m(parcel, 1, m34012t());
        AbstractC14106a.m49853v(parcel, 2, m34009d0(), false);
        AbstractC14106a.m49851t(parcel, 3, this.f28142c, i11, false);
        AbstractC14106a.m49851t(parcel, 4, m34010i(), i11, false);
        AbstractC14106a.m49833b(parcel, iM49832a);
    }

    /* renamed from: x0 */
    public boolean m34014x0() {
        return this.f28142c != null;
    }

    public Status(int i11) {
        this(i11, (String) null);
    }

    public Status(ConnectionResult connectionResult, String str) {
        this(connectionResult, str, 17);
    }

    public Status(int i11, String str) {
        this(i11, str, (PendingIntent) null);
    }

    public Status(ConnectionResult connectionResult, String str, int i11) {
        this(i11, str, connectionResult.m33988t(), connectionResult);
    }

    public Status(int i11, String str, PendingIntent pendingIntent) {
        this(i11, str, pendingIntent, null);
    }
}
