package p503q0;

import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.AssetManager;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.view.LayoutInflater;
import p378l0.AbstractC18823i;

/* renamed from: q0.d */
/* loaded from: classes.dex */
public class C20334d extends ContextWrapper {

    /* renamed from: f */
    public static Configuration f59827f;

    /* renamed from: a */
    public int f59828a;

    /* renamed from: b */
    public Resources.Theme f59829b;

    /* renamed from: c */
    public LayoutInflater f59830c;

    /* renamed from: d */
    public Configuration f59831d;

    /* renamed from: e */
    public Resources f59832e;

    public C20334d(Context context, int i11) {
        super(context);
        this.f59828a = i11;
    }

    /* renamed from: e */
    public static boolean m65037e(Configuration configuration) {
        if (configuration == null) {
            return true;
        }
        if (f59827f == null) {
            Configuration configuration2 = new Configuration();
            configuration2.fontScale = 0.0f;
            f59827f = configuration2;
        }
        return configuration.equals(f59827f);
    }

    /* renamed from: a */
    public void m65038a(Configuration configuration) {
        if (this.f59832e != null) {
            throw new IllegalStateException("getResources() or getAssets() has already been called");
        }
        if (this.f59831d != null) {
            throw new IllegalStateException("Override configuration has already been set");
        }
        this.f59831d = new Configuration(configuration);
    }

    @Override // android.content.ContextWrapper
    public void attachBaseContext(Context context) {
        super.attachBaseContext(context);
    }

    /* renamed from: b */
    public final Resources m65039b() {
        if (this.f59832e == null) {
            Configuration configuration = this.f59831d;
            if (configuration == null || (Build.VERSION.SDK_INT >= 26 && m65037e(configuration))) {
                this.f59832e = super.getResources();
            } else {
                this.f59832e = createConfigurationContext(this.f59831d).getResources();
            }
        }
        return this.f59832e;
    }

    /* renamed from: c */
    public int m65040c() {
        return this.f59828a;
    }

    /* renamed from: d */
    public final void m65041d() {
        boolean z11 = this.f59829b == null;
        if (z11) {
            this.f59829b = getResources().newTheme();
            Resources.Theme theme = getBaseContext().getTheme();
            if (theme != null) {
                this.f59829b.setTo(theme);
            }
        }
        m65042f(this.f59829b, this.f59828a, z11);
    }

    /* renamed from: f */
    public void m65042f(Resources.Theme theme, int i11, boolean z11) {
        theme.applyStyle(i11, true);
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public AssetManager getAssets() {
        return getResources().getAssets();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources getResources() {
        return m65039b();
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Object getSystemService(String str) {
        if (!"layout_inflater".equals(str)) {
            return getBaseContext().getSystemService(str);
        }
        if (this.f59830c == null) {
            this.f59830c = LayoutInflater.from(getBaseContext()).cloneInContext(this);
        }
        return this.f59830c;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public Resources.Theme getTheme() {
        Resources.Theme theme = this.f59829b;
        if (theme != null) {
            return theme;
        }
        if (this.f59828a == 0) {
            this.f59828a = AbstractC18823i.f54643f;
        }
        m65041d();
        return this.f59829b;
    }

    @Override // android.content.ContextWrapper, android.content.Context
    public void setTheme(int i11) {
        if (this.f59828a != i11) {
            this.f59828a = i11;
            m65041d();
        }
    }

    public C20334d(Context context, Resources.Theme theme) {
        super(context);
        this.f59829b = theme;
    }
}
