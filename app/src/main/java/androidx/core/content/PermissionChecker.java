package androidx.core.content;

import android.content.Context;
import android.os.Process;
import androidx.annotation.RestrictTo;
import androidx.core.app.AbstractC1532f;
import androidx.core.util.AbstractC1609d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes.dex */
public abstract class PermissionChecker {

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    /* loaded from: classes3.dex */
    public @interface PermissionResult {
    }

    /* renamed from: a */
    public static int m6943a(Context context, String str, int i11, int i12, String str2) {
        if (context.checkPermission(str, i11, i12) == -1) {
            return -1;
        }
        String strM6758c = AbstractC1532f.m6758c(str);
        if (strM6758c == null) {
            return 0;
        }
        if (str2 == null) {
            String[] packagesForUid = context.getPackageManager().getPackagesForUid(i12);
            if (packagesForUid == null || packagesForUid.length <= 0) {
                return -1;
            }
            str2 = packagesForUid[0];
        }
        return ((Process.myUid() != i12 || !AbstractC1609d.m7151a(context.getPackageName(), str2)) ? AbstractC1532f.m6757b(context, strM6758c, str2) : AbstractC1532f.m6756a(context, i12, strM6758c, str2)) == 0 ? 0 : -2;
    }

    /* renamed from: b */
    public static int m6944b(Context context, String str) {
        return m6943a(context, str, Process.myPid(), Process.myUid(), context.getPackageName());
    }
}
