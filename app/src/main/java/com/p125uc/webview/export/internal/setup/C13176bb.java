package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.webkit.ValueCallback;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13152ae.a;
import com.p125uc.webview.export.internal.utility.C13264p;

/* renamed from: com.uc.webview.export.internal.setup.bb */
/* loaded from: classes5.dex */
public final class C13176bb extends AbstractC13171ax {

    /* renamed from: com.uc.webview.export.internal.setup.bb$a */
    public class a extends AbstractC13195bu {

        /* renamed from: a */
        final ValueCallback<Object> f39259a;

        public a(UCSubSetupTask uCSubSetupTask, C13194bt c13194bt) {
            super(uCSubSetupTask, c13194bt);
            this.f39259a = new C13177bc(this);
        }

        @Override // com.p125uc.webview.export.internal.setup.AbstractC13195bu
        /* renamed from: a */
        public final boolean mo47068a() {
            C13233b.m47169a(298);
            Context context = (Context) this.f39296f.getOption(UCCore.OPTION_CONTEXT);
            boolean zM47405b = C13264p.m47405b((Boolean) C13176bb.this.mOptions.get(UCCore.OPTION_USE_SDK_SETUP));
            boolean z11 = !zM47405b;
            if (!zM47405b) {
                int i11 = C13152ae.d.f39132b;
                C13152ae.b bVar = C13152ae.b.CHECK_VERSION;
                C13152ae c13152aeM47002a = C13152ae.m47002a();
                c13152aeM47002a.getClass();
                m47078a(i11, bVar, c13152aeM47002a.new a(new CallableC13178bd(this, context), this.f39259a), this.f39259a);
            }
            int i12 = C13152ae.d.f39132b;
            C13152ae.b bVar2 = C13152ae.b.CHECK_OLD_KERNEL;
            C13152ae c13152aeM47002a2 = C13152ae.m47002a();
            c13152aeM47002a2.getClass();
            m47078a(i12, bVar2, c13152aeM47002a2.new a(new CallableC13179be(this, context, z11), this.f39259a), this.f39259a);
            C13233b.m47169a(SecExceptionCode.SEC_ERROR_STA_STORE_UNKNOWN_ERROR);
            return true;
        }

        @Override // com.p125uc.webview.export.internal.setup.AbstractC13195bu
        /* renamed from: b */
        public final void mo47069b() {
            C13233b.m47169a(300);
            Context context = (Context) this.f39296f.getOption(UCCore.OPTION_CONTEXT);
            Integer num = (Integer) this.f39296f.getOption(UCCore.OPTION_VERIFY_POLICY);
            C13233b.m47169a(302);
            C13233b.m47169a(303);
            if (num != null && (num.intValue() & 8) != 0) {
                int i11 = C13152ae.d.f39132b;
                C13152ae.b bVar = C13152ae.b.CHECK_SO;
                C13152ae c13152aeM47002a = C13152ae.m47002a();
                c13152aeM47002a.getClass();
                m47078a(i11, bVar, c13152aeM47002a.new a(new CallableC13180bf(this, context, num), this.f39259a), this.f39259a);
            }
            C13233b.m47169a(304);
            if (num != null && (num.intValue() & 32) != 0) {
                int i12 = C13152ae.d.f39132b;
                C13152ae.b bVar2 = C13152ae.b.CHECK_PAK;
                C13152ae c13152aeM47002a2 = C13152ae.m47002a();
                c13152aeM47002a2.getClass();
                m47078a(i12, bVar2, c13152aeM47002a2.new a(new CallableC13181bg(this, context, num), this.f39259a), this.f39259a);
            }
            C13233b.m47169a(301);
        }
    }

    @Override // com.p125uc.webview.export.internal.setup.AbstractC13171ax
    /* renamed from: a */
    public final AbstractC13195bu mo47064a(C13194bt c13194bt) {
        return new a(this, c13194bt);
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public final void run() {
        C13233b.m47169a(279);
        if (!C13153af.m47022b() || getUCM() == null) {
            m47066a(C13264p.m47385a((Context) this.mOptions.get(UCCore.OPTION_CONTEXT), this.mOptions));
        } else {
            m47067b(getUCM());
        }
        C13233b.m47169a(280);
    }

    @Override // com.p125uc.webview.export.internal.setup.AbstractC13171ax
    /* renamed from: a */
    public final void mo47065a(String str, Object obj) {
        if (C13264p.m47395a(str) || obj == null) {
            return;
        }
        try {
            if (((Boolean) ((UCCore.Callable) obj).call(str)).booleanValue()) {
            } else {
                throw new UCSetupException(4031, "inject failed.");
            }
        } catch (Exception e11) {
            throw new UCSetupException(4031, e11);
        }
    }
}
