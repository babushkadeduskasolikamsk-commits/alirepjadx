package p697w4;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.AbstractC2995m;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: w4.t */
/* loaded from: classes3.dex */
public abstract class AbstractC22666t {

    /* renamed from: a */
    public static final String f67369a;

    static {
        String strM14049i = AbstractC2995m.m14049i("WakeLocks");
        Intrinsics.checkNotNullExpressionValue(strM14049i, "tagWithPrefix(\"WakeLocks\")");
        f67369a = strM14049i;
    }

    /* renamed from: a */
    public static final void m72206a() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C22667u c22667u = C22667u.f67370a;
        synchronized (c22667u) {
            linkedHashMap.putAll(c22667u.m72208a());
            Unit unit = Unit.INSTANCE;
        }
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            PowerManager.WakeLock wakeLock = (PowerManager.WakeLock) entry.getKey();
            String str = (String) entry.getValue();
            if (wakeLock != null && wakeLock.isHeld()) {
                AbstractC2995m.m14047e().mo14057k(f67369a, "WakeLock held for " + str);
            }
        }
    }

    /* renamed from: b */
    public static final PowerManager.WakeLock m72207b(Context context, String tag) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tag, "tag");
        Object systemService = context.getApplicationContext().getSystemService("power");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.os.PowerManager");
        String str = "WorkManager: " + tag;
        PowerManager.WakeLock wakeLock = ((PowerManager) systemService).newWakeLock(1, str);
        C22667u c22667u = C22667u.f67370a;
        synchronized (c22667u) {
        }
        Intrinsics.checkNotNullExpressionValue(wakeLock, "wakeLock");
        return wakeLock;
    }
}
