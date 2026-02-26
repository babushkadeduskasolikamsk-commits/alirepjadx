package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.b */
/* loaded from: classes.dex */
public final class C7734b extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23816f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.b$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7734b() {
        super("CombinedTask");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        new C7745g0().run(application, map);
        new C7750j().run(application, map);
        new C7746h().run(application, map);
    }
}
