package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.z */
/* loaded from: classes4.dex */
public final class C7767z extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23853f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.z$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7767z() {
        super("SearchFramework");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
    }
}
