package androidx.work.impl;

import android.content.Context;
import android.os.Build;
import androidx.work.AbstractC2995m;
import java.io.File;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;

/* renamed from: androidx.work.impl.a0 */
/* loaded from: classes.dex */
public final class C2934a0 {

    /* renamed from: a */
    public static final C2934a0 f10631a = new C2934a0();

    /* renamed from: d */
    public static final void m13827d(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C2934a0 c2934a0 = f10631a;
        File fileM13829b = c2934a0.m13829b(context);
        if (Build.VERSION.SDK_INT < 23 || !fileM13829b.exists()) {
            return;
        }
        AbstractC2995m.m14047e().mo14050a(AbstractC2936b0.f10632a, "Migrating WorkDatabase to the no-backup directory");
        for (Map.Entry entry : c2934a0.m13831e(context).entrySet()) {
            File file = (File) entry.getKey();
            File file2 = (File) entry.getValue();
            if (file.exists()) {
                if (file2.exists()) {
                    AbstractC2995m.m14047e().mo14057k(AbstractC2936b0.f10632a, "Over-writing contents of " + file2);
                }
                AbstractC2995m.m14047e().mo14050a(AbstractC2936b0.f10632a, file.renameTo(file2) ? "Migrated " + file + "to " + file2 : "Renaming " + file + " to " + file2 + " failed");
            }
        }
    }

    /* renamed from: a */
    public final File m13828a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return Build.VERSION.SDK_INT < 23 ? m13829b(context) : m13830c(context);
    }

    /* renamed from: b */
    public final File m13829b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        File databasePath = context.getDatabasePath("androidx.work.workdb");
        Intrinsics.checkNotNullExpressionValue(databasePath, "context.getDatabasePath(WORK_DATABASE_NAME)");
        return databasePath;
    }

    /* renamed from: c */
    public final File m13830c(Context context) {
        return new File(C2933a.f10630a.m13826a(context), "androidx.work.workdb");
    }

    /* renamed from: e */
    public final Map m13831e(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (Build.VERSION.SDK_INT < 23) {
            return MapsKt.emptyMap();
        }
        File fileM13829b = m13829b(context);
        File fileM13828a = m13828a(context);
        String[] strArr = AbstractC2936b0.f10633b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt.coerceAtLeast(MapsKt.mapCapacity(strArr.length), 16));
        for (String str : strArr) {
            Pair pairM57998to = TuplesKt.m57998to(new File(fileM13829b.getPath() + str), new File(fileM13828a.getPath() + str));
            linkedHashMap.put(pairM57998to.getFirst(), pairM57998to.getSecond());
        }
        return MapsKt.plus(linkedHashMap, TuplesKt.m57998to(fileM13829b, fileM13828a));
    }
}
