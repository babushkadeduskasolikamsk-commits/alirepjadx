package com.aliexpress.app.tasks;

import android.app.Application;
import com.aliexpress.aer.core.mixer.experimental.data.AerMixerBackendImpl;
import com.aliexpress.aer.core.mixer.experimental.data.datasource.MixerTemplatePreloader;
import com.aliexpress.app.TaskExecutor;
import com.aliexpress.service.utils.AbstractC8192k;
import com.google.firebase.remoteconfig.C12254k;
import de0.C14022b;
import java.util.List;
import je0.C17496b;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import p364kf.C17759a;
import qa0.InterfaceC20416a;
import ra0.AbstractC20722a;
import ru.aliexpress.mixer.AbstractC20895a;
import ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource;
import ua0.C22101f;
import ua0.C22180v2;
import va0.AbstractC22443a;
import va0.AbstractC22465t;
import va0.C22449d;

/* loaded from: classes.dex */
public final class MixerTemplatePreloaderInitializeTask extends TaskExecutor.AbstractC7672a {

    /* renamed from: f */
    public static final C7824a f23951f = new C7824a(null);

    /* renamed from: c */
    public final Application f23952c;

    /* renamed from: d */
    public final AbstractC22443a f23953d;

    /* renamed from: e */
    public final List f23954e;

    /* renamed from: com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask$a */
    public static final class C7824a {
        public /* synthetic */ C7824a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C7824a() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MixerTemplatePreloaderInitializeTask(Application application) {
        super(Reflection.getOrCreateKotlinClass(C7844q.class));
        Intrinsics.checkNotNullParameter(application, "application");
        this.f23952c = application;
        this.f23953d = AbstractC22465t.m71739b(null, new Function1() { // from class: com.aliexpress.app.tasks.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return MixerTemplatePreloaderInitializeTask.m29407h((C22449d) obj);
            }
        }, 1, null);
        this.f23954e = CollectionsKt.listOf("/mobile-layout/home/app");
    }

    /* renamed from: g */
    private final boolean m29406g() {
        return AbstractC8192k.m30874a(this.f23952c);
    }

    /* renamed from: h */
    public static final Unit m29407h(C22449d Json) {
        Intrinsics.checkNotNullParameter(Json, "$this$Json");
        Json.m71675e(true);
        return Unit.INSTANCE;
    }

    @Override // com.aliexpress.app.TaskExecutor.AbstractC7672a
    /* renamed from: a */
    public Object mo29122a(Continuation continuation) {
        if (!m29406g()) {
            return Unit.INSTANCE;
        }
        if (!C17759a.m57825U()) {
            return Unit.INSTANCE;
        }
        List<String> list = (List) m29408f("preload_mixer_templates_start_app", AbstractC20722a.m66310u(new C22101f(C22180v2.f65818a)));
        if (list == null) {
            list = this.f23954e;
        }
        OnlineDataSource onlineDataSource = new OnlineDataSource(new AerMixerBackendImpl(), new C14022b(AbstractC20895a.m66872a(C17496b.f50573a.m57195a()).m66871a()));
        for (String str : list) {
            MixerTemplatePreloader.f17543a.m20536c(str, new MixerTemplatePreloaderInitializeTask$execute$2$1(this, onlineDataSource, str, null));
        }
        return Unit.INSTANCE;
    }

    /* renamed from: f */
    public final Object m29408f(String str, InterfaceC20416a interfaceC20416a) {
        Object objM74317constructorimpl;
        String strM44294r = C12254k.m44281n().m44294r(str);
        Intrinsics.checkNotNullExpressionValue(strM44294r, "getString(...)");
        try {
            Result.Companion companion = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(this.f23953d.mo65389c(interfaceC20416a, strM44294r));
        } catch (Throwable th2) {
            Result.Companion companion2 = Result.INSTANCE;
            objM74317constructorimpl = Result.m74317constructorimpl(ResultKt.createFailure(th2));
        }
        if (Result.m74323isFailureimpl(objM74317constructorimpl)) {
            return null;
        }
        return objM74317constructorimpl;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object m29409i(ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource r5, java.lang.String r6, kotlin.coroutines.Continuation r7) {
        /*
            r4 = this;
            boolean r0 = r7 instanceof com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask$loadTemplate$1
            if (r0 == 0) goto L13
            r0 = r7
            com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask$loadTemplate$1 r0 = (com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask$loadTemplate$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask$loadTemplate$1 r0 = new com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask$loadTemplate$1
            r0.<init>(r4, r7)
        L18:
            java.lang.Object r7 = r0.result
            java.lang.Object r1 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L33
            if (r2 != r3) goto L2b
            kotlin.ResultKt.throwOnFailure(r7)     // Catch: java.lang.Throwable -> L29
            return r7
        L29:
            r5 = move-exception
            goto L5b
        L2b:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L33:
            kotlin.ResultKt.throwOnFailure(r7)
            kotlin.Result$Companion r7 = kotlin.Result.INSTANCE     // Catch: java.lang.Throwable -> L29
            com.aliexpress.aer.core.mixer.experimental.view.MixerArgs$Builder r7 = new com.aliexpress.aer.core.mixer.experimental.view.MixerArgs$Builder     // Catch: java.lang.Throwable -> L29
            r7.<init>(r6)     // Catch: java.lang.Throwable -> L29
            com.aliexpress.aer.core.mixer.experimental.view.MixerArgs r6 = r7.m20722b()     // Catch: java.lang.Throwable -> L29
            ru.aliexpress.mixer.data.a r6 = com.aliexpress.aer.core.mixer.experimental.presentation.AbstractC4971g.m20577c(r6)     // Catch: java.lang.Throwable -> L29
            ru.aliexpress.mixer.data.MixerRequestMeta r7 = new ru.aliexpress.mixer.data.MixerRequestMeta     // Catch: java.lang.Throwable -> L29
            r7.<init>()     // Catch: java.lang.Throwable -> L29
            java.util.List r2 = kotlin.collections.CollectionsKt.emptyList()     // Catch: java.lang.Throwable -> L29
            r6.m66899d(r7, r2)     // Catch: java.lang.Throwable -> L29
            r0.label = r3     // Catch: java.lang.Throwable -> L29
            java.lang.Object r5 = r5.mo20538a(r7, r0)     // Catch: java.lang.Throwable -> L29
            if (r5 != r1) goto L5a
            return r1
        L5a:
            return r5
        L5b:
            kotlin.Result$Companion r6 = kotlin.Result.INSTANCE
            java.lang.Object r5 = kotlin.ResultKt.createFailure(r5)
            java.lang.Object r5 = kotlin.Result.m74317constructorimpl(r5)
            boolean r6 = kotlin.Result.m74323isFailureimpl(r5)
            if (r6 == 0) goto L6c
            r5 = 0
        L6c:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.app.tasks.MixerTemplatePreloaderInitializeTask.m29409i(ru.aliexpress.mixer.experimental.data.dataSources.OnlineDataSource, java.lang.String, kotlin.coroutines.Continuation):java.lang.Object");
    }
}
