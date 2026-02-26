package com.aliexpress.app.init.tasks;

import android.app.Application;
import b40.AbstractC3287a;
import com.alibaba.aliexpress.gundam.init.GdmNetConfig;
import com.alibaba.sky.auth.user.pojo.AuthInfo;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.aliexpress.app.AEApp;
import com.aliexpress.app.init.tasks.C7750j;
import com.aliexpress.module.launcher.task.AeTaggedTask;
import java.util.HashMap;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import p153db.C14002a;
import p210f7.C14450a;
import p214fb.InterfaceC14462a;
import p357k7.C17695b;
import p357k7.InterfaceC17694a;
import q40.C20364a;

/* renamed from: com.aliexpress.app.init.tasks.j */
/* loaded from: classes.dex */
public final class C7750j extends AeTaggedTask {

    /* renamed from: f */
    public static final a f23833f = new a(null);

    /* renamed from: com.aliexpress.app.init.tasks.j$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    /* renamed from: com.aliexpress.app.init.tasks.j$b */
    /* loaded from: classes4.dex */
    public static final class b implements InterfaceC14462a {

        /* renamed from: a */
        public final /* synthetic */ Application f23834a;

        public b(Application application) {
            this.f23834a = application;
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: a */
        public void mo20202a(int i11, String errMsg, Integer num, String str, String detailMessage) {
            Intrinsics.checkNotNullParameter(errMsg, "errMsg");
            Intrinsics.checkNotNullParameter(detailMessage, "detailMessage");
        }

        @Override // p214fb.InterfaceC14462a
        /* renamed from: b */
        public void mo20203b(AuthInfo authInfo) {
            if (authInfo != null) {
                GdmNetConfig.m16970X(this.f23834a, authInfo.accessToken, authInfo.accountId, authInfo.aliId);
            }
        }
    }

    public C7750j() {
        super("initRefreshToken");
        shouldRunImmediately(true);
    }

    /* renamed from: g */
    public static final boolean m29225g(Application application) {
        return C14002a.m49571a().m49572b(2, new b(application));
    }

    @Override // com.aliexpress.module.launcher.task.AeTaggedTask
    /* renamed from: d */
    public void mo29207d(final Application application, HashMap map) {
        C14450a.m50870c().m50876g(new C14450a.a() { // from class: kp.a
            @Override // p210f7.C14450a.a
            /* renamed from: a */
            public final boolean mo50878a() {
                return C7750j.m29225g(application);
            }
        });
        C14450a c14450aM50870c = C14450a.m50870c();
        AEApp aEApp = application instanceof AEApp ? (AEApp) application : null;
        c14450aM50870c.m50875f(aEApp != null ? aEApp.m29102O() : null);
        C14450a.m50870c().m50877h(new c());
    }

    /* renamed from: com.aliexpress.app.init.tasks.j$c */
    public static final class c implements InterfaceC17694a {
        @Override // p357k7.InterfaceC17694a
        /* renamed from: a */
        public void mo29226a(String str, String str2, String str3, String str4, String str5) {
            AbstractC4882b.m20318f(AbstractC3287a.m14929a(C20364a.f59966a), new Exception("module: " + str + ", monitorPoint: " + str2 + ", floorName: " + str3 + ", errorMessage = " + str5), null, 2, null);
        }

        @Override // p357k7.InterfaceC17694a
        /* renamed from: b */
        public void mo29227b(String str, String str2, String str3) {
        }

        @Override // p357k7.InterfaceC17694a
        /* renamed from: c */
        public void mo29228c(C17695b c17695b) {
        }
    }
}
