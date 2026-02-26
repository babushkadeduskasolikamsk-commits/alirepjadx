package com.aliexpress.app.main;

import android.view.MenuItem;
import androidx.fragment.app.Fragment;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;
import p364kf.C17759a;
import p822zo.C23431b;
import pe.C20167d;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.app.main.MainTabBarFragment$trackItemSelected$1", m58029f = "MainTabBarFragment.kt", m58030i = {}, m58031l = {296}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nMainTabBarFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MainTabBarFragment.kt\ncom/aliexpress/app/main/MainTabBarFragment$trackItemSelected$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,339:1\n1#2:340\n*E\n"})
/* loaded from: classes4.dex */
public final class MainTabBarFragment$trackItemSelected$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    final /* synthetic */ Fragment $fragment;
    final /* synthetic */ int $index;
    final /* synthetic */ MenuItem $item;
    final /* synthetic */ String $spmB;
    int label;
    final /* synthetic */ MainTabBarFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainTabBarFragment$trackItemSelected$1(Fragment fragment, MenuItem menuItem, int i11, String str, MainTabBarFragment mainTabBarFragment, Continuation<? super MainTabBarFragment$trackItemSelected$1> continuation) {
        super(2, continuation);
        this.$fragment = fragment;
        this.$item = menuItem;
        this.$index = i11;
        this.$spmB = str;
        this.this$0 = mainTabBarFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainTabBarFragment$trackItemSelected$1(this.$fragment, this.$item, this.$index, this.$spmB, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Fragment fragment;
        Object objM29278u5;
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        Map mapM75830unboximpl = null;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            if (C17759a.m57817M() && (fragment = this.$fragment) != null) {
                MainTabBarFragment mainTabBarFragment = this.this$0;
                this.label = 1;
                objM29278u5 = mainTabBarFragment.m29278u5(fragment, this);
                if (objM29278u5 == coroutine_suspended) {
                    return coroutine_suspended;
                }
            }
            C23431b.f69820a.m74153e(this.$item.getItemId(), this.$index, this.$spmB, mapM75830unboximpl);
            return Unit.INSTANCE;
        }
        if (i11 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        C20167d c20167d = (C20167d) obj;
        objM29278u5 = c20167d != null ? c20167d.m75830unboximpl() : null;
        Map map = (Map) objM29278u5;
        C20167d c20167dM75808boximpl = map != null ? C20167d.m75808boximpl(map) : null;
        if (c20167dM75808boximpl != null) {
            mapM75830unboximpl = c20167dM75808boximpl.m75830unboximpl();
        }
        C23431b.f69820a.m74153e(this.$item.getItemId(), this.$index, this.$spmB, mapM75830unboximpl);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MainTabBarFragment$trackItemSelected$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
