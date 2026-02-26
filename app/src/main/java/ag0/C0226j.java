package ag0;

import android.text.TextUtils;
import hh0.AbstractC15131a;
import java.net.URL;
import java.util.Locale;

/* renamed from: ag0.j */
/* loaded from: classes6.dex */
public final class C0226j {

    /* renamed from: a */
    public final URL f558a;

    /* renamed from: b */
    public String f559b;

    /* renamed from: c */
    public String f560c;

    public C0226j(String str) {
        this.f558a = new URL(str);
    }

    /* renamed from: a */
    public final String m725a() {
        if (TextUtils.isEmpty(this.f560c)) {
            String string = this.f558a.toString();
            int iIndexOf = string.indexOf(this.f558a.getPath());
            if (iIndexOf == -1) {
                this.f560c = string;
            } else {
                this.f560c = string.substring(0, iIndexOf);
            }
        }
        return this.f560c;
    }

    /* renamed from: b */
    public final String m726b() {
        return this.f558a.getPath();
    }

    /* renamed from: c */
    public final String m727c() {
        if (TextUtils.isEmpty(this.f559b)) {
            String path = this.f558a.getPath();
            if (TextUtils.isEmpty(path)) {
                Locale locale = Locale.US;
                AbstractC15131a.m52857f("CustomUrlHelper", "Can't get method name from provided URL: " + this.f558a);
                throw new IllegalArgumentException("Can't get method name from provided URL");
            }
            int iLastIndexOf = path.lastIndexOf(47);
            if (iLastIndexOf < 0) {
                this.f559b = path;
            } else {
                if (iLastIndexOf == path.length() - 1) {
                    Locale locale2 = Locale.US;
                    AbstractC15131a.m52857f("CustomUrlHelper", "Can't get method name from provided URL: " + this.f558a);
                    throw new IllegalArgumentException("Can't get method name from provided URL");
                }
                this.f559b = path.substring(iLastIndexOf + 1);
            }
        }
        return this.f559b;
    }

    /* renamed from: d */
    public final String m728d() {
        return this.f558a.getQuery();
    }
}
