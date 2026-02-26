package ru.mail.verify.core.utils;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.core.app.JobIntentService;
import androidx.core.app.VerifySafeJobIntentService;
import gf0.AbstractC14831e;
import hh0.AbstractC15131a;
import lf0.AbstractC18921a;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* loaded from: classes6.dex */
public class IntentProcessJobService extends VerifySafeJobIntentService {
    public IntentProcessJobService() {
        AbstractC15131a.m52861j("IntentProcessJobService", "service created");
    }

    /* renamed from: f */
    public static void m68368f(Context context, Intent intent) {
        AbstractC15131a.m52863l("IntentProcessJobService", "start %s (extras: %s)", intent, AbstractC21229m.m68273c(intent.getExtras()));
        new Intent(intent).setComponent(new ComponentName(context, (Class<?>) IntentProcessJobService.class));
        JobIntentService.enqueueWork(context.getApplicationContext(), (Class<?>) IntentProcessJobService.class, context.getResources().getInteger(AbstractC14831e.f43826d), intent);
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final void onDestroy() {
        AbstractC15131a.m52861j("IntentProcessJobService", "service destroyed");
        super.onDestroy();
    }

    @Override // androidx.core.app.JobIntentService
    public final void onHandleWork(Intent intent) {
        if (TextUtils.isEmpty(intent.getAction())) {
            return;
        }
        AbstractC15131a.m52863l("IntentProcessJobService", "handle %s (extras: %s)", intent, AbstractC21229m.m68273c(intent.getExtras()));
        try {
            AbstractC18921a.m60819b(this, AbstractC21235e.m68295a(EnumC21234a.valueOf(intent.getAction()), intent.getExtras()));
        } catch (IllegalArgumentException unused) {
            AbstractC15131a.m52859h("IntentProcessJobService", "there is no type %s in allowed message types", intent.getAction());
        }
    }

    @Override // androidx.core.app.JobIntentService, android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        AbstractC15131a.m52861j("IntentProcessJobService", "onStartCommand");
        return super.onStartCommand(intent, i11, i12);
    }
}
