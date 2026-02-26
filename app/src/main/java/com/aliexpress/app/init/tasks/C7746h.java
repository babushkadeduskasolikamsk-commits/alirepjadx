package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p672v9.C22438a;

/* renamed from: com.aliexpress.app.init.tasks.h */
/* loaded from: classes.dex */
public final class C7746h extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23828f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.h$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7746h() {
        super("FelinPremier");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        C22438a.m71626h().m71630j(application);
    }
}
