package com.aliexpress.app.init.tasks;

import android.app.Application;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import com.aliexpress.module.ugc.adapter.service.IUgcAdapterService;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import p548r9.AbstractC20694c;

/* renamed from: com.aliexpress.app.init.tasks.e0 */
/* loaded from: classes.dex */
public final class C7741e0 extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23823f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.e0$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C7741e0() {
        super("UGC MTK Handler");
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(Application application, HashMap map) {
        IUgcAdapterService iUgcAdapterService = (IUgcAdapterService) AbstractC20694c.getServiceInstance(IUgcAdapterService.class);
        if (iUgcAdapterService != null) {
            iUgcAdapterService.mtkHandlerInit(application);
        }
    }
}
