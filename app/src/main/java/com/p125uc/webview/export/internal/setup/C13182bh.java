package com.p125uc.webview.export.internal.setup;

import android.content.Context;
import android.webkit.ValueCallback;
import com.alibaba.wireless.security.SecExceptionCode;
import com.p125uc.webview.export.extension.UCCore;
import com.p125uc.webview.export.internal.p127uc.startup.C13233b;
import com.p125uc.webview.export.internal.setup.C13152ae;
import com.p125uc.webview.export.internal.setup.C13152ae.a;
import com.p125uc.webview.export.internal.utility.C13264p;

/* renamed from: com.uc.webview.export.internal.setup.bh */
/* loaded from: classes5.dex */
public class C13182bh extends AbstractC13171ax {
    @Override // com.p125uc.webview.export.internal.setup.AbstractC13171ax
    /* renamed from: a */
    public final AbstractC13195bu mo47064a(C13194bt c13194bt) {
        return new a(this, c13194bt);
    }

    @Override // com.p125uc.webview.export.internal.setup.UCAsyncTask, java.lang.Runnable
    public void run() {
        C13233b.m47169a(281);
        if (!C13153af.m47022b() || getUCM() == null) {
            m47066a(C13264p.m47402b((Context) this.mOptions.get(UCCore.OPTION_CONTEXT), this.mOptions));
        } else {
            m47067b(getUCM());
        }
        C13233b.m47169a(282);
    }

    /* renamed from: com.uc.webview.export.internal.setup.bh$a */
    public class a extends AbstractC13195bu {

        /* renamed from: a */
        int f39273a;

        /* renamed from: b */
        boolean f39274b;

        /* renamed from: c */
        final ValueCallback<Object> f39275c;

        public a(UCSubSetupTask uCSubSetupTask, C13194bt c13194bt) {
            super(uCSubSetupTask, c13194bt);
            this.f39273a = 0;
            this.f39275c = new C13183bi(this);
            Integer num = (Integer) this.f39296f.getOption(UCCore.OPTION_VERIFY_POLICY);
            if (num != null) {
                this.f39273a = num.intValue();
            }
            this.f39274b = !C13264p.m47405b((Boolean) this.f39296f.getOption(UCCore.OPTION_USE_SDK_SETUP));
        }

        /* renamed from: c */
        public static /* synthetic */ void m47072c(a aVar) {
            int i11 = C13152ae.d.f39131a;
            if ((aVar.f39273a & 32) != 0) {
                int i12 = C13152ae.d.f39132b;
                C13152ae.b bVar = C13152ae.b.CHECK_PAK;
                C13152ae c13152aeM47002a = C13152ae.m47002a();
                c13152aeM47002a.getClass();
                aVar.m47078a(i12, bVar, c13152aeM47002a.new a(new CallableC13190bp(aVar), aVar.f39275c), aVar.f39275c);
            }
        }

        @Override // com.p125uc.webview.export.internal.setup.AbstractC13195bu
        /* renamed from: a */
        public final boolean mo47068a() {
            C13233b.m47169a(298);
            this.f39296f.getOption(UCCore.OPTION_CONTEXT);
            this.f39296f.getOption(UCCore.OPTION_VERIFY_POLICY);
            if ((this.f39273a & 4) == 0) {
                C13233b.m47169a(SecExceptionCode.SEC_ERROR_STA_STORE_UNKNOWN_ERROR);
                return false;
            }
            int i11 = C13152ae.d.f39132b;
            C13152ae.b bVar = C13152ae.b.VERIFY_CORE_JAR;
            C13152ae c13152aeM47002a = C13152ae.m47002a();
            c13152aeM47002a.getClass();
            m47078a(i11, bVar, c13152aeM47002a.new a(new CallableC13184bj(this), this.f39275c), this.f39275c);
            C13233b.m47169a(SecExceptionCode.SEC_ERROR_STA_STORE_UNKNOWN_ERROR);
            return true;
        }

        @Override // com.p125uc.webview.export.internal.setup.AbstractC13195bu
        /* renamed from: b */
        public final void mo47069b() {
            C13233b.m47169a(300);
            C13233b.m47169a(302);
            int i11 = C13152ae.d.f39132b;
            C13152ae.b bVar = C13152ae.b.CHECK_OLD_KERNEL;
            C13152ae c13152aeM47002a = C13152ae.m47002a();
            c13152aeM47002a.getClass();
            m47078a(i11, bVar, c13152aeM47002a.new a(new CallableC13185bk(this), this.f39275c), this.f39275c);
            C13233b.m47169a(303);
            if ((this.f39273a & 1) != 0) {
                int i12 = C13152ae.d.f39132b;
                C13152ae.b bVar2 = C13152ae.b.VERIFY_SDK_SHELL;
                C13152ae c13152aeM47002a2 = C13152ae.m47002a();
                c13152aeM47002a2.getClass();
                m47078a(i12, bVar2, c13152aeM47002a2.new a(new CallableC13186bl(this), this.f39275c), this.f39275c);
            }
            C13233b.m47169a(304);
            int i13 = C13152ae.d.f39132b;
            C13152ae.b bVar3 = C13152ae.b.LOAD_SDK_SHELL;
            C13152ae c13152aeM47002a3 = C13152ae.m47002a();
            c13152aeM47002a3.getClass();
            m47078a(i13, bVar3, c13152aeM47002a3.new a(new CallableC13187bm(this), this.f39275c), this.f39275c);
            C13233b.m47169a(301);
        }

        /* renamed from: a */
        public static /* synthetic */ void m47070a(a aVar) {
            if (C13264p.m47405b((Boolean) aVar.f39296f.getOption(UCCore.OPTION_USE_SDK_SETUP))) {
                return;
            }
            int i11 = C13152ae.d.f39131a;
            int i12 = C13152ae.d.f39132b;
            C13152ae.b bVar = C13152ae.b.CHECK_VERSION;
            C13152ae c13152aeM47002a = C13152ae.m47002a();
            c13152aeM47002a.getClass();
            aVar.m47078a(i12, bVar, c13152aeM47002a.new a(new CallableC13188bn(aVar), aVar.f39275c), aVar.f39275c);
        }

        /* renamed from: b */
        public static /* synthetic */ void m47071b(a aVar) {
            int i11 = C13152ae.d.f39131a;
            if ((aVar.f39273a & 8) != 0) {
                int i12 = C13152ae.d.f39132b;
                C13152ae.b bVar = C13152ae.b.CHECK_SO;
                C13152ae c13152aeM47002a = C13152ae.m47002a();
                c13152aeM47002a.getClass();
                aVar.m47078a(i12, bVar, c13152aeM47002a.new a(new CallableC13189bo(aVar), aVar.f39275c), aVar.f39275c);
            }
        }
    }
}
