package v80;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import f80.C14454a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o80.AbstractC19602a;
import r70.AbstractC20687h;
import r70.C20686g;
import u80.C22056a;
import w80.C22711c;

/* renamed from: v80.b */
/* loaded from: classes4.dex */
public final class C22437b {

    /* renamed from: d */
    public static final a f66669d = new a(null);

    /* renamed from: a */
    public final Set f66670a;

    /* renamed from: b */
    public final PackageManager f66671b;

    /* renamed from: c */
    public final List f66672c;

    /* renamed from: v80.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final int m71620b(int i11, Set set) {
            return set.isEmpty() ^ true ? Math.max(i11, 5) : i11;
        }

        public a() {
        }
    }

    public C22437b(Context context, Set requiredFeatureFlags) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(requiredFeatureFlags, "requiredFeatureFlags");
        this.f66670a = requiredFeatureFlags;
        PackageManager packageManager = context.getPackageManager();
        this.f66671b = packageManager;
        Intent intent = new Intent("com.yandex.pay.PAYMENT");
        Intrinsics.checkNotNullExpressionValue(packageManager, "packageManager");
        this.f66672c = AbstractC20687h.m66183b(packageManager, intent, 128L);
    }

    /* renamed from: a */
    public final C22711c m71616a(int i11, C14454a c14454a) {
        Object next;
        Bundle bundle;
        try {
            Iterator it = this.f66672c.iterator();
            while (true) {
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                if (TextUtils.equals(c14454a.m50888d(), ((ResolveInfo) next).activityInfo.applicationInfo.packageName)) {
                    break;
                }
            }
            ResolveInfo resolveInfo = (ResolveInfo) next;
            if (resolveInfo == null) {
                return null;
            }
            ApplicationInfo applicationInfo = resolveInfo.activityInfo.applicationInfo;
            if (!applicationInfo.enabled || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("com.yandex.pay.VERSION")) {
                return null;
            }
            C22056a c22056a = C22056a.f65541a;
            PackageManager packageManager = this.f66671b;
            Intrinsics.checkNotNullExpressionValue(packageManager, "packageManager");
            String packageName = applicationInfo.packageName;
            Intrinsics.checkNotNullExpressionValue(packageName, "packageName");
            List listM70311a = c22056a.m70311a(packageManager, packageName);
            if (listM70311a == null) {
                return null;
            }
            List listM50885a = c14454a.m50885a();
            if (!(listM50885a instanceof Collection) || !listM50885a.isEmpty()) {
                Iterator it2 = listM50885a.iterator();
                while (it2.hasNext()) {
                    if (listM70311a.contains((String) it2.next())) {
                        int i12 = bundle.getInt("com.yandex.pay.VERSION");
                        if (i12 < f66669d.m71620b(c14454a.m50887c(), this.f66670a)) {
                            return null;
                        }
                        ActivityInfo activityInfo = resolveInfo.activityInfo;
                        Intrinsics.checkNotNullExpressionValue(activityInfo, "activityInfo");
                        Intent intentM71618c = m71618c(activityInfo);
                        String packageName2 = resolveInfo.activityInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                        return new C22711c(intentM71618c, packageName2, i12, i11);
                    }
                }
            }
            return null;
        } catch (Exception e11) {
            C20686g.f60888a.m66181e("YANDEX_PAY", "Error resolving Pay host '" + c14454a.m50888d() + "': " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public final AbstractC19602a m71617b(int i11, C14454a requiredHostApp) {
        Intrinsics.checkNotNullParameter(requiredHostApp, "requiredHostApp");
        C22711c c22711cM71616a = m71616a(i11, requiredHostApp);
        if (c22711cM71616a != null) {
            return new C22436a(c22711cM71616a, CollectionsKt.emptyList(), this.f66670a);
        }
        return null;
    }

    /* renamed from: c */
    public final Intent m71618c(ActivityInfo activityInfo) {
        Intent intent = new Intent("com.yandex.pay.PAYMENT");
        intent.addCategory("android.intent.category.DEFAULT");
        intent.setComponent(new ComponentName(activityInfo.applicationInfo.packageName, activityInfo.name));
        return intent;
    }
}
