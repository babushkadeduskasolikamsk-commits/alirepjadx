package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import id.C15370a;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.c0 */
/* loaded from: classes.dex */
public final class C7737c0 extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23819f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.c0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7737c0() {
        super("TrafficSdk");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        C15370a.m53415a(application);
    }
}
