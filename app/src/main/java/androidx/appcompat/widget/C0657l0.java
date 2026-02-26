package androidx.appcompat.widget;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Resources;
import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* renamed from: androidx.appcompat.widget.l0 */
/* loaded from: classes.dex */
public class C0657l0 extends ContextWrapper {

    /* renamed from: c */
    public static final Object f2414c = new Object();

    /* renamed from: d */
    public static ArrayList f2415d;

    /* renamed from: a */
    public final Resources f2416a;

    /* renamed from: b */
    public final Resources.Theme f2417b;

    public C0657l0(Context context) {
        super(context);
        if (!C0683y0.m2497c()) {
            this.f2416a = new C0661n0(this, context.getResources());
            this.f2417b = null;
            return;
        }
        C0683y0 c0683y0 = new C0683y0(this, context.getResources());
        this.f2416a = c0683y0;
        Resources.Theme themeNewTheme = c0683y0.newTheme();
        this.f2417b = themeNewTheme;
        themeNewTheme.setTo(context.getTheme());
    }

    /* renamed from: a */
    public static boolean m2330a(Context context) {
        return ((context instanceof C0657l0) || (context.getResources() instanceof C0661n0) || (context.getResources() instanceof C0683y0) || !C0683y0.m2497c()) ? false : true;
    }

    /* renamed from: b */
    public static Context m2331b(Context context) {
        if (!m2330a(context)) {
            return context;
        }
        synchronized (f2414c) {
            try {
                ArrayList arrayList = f2415d;
                if (arrayList == null) {
                    f2415d = new ArrayList();
                } else {
                    for (int size = arrayList.size() - 1; size >= 0; size--) {
                        WeakReference weakReference = (WeakReference) f2415d.get(size);
                        if (weakReference == null || weakReference.get() == null) {
                            f2415d.remove(size);
                        }
                    }
                    for (int size2 = f2415d.size() - 1; size2 >= 0; size2--) {
                        WeakReference weakReference2 = (WeakReference) f2415d.get(size2);
                        C0657l0 c0657l0 = weakReference2 != null ? (C0657l0) weakReference2.get() : null;
                        if (c0657l0 != null && c0657l0.getBaseContext() == context) {
                            return c0657l0;
                        }
                    }
                }
                C0657l0 c0657l02 = new C0657l0(context);
                f2415d.add(new WeakReference(c0657l02));
                return c0657l02;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return this.f2416a.getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return this.f2416a;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f2417b;
        return theme == null ? super.getTheme() : theme;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i11) {
        Resources.Theme theme = this.f2417b;
        if (theme == null) {
            super.setTheme(i11);
        } else {
            theme.applyStyle(i11, true);
        }
    }
}
