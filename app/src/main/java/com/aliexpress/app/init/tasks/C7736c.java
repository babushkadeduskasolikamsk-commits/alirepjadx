package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p719wr.AbstractC22817a;

/* renamed from: com.aliexpress.app.init.tasks.c */
/* loaded from: classes.dex */
public final class C7736c extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23818f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.c$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7736c() {
        super("AppConfigCacheManager");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        AbstractC22817a.m72459a();
    }
}
