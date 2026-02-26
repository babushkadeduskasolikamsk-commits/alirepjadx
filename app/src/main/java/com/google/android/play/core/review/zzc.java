package com.google.android.play.core.review;

import android.os.Bundle;
import android.os.Handler;
import android.os.ResultReceiver;
import i10.C15270j;

/* loaded from: classes5.dex */
final class zzc extends ResultReceiver {

    /* renamed from: a */
    public final /* synthetic */ C15270j f34846a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zzc(C11156d c11156d, Handler handler, C15270j c15270j) {
        super(handler);
        this.f34846a = c15270j;
    }

    @Override // android.os.ResultReceiver
    public final void onReceiveResult(int i11, Bundle bundle) {
        this.f34846a.m53171e(null);
    }
}
