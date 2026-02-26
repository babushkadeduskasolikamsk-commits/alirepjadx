package p271hi;

import android.app.Activity;
import android.net.Uri;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: hi.a */
/* loaded from: classes4.dex */
public abstract class AbstractC15137a {
    /* renamed from: a */
    public static final String m52868a(Activity activity, String key) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        String stringExtra = activity.getIntent().getStringExtra(key);
        if (stringExtra != null) {
            return stringExtra;
        }
        Uri data = activity.getIntent().getData();
        if (data != null) {
            return data.getQueryParameter(key);
        }
        return null;
    }
}
