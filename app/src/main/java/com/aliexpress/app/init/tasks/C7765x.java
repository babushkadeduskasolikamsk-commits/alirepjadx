package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.app.init.C7722n;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p548r9.C20695d;
import p605s9.AbstractC21482d;

/* renamed from: com.aliexpress.app.init.tasks.x */
/* loaded from: classes.dex */
public final class C7765x extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23851f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.x$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7765x() {
        super("RipperSingleton");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        C20695d.m66198f().m66210m(application);
        C20695d.m66198f().m66211n(new C7722n());
        AbstractC21482d.m68939c(application);
    }
}
