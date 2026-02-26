package com.alibaba.aliexpresshd.firebase.repositories;

import android.content.Context;
import androidx.work.C2924c;
import androidx.work.C2996n;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkManager;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import i10.InterfaceC15262f;
import i10.InterfaceC15264g;
import java.util.concurrent.TimeUnit;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import p488p8.AbstractC20103h;

/* loaded from: classes.dex */
public final class SendFirebaseMobileDataImpl implements InterfaceC4167e {

    /* renamed from: d */
    public static final C4159a f14202d = new C4159a(null);

    /* renamed from: a */
    public final Context f14203a;

    /* renamed from: b */
    public final InterfaceC4165c f14204b;

    /* renamed from: c */
    public final InterfaceC18448n0 f14205c;

    /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataImpl$a */
    public static final class C4159a {
        public /* synthetic */ C4159a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4159a() {
        }
    }

    public SendFirebaseMobileDataImpl(Context context, InterfaceC4165c firebaseTokenRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(firebaseTokenRepository, "firebaseTokenRepository");
        this.f14203a = context;
        this.f14204b = firebaseTokenRepository;
        this.f14205c = AbstractC18452o0.m59180a(C18527z0.m59437b());
    }

    /* renamed from: i */
    public static final Unit m17498i(SendFirebaseMobileDataImpl sendFirebaseMobileDataImpl, boolean z11, String str) {
        sendFirebaseMobileDataImpl.f14204b.mo17534c(str);
        AbstractC18431j.m59116d(sendFirebaseMobileDataImpl.f14205c, null, null, new SendFirebaseMobileDataImpl$execute$1$1(sendFirebaseMobileDataImpl, z11, null), 3, null);
        return Unit.INSTANCE;
    }

    /* renamed from: j */
    public static final void m17499j(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: k */
    public static final void m17500k(Exception throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        AbstractC20103h.m64472a("Can't obtain firebase token", throwable);
    }

    @Override // com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4167e
    /* renamed from: a */
    public void mo17501a(final boolean z11) {
        Task token = FirebaseMessaging.getInstance().getToken();
        final Function1 function1 = new Function1() { // from class: com.alibaba.aliexpresshd.firebase.repositories.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SendFirebaseMobileDataImpl.m17498i(this.f14221a, z11, (String) obj);
            }
        };
        token.mo37723g(new InterfaceC15264g() { // from class: com.alibaba.aliexpresshd.firebase.repositories.g
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                SendFirebaseMobileDataImpl.m17499j(function1, obj);
            }
        }).mo37721e(new InterfaceC15262f() { // from class: com.alibaba.aliexpresshd.firebase.repositories.h
            @Override // i10.InterfaceC15262f
            public final void onFailure(Exception exc) {
                SendFirebaseMobileDataImpl.m17500k(exc);
            }
        });
    }

    /* renamed from: g */
    public final void m17502g() {
        WorkManager.m13716h(this.f14203a).m13722e("save-last-open", ExistingWorkPolicy.REPLACE, (C2996n) ((C2996n.a) ((C2996n.a) new C2996n.a(SaveLastOpenWorker.class).m14078h(new C2924c.a().m13765b(NetworkType.CONNECTED).m13764a())).m14080j(Random.INSTANCE.nextLong(0L, 10L), TimeUnit.MINUTES)).m14073a());
    }

    /* renamed from: h */
    public final void m17503h() {
        WorkManager.m13716h(this.f14203a).m13722e("mobile-state", ExistingWorkPolicy.REPLACE, (C2996n) ((C2996n.a) ((C2996n.a) new C2996n.a(MobileStateWorker.class).m14078h(new C2924c.a().m13765b(NetworkType.CONNECTED).m13764a())).m14080j(Random.INSTANCE.nextLong(0L, 5L), TimeUnit.MINUTES)).m14073a());
    }
}
