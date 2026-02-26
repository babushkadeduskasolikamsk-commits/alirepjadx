package com.aliexpress.app.init;

import android.app.Activity;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.nav.Nav;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p196eq.C14286a;

/* renamed from: com.aliexpress.app.init.m */
/* loaded from: classes.dex */
public class C7721m implements Nav.InterfaceC8170g {
    @Override // com.aliexpress.service.nav.Nav.InterfaceC8170g
    /* renamed from: a */
    public ResolveInfo mo29174a(PackageManager packageManager, Intent intent, int i11) {
        return packageManager.resolveActivity(intent, i11);
    }

    @Override // com.aliexpress.service.nav.Nav.InterfaceC8170g
    /* renamed from: b */
    public List mo29175b(PackageManager packageManager, Intent intent, int i11) {
        ResolveInfo resolveInfoM29176c;
        Activity activityM50433f;
        intent.setPackage(AbstractC8160a.m30717b().getPackageName());
        List<ResolveInfo> listQueryIntentActivities = packageManager.queryIntentActivities(intent, i11);
        if (listQueryIntentActivities == null || listQueryIntentActivities.size() <= 1 || (resolveInfoM29176c = m29176c(listQueryIntentActivities)) == null || (activityM50433f = C14286a.m50428c().m50433f()) == null) {
            return listQueryIntentActivities;
        }
        boolean z11 = activityM50433f instanceof RealMainActivity;
        if (!z11 && (z11 || !activityM50433f.isTaskRoot())) {
            listQueryIntentActivities.remove(resolveInfoM29176c);
            return listQueryIntentActivities;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(resolveInfoM29176c);
        return arrayList;
    }

    /* renamed from: c */
    public final ResolveInfo m29176c(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ResolveInfo resolveInfo = (ResolveInfo) it.next();
            if (RealMainActivity.class.getName().equals(resolveInfo.activityInfo.name)) {
                return resolveInfo;
            }
        }
        return null;
    }
}
