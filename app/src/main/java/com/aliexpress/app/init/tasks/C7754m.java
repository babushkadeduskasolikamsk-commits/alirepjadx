package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p426n7.AbstractC19397a;

/* renamed from: com.aliexpress.app.init.tasks.m */
/* loaded from: classes.dex */
public final class C7754m extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23838f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.m$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7754m() {
        super("JsonUtil");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        AbstractC19397a.m62157a();
    }
}
