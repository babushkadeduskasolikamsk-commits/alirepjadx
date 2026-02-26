package p482p2;

import android.content.LocusId;
import android.os.Build;
import androidx.core.util.AbstractC1614i;

/* renamed from: p2.c */
/* loaded from: classes3.dex */
public final class C20011c {

    /* renamed from: a */
    public final String f58742a;

    /* renamed from: b */
    public final LocusId f58743b;

    /* renamed from: p2.c$a */
    public static class a {
        /* renamed from: a */
        public static LocusId m64302a(String str) {
            return new LocusId(str);
        }
    }

    public C20011c(String str) {
        this.f58742a = (String) AbstractC1614i.m7172k(str, "id cannot be empty");
        if (Build.VERSION.SDK_INT >= 29) {
            this.f58743b = a.m64302a(str);
        } else {
            this.f58743b = null;
        }
    }

    /* renamed from: a */
    public String m64299a() {
        return this.f58742a;
    }

    /* renamed from: b */
    public final String m64300b() {
        return this.f58742a.length() + "_chars";
    }

    /* renamed from: c */
    public LocusId m64301c() {
        return this.f58743b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C20011c.class != obj.getClass()) {
            return false;
        }
        C20011c c20011c = (C20011c) obj;
        String str = this.f58742a;
        return str == null ? c20011c.f58742a == null : str.equals(c20011c.f58742a);
    }

    public int hashCode() {
        String str = this.f58742a;
        return 31 + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "LocusIdCompat[" + m64300b() + "]";
    }
}
