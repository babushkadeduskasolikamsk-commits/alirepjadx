package p189ej;

import com.google.android.material.tabs.TabLayout;
import java.lang.reflect.Field;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ej.a */
/* loaded from: classes.dex */
public abstract class AbstractC14266a {
    /* renamed from: a */
    public static final Object m50345a(TabLayout tabLayout, int i11) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            Field declaredField = TabLayout.class.getDeclaredField("g");
            declaredField.setAccessible(true);
            declaredField.set(tabLayout, Integer.valueOf(i11));
            return Result.m74317constructorimpl(declaredField);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }

    /* renamed from: b */
    public static final Object m50346b(TabLayout tabLayout, int i11) {
        Intrinsics.checkNotNullParameter(tabLayout, "<this>");
        try {
            Result.Companion companion = Result.INSTANCE;
            Field declaredField = TabLayout.class.getDeclaredField("e");
            declaredField.setAccessible(true);
            declaredField.set(tabLayout, Integer.valueOf(i11));
            return Result.m74317constructorimpl(declaredField);
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            return Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
    }
}
