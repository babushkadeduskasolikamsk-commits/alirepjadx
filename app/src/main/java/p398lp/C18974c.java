package p398lp;

import android.app.Application;
import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.Settings;
import com.aliexpress.service.utils.AbstractC8190i;
import com.p117my.tracker.MyTracker;
import com.p117my.tracker.MyTrackerAttribution;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: lp.c */
/* loaded from: classes.dex */
public final class C18974c {

    /* renamed from: a */
    public static final C18974c f55312a = new C18974c();

    /* renamed from: c */
    public static final void m60872c(final Application application) {
        Intrinsics.checkNotNullParameter(application, "application");
        MyTracker.setAttributionListener(new MyTracker.AttributionListener() { // from class: lp.b
            @Override // com.my.tracker.MyTracker.AttributionListener
            public final void onReceiveAttribution(MyTrackerAttribution myTrackerAttribution) {
                C18974c.m60873d(application, myTrackerAttribution);
            }
        });
        MyTracker.getTrackerParams().setCustomParam("android_id", f55312a.m60874b(application));
        MyTracker.initTracker("15354842756394463117", application);
        MyTracker.setDebugMode(false);
        application.registerActivityLifecycleCallbacks(new C18972a());
    }

    /* renamed from: d */
    public static final void m60873d(Application application, MyTrackerAttribution myTrackerAttribution) {
        Intrinsics.checkNotNullParameter(myTrackerAttribution, "myTrackerAttribution");
        String deeplink = myTrackerAttribution.getDeeplink();
        AbstractC8190i.m30863a("MyTracker", "DEEPLINK: " + deeplink, new Object[0]);
        application.startActivity(new Intent("android.intent.action.VIEW", Uri.parse(deeplink)).setPackage(application.getPackageName()).addFlags(268435456));
    }

    /* renamed from: b */
    public final String m60874b(Context context) {
        Object objM74317constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            ContentResolver contentResolver = context.getContentResolver();
            objM74317constructorimpl = Result.m74317constructorimpl(contentResolver != null ? Settings.Secure.getString(contentResolver, "android_id") : null);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        return (String) (Result.m74323isFailureimpl(objM74317constructorimpl) ? null : objM74317constructorimpl);
    }
}
