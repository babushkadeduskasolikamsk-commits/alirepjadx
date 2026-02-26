package com.google.android.play.core.review;

import android.app.PendingIntent;

/* loaded from: classes5.dex */
final class zza extends ReviewInfo {

    /* renamed from: a */
    public final PendingIntent f34844a;

    /* renamed from: b */
    public final boolean f34845b;

    public zza(PendingIntent pendingIntent, boolean z11) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f34844a = pendingIntent;
        this.f34845b = z11;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    /* renamed from: a */
    public final PendingIntent mo40423a() {
        return this.f34844a;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    /* renamed from: b */
    public final boolean mo40424b() {
        return this.f34845b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.f34844a.equals(reviewInfo.mo40423a()) && this.f34845b == reviewInfo.mo40424b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f34844a.hashCode() ^ 1000003) * 1000003) ^ (true != this.f34845b ? 1237 : 1231);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f34844a.toString() + ", isNoOp=" + this.f34845b + "}";
    }
}
