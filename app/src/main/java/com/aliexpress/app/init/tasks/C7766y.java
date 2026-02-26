package com.aliexpress.app.init.tasks;

import android.app.Application;
import android.content.res.Resources;
import as.AbstractC3085a;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.service.utils.AbstractC8192k;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* renamed from: com.aliexpress.app.init.tasks.y */
/* loaded from: classes.dex */
public final class C7766y extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23852f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.y$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7766y() {
        super("ScreenConfig");
        shouldRunImmediately(true);
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) throws Resources.NotFoundException {
        AbstractC3085a.m14449b(application, AbstractC8192k.m30874a(application));
    }
}
