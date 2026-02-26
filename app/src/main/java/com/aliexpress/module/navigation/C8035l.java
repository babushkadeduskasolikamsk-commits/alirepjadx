package com.aliexpress.module.navigation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.os.Bundle;
import com.aliexpress.service.utils.AbstractC8190i;
import java.util.ArrayList;
import java.util.List;
import p607sp.AbstractC21585b;

/* renamed from: com.aliexpress.module.navigation.l */
/* loaded from: classes4.dex */
public class C8035l {

    /* renamed from: e */
    public static List f24769e;

    /* renamed from: a */
    public Activity f24770a;

    /* renamed from: b */
    public Intent f24771b;

    /* renamed from: c */
    public int f24772c = -1;

    /* renamed from: d */
    public String f24773d;

    public C8035l(Activity activity, String str) throws ClassNotFoundException {
        Class<?> cls;
        this.f24770a = activity;
        this.f24773d = str;
        try {
            if (str.contains(".")) {
                cls = Class.forName(this.f24773d);
            } else {
                List<String> listM30212a = m30212a(this.f24770a);
                if (listM30212a == null || listM30212a.isEmpty()) {
                    cls = null;
                } else {
                    for (String str2 : listM30212a) {
                        if (str2.substring(str2.lastIndexOf(".") + 1, str2.length()).equals(this.f24773d)) {
                            cls = Class.forName(str2);
                            break;
                        }
                    }
                    cls = null;
                }
            }
            if (cls != null) {
                this.f24771b = new Intent(activity, cls);
            }
        } catch (ClassNotFoundException e11) {
            AbstractC8190i.m30866d("", e11, new Object[0]);
        }
    }

    /* renamed from: b */
    public static C8035l m30211b(Activity activity, String str) {
        return new C8035l(activity, str);
    }

    /* renamed from: a */
    public final List m30212a(Context context) {
        try {
            List list = f24769e;
            if (list != null) {
                return list;
            }
            f24769e = new ArrayList();
            for (ActivityInfo activityInfo : context.getPackageManager().getPackageInfo(AbstractC21585b.b.m69235a(), 1).activities) {
                f24769e.add(activityInfo.name);
            }
            return f24769e;
        } catch (PackageManager.NameNotFoundException e11) {
            e11.printStackTrace();
            return null;
        }
    }

    /* renamed from: c */
    public void m30213c() {
        Intent intent = this.f24771b;
        if (intent != null) {
            int i11 = this.f24772c;
            if (i11 == -1) {
                this.f24770a.startActivity(intent);
            } else {
                this.f24770a.startActivityForResult(intent, i11);
            }
        }
    }

    /* renamed from: d */
    public C8035l m30214d(Bundle bundle) {
        if (bundle == null) {
            return this;
        }
        this.f24771b.putExtras(bundle);
        return this;
    }
}
