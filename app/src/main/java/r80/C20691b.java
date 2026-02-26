package r80;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import o80.AbstractC19602a;
import r70.AbstractC20687h;

/* renamed from: r80.b */
/* loaded from: classes4.dex */
public final class C20691b {

    /* renamed from: b */
    public static final a f60894b = new a(null);

    /* renamed from: c */
    public static final List f60895c = CollectionsKt.listOf((Object[]) new b[]{new b("com.yandex.searchapp", 0), new b("com.yandex.browser", 1), new b("ru.yandex.searchplugin", 2), new b("com.android.chrome", 1073741823)});

    /* renamed from: a */
    public final Context f60896a;

    /* renamed from: r80.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: r80.b$b */
    public static final class b {

        /* renamed from: a */
        public final String f60897a;

        /* renamed from: b */
        public final int f60898b;

        public b(String packageName, int i11) {
            Intrinsics.checkNotNullParameter(packageName, "packageName");
            this.f60897a = packageName;
            this.f60898b = i11;
        }

        /* renamed from: a */
        public final String m66194a() {
            return this.f60897a;
        }

        /* renamed from: b */
        public final int m66195b() {
            return this.f60898b;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return Intrinsics.areEqual(this.f60897a, bVar.f60897a) && this.f60898b == bVar.f60898b;
        }

        public int hashCode() {
            return (this.f60897a.hashCode() * 31) + this.f60898b;
        }

        public String toString() {
            return "PriorityPackage(packageName=" + this.f60897a + ", priorityOrder=" + this.f60898b + ")";
        }
    }

    /* renamed from: r80.b$c */
    public static final class c implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            Object obj3;
            Object next;
            ResolveInfo resolveInfo = (ResolveInfo) obj;
            Iterator it = C20691b.f60895c.iterator();
            while (true) {
                obj3 = null;
                if (!it.hasNext()) {
                    next = null;
                    break;
                }
                next = it.next();
                String strM66194a = ((b) next).m66194a();
                ActivityInfo activityInfo = resolveInfo.activityInfo;
                if (Intrinsics.areEqual(strM66194a, activityInfo != null ? activityInfo.packageName : null)) {
                    break;
                }
            }
            b bVar = (b) next;
            Integer numValueOf = Integer.valueOf(bVar != null ? bVar.m66195b() : Integer.MAX_VALUE);
            ResolveInfo resolveInfo2 = (ResolveInfo) obj2;
            Iterator it2 = C20691b.f60895c.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next2 = it2.next();
                String strM66194a2 = ((b) next2).m66194a();
                ActivityInfo activityInfo2 = resolveInfo2.activityInfo;
                if (Intrinsics.areEqual(strM66194a2, activityInfo2 != null ? activityInfo2.packageName : null)) {
                    obj3 = next2;
                    break;
                }
            }
            b bVar2 = (b) obj3;
            return ComparisonsKt.compareValues(numValueOf, Integer.valueOf(bVar2 != null ? bVar2.m66195b() : Integer.MAX_VALUE));
        }
    }

    public C20691b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f60896a = context;
    }

    /* renamed from: b */
    public final List m66189b(List list) {
        PackageManager packageManager = this.f60896a.getPackageManager();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            Intent intent = new Intent();
            intent.setAction("android.support.customtabs.action.CustomTabsService");
            intent.setPackage(((ResolveInfo) obj).activityInfo.packageName);
            Intrinsics.checkNotNull(packageManager);
            if (AbstractC20687h.m66187f(packageManager, intent, 0L, 2, null) != null) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public final List m66190c() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://yandex.ru"));
        PackageManager packageManager = this.f60896a.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return AbstractC20687h.m66183b(packageManager, intent, 131072L);
    }

    /* renamed from: d */
    public final List m66191d() {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://yandex.ru"));
        PackageManager packageManager = this.f60896a.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        return AbstractC20687h.m66184c(packageManager, intent, 0L, 2, null);
    }

    /* renamed from: e */
    public final AbstractC19602a m66192e() {
        ActivityInfo activityInfo;
        ActivityInfo activityInfo2;
        List listM66193f = m66193f(m66189b(m66190c()));
        List list = listM66193f;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((ResolveInfo) it.next()).activityInfo.packageName);
        }
        ResolveInfo resolveInfo = (ResolveInfo) CollectionsKt.firstOrNull(listM66193f);
        String str = (resolveInfo == null || (activityInfo2 = resolveInfo.activityInfo) == null) ? null : activityInfo2.packageName;
        ResolveInfo resolveInfo2 = (ResolveInfo) CollectionsKt.firstOrNull(m66193f(m66189b(m66191d())));
        String str2 = (resolveInfo2 == null || (activityInfo = resolveInfo2.activityInfo) == null) ? null : activityInfo.packageName;
        if (str == null) {
            if (str2 == null) {
                return null;
            }
            str = str2;
        }
        PackageManager packageManager = this.f60896a.getPackageManager();
        Intrinsics.checkNotNullExpressionValue(packageManager, "getPackageManager(...)");
        String packageName = this.f60896a.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        String string = AbstractC20687h.m66182a(packageManager, packageName, 128).metaData.getString("com.yandex.auth.CLIENT_ID");
        if (string == null) {
            return null;
        }
        return new C20690a(str, arrayList, string);
    }

    /* renamed from: f */
    public final List m66193f(List list) {
        return CollectionsKt.sortedWith(list, new c());
    }
}
