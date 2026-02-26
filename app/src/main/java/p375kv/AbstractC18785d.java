package p375kv;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import androidx.core.content.res.AbstractC1576a;
import p404m0.AbstractC19008a;
import p503q0.C20334d;

/* renamed from: kv.d */
/* loaded from: classes4.dex */
public abstract class AbstractC18785d {

    /* renamed from: a */
    public static volatile boolean f54417a = true;

    /* renamed from: a */
    public static Drawable m60446a(Context context, int i11, Resources.Theme theme) {
        return m60448c(context, context, i11, theme);
    }

    /* renamed from: b */
    public static Drawable m60447b(Context context, Context context2, int i11) {
        return m60448c(context, context2, i11, null);
    }

    /* renamed from: c */
    public static Drawable m60448c(Context context, Context context2, int i11, Resources.Theme theme) {
        try {
            if (f54417a) {
                return m60450e(context2, i11, theme);
            }
        } catch (Resources.NotFoundException unused) {
        } catch (IllegalStateException e11) {
            if (context.getPackageName().equals(context2.getPackageName())) {
                throw e11;
            }
            return ContextCompat.m6903g(context2, i11);
        } catch (NoClassDefFoundError unused2) {
            f54417a = false;
        }
        if (theme == null) {
            theme = context2.getTheme();
        }
        return m60449d(context2, i11, theme);
    }

    /* renamed from: d */
    public static Drawable m60449d(Context context, int i11, Resources.Theme theme) {
        return AbstractC1576a.m7004f(context.getResources(), i11, theme);
    }

    /* renamed from: e */
    public static Drawable m60450e(Context context, int i11, Resources.Theme theme) {
        if (theme != null) {
            C20334d c20334d = new C20334d(context, theme);
            c20334d.m65038a(theme.getResources().getConfiguration());
            context = c20334d;
        }
        return AbstractC19008a.m60966b(context, i11);
    }
}
