package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ye0.C23203b;

/* renamed from: com.aliexpress.app.init.tasks.p */
/* loaded from: classes.dex */
public final class C7757p extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23841f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.p$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7757p() {
        super("InitMtopRouter");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) throws Throwable {
        C23203b c23203b = C23203b.f69147a;
        Intrinsics.checkNotNull(application);
        c23203b.m73529c(application);
    }
}
