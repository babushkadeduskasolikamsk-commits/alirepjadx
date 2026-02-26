package d20;

import android.content.Context;
import android.util.TypedValue;
import android.view.View;

/* renamed from: d20.b */
/* loaded from: classes.dex */
public abstract class AbstractC13951b {
    /* renamed from: a */
    public static TypedValue m49391a(Context context, int i11) {
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i11, typedValue, true)) {
            return typedValue;
        }
        return null;
    }

    /* renamed from: b */
    public static boolean m49392b(Context context, int i11, boolean z11) {
        TypedValue typedValueM49391a = m49391a(context, i11);
        return (typedValueM49391a == null || typedValueM49391a.type != 18) ? z11 : typedValueM49391a.data != 0;
    }

    /* renamed from: c */
    public static int m49393c(Context context, int i11, int i12) {
        TypedValue typedValueM49391a = m49391a(context, i11);
        return (typedValueM49391a == null || typedValueM49391a.type != 16) ? i12 : typedValueM49391a.data;
    }

    /* renamed from: d */
    public static int m49394d(Context context, int i11, String str) {
        return m49395e(context, i11, str).data;
    }

    /* renamed from: e */
    public static TypedValue m49395e(Context context, int i11, String str) {
        TypedValue typedValueM49391a = m49391a(context, i11);
        if (typedValueM49391a != null) {
            return typedValueM49391a;
        }
        throw new IllegalArgumentException(String.format("%1$s requires a value for the %2$s attribute to be set in your app theme. You can either set the attribute in your theme or update your theme to inherit from Theme.MaterialComponents (or a descendant).", str, context.getResources().getResourceName(i11)));
    }

    /* renamed from: f */
    public static TypedValue m49396f(View view, int i11) {
        return m49395e(view.getContext(), i11, view.getClass().getCanonicalName());
    }
}
