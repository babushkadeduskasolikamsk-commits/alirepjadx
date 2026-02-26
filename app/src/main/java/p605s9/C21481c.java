package p605s9;

import android.content.Context;
import android.content.pm.PackageManager;
import android.os.Bundle;
import android.text.TextUtils;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import p548r9.C20695d;

/* renamed from: s9.c */
/* loaded from: classes.dex */
public class C21481c {

    /* renamed from: a */
    public static C21481c f63682a;

    public C21481c(Context context) {
        String[] strArrSplit;
        if (context == null) {
            return;
        }
        try {
            Bundle bundle = context.getPackageManager().getApplicationInfo(context.getPackageName(), 1152).metaData;
            Set<String> setKeySet = bundle.keySet();
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(setKeySet);
            Collections.sort(arrayList);
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                String str = (String) it.next();
                if (str != null && (strArrSplit = str.split(StringUtils.PROCESS_POSTFIX_DELIMITER)) != null && strArrSplit.length >= 2) {
                    if ("$classPath".equals(strArrSplit[0])) {
                        String str2 = strArrSplit[1];
                        String string = bundle.getString(str);
                        if (TextUtils.isEmpty(string) && strArrSplit.length >= 3) {
                            string = strArrSplit[2];
                        }
                        if (!TextUtils.isEmpty(string)) {
                            AbstractC21482d.m68940d(str2, string.replace("$classPath:", ""));
                        }
                    } else if ("$modulePath".equals(strArrSplit[0])) {
                        String string2 = bundle.getString(str);
                        if (TextUtils.isEmpty(string2) && strArrSplit.length >= 3) {
                            string2 = strArrSplit[2];
                        }
                        if (!TextUtils.isEmpty(string2) && C21480b.m68931a().m68933c(string2) == null && C20695d.m66198f().m66204e() != null) {
                            C20695d.m66198f().m66204e().mo29177a(string2);
                        }
                    }
                }
            }
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
    }

    /* renamed from: a */
    public static C21481c m68935a(Context context) {
        if (f63682a == null) {
            synchronized (C21481c.class) {
                try {
                    if (f63682a == null) {
                        if (context == null) {
                            f63682a = null;
                        } else {
                            f63682a = new C21481c(context);
                        }
                    }
                } finally {
                }
            }
        }
        return f63682a;
    }

    /* renamed from: b */
    public void m68936b() {
    }
}
