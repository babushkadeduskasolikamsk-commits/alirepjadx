package tf0;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import hh0.AbstractC15131a;
import ru.mail.libverify.fetcher.FetcherJobService;
import ru.mail.libverify.fetcher.FetcherService;

/* renamed from: tf0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC21855a {
    /* renamed from: a */
    public static void m69836a(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            int i11 = FetcherService.f62806a;
            AbstractC15131a.m52853b("FetcherService", "fetcher start requested");
            Intent intent = new Intent(context, (Class<?>) FetcherService.class);
            intent.setAction("fetcher_start");
            try {
                context.startService(intent);
                return;
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("FetcherService", "failed to start fetcher service", th2);
                return;
            }
        }
        if (FetcherJobService.m67889a(context)) {
            return;
        }
        int i12 = FetcherService.f62806a;
        AbstractC15131a.m52853b("FetcherService", "fetcher start requested");
        Intent intent2 = new Intent(context, (Class<?>) FetcherService.class);
        intent2.setAction("fetcher_start");
        try {
            context.startService(intent2);
        } catch (Throwable th3) {
            AbstractC15131a.m52858g("FetcherService", "failed to start fetcher service", th3);
        }
    }

    /* renamed from: b */
    public static void m69837b(Context context) {
        if (Build.VERSION.SDK_INT < 26) {
            int i11 = FetcherService.f62806a;
            AbstractC15131a.m52853b("FetcherService", "fetcher stop requested");
            Intent intent = new Intent(context, (Class<?>) FetcherService.class);
            intent.setAction("fetcher_stop");
            try {
                context.startService(intent);
                return;
            } catch (Throwable th2) {
                AbstractC15131a.m52858g("FetcherService", "failed to stop fetcher service", th2);
                return;
            }
        }
        if (FetcherJobService.m67890b(context)) {
            return;
        }
        int i12 = FetcherService.f62806a;
        AbstractC15131a.m52853b("FetcherService", "fetcher stop requested");
        Intent intent2 = new Intent(context, (Class<?>) FetcherService.class);
        intent2.setAction("fetcher_stop");
        try {
            context.startService(intent2);
        } catch (Throwable th3) {
            AbstractC15131a.m52858g("FetcherService", "failed to stop fetcher service", th3);
        }
    }
}
