package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.eventcenter.EventCenter;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.g */
/* loaded from: classes.dex */
public final class C7744g extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23826f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.g$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7744g() {
        super("EventCenter");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        EventCenter.m30729a().m30732b(application);
    }
}
