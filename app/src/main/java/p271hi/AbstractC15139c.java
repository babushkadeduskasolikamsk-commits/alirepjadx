package p271hi;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hi.c */
/* loaded from: classes.dex */
public abstract class AbstractC15139c {
    /* renamed from: a */
    public static final Activity m52870a(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        do {
            Activity activity = context instanceof Activity ? (Activity) context : null;
            if (activity != null) {
                return activity;
            }
            ContextWrapper contextWrapper = context instanceof ContextWrapper ? (ContextWrapper) context : null;
            if (contextWrapper == null) {
                break;
            }
            context = contextWrapper.getBaseContext();
        } while (context != null);
        return null;
    }

    /* renamed from: b */
    public static final Activity m52871b(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Activity activityM52870a = m52870a(context);
        Intrinsics.checkNotNull(activityM52870a);
        return activityM52870a;
    }
}
