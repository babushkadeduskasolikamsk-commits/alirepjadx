package ru.mail.libverify.fetcher;

import android.app.Service;
import android.content.Intent;
import android.os.IBinder;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import lf0.AbstractC18921a;
import ru.mail.libverify.p582o0.AbstractC21222f;
import ru.mail.libverify.p582o0.AbstractC21229m;
import ru.mail.libverify.p584q0.AbstractC21235e;
import ru.mail.libverify.p584q0.EnumC21234a;

/* loaded from: classes6.dex */
public class FetcherService extends Service {

    /* renamed from: a */
    public static final /* synthetic */ int f62806a = 0;

    @Override // android.app.Service
    public final IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public final void onDestroy() {
        AbstractC15131a.m52861j("FetcherService", "service destroyed");
        super.onDestroy();
    }

    @Override // android.app.Service
    public final int onStartCommand(Intent intent, int i11, int i12) {
        super.onStartCommand(intent, i11, i12);
        AbstractC15131a.m52863l("FetcherService", "onStartCommand with action %s, extra %s", intent == null ? null : intent.getAction(), intent == null ? null : AbstractC21229m.m68273c(intent.getExtras()));
        if (intent == null || TextUtils.isEmpty(intent.getAction())) {
            try {
                AbstractC18921a.m60820c(this, AbstractC21235e.m68295a(EnumC21234a.SERVICE_FETCHER_START_WITH_CHECK, null));
            } catch (Throwable th2) {
                AbstractC21222f.m68250c("FetcherService", "failed to process fetcher start", th2);
            }
        } else {
            String action = intent.getAction();
            action.getClass();
            if (action.equals("fetcher_stop")) {
                AbstractC15131a.m52853b("FetcherService", "fetcher service has been stopped from an application");
                stopSelf();
            } else if (action.equals("fetcher_start")) {
                AbstractC15131a.m52853b("FetcherService", "fetcher service has been started from an application");
            } else {
                AbstractC21222f.m68250c("FetcherService", "illegal fetcher service action", new IllegalAccessException("illegal fetcher service action"));
                stopSelf();
            }
        }
        return 1;
    }
}
