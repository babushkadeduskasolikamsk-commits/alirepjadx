package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.alibaba.aliexpress.gundam.ocean.AbstractC4063e;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.k */
/* loaded from: classes.dex */
public final class C7752k extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23836f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.k$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7752k() {
        super("SecurityGuardManagerFactory");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        AbstractC4063e.m17057d(application);
    }
}
