package com.aliexpress.app.tasks;

import android.app.Application;
import android.content.res.Resources;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import com.aliexpress.service.utils.AbstractC8192k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import mp.AbstractC19201a;
import p791yr.AbstractC23258c;

/* renamed from: com.aliexpress.app.tasks.p */
/* loaded from: classes.dex */
public final class C7843p extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23969c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7843p(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23969c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) throws Resources.NotFoundException {
        Application application = this.f23969c;
        EnvConfig envConfigM29101N = application instanceof AEApp ? ((AEApp) application).m29101N() : EnvConfig.ONLINE;
        Application application2 = this.f23969c;
        boolean zMo30726d = application2 instanceof AEApp ? ((AEApp) application2).m29098K().mo30726d() : false;
        AbstractC19201a.m61507a();
        Application application3 = this.f23969c;
        AbstractC23258c.m73629h(application3, envConfigM29101N, zMo30726d, AbstractC8192k.m30874a(application3));
        return Unit.INSTANCE;
    }
}
