package e60;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.widget.Toast;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: e60.a */
/* loaded from: classes5.dex */
public abstract class AbstractC14172a {
    /* renamed from: a */
    public static final void m50125a(Context context, int i11) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Toast.makeText(context, i11, 0).show();
    }

    /* renamed from: b */
    public static final Activity m50126b(Context context) {
        boolean z11;
        Intrinsics.checkNotNullParameter(context, "<this>");
        while (true) {
            z11 = context instanceof Activity;
            if (z11 || !(context instanceof ContextWrapper)) {
                break;
            }
            context = ((ContextWrapper) context).getBaseContext();
            Intrinsics.checkNotNullExpressionValue(context, "context.baseContext");
        }
        if (z11) {
            return (Activity) context;
        }
        return null;
    }
}
