package eh0;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.text.TextUtils;
import hh0.AbstractC15131a;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import ru.mail.libverify.utils.PackageStateReceiver;

/* renamed from: eh0.b */
/* loaded from: classes6.dex */
public final class C14255b {

    /* renamed from: a */
    public final ResolveInfo f42089a;

    /* renamed from: b */
    public final PackageInfo f42090b;

    /* renamed from: c */
    public Integer f42091c;

    /* renamed from: eh0.b$a */
    public class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            C14255b c14255b = (C14255b) obj;
            C14255b c14255b2 = (C14255b) obj2;
            int iM50333c = c14255b.m50333c();
            int iM50333c2 = c14255b2.m50333c();
            int i11 = iM50333c < iM50333c2 ? -1 : iM50333c == iM50333c2 ? 0 : 1;
            if (i11 != 0) {
                return i11;
            }
            long jM50334e = c14255b.m50334e();
            long jM50334e2 = c14255b2.m50334e();
            if (jM50334e < jM50334e2) {
                return -1;
            }
            return jM50334e == jM50334e2 ? 0 : 1;
        }
    }

    public C14255b(Context context, ResolveInfo resolveInfo) {
        this.f42089a = resolveInfo;
        this.f42090b = context.getPackageManager().getPackageInfo(resolveInfo.activityInfo.packageName, 0);
    }

    /* renamed from: d */
    public static boolean m50332d(Context context, String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            Intent intent = new Intent();
            intent.setAction(PackageStateReceiver.class.getName());
            List<ResolveInfo> listQueryBroadcastReceivers = context.getPackageManager().queryBroadcastReceivers(intent, 0);
            if (listQueryBroadcastReceivers.size() == 0) {
                return true;
            }
            ArrayList arrayList = new ArrayList(listQueryBroadcastReceivers.size());
            boolean z11 = false;
            for (ResolveInfo resolveInfo : listQueryBroadcastReceivers) {
                try {
                    C14255b c14255b = new C14255b(context, resolveInfo);
                    arrayList.add(c14255b);
                    if (!z11 && TextUtils.equals(c14255b.f42090b.packageName, str)) {
                        z11 = true;
                    }
                } catch (PackageManager.NameNotFoundException e11) {
                    AbstractC15131a.m52860i("PackageInfo", e11, "failed to find info for package %s", resolveInfo);
                }
            }
            if (!z11) {
                return true;
            }
            Collections.sort(arrayList, new a());
            int size = arrayList.size();
            int i11 = -1;
            for (int i12 = 0; i12 < arrayList.size(); i12++) {
                String str2 = ((C14255b) arrayList.get(i12)).f42090b.packageName;
                if (TextUtils.equals(str2, str)) {
                    i11 = i12;
                } else if (TextUtils.equals(str2, context.getPackageName())) {
                    size = i12;
                }
            }
            return size > i11;
        } catch (Throwable th2) {
            AbstractC15131a.m52858g("PackageInfo", "failed to query packages info", th2);
            return true;
        }
    }

    /* renamed from: c */
    public final int m50333c() {
        if (this.f42091c == null) {
            ActivityInfo activityInfo = this.f42089a.activityInfo;
            if (activityInfo == null || TextUtils.isEmpty(activityInfo.nonLocalizedLabel)) {
                return 0;
            }
            String[] strArrSplit = this.f42089a.activityInfo.nonLocalizedLabel.toString().split(StringUtils.PROCESS_POSTFIX_DELIMITER);
            if (strArrSplit.length != 2) {
                return 0;
            }
            this.f42091c = Integer.valueOf(Integer.parseInt(strArrSplit[1]));
        }
        return this.f42091c.intValue();
    }

    /* renamed from: e */
    public final long m50334e() {
        return this.f42090b.lastUpdateTime;
    }

    public final String toString() {
        return "PackageInfo{name=" + this.f42090b.packageName + ", lastUpdateTime=" + this.f42090b.lastUpdateTime + ", instanceVersion=" + m50333c() + '}';
    }
}
