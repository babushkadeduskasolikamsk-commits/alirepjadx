package tn;

import android.content.Context;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: tn.c */
/* loaded from: classes.dex */
public final class C21907c {

    /* renamed from: a */
    public static final C21907c f65232a = new C21907c();

    /* renamed from: a */
    public static final void m69961a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences("SearchPreferences", 0).edit().remove("appliedFiltersQueryParam").apply();
    }

    /* renamed from: b */
    public static final void m69962b(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        context.getSharedPreferences("SearchPreferences", 0).edit().remove("enableMainSwitcher").apply();
    }
}
