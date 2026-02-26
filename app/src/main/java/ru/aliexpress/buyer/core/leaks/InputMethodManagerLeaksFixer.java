package ru.aliexpress.buyer.core.leaks;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Build;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import java.lang.reflect.Field;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s30.C21415i;

/* loaded from: classes6.dex */
public final class InputMethodManagerLeaksFixer {

    /* renamed from: a */
    public static final InputMethodManagerLeaksFixer f61930a = new InputMethodManagerLeaksFixer();

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lru/aliexpress/buyer/core/leaks/InputMethodManagerLeaksFixer$LeakFixFailedException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "<init>", "(Ljava/lang/String;)V", "activity_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class LeakFixFailedException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LeakFixFailedException(@NotNull String message) {
            super(message);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: a */
    public final Activity m66828a(View view) {
        for (Context context = view.getContext(); context instanceof ContextWrapper; context = ((ContextWrapper) context).getBaseContext()) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
        }
        return null;
    }

    /* renamed from: b */
    public final void m66829b(Activity activity, InputMethodManager inputMethodManager) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        Field declaredField = inputMethodManager.getClass().getDeclaredField("mCurRootView");
        declaredField.setAccessible(true);
        Object obj = declaredField.get(inputMethodManager);
        View view = obj instanceof View ? (View) obj : null;
        if (Intrinsics.areEqual(view != null ? m66828a(view) : null, activity) || Intrinsics.areEqual(activity.getWindow().getDecorView(), view)) {
            declaredField.set(inputMethodManager, null);
        }
    }

    /* renamed from: c */
    public final void m66830c(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (Build.VERSION.SDK_INT >= 29) {
            return;
        }
        try {
            Object systemService = activity.getSystemService("input_method");
            Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.view.inputmethod.InputMethodManager");
            m66829b(activity, (InputMethodManager) systemService);
        } catch (Throwable th2) {
            th2.printStackTrace();
            C21415i c21415iM68740b = C21415i.m68740b();
            Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
            AbstractC4882b.m20318f(c21415iM68740b, new LeakFixFailedException("Fix mCurRootView leak failed: " + th2.getMessage()), null, 2, null);
        }
    }
}
