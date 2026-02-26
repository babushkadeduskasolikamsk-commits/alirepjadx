package com.aliexpress.app.tasks;

import android.app.Application;
import androidx.view.AbstractC2150h;
import androidx.view.C2149g0;
import androidx.view.InterfaceC2152i;
import androidx.view.InterfaceC2178v;
import com.aliexpress.app.C7821o;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.service.utils.AbstractC8192k;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import p218ff.AbstractC14479b;
import p364kf.C17759a;
import p488p8.C20102g;

/* loaded from: classes.dex */
public final class MobileDataSendingInitializeTask extends TaskExecutor.AbstractC7672a {

    /* renamed from: c */
    public final Application f23955c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileDataSendingInitializeTask(Application application) {
        super(new KClass[0]);
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23955c = application;
    }

    /* renamed from: e */
    public static final Unit m29411e() {
        C2149g0.f7810i.m10348a().mo1133U1().mo10257a(new InterfaceC2152i() { // from class: com.aliexpress.app.tasks.MobileDataSendingInitializeTask$execute$2$1
            @Override // androidx.view.InterfaceC2152i
            /* renamed from: b */
            public /* synthetic */ void mo9208b(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10350a(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onDestroy(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10351b(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onPause(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10352c(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public void onResume(InterfaceC2178v owner) {
                Intrinsics.checkNotNullParameter(owner, "owner");
                if (C17759a.m57839e0()) {
                    C20102g.m64463u().mo17501a(true);
                }
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onStart(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10354e(this, interfaceC2178v);
            }

            @Override // androidx.view.InterfaceC2152i
            public /* synthetic */ void onStop(InterfaceC2178v interfaceC2178v) {
                AbstractC2150h.m10355f(this, interfaceC2178v);
            }
        });
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    private final boolean m29412f() {
        return AbstractC8192k.m30874a(this.f23955c);
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!m29412f()) {
            return Unit.INSTANCE;
        }
        C20102g.m64463u().mo17501a(true);
        C7821o.f23946a.m29400a();
        AbstractC14479b.m50964b(new Function0() { // from class: com.aliexpress.app.tasks.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MobileDataSendingInitializeTask.m29411e();
            }
        });
        return Unit.INSTANCE;
    }
}
