package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p277hs.C15198b;
import p654up.C22273b;

/* renamed from: com.aliexpress.app.init.tasks.s */
/* loaded from: classes.dex */
public final class C7760s extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23846f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.s$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7760s() {
        super("OpCmdManager");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        C15198b.m53000d().m53004f();
        C22273b.m70954b().m70955c(C15198b.m53000d());
    }
}
