package p299ii;

import android.util.Log;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ii.a */
/* loaded from: classes4.dex */
public final class C15399a {

    /* renamed from: a */
    public static final C15399a f45481a = new C15399a();

    /* renamed from: a */
    public final void m53463a(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Object systemService = view.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        } catch (Throwable th2) {
            Log.e("KeyboardUtils", "Cannot hide key board", th2);
        }
    }

    /* renamed from: b */
    public final void m53464b(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        try {
            Object systemService = view.getContext().getSystemService("input_method");
            InputMethodManager inputMethodManager = systemService instanceof InputMethodManager ? (InputMethodManager) systemService : null;
            if (inputMethodManager != null) {
                inputMethodManager.showSoftInput(view, 1);
            }
        } catch (Throwable th2) {
            Log.e("KeyboardUtils", "Cannot show key board", th2);
        }
    }
}
