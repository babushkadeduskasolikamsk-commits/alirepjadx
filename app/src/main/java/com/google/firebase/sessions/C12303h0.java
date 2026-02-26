package com.google.firebase.sessions;

import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Messenger;
import android.os.Process;
import android.util.Log;
import kotlin.Unit;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: com.google.firebase.sessions.h0 */
/* loaded from: classes5.dex */
public final class C12303h0 implements InterfaceC12301g0 {

    /* renamed from: b */
    public static final a f37031b = new a(null);

    /* renamed from: a */
    public final Context f37032a;

    /* renamed from: com.google.firebase.sessions.h0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C12303h0(Context appContext) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        this.f37032a = appContext;
    }

    @Override // com.google.firebase.sessions.InterfaceC12301g0
    /* renamed from: a */
    public void mo44461a(Messenger callback, ServiceConnection serviceConnection) {
        boolean zBindService;
        Intrinsics.checkNotNullParameter(callback, "callback");
        Intrinsics.checkNotNullParameter(serviceConnection, "serviceConnection");
        Intent intent = new Intent(this.f37032a, (Class<?>) SessionLifecycleService.class);
        intent.setAction(String.valueOf(Process.myPid()));
        intent.putExtra("ClientCallbackMessenger", callback);
        intent.setPackage(this.f37032a.getPackageName());
        try {
            zBindService = this.f37032a.bindService(intent, serviceConnection, 65);
        } catch (SecurityException unused) {
            zBindService = false;
        }
        if (zBindService) {
            return;
        }
        m44462b(this.f37032a, serviceConnection);
    }

    /* renamed from: b */
    public final Object m44462b(Context context, ServiceConnection serviceConnection) {
        try {
            context.unbindService(serviceConnection);
            return Unit.INSTANCE;
        } catch (IllegalArgumentException e11) {
            return Integer.valueOf(Log.w("LifecycleServiceBinder", "Session lifecycle service binding failed.", e11));
        }
    }
}
