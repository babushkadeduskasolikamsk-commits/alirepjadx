package com.alibaba.aliexpresshd.home.p059ui;

import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.analytics.aer.AbstractC4737k;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import p364kf.C17759a;
import pe.C20167d;
import pe.C20168e;
import pe.C20171h;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.home.ui.RealMainActivity$trackTabClick$1", m58029f = "RealMainActivity.kt", m58030i = {}, m58031l = {892}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nRealMainActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RealMainActivity.kt\ncom/alibaba/aliexpresshd/home/ui/RealMainActivity$trackTabClick$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,1586:1\n1#2:1587\n*E\n"})
/* loaded from: classes4.dex */
public final class RealMainActivity$trackTabClick$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ int $index;
    final /* synthetic */ Map<String, String> $kvMap;
    int label;
    final /* synthetic */ RealMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealMainActivity$trackTabClick$1(Fragment fragment, Map<String, String> map, int i11, RealMainActivity realMainActivity, Continuation<? super RealMainActivity$trackTabClick$1> continuation) {
        super(2, continuation);
        this.$fragment = fragment;
        this.$kvMap = map;
        this.$index = i11;
        this.this$0 = realMainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new RealMainActivity$trackTabClick$1(this.$fragment, this.$kvMap, this.$index, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Fragment fragment;
        Object objM17721u5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        Map mapM75830unboximpl = null;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (C17759a.m57817M() && (fragment = this.$fragment) != null) {
                RealMainActivity realMainActivity = this.this$0;
                this.label = 1;
                objM17721u5 = realMainActivity.m17721u5(fragment, this);
                if (objM17721u5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            AbstractC4737k.m19789b(new C20168e("click_tab", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "tab"), TuplesKt.m57998to("pageArea", "footer"), TuplesKt.m57998to("spm", "footer." + ((Object) this.$kvMap.get("ae_button_type"))), TuplesKt.m57998to("tab", this.$kvMap.get("ae_button_type")), TuplesKt.m57998to("index", Boxing.boxInt(this.$index))), mapM75830unboximpl, (String) null, 38, (DefaultConstructorMarker) null));
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        C20167d c20167d = (C20167d) obj;
        objM17721u5 = c20167d != null ? c20167d.m75830unboximpl() : null;
        Map map = (Map) objM17721u5;
        C20167d c20167dM75808boximpl = map != null ? C20167d.m75808boximpl(map) : null;
        if (c20167dM75808boximpl != null) {
            mapM75830unboximpl = c20167dM75808boximpl.m75830unboximpl();
        }
        AbstractC4737k.m19789b(new C20168e("click_tab", (C20171h) null, (Map) null, MapsKt.mutableMapOf(TuplesKt.m57998to("type", "tab"), TuplesKt.m57998to("pageArea", "footer"), TuplesKt.m57998to("spm", "footer." + ((Object) this.$kvMap.get("ae_button_type"))), TuplesKt.m57998to("tab", this.$kvMap.get("ae_button_type")), TuplesKt.m57998to("index", Boxing.boxInt(this.$index))), mapM75830unboximpl, (String) null, 38, (DefaultConstructorMarker) null));
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((RealMainActivity$trackTabClick$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
