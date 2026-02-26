package com.aliexpress.app.tasks;

import android.app.Application;
import bs.AbstractC3448b;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import com.aliexpress.aer.core.localization.tools.C4886a;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.module.aekernel.adapter.network.EnvConfig;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p364kf.C17759a;

/* renamed from: com.aliexpress.app.tasks.y */
/* loaded from: classes.dex */
public final class C7852y extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23976c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7852y(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23976c = application;
    }

    /* renamed from: e */
    public static final String m29421e() {
        return C4886a.m20334a();
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!C17759a.m57799B()) {
            return Unit.INSTANCE;
        }
        Application application = this.f23976c;
        AbstractC3448b.m15336c(this.f23976c, application instanceof AEApp ? ((AEApp) application).m29101N() : EnvConfig.ONLINE);
        TrackUtil.setTrackAppLanguageInfo(new TrackUtil.InterfaceC4081a() { // from class: com.aliexpress.app.tasks.x
            @Override // com.alibaba.aliexpress.masonry.track.TrackUtil.InterfaceC4081a
            /* renamed from: a */
            public final String mo17144a() {
                return C7852y.m29421e();
            }
        });
        return Unit.INSTANCE;
    }
}
