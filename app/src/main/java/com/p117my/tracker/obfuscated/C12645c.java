package com.p117my.tracker.obfuscated;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* renamed from: com.my.tracker.obfuscated.c */
/* loaded from: classes5.dex */
public final class C12645c {

    /* renamed from: b */
    private List<PackageInfo> f37910b;

    /* renamed from: c */
    private String f37911c;

    /* renamed from: a */
    private List<a> f37909a = Collections.EMPTY_LIST;

    /* renamed from: d */
    private boolean f37912d = false;

    /* renamed from: com.my.tracker.obfuscated.c$a */
    public static final class a {

        /* renamed from: a */
        public final String f37913a;

        /* renamed from: b */
        public final long f37914b;

        public a(String str, long j11) {
            this.f37913a = str;
            this.f37914b = j11;
        }
    }

    /* renamed from: a */
    private static String m45941a(List<a> list) {
        StringBuilder sb2 = new StringBuilder();
        boolean z11 = false;
        for (a aVar : list) {
            if (z11) {
                sb2.append(",");
            } else {
                z11 = true;
            }
            sb2.append(aVar.f37913a);
        }
        return sb2.toString();
    }

    /* renamed from: b */
    private static List<a> m45942b(List<PackageInfo> list) {
        ArrayList arrayList = new ArrayList();
        for (PackageInfo packageInfo : list) {
            ApplicationInfo applicationInfo = packageInfo.applicationInfo;
            if ((applicationInfo.flags & 1) == 0) {
                arrayList.add(new a(applicationInfo.packageName, C12724u0.m46433b(packageInfo.firstInstallTime)));
            }
        }
        return arrayList;
    }

    /* renamed from: c */
    public void m45946c(List<PackageInfo> list) {
        this.f37910b = list;
    }

    /* renamed from: a */
    public void m45943a(Context context) {
        String str;
        this.f37912d = false;
        List<PackageInfo> list = this.f37910b;
        if (list == null || list.isEmpty()) {
            return;
        }
        List<a> listM45942b = m45942b(this.f37910b);
        this.f37909a = listM45942b;
        String strM45941a = m45941a(listM45942b);
        if (TextUtils.isEmpty(strM45941a)) {
            return;
        }
        String strM46113e = C12688l0.m46097a(context).m46113e();
        String strM46070a = C12683k.m46070a(strM45941a);
        this.f37911c = strM46070a;
        if (strM46113e.equals(strM46070a)) {
            str = "Apps hash did not changed";
        } else {
            this.f37912d = true;
            str = "Apps hash changed";
        }
        C12728v0.m46439a(str);
    }

    /* renamed from: b */
    public void m45945b(Context context) {
        if (this.f37912d) {
            C12688l0.m46097a(context).m46120h(this.f37911c);
            this.f37912d = false;
        }
    }

    /* renamed from: a */
    public void m45944a(C12696n0 c12696n0, Context context) {
        if (!this.f37912d || this.f37909a.isEmpty()) {
            return;
        }
        c12696n0.m46268a(this.f37909a);
    }
}
