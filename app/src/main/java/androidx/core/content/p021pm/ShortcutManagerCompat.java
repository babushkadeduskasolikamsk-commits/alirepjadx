package androidx.core.content.p021pm;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.content.pm.ShortcutInfo;
import android.content.pm.ShortcutManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Build;
import android.os.Bundle;
import android.support.v4.media.AbstractC0272a;
import androidx.annotation.RestrictTo;
import androidx.core.content.p021pm.AbstractC1570a;
import androidx.core.graphics.drawable.IconCompat;
import androidx.core.util.AbstractC1614i;
import java.io.InputStream;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p505q2.C20349d;
import p505q2.C20350e;

/* loaded from: classes3.dex */
public abstract class ShortcutManagerCompat {

    /* renamed from: a */
    public static volatile AbstractC1570a f6177a;

    /* renamed from: b */
    public static volatile List f6178b;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface ShortcutMatchFlags {
    }

    /* renamed from: androidx.core.content.pm.ShortcutManagerCompat$a */
    public static class C1569a {
        /* renamed from: a */
        public static String m6971a(List list) {
            Iterator it = list.iterator();
            int rank = -1;
            String id2 = null;
            while (it.hasNext()) {
                ShortcutInfo shortcutInfo = (ShortcutInfo) it.next();
                if (shortcutInfo.getRank() > rank) {
                    id2 = shortcutInfo.getId();
                    rank = shortcutInfo.getRank();
                }
            }
            return id2;
        }
    }

    /* renamed from: a */
    public static boolean m6963a(Context context, ShortcutInfoCompat shortcutInfoCompat) {
        Bitmap bitmapDecodeStream;
        IconCompat iconCompat = shortcutInfoCompat.f6163h;
        if (iconCompat == null) {
            return false;
        }
        int i11 = iconCompat.f6202a;
        if (i11 != 6 && i11 != 4) {
            return true;
        }
        InputStream inputStreamM7036j = iconCompat.m7036j(context);
        if (inputStreamM7036j == null || (bitmapDecodeStream = BitmapFactory.decodeStream(inputStreamM7036j)) == null) {
            return false;
        }
        shortcutInfoCompat.f6163h = i11 == 6 ? IconCompat.m7027b(bitmapDecodeStream) : IconCompat.m7028c(bitmapDecodeStream);
        return true;
    }

    /* renamed from: b */
    public static int m6964b(Context context) {
        AbstractC1614i.m7168g(context);
        if (Build.VERSION.SDK_INT >= 25) {
            return C20350e.m65143a(context.getSystemService(C20349d.m65142a())).getMaxShortcutCountPerActivity();
        }
        return 5;
    }

    /* renamed from: c */
    public static String m6965c(List list) {
        Iterator it = list.iterator();
        int iM6950d = -1;
        String strM6948b = null;
        while (it.hasNext()) {
            ShortcutInfoCompat shortcutInfoCompat = (ShortcutInfoCompat) it.next();
            if (shortcutInfoCompat.m6950d() > iM6950d) {
                strM6948b = shortcutInfoCompat.m6948b();
                iM6950d = shortcutInfoCompat.m6950d();
            }
        }
        return strM6948b;
    }

    /* renamed from: d */
    public static List m6966d(Context context) {
        Bundle bundle;
        String string;
        if (f6178b == null) {
            ArrayList arrayList = new ArrayList();
            PackageManager packageManager = context.getPackageManager();
            Intent intent = new Intent("androidx.core.content.pm.SHORTCUT_LISTENER");
            intent.setPackage(context.getPackageName());
            Iterator<ResolveInfo> it = packageManager.queryIntentActivities(intent, 128).iterator();
            while (it.hasNext()) {
                ActivityInfo activityInfo = it.next().activityInfo;
                if (activityInfo != null && (bundle = activityInfo.metaData) != null && (string = bundle.getString("androidx.core.content.pm.shortcut_listener_impl")) != null) {
                    try {
                        AbstractC0272a.m854a(Class.forName(string, false, ShortcutManagerCompat.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context));
                        arrayList.add(null);
                    } catch (Exception unused) {
                    }
                }
            }
            if (f6178b == null) {
                f6178b = arrayList;
            }
        }
        return f6178b;
    }

