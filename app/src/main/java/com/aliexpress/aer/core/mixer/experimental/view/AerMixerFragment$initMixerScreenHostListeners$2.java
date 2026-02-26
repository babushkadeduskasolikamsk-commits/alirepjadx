package com.aliexpress.aer.core.mixer.experimental.view;

import com.aliexpress.aer.core.navigation.presenter.C5139b;
import com.aliexpress.aer.core.navigation.presenter.C5140c;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.InterfaceC18297e;
import p219fg.AbstractC14487f;
import zd0.C23396b;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2", m58029f = "AerMixerFragment.kt", m58030i = {}, m58031l = {454, 461}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes.dex */
public final class AerMixerFragment$initMixerScreenHostListeners$2 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ InterfaceC5091o0 $mixerNavigationController;
    int label;
    final /* synthetic */ AerMixerFragment this$0;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2$a */
    /* loaded from: classes4.dex */
    public static final class C4986a implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ AerMixerFragment f17648a;

        public C4986a(AerMixerFragment aerMixerFragment) {
            this.f17648a = aerMixerFragment;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(C5139b c5139b, Continuation continuation) {
            C23396b c23396bM67121z0 = this.f17648a.mo20682Q5().m67121z0();
            List listM20989a = c5139b.m20989a();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listM20989a, 10));
            Iterator it = listM20989a.iterator();
            while (it.hasNext()) {
                arrayList.add(AbstractC14487f.m50987a((C5140c) it.next()));
            }
            C23396b.m74045g(c23396bM67121z0, "mixer.backstackUpdated", arrayList, null, 4, null);
            return Unit.INSTANCE;
        }
    }

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2$b */
    /* loaded from: classes4.dex */
    public static final class C4987b implements InterfaceC18297e {

        /* renamed from: a */
        public final /* synthetic */ AerMixerFragment f17649a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC5091o0 f17650b;

        public C4987b(AerMixerFragment aerMixerFragment, InterfaceC5091o0 interfaceC5091o0) {
            this.f17649a = aerMixerFragment;
            this.f17650b = interfaceC5091o0;
        }

        @Override // kotlinx.coroutines.flow.InterfaceC18297e
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object emit(Unit unit, Continuation continuation) {
            if (this.f17649a.m9549S2() == null) {
                return Unit.INSTANCE;
            }
            C23396b c23396bM67121z0 = this.f17649a.mo20682Q5().m67121z0();
            List listMo20759e = this.f17650b.mo20759e();
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(listMo20759e, 10));
            Iterator it = listMo20759e.iterator();
            while (it.hasNext()) {
                arrayList.add(((C5020d0) it.next()).m20836a());
            }
            C23396b.m74045g(c23396bM67121z0, "mixer.backstackUpdated", arrayList, null, 4, null);
            return Unit.INSTANCE;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AerMixerFragment$initMixerScreenHostListeners$2(AerMixerFragment aerMixerFragment, InterfaceC5091o0 interfaceC5091o0, Continuation<? super AerMixerFragment$initMixerScreenHostListeners$2> continuation) {
        super(2, continuation);
        this.this$0 = aerMixerFragment;
        this.$mixerNavigationController = interfaceC5091o0;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new AerMixerFragment$initMixerScreenHostListeners$2(this.this$0, this.$mixerNavigationController, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003e, code lost:
    
        if (r6.mo7947a(r1, r5) == r0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0060, code lost:
    
        if (r6.mo7947a(r1, r5) == r0) goto L23;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object invokeSuspend(java.lang.Object r6) {
        /*
            r5 = this;
            java.lang.Object r0 = kotlin.coroutines.intrinsics.IntrinsicsKt.getCOROUTINE_SUSPENDED()
            int r1 = r5.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L1e
            if (r1 == r3) goto L1a
            if (r1 == r2) goto L16
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L16:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L63
        L1a:
            kotlin.ResultKt.throwOnFailure(r6)
            goto L41
        L1e:
            kotlin.ResultKt.throwOnFailure(r6)
            boolean r6 = p364kf.C17759a.m57808F0()
            if (r6 == 0) goto L47
            com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r6 = r5.this$0
            com.aliexpress.aer.core.navigation.presenter.d r6 = r6.mo20627C0()
            kotlinx.coroutines.flow.h1 r6 = r6.mo20998g()
            com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2$a r1 = new com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2$a
            com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r2 = r5.this$0
            r1.<init>(r2)
            r5.label = r3
            java.lang.Object r6 = r6.mo7947a(r1, r5)
            if (r6 != r0) goto L41
            goto L62
        L41:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        L47:
            com.aliexpress.aer.core.mixer.experimental.view.o0 r6 = r5.$mixerNavigationController
            if (r6 == 0) goto L69
            kotlinx.coroutines.flow.a1 r6 = r6.mo20756b()
            if (r6 == 0) goto L69
            com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2$b r1 = new com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2$b
            com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment r3 = r5.this$0
            com.aliexpress.aer.core.mixer.experimental.view.o0 r4 = r5.$mixerNavigationController
            r1.<init>(r3, r4)
            r5.label = r2
            java.lang.Object r6 = r6.mo7947a(r1, r5)
            if (r6 != r0) goto L63
        L62:
            return r0
        L63:
            kotlin.KotlinNothingValueException r6 = new kotlin.KotlinNothingValueException
            r6.<init>()
            throw r6
        L69:
            kotlin.Unit r6 = kotlin.Unit.INSTANCE
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment$initMixerScreenHostListeners$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((AerMixerFragment$initMixerScreenHostListeners$2) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
