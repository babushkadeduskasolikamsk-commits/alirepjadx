package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.b0 */
/* loaded from: classes.dex */
public final class C7735b0 extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23817f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.b0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7735b0() {
        super("SkyConfig");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
    }
}
