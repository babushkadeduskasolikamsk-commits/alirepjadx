package p808z8;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import com.alibaba.p065ut.abtest.internal.bucketing.ExperimentGroupDO;
import java.util.HashMap;
import java.util.Map;
import p326j9.AbstractC17461k;
import p773y8.C23153a;
import p773y8.C23156d;

/* renamed from: z8.h */
/* loaded from: classes4.dex */
public abstract class AbstractC23357h {

    /* renamed from: a */
    public static Map f69547a = new HashMap();

    /* renamed from: a */
    public static synchronized void m73934a() {
        for (Map.Entry entry : f69547a.entrySet()) {
            m73935b((String) entry.getKey(), (String) entry.getValue());
        }
    }

    /* renamed from: b */
    public static synchronized void m73935b(String str, String str2) {
        Context contextM73373k;
        try {
            contextM73373k = C23156d.m73331o().m73373k();
            if (contextM73373k == null) {
                contextM73373k = C23153a.m73312c().m73314b();
            }
        } finally {
        }
        if (contextM73373k == null) {
            return;
        }
        if (TextUtils.isEmpty(str2) || str2.length() <= 100000) {
            f69547a.put(str, str2);
            String packageName = contextM73373k.getPackageName();
            AbstractC17461k.m57049f("UTConfigMgr", "postServerConfig packageName", packageName, ExperimentGroupDO.COLUMN_KEY, str, "value", str2);
            Intent intent = new Intent("com.alibaba.analytics.config.change");
            intent.setPackage(packageName);
            intent.putExtra(ExperimentGroupDO.COLUMN_KEY, str);
            intent.putExtra("value", str2);
            contextM73373k.sendBroadcast(intent);
        }
    }
}
