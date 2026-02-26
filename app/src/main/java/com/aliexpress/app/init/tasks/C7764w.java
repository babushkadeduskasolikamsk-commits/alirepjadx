package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.SharedPreferences;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.taobao.orange.OConfigListener;
import com.taobao.orange.OrangeConfig;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.w */
/* loaded from: classes.dex */
public final class C7764w extends AeTaggedTask implements OConfigListener {

    /* renamed from: f */
    public static final a f23850f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.w$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7764w() {
        super("RemoteLaunchConfig");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        if (application == null) {
            return;
        }
        Map<String, String> configs = OrangeConfig.getInstance().getConfigs("launcher_config_all");
        if (configs != null) {
            m29246f(configs);
        }
        OrangeConfig.getInstance().registerListener(new String[]{"launcher_config_all"}, this, true);
    }

    /* renamed from: f */
    public final void m29246f(Map map) {
        SharedPreferences.Editor editorEdit;
        AbstractC8190i.m30863a("RemoteLaunchConfig", "AELauncherController: onWriteToSP: " + map, new Object[0]);
        if (map == null || (editorEdit = AbstractC8160a.m30717b().getSharedPreferences("launcher_config_sp", 0).edit()) == null) {
            return;
        }
        for (Map.Entry entry : map.entrySet()) {
            editorEdit.putString((String) entry.getKey(), (String) entry.getValue());
        }
        editorEdit.apply();
    }

    @Override // com.taobao.orange.OConfigListener
    public void onConfigUpdate(String str, Map map) {
        m29246f(OrangeConfig.getInstance().getConfigs("launcher_config_all"));
        OrangeConfig.getInstance().unregisterListener(new String[]{"launcher_config_all"}, this);
    }
}
