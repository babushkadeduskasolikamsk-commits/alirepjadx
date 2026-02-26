package com.google.android.play.core.review;

import android.app.Activity;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.tasks.Task;
import com.google.android.play.core.common.PlayCoreDialogWrapperActivity;
import i10.AbstractC15274l;
import i10.C15270j;

/* renamed from: com.google.android.play.core.review.d */
/* loaded from: classes5.dex */
public final class C11156d implements InterfaceC11153a {

    /* renamed from: a */
    public final C11161i f34829a;

    /* renamed from: b */
    public final Handler f34830b = new Handler(Looper.getMainLooper());

    public C11156d(C11161i c11161i) {
        this.f34829a = c11161i;
    }

    @Override // com.google.android.play.core.review.InterfaceC11153a
    /* renamed from: a */
    public final Task mo40425a() {
        return this.f34829a.m40432a();
    }

    @Override // com.google.android.play.core.review.InterfaceC11153a
    /* renamed from: b */
    public final Task mo40426b(Activity activity, ReviewInfo reviewInfo) {
        if (reviewInfo.mo40424b()) {
            return AbstractC15274l.m53186e(null);
        }
        Intent intent = new Intent(activity, (Class<?>) PlayCoreDialogWrapperActivity.class);
        intent.putExtra("confirmation_intent", reviewInfo.mo40423a());
        intent.putExtra("window_flags", activity.getWindow().getDecorView().getWindowSystemUiVisibility());
        C15270j c15270j = new C15270j();
        intent.putExtra("result_receiver", new zzc(this, this.f34830b, c15270j));
        activity.startActivity(intent);
        return c15270j.m53167a();
    }
}
