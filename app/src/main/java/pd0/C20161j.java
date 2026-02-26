package pd0;

import android.app.Activity;
import android.os.Bundle;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: pd0.j */
/* loaded from: classes6.dex */
public final class C20161j extends AbstractC20154c {

    /* renamed from: a */
    public final String f59120a;

    /* renamed from: b */
    public final Activity f59121b;

    /* renamed from: c */
    public final C20159h f59122c;

    public C20161j(String key, Activity targetActivity, C20159h callbackHolder) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(targetActivity, "targetActivity");
        Intrinsics.checkNotNullParameter(callbackHolder, "callbackHolder");
        this.f59120a = key;
        this.f59121b = targetActivity;
        this.f59122c = callbackHolder;
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Intrinsics.areEqual(activity, this.f59121b)) {
            activity.getApplication().unregisterActivityLifecycleCallbacks(this);
        }
    }

    @Override // pd0.AbstractC20154c, android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle outState) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(outState, "outState");
        if (Intrinsics.areEqual(activity, this.f59121b)) {
            outState.putInt(AbstractC20156e.m64601c(this.f59120a), this.f59122c.m64610b());
        }
    }
}
