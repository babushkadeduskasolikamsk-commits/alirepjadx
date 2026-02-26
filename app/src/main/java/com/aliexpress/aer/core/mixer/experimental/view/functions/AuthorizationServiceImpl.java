package com.aliexpress.aer.core.mixer.experimental.view.functions;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.aliexpress.aer.core.cookie.AerCookieManager;
import com.aliexpress.aer.core.cookie.C4855e;
import com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl;
import com.aliexpress.aer.login.tools.C5753d;
import com.aliexpress.aer.login.tools.usecase.ClearLocalUserDataUseCase;
import com.aliexpress.aer.login.user.data.C7039f;
import fusion.biz.common.authorization.InterfaceC14552a;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18457p1;
import p718wq.AbstractC22815a;
import p718wq.InterfaceC22816b;

/* loaded from: classes.dex */
public final class AuthorizationServiceImpl implements InterfaceC14552a {

    /* renamed from: a */
    public final Context f17744a;

    /* renamed from: b */
    public final ClearLocalUserDataUseCase f17745b;

    /* renamed from: c */
    public final AerCookieManager f17746c;

    /* renamed from: d */
    public final Handler f17747d;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.functions.AuthorizationServiceImpl$a */
    /* loaded from: classes4.dex */
    public static final class C5025a implements InterfaceC22816b {

        /* renamed from: b */
        public final /* synthetic */ Function1 f17749b;

        public C5025a(Function1 function1) {
            this.f17749b = function1;
        }

        /* renamed from: c */
        public static final void m20856c(Function1 function1) {
            function1.invoke(Boolean.FALSE);
        }

        /* renamed from: d */
        public static final void m20857d(Function1 function1) {
            function1.invoke(Boolean.TRUE);
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginCancel() {
            Handler handler = AuthorizationServiceImpl.this.f17747d;
            final Function1 function1 = this.f17749b;
            handler.post(new Runnable() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.c
                @Override // java.lang.Runnable
                public final void run() {
                    AuthorizationServiceImpl.C5025a.m20856c(function1);
                }
            });
        }

        @Override // p718wq.InterfaceC22816b
        public void onLoginSuccess() {
            Handler handler = AuthorizationServiceImpl.this.f17747d;
            final Function1 function1 = this.f17749b;
            handler.post(new Runnable() { // from class: com.aliexpress.aer.core.mixer.experimental.view.functions.b
                @Override // java.lang.Runnable
                public final void run() {
                    AuthorizationServiceImpl.C5025a.m20857d(function1);
                }
            });
        }
    }

    public AuthorizationServiceImpl(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.f17744a = context;
        this.f17745b = C5753d.m23200b();
        this.f17746c = C4855e.f17346a.m20250g();
        this.f17747d = new Handler(Looper.getMainLooper());
    }

    @Override // fusion.biz.common.authorization.InterfaceC14552a
    /* renamed from: a */
    public boolean mo20851a() {
        return C7039f.f22165a.mo26839a();
    }

    @Override // fusion.biz.common.authorization.InterfaceC14552a
    /* renamed from: b */
    public void mo20852b(Function1 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        AbstractC22815a.m72456b(this.f17744a, new C5025a(callback));
    }

    @Override // fusion.biz.common.authorization.InterfaceC14552a
    /* renamed from: c */
    public void mo20853c(boolean z11) {
        AbstractC18431j.m59116d(C18457p1.f53675a, null, null, new AuthorizationServiceImpl$clearUserData$1(this, z11, null), 3, null);
    }
}
