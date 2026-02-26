package ru.aliexpress.aer.module.aer.pdp.redesign.analytics;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import com.aliexpress.service.app.AbstractC8160a;
import dk.C14059a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import p599s3.C21406a;

/* loaded from: classes6.dex */
public final class CategoryViewAnalytics {

    /* renamed from: a */
    public static final CategoryViewAnalytics f61832a;

    /* renamed from: b */
    public static String f61833b;

    /* renamed from: c */
    public static List f61834c;

    /* renamed from: d */
    public static final BroadcastReceiver f61835d;

    static {
        CategoryViewAnalytics categoryViewAnalytics = new CategoryViewAnalytics();
        f61832a = categoryViewAnalytics;
        f61834c = new ArrayList();
        BroadcastReceiver broadcastReceiver = new BroadcastReceiver() { // from class: ru.aliexpress.aer.module.aer.pdp.redesign.analytics.CategoryViewAnalytics$loadCategoryReceiver$1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                Intrinsics.checkNotNullParameter(context, "context");
                Intrinsics.checkNotNullParameter(intent, "intent");
                String stringExtra = intent.getStringExtra("categoryId");
                if (stringExtra == null) {
                    stringExtra = "";
                }
                CategoryViewAnalytics.f61832a.m66771a(stringExtra);
            }
        };
        f61835d = broadcastReceiver;
        categoryViewAnalytics.m66773d();
        C21406a.m68717b(AbstractC8160a.m30717b()).m68719c(broadcastReceiver, new IntentFilter("loadCategoryIdOnPdp"));
    }

    /* renamed from: c */
    public static final String m66770c() {
        String str = f61833b;
        if (str != null && str.length() != 0) {
            String str2 = f61833b;
            Intrinsics.checkNotNull(str2);
            return str2;
        }
        StringBuilder sb2 = new StringBuilder();
        Iterator it = f61834c.iterator();
        while (it.hasNext()) {
            sb2.append((String) it.next());
            sb2.append(",");
        }
        if (sb2.length() > 0 && sb2.charAt(sb2.length() - 1) == ',') {
            sb2.deleteCharAt(sb2.length() - 1);
        }
        String string = sb2.toString();
        f61833b = string;
        Intrinsics.checkNotNull(string);
        return string;
    }

    /* renamed from: a */
    public final void m66771a(String categoryId) {
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        if (categoryId.length() == 0) {
            return;
        }
        f61833b = null;
        if (f61834c.size() < 10) {
            f61834c.add(categoryId);
            return;
        }
        while (f61834c.size() >= 10) {
            f61834c.remove(0);
        }
        f61834c.add(categoryId);
        m66772b();
    }

    /* renamed from: b */
    public final void m66772b() {
        C14059a.m49704b().m49714k("preference_category_ids", m66770c());
    }

    /* renamed from: d */
    public final void m66773d() {
        f61834c = new ArrayList();
        String strM49710g = C14059a.m49704b().m49710g("preference_category_ids", "");
        if (strM49710g == null || strM49710g.length() == 0) {
            return;
        }
        f61834c.addAll(StringsKt.split$default((CharSequence) strM49710g, new String[]{","}, false, 0, 6, (Object) null));
    }
}
