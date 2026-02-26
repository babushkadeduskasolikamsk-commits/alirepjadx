package com.google.android.play.core.review;

import android.content.Context;
import android.content.Intent;
import com.google.android.gms.tasks.Task;
import i10.AbstractC15274l;
import i10.C15270j;
import r20.AbstractC20646v;
import r20.C20633i;
import r20.C20644t;

/* renamed from: com.google.android.play.core.review.i */
/* loaded from: classes5.dex */
public final class C11161i {

    /* renamed from: c */
    public static final C20633i f34838c = new C20633i("ReviewService");

    /* renamed from: a */
    public C20644t f34839a;

    /* renamed from: b */
    public final String f34840b;

    public C11161i(Context context) {
        this.f34840b = context.getPackageName();
        if (AbstractC20646v.m66050a(context)) {
            this.f34839a = new C20644t(context, f34838c, "com.google.android.finsky.inappreviewservice.InAppReviewService", new Intent("com.google.android.finsky.BIND_IN_APP_REVIEW_SERVICE").setPackage("com.android.vending"), C11157e.f34831a, null, null);
        }
    }

    /* renamed from: a */
    public final Task m40432a() {
        C20633i c20633i = f34838c;
        c20633i.m66025d("requestInAppReview (%s)", this.f34840b);
        if (this.f34839a == null) {
            c20633i.m66023b("Play Store app is either not installed or not the official version", new Object[0]);
            return AbstractC15274l.m53185d(new ReviewException(-1));
        }
        C15270j c15270j = new C15270j();
        this.f34839a.m66044p(new C11158f(this, c15270j, c15270j), c15270j);
        return c15270j.m53167a();
    }
}
