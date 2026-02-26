package ru.mail.verify.core.utils;

import android.app.IntentService;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import lf0.AbstractC18921a;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* loaded from: classes6.dex */
public class IntentProcessService extends IntentService {
    public IntentProcessService() {
        super("IntentProcessService");
        setIntentRedelivery(true);
    }

    /* renamed from: a */
    public static void m68369a(Context context, Intent intent) {
        AbstractC15131a.m52863l("IntentProcessService", "start %s (extras: %s)", intent, AbstractC21229m.m68273c(intent.getExtras()));
        Intent intent2 = new Intent(intent);
        intent2.setComponent(new ComponentName(context, (Class<?>) IntentProcessService.class));
        try {
            context.startService(intent2);
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("IntentProcessService", "failed to start settings service", th2);
        }
    }

    @Override // android.app.IntentService
    public final void onHandleIntent(Intent intent) {
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            return;
        }
        AbstractC15131a.m52863l("IntentProcessService", "handle %s (extras: %s)", intent, AbstractC21229m.m68273c(intent.getExtras()));
        try {
            AbstractC18921a.m60819b(this, AbstractC21235e.m68295a(EnumC21234a.valueOf(intent.getAction()), intent.getExtras()));
        } catch (IllegalArgumentException unused) {
            AbstractC15131a.m52859h("IntentProcessService", "there is no type %s in allowed message types", intent.getAction());
        }
    }
}
