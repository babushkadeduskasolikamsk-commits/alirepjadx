package nh0;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;
import mh0.AbstractC19176a;
import ru.p590ok.tracer.base.manifest.TracerManifestUtils;

/* renamed from: nh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC19465a {
    /* renamed from: a */
    public static final String m62401a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        String packageName = context.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
        TracerManifestUtils.m68434a(packageName);
        String strM61477c = AbstractC19176a.m61477c(context, "tracer_mapping_uuid", null, 2, null);
        if (strM61477c == null || Intrinsics.areEqual(strM61477c, "00000000-0000-0000-0000-000000000000")) {
            return null;
        }
        return strM61477c;
    }
}
