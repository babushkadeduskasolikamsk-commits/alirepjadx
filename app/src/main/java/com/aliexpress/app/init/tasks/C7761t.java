package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.SharedPreferences;
import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.app.AbstractC8160a;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8194m;
import com.taobao.android.job.core.task.Task;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p307ip.C16849b;
import p341js.C17535a;

/* renamed from: com.aliexpress.app.init.tasks.t */
/* loaded from: classes.dex */
public final class C7761t extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23847f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.t$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7761t() {
        super("OrangeConfigedTask");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        Object objM74317constructorimpl;
        AbstractC8190i.m30863a("OrangeConfigedTask", "onOrangeConfigTaskExecuted", new Object[0]);
        List<String> listM29242f = m29242f();
        if (listM29242f != null) {
            C16849b c16849b = new C16849b();
            for (String str : listM29242f) {
                if (str != null) {
                    Task taskProvideTask = c16849b.provideTask(str);
                    try {
                        Result.Companion companion = Result.INSTANCE;
                        objM74317constructorimpl = Result.m74317constructorimpl(taskProvideTask != null ? new C17535a(taskProvideTask).execute() : null);
                    } catch (Throwable th2) {
                        Result.Companion companion2 = Result.INSTANCE;
                        objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
                    }
                    Result.m74316boximpl(objM74317constructorimpl);
                }
            }
        }
    }

    /* renamed from: f */
    public final List m29242f() {
        ArrayList arrayList = new ArrayList();
        SharedPreferences sharedPreferences = AbstractC8160a.m30717b().getSharedPreferences("launcher_config_sp", 0);
        String string = sharedPreferences != null ? sharedPreferences.getString("launch_task_config", "") : null;
        if (AbstractC8194m.m30886g(string)) {
            m29243g(string, arrayList);
        }
        return arrayList;
    }

    /* renamed from: g */
    public final void m29243g(String str, ArrayList arrayList) {
        try {
            JSONObject object = JSON.parseObject(str);
            if (object.containsKey("app_create")) {
                Iterator<Object> it = object.getJSONArray("app_create").iterator();
                Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
                while (it.hasNext()) {
                    Object next = it.next();
                    if ((next instanceof String) && AbstractC8194m.m30886g((String) next)) {
                        arrayList.add(next);
                    }
                }
            }
        } catch (Throwable th2) {
            AbstractC8190i.m30864b("OrangeConfigedTask", "onParseTaskFromOrange", th2, new Object[0]);
        }
    }
}
