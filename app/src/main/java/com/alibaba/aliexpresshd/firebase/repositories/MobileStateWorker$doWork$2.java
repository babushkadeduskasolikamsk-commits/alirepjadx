package com.alibaba.aliexpresshd.firebase.repositories;

import androidx.work.AbstractC2994l;
import com.alibaba.aliexpresshd.firebase.dto.FirebaseMobileData;
import com.alibaba.wireless.security.SecExceptionCode;
import com.aliexpress.aer.aernetwork.businessresult.AERBusinessResult;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.C18451o;
import kotlinx.coroutines.InterfaceC18443m;
import kotlinx.coroutines.InterfaceC18448n0;
import p015ab.C0170f;
import p185ed.InterfaceC14221a;
import p364kf.C17759a;
import p511q8.C20400b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "Landroidx/work/l$a;", "<anonymous>", "(Lkotlinx/coroutines/n0;)Landroidx/work/l$a;"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$2", m58029f = "MobileStateWorker.kt", m58030i = {0}, m58031l = {SecExceptionCode.SEC_ERROR_INIT_DYNAMIC_UPDATE_ERROR}, m58032m = "invokeSuspend", m58033n = {"$this$withContext"}, m58034s = {"L$0"})
@SourceDebugExtension({"SMAP\nMobileStateWorker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MobileStateWorker.kt\ncom/alibaba/aliexpresshd/firebase/repositories/MobileStateWorker$doWork$2\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,134:1\n426#2,11:135\n*S KotlinDebug\n*F\n+ 1 MobileStateWorker.kt\ncom/alibaba/aliexpresshd/firebase/repositories/MobileStateWorker$doWork$2\n*L\n65#1:135,11\n*E\n"})
/* loaded from: classes.dex */
public final class MobileStateWorker$doWork$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super AbstractC2994l.a>, Object> {
    final /* synthetic */ FirebaseMobileData $data;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;
    final /* synthetic */ MobileStateWorker this$0;

    /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.MobileStateWorker$doWork$2$a */
    /* loaded from: classes4.dex */
    public static final class C4156a implements InterfaceC14221a {

        /* renamed from: a */
        public final /* synthetic */ MobileStateWorker f14194a;

        /* renamed from: b */
        public final /* synthetic */ FirebaseMobileData f14195b;

        /* renamed from: c */
        public final /* synthetic */ InterfaceC18443m f14196c;

        public C4156a(MobileStateWorker mobileStateWorker, FirebaseMobileData firebaseMobileData, InterfaceC18443m interfaceC18443m) {
            this.f14194a = mobileStateWorker;
            this.f14195b = firebaseMobileData;
            this.f14196c = interfaceC18443m;
        }

        @Override // p185ed.InterfaceC14221a
        /* renamed from: a */
        public void mo17466a(AERBusinessResult result) {
            AbstractC2994l.a aVarM14042b;
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getResponseCode() == 200) {
                this.f14194a.m17475r(this.f14195b);
                aVarM14042b = AbstractC2994l.a.m14043c();
            } else {
                aVarM14042b = AbstractC2994l.a.m14042b();
            }
            Intrinsics.checkNotNull(aVarM14042b);
            this.f14196c.mo59132p(aVarM14042b, null);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MobileStateWorker$doWork$2(MobileStateWorker mobileStateWorker, FirebaseMobileData firebaseMobileData, Continuation<? super MobileStateWorker$doWork$2> continuation) {
        super(2, continuation);
        this.this$0 = mobileStateWorker;
        this.$data = firebaseMobileData;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        MobileStateWorker$doWork$2 mobileStateWorker$doWork$2 = new MobileStateWorker$doWork$2(this.this$0, this.$data, continuation);
        mobileStateWorker$doWork$2.L$0 = obj;
        return mobileStateWorker$doWork$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        C18451o c18451o;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 != 0) {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
            return obj;
        }
        ResultKt.throwOnFailure(obj);
        InterfaceC18448n0 interfaceC18448n0 = (InterfaceC18448n0) this.L$0;
        MobileStateWorker mobileStateWorker = this.this$0;
        FirebaseMobileData firebaseMobileData = this.$data;
        this.L$0 = interfaceC18448n0;
        this.L$1 = mobileStateWorker;
        this.L$2 = firebaseMobileData;
        this.label = 1;
        C18451o c18451o2 = new C18451o(IntrinsicsKt.intercepted(this), 1);
        c18451o2.m59156I();
        String strM565e = C0170f.f416g.m586b().m565e();
        if (C17759a.m57861r0()) {
            c18451o = c18451o2;
            AbstractC18431j.m59116d(interfaceC18448n0, null, null, new MobileStateWorker$doWork$2$1$1(mobileStateWorker, firebaseMobileData, strM565e, c18451o2, null), 3, null);
        } else {
            c18451o = c18451o2;
            mobileStateWorker.m17469l().m19229h(new C20400b(firebaseMobileData, strM565e, new C4156a(mobileStateWorker, firebaseMobileData, c18451o)));
        }
        Object objM59153B = c18451o.m59153B();
        if (objM59153B == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            DebugProbesKt.probeCoroutineSuspended(this);
        }
        return objM59153B == coroutine_suspended ? coroutine_suspended : objM59153B;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super AbstractC2994l.a> continuation) {
        return ((MobileStateWorker$doWork$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