    /* renamed from: e */
    public static AbstractC1570a m6967e(Context context) {
        if (f6177a == null) {
            if (Build.VERSION.SDK_INT >= 23) {
                try {
                    f6177a = (AbstractC1570a) Class.forName("androidx.sharetarget.ShortcutInfoCompatSaverImpl", false, ShortcutManagerCompat.class.getClassLoader()).getMethod("getInstance", Context.class).invoke(null, context);
                } catch (Exception unused) {
                }
            }
            if (f6177a == null) {
                f6177a = new AbstractC1570a.a();
            }
        }
        return f6177a;
    }

    /* renamed from: f */
    public static boolean m6968f(Context context, ShortcutInfoCompat shortcutInfoCompat) {
        AbstractC1614i.m7168g(context);
        AbstractC1614i.m7168g(shortcutInfoCompat);
        int i11 = Build.VERSION.SDK_INT;
        if (i11 <= 32 && shortcutInfoCompat.m6952f(1)) {
            Iterator it = m6966d(context).iterator();
            if (!it.hasNext()) {
                return true;
            }
            AbstractC0272a.m854a(it.next());
            Collections.singletonList(shortcutInfoCompat);
            throw null;
        }
        int iM6964b = m6964b(context);
        if (iM6964b == 0) {
            return false;
        }
        if (i11 <= 29) {
            m6963a(context, shortcutInfoCompat);
        }
        if (i11 >= 30) {
            C20350e.m65143a(context.getSystemService(C20349d.m65142a())).pushDynamicShortcut(shortcutInfoCompat.m6953g());
        } else if (i11 >= 25) {
            ShortcutManager shortcutManagerM65143a = C20350e.m65143a(context.getSystemService(C20349d.m65142a()));
            if (shortcutManagerM65143a.isRateLimitingActive()) {
                return false;
            }
            List<ShortcutInfo> dynamicShortcuts = shortcutManagerM65143a.getDynamicShortcuts();
            if (dynamicShortcuts.size() >= iM6964b) {
                shortcutManagerM65143a.removeDynamicShortcuts(Arrays.asList(C1569a.m6971a(dynamicShortcuts)));
            }
            shortcutManagerM65143a.addDynamicShortcuts(Arrays.asList(shortcutInfoCompat.m6953g()));
        }
        AbstractC1570a abstractC1570aM6967e = m6967e(context);
        try {
            List listM6973b = abstractC1570aM6967e.m6973b();
            if (listM6973b.size() >= iM6964b) {
                abstractC1570aM6967e.mo6975d(Arrays.asList(m6965c(listM6973b)));
            }
            abstractC1570aM6967e.mo6972a(Arrays.asList(shortcutInfoCompat));
            Iterator it2 = m6966d(context).iterator();
            if (!it2.hasNext()) {
                m6970h(context, shortcutInfoCompat.m6948b());
                return true;
            }
            AbstractC0272a.m854a(it2.next());
            Collections.singletonList(shortcutInfoCompat);
            throw null;
        } catch (Exception unused) {
            Iterator it3 = m6966d(context).iterator();
            if (!it3.hasNext()) {
                m6970h(context, shortcutInfoCompat.m6948b());
                return false;
            }
            AbstractC0272a.m854a(it3.next());
            Collections.singletonList(shortcutInfoCompat);
            throw null;
        } catch (Throwable th2) {
            Iterator it4 = m6966d(context).iterator();
            if (!it4.hasNext()) {
                m6970h(context, shortcutInfoCompat.m6948b());
                throw th2;
            }
            AbstractC0272a.m854a(it4.next());
            Collections.singletonList(shortcutInfoCompat);
            throw null;
        }
    }

    /* renamed from: g */
    public static void m6969g(Context context) {
        if (Build.VERSION.SDK_INT >= 25) {
            C20350e.m65143a(context.getSystemService(C20349d.m65142a())).removeAllDynamicShortcuts();
        }
        m6967e(context).mo6974c();
        Iterator it = m6966d(context).iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            throw null;
        }
    }

    /* renamed from: h */
    public static void m6970h(Context context, String str) {
        AbstractC1614i.m7168g(context);
        AbstractC1614i.m7168g(str);
        if (Build.VERSION.SDK_INT >= 25) {
            C20350e.m65143a(context.getSystemService(C20349d.m65142a())).reportShortcutUsed(str);
        }
        Iterator it = m6966d(context).iterator();
        if (it.hasNext()) {
            AbstractC0272a.m854a(it.next());
            Collections.singletonList(str);
            throw null;
        }
    }
}
