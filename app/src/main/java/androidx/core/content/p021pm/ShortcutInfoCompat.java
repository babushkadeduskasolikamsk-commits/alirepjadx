package androidx.core.content.p021pm;

import android.app.Person;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ShortcutInfo;
import android.net.Uri;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.annotation.RestrictTo;
import androidx.core.app.C1547u;
import androidx.core.graphics.drawable.IconCompat;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import p482p2.C20011c;
import p505q2.AbstractC20347b;
import p505q2.AbstractC20348c;
import p730x2.AbstractC22877a;

/* loaded from: classes3.dex */
public class ShortcutInfoCompat {

    /* renamed from: a */
    public Context f6156a;

    /* renamed from: b */
    public String f6157b;

    /* renamed from: c */
    public Intent[] f6158c;

    /* renamed from: d */
    public ComponentName f6159d;

    /* renamed from: e */
    public CharSequence f6160e;

    /* renamed from: f */
    public CharSequence f6161f;

    /* renamed from: g */
    public CharSequence f6162g;

    /* renamed from: h */
    public IconCompat f6163h;

    /* renamed from: i */
    public C1547u[] f6164i;

    /* renamed from: j */
    public Set f6165j;

    /* renamed from: k */
    public C20011c f6166k;

    /* renamed from: l */
    public boolean f6167l;

    /* renamed from: m */
    public int f6168m;

    /* renamed from: n */
    public PersistableBundle f6169n;

    /* renamed from: o */
    public boolean f6170o = true;

    /* renamed from: p */
    public int f6171p;

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo
    public @interface Surface {
    }

    /* renamed from: androidx.core.content.pm.ShortcutInfoCompat$a */
    public static class C1567a {
        /* renamed from: a */
        public static void m6954a(ShortcutInfo.Builder builder, int i11) {
            builder.setExcludedFromSurfaces(i11);
        }
    }

    /* renamed from: androidx.core.content.pm.ShortcutInfoCompat$b */
    public static class C1568b {

        /* renamed from: a */
        public final ShortcutInfoCompat f6172a;

        /* renamed from: b */
        public boolean f6173b;

        /* renamed from: c */
        public Set f6174c;

        /* renamed from: d */
        public Map f6175d;

        /* renamed from: e */
        public Uri f6176e;

        public C1568b(Context context, String str) {
            ShortcutInfoCompat shortcutInfoCompat = new ShortcutInfoCompat();
            this.f6172a = shortcutInfoCompat;
            shortcutInfoCompat.f6156a = context;
            shortcutInfoCompat.f6157b = str;
        }

        /* renamed from: a */
        public ShortcutInfoCompat m6955a() {
            if (TextUtils.isEmpty(this.f6172a.f6160e)) {
                throw new IllegalArgumentException("Shortcut must have a non-empty label");
            }
            ShortcutInfoCompat shortcutInfoCompat = this.f6172a;
            Intent[] intentArr = shortcutInfoCompat.f6158c;
            if (intentArr == null || intentArr.length == 0) {
                throw new IllegalArgumentException("Shortcut must have an intent");
            }
            if (this.f6173b) {
                if (shortcutInfoCompat.f6166k == null) {
                    shortcutInfoCompat.f6166k = new C20011c(shortcutInfoCompat.f6157b);
                }
                this.f6172a.f6167l = true;
            }
            if (this.f6174c != null) {
                ShortcutInfoCompat shortcutInfoCompat2 = this.f6172a;
                if (shortcutInfoCompat2.f6165j == null) {
                    shortcutInfoCompat2.f6165j = new HashSet();
                }
                this.f6172a.f6165j.addAll(this.f6174c);
            }
            if (this.f6175d != null) {
                ShortcutInfoCompat shortcutInfoCompat3 = this.f6172a;
                if (shortcutInfoCompat3.f6169n == null) {
                    shortcutInfoCompat3.f6169n = new PersistableBundle();
                }
                for (String str : this.f6175d.keySet()) {
                    Map map = (Map) this.f6175d.get(str);
                    this.f6172a.f6169n.putStringArray(str, (String[]) map.keySet().toArray(new String[0]));
                    for (String str2 : map.keySet()) {
                        List list = (List) map.get(str2);
                        this.f6172a.f6169n.putStringArray(str + "/" + str2, list == null ? new String[0] : (String[]) list.toArray(new String[0]));
                    }
                }
            }
            if (this.f6176e != null) {
                ShortcutInfoCompat shortcutInfoCompat4 = this.f6172a;
                if (shortcutInfoCompat4.f6169n == null) {
                    shortcutInfoCompat4.f6169n = new PersistableBundle();
                }
                this.f6172a.f6169n.putString("extraSliceUri", AbstractC22877a.m72518a(this.f6176e));
            }
            return this.f6172a;
        }

