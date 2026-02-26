package com.aliexpress.app.init;

import android.content.Context;
import com.aliexpress.aer.aernetwork.core.C4603d;
import com.aliexpress.aer.core.network.shared.interceptors.old.auth.AntiAttackInterceptor;
import com.aliexpress.aer.core.network.shared.interceptors.old.auth.C5223a;
import com.aliexpress.aer.login.tools.C5750a;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.app.AEApp;
import com.aliexpress.module.launcher.BaseInitApplication;
import com.aliexpress.service.utils.AbstractC8190i;
import com.aliexpress.service.utils.AbstractC8192k;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.C19687a0;
import okhttp3.InterfaceC19766u;
import org.jetbrains.annotations.Nullable;
import s30.C21415i;

/* loaded from: classes4.dex */
public final class AerNetworkInit {

    /* renamed from: a */
    public static final AerNetworkInit f23737a = new AerNetworkInit();

    @Metadata(m57990d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Lcom/aliexpress/app/init/AerNetworkInit$AERNetworkInitException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "cause", "", "<init>", "(Ljava/lang/Throwable;)V", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class AERNetworkInitException extends Exception {
        public AERNetworkInitException(@Nullable Throwable th2) {
            super(th2);
        }
    }

    /* renamed from: com.aliexpress.app.init.AerNetworkInit$a */
    public static final class C7690a implements InterfaceC19766u {

        /* renamed from: a */
        public static final C7690a f23738a = new C7690a();

        @Override // okhttp3.InterfaceC19766u
        public C19687a0 intercept(InterfaceC19766u.a chain) {
            Intrinsics.checkNotNullParameter(chain, "chain");
            return chain.mo57730a(chain.mo57731b());
        }
    }

    /* renamed from: a */
    public static final void m29141a(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            AEApp aEApp = (AEApp) context;
            aEApp.m29096I();
            InterfaceC19766u antiAttackInterceptor = AbstractC8192k.m30876c(context) ? C7690a.f23738a : new AntiAttackInterceptor(null, C5753d.m23199a(), 1, 0 == true ? 1 : 0);
            InterfaceC19766u c5223a = AbstractC8192k.m30876c(context) ? C7690a.f23738a : new C5223a(null, C5753d.m23203f(), 1, null);
            C4603d.a aVar = C4603d.f16735t;
            List listM29099L = aEApp.m29099L();
            Intrinsics.checkNotNullExpressionValue(listM29099L, "getInterceptors(...)");
            aVar.m19294q(aEApp, listM29099L, antiAttackInterceptor, c5223a, new C5750a());
        } catch (IllegalStateException e11) {
            C21415i.m68740b().m68743e(new AERNetworkInitException(e11));
            AbstractC8190i.m30866d(BaseInitApplication.f24623j, e11, new Object[0]);
        }
    }
}
