package mh0;

import android.content.Context;
import android.content.res.Resources;
import java.lang.reflect.InvocationTargetException;
import kotlin.jvm.internal.Intrinsics;
import ru.p590ok.tracer.base.manifest.TracerManifestUtils;

/* renamed from: mh0.a */
/* loaded from: classes6.dex */
public abstract class AbstractC19176a {
    /* renamed from: a */
    public static final String m61475a(Context context) throws IllegalAccessException, NoSuchFieldException, ClassNotFoundException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            Class<?> cls = Class.forName("ru.ok.tracer.Tracer");
            Object objInvoke = cls.getMethod("getAppToken", null).invoke(cls.getField("INSTANCE").get(null), null);
            Intrinsics.checkNotNull(objInvoke, "null cannot be cast to non-null type kotlin.String");
            return (String) objInvoke;
        } catch (Exception unused) {
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            TracerManifestUtils.m68434a(packageName);
            String strM61477c = m61477c(context, "tracer_app_token", null, 2, null);
            if (strM61477c == null || Intrinsics.areEqual(strM61477c, "0000000000000000000000000000000000000000000")) {
                return null;
            }
            return strM61477c;
        }
    }

    /* renamed from: b */
    public static final String m61476b(Context context, String name, String defPackage) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(defPackage, "defPackage");
        Resources resources = context.getResources();
        int identifier = resources.getIdentifier(name, "string", defPackage);
        if (identifier == 0) {
            return null;
        }
        return resources.getString(identifier);
    }

    /* renamed from: c */
    public static /* synthetic */ String m61477c(Context context, String str, String packageName, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
        }
        return m61476b(context, str, packageName);
    }
}