        /* renamed from: b */
        public C1568b m6956b(IconCompat iconCompat) {
            this.f6172a.f6163h = iconCompat;
            return this;
        }

        /* renamed from: c */
        public C1568b m6957c(Intent intent) {
            return m6958d(new Intent[]{intent});
        }

        /* renamed from: d */
        public C1568b m6958d(Intent[] intentArr) {
            this.f6172a.f6158c = intentArr;
            return this;
        }

        /* renamed from: e */
        public C1568b m6959e(boolean z11) {
            this.f6172a.f6167l = z11;
            return this;
        }

        /* renamed from: f */
        public C1568b m6960f(C1547u c1547u) {
            return m6961g(new C1547u[]{c1547u});
        }

        /* renamed from: g */
        public C1568b m6961g(C1547u[] c1547uArr) {
            this.f6172a.f6164i = c1547uArr;
            return this;
        }

        /* renamed from: h */
        public C1568b m6962h(CharSequence charSequence) {
            this.f6172a.f6160e = charSequence;
            return this;
        }
    }

    /* renamed from: a */
    public final PersistableBundle m6947a() {
        if (this.f6169n == null) {
            this.f6169n = new PersistableBundle();
        }
        C1547u[] c1547uArr = this.f6164i;
        if (c1547uArr != null && c1547uArr.length > 0) {
            this.f6169n.putInt("extraPersonCount", c1547uArr.length);
            int i11 = 0;
            while (i11 < this.f6164i.length) {
                PersistableBundle persistableBundle = this.f6169n;
                StringBuilder sb2 = new StringBuilder();
                sb2.append("extraPerson_");
                int i12 = i11 + 1;
                sb2.append(i12);
                persistableBundle.putPersistableBundle(sb2.toString(), this.f6164i[i11].m6873j());
                i11 = i12;
            }
        }
        C20011c c20011c = this.f6166k;
        if (c20011c != null) {
            this.f6169n.putString("extraLocusId", c20011c.m64299a());
        }
        this.f6169n.putBoolean("extraLongLived", this.f6167l);
        return this.f6169n;
    }

    /* renamed from: b */
    public String m6948b() {
        return this.f6157b;
    }

    /* renamed from: c */
    public C20011c m6949c() {
        return this.f6166k;
    }

    /* renamed from: d */
    public int m6950d() {
        return this.f6168m;
    }

    /* renamed from: e */
    public CharSequence m6951e() {
        return this.f6160e;
    }

    /* renamed from: f */
    public boolean m6952f(int i11) {
        return (i11 & this.f6171p) != 0;
    }

    /* renamed from: g */
    public ShortcutInfo m6953g() {
        AbstractC20348c.m65141a();
        ShortcutInfo.Builder intents = AbstractC20347b.m65140a(this.f6156a, this.f6157b).setShortLabel(this.f6160e).setIntents(this.f6158c);
        IconCompat iconCompat = this.f6163h;
        if (iconCompat != null) {
            intents.setIcon(iconCompat.m7041o(this.f6156a));
        }
        if (!TextUtils.isEmpty(this.f6161f)) {
            intents.setLongLabel(this.f6161f);
        }
        if (!TextUtils.isEmpty(this.f6162g)) {
            intents.setDisabledMessage(this.f6162g);
        }
        ComponentName componentName = this.f6159d;
        if (componentName != null) {
            intents.setActivity(componentName);
        }
        Set<String> set = this.f6165j;
        if (set != null) {
            intents.setCategories(set);
        }
        intents.setRank(this.f6168m);
        PersistableBundle persistableBundle = this.f6169n;
        if (persistableBundle != null) {
            intents.setExtras(persistableBundle);
        }
        if (Build.VERSION.SDK_INT >= 29) {
            C1547u[] c1547uArr = this.f6164i;
            if (c1547uArr != null && c1547uArr.length > 0) {
                int length = c1547uArr.length;
                Person[] personArr = new Person[length];
                for (int i11 = 0; i11 < length; i11++) {
                    personArr[i11] = this.f6164i[i11].m6871h();
                }
                intents.setPersons(personArr);
            }
            C20011c c20011c = this.f6166k;
            if (c20011c != null) {
                intents.setLocusId(c20011c.m64301c());
            }
            intents.setLongLived(this.f6167l);
        } else {
            intents.setExtras(m6947a());
        }
        if (Build.VERSION.SDK_INT >= 33) {
            C1567a.m6954a(intents, this.f6171p);
        }
        return intents.build();
    }
}
