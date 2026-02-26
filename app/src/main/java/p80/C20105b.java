package p80;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.os.Bundle;
import android.text.TextUtils;
import f80.C14454a;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o80.AbstractC19602a;
import q80.C20401a;
import r70.AbstractC20687h;
import r70.C20686g;
import u80.C22056a;

/* renamed from: p80.b */
/* loaded from: classes4.dex */
public final class C20105b {

    /* renamed from: d */
    public static final a f59015d = new a(null);

    /* renamed from: a */
    public final Context f59016a;

    /* renamed from: b */
    public final PackageManager f59017b;

    /* renamed from: c */
    public final List f59018c;

    /* renamed from: p80.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final int m64477b(int i11) {
            return Math.max(i11, 74306);
        }

        public a() {
        }
    }

    public C20105b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f59016a = context;
        PackageManager packageManager = context.getPackageManager();
        this.f59017b = packageManager;
        Intent intent = new Intent("com.yandex.passport.action.YA_PAY");
        Intrinsics.checkNotNullExpressionValue(packageManager, "packageManager");
        this.f59018c = AbstractC20687h.m66183b(packageManager, intent, 128L);
    }

    /* renamed from: a */
    public final C20401a m64474a(int i11, C14454a c14454a) {
        Object next;
        Bundle bundle;
        try {
            Iterator it = this.f59018c.iterator();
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
            if (!applicationInfo.enabled || (bundle = applicationInfo.metaData) == null || !bundle.containsKey("com.yandex.auth.VERSION") || !bundle.containsKey("com.yandex.auth.INTERNAL_VERSION")) {
                return null;
            }
            C22056a c22056a = C22056a.f65541a;
            PackageManager packageManager = this.f59017b;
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
                        int i12 = bundle.getInt("com.yandex.auth.INTERNAL_VERSION");
                        if (i12 < f59015d.m64477b(c14454a.m50886b())) {
                            return null;
                        }
                        String packageName2 = resolveInfo.activityInfo.packageName;
                        Intrinsics.checkNotNullExpressionValue(packageName2, "packageName");
                        return new C20401a(packageName2, i12, i11);
                    }
                }
            }
            return null;
        } catch (Exception e11) {
            C20686g.f60888a.m66181e("YANDEX_PAY", "Error resolving AM host '" + c14454a.m50888d() + "': " + e11.getMessage());
            return null;
        }
    }

    /* renamed from: b */
    public final AbstractC19602a m64475b(int i11, C14454a requiredHostApp) {
        Intrinsics.checkNotNullParameter(requiredHostApp, "requiredHostApp");
        C20401a c20401aM64474a = m64474a(i11, requiredHostApp);
        if (c20401aM64474a == null) {
            return null;
        }
        PackageManager packageManager = this.f59017b;
        Intrinsics.checkNotNullExpressionValue(packageManager, "packageManager");
        String packageName = this.f59016a.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String string = AbstractC20687h.m66182a(packageManager, packageName, 128).metaData.getString("com.yandex.auth.CLIENT_ID");
        if (string == null) {
            return null;
        }
        return new C20104a(c20401aM64474a, CollectionsKt.emptyList(), string);
    }
}
