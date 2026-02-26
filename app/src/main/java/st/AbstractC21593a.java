package st;

import android.app.ActivityManager;
import android.app.Application;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import com.aliexpress.service.app.AbstractC8160a;

/* renamed from: st.a */
/* loaded from: classes4.dex */
public abstract class AbstractC21593a {
    /* renamed from: a */
    public static Drawable m69261a(Resources resources, int i11, ResolveInfo resolveInfo) {
        Drawable drawableForDensity = null;
        for (int i12 = 0; i12 <= 1 && drawableForDensity == null; i12++) {
            try {
                int launcherLargeIconDensity = ((ActivityManager) AbstractC8160a.m30717b().getSystemService("activity")).getLauncherLargeIconDensity();
                drawableForDensity = launcherLargeIconDensity != -1 ? resources.getDrawableForDensity(i11, launcherLargeIconDensity) : resolveInfo.loadIcon(AbstractC8160a.m30717b().getPackageManager());
            } catch (Resources.NotFoundException e11) {
                e11.printStackTrace();
            } catch (OutOfMemoryError e12) {
                e12.printStackTrace();
                ((Application) AbstractC8160a.m30717b()).onLowMemory();
            }
        }
        return drawableForDensity;
    }

    /* renamed from: b */
    public static Drawable m69262b(ResolveInfo resolveInfo) {
        String str;
        Drawable drawableM69261a;
        if (resolveInfo == null) {
            return null;
        }
        PackageManager packageManager = AbstractC8160a.m30717b().getPackageManager();
        try {
            str = resolveInfo.resolvePackageName;
        } catch (PackageManager.NameNotFoundException unused) {
        }
        if (str != null && resolveInfo.icon != 0 && (drawableM69261a = m69261a(packageManager.getResourcesForApplication(str), resolveInfo.icon, resolveInfo)) != null) {
            return drawableM69261a;
        }
        int iconResource = resolveInfo.getIconResource();
        if (iconResource != 0) {
            Drawable drawableM69261a2 = m69261a(packageManager.getResourcesForApplication(resolveInfo.activityInfo.packageName), iconResource, resolveInfo);
            if (drawableM69261a2 != null) {
                return drawableM69261a2;
            }
        }
        return resolveInfo.loadIcon(packageManager);
    }
}
