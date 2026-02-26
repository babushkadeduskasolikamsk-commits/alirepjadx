package t30;

import android.content.Context;
import android.content.res.Resources;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import java.io.IOException;
import java.io.InputStream;

/* renamed from: t30.f */
/* loaded from: classes.dex */
public class C21733f {

    /* renamed from: a */
    public final Context f64147a;

    /* renamed from: b */
    public b f64148b = null;

    /* renamed from: t30.f$b */
    public class b {

        /* renamed from: a */
        public final String f64149a;

        /* renamed from: b */
        public final String f64150b;

        public b() throws Resources.NotFoundException {
            int iM43131p = CommonUtils.m43131p(C21733f.this.f64147a, "com.google.firebase.crashlytics.unity_version", "string");
            if (iM43131p == 0) {
                if (!C21733f.this.m69539c("flutter_assets/NOTICES.Z")) {
                    this.f64149a = null;
                    this.f64150b = null;
                    return;
                } else {
                    this.f64149a = "Flutter";
                    this.f64150b = null;
                    C21734g.m69545f().m69553i("Development platform is: Flutter");
                    return;
                }
            }
            this.f64149a = "Unity";
            String string = C21733f.this.f64147a.getResources().getString(iM43131p);
            this.f64150b = string;
            C21734g.m69545f().m69553i("Unity Editor version is: " + string);
        }
    }

    public C21733f(Context context) {
        this.f64147a = context;
    }

    /* renamed from: c */
    public final boolean m69539c(String str) throws IOException {
        if (this.f64147a.getAssets() == null) {
            return false;
        }
        try {
            InputStream inputStreamOpen = this.f64147a.getAssets().open(str);
            if (inputStreamOpen != null) {
                inputStreamOpen.close();
            }
            return true;
        } catch (IOException unused) {
            return false;
        }
    }

    /* renamed from: d */
    public String m69540d() {
        return m69542f().f64149a;
    }

    /* renamed from: e */
    public String m69541e() {
        return m69542f().f64150b;
    }

    /* renamed from: f */
    public final b m69542f() {
        if (this.f64148b == null) {
            this.f64148b = new b();
        }
        return this.f64148b;
    }
}
