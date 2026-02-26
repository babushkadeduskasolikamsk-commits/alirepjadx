package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.app.init.C7693b;
import com.aliexpress.app.init.C7695d;
import com.aliexpress.app.init.C7697f;
import com.aliexpress.app.init.C7719k;
import com.aliexpress.app.init.C7720l;
import com.aliexpress.app.init.C7721m;
import com.aliexpress.app.init.C7726p;
import com.aliexpress.app.init.navPreProcessor.C7724b;
import com.aliexpress.app.init.navPreProcessor.ChannelsPreProcessor;
import com.aliexpress.service.nav.Nav;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p364kf.C17759a;
import p469oq.C19844b;
import p529qr.C20512b;

/* renamed from: com.aliexpress.app.tasks.m */
/* loaded from: classes4.dex */
public final class C7840m extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23966c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C7840m(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23966c = application;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        C19844b.m64070b(new ChannelsPreProcessor(), 0, 2, null);
        Nav.m30745u(new C7720l());
        Nav.m30743s(C17759a.m57808F0());
        Nav.m30744t(new C7697f(this.f23966c));
        Nav.m30741q(new C7719k());
        Nav.m30741q(C7695d.f23741a);
        Nav.m30741q(C7726p.f23802a);
        Nav.m30741q(new C7724b());
        Nav.m30741q(new C20512b());
        Nav.m30742r(new C7693b());
        Nav.m30746v(new C7721m());
        return Unit.INSTANCE;
    }
}
