package com.aliexpress.aer.home.fusion;

import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewGroupKt;
import com.aliexpress.aer.home.fusion.column.HomeVerticalScrollView;
import java.util.LinkedList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.InterfaceC18448n0;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.home.fusion.HomeFragment$onTabReselected$1", m58029f = "HomeFragment.kt", m58030i = {}, m58031l = {}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
@SourceDebugExtension({"SMAP\nHomeFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HomeFragment.kt\ncom/aliexpress/aer/home/fusion/HomeFragment$onTabReselected$1\n+ 2 HomeScrollExtensions.kt\ncom/aliexpress/aer/home/fusion/utils/HomeScrollExtensionsKt\n*L\n1#1,90:1\n17#2,23:91\n*S KotlinDebug\n*F\n+ 1 HomeFragment.kt\ncom/aliexpress/aer/home/fusion/HomeFragment$onTabReselected$1\n*L\n35#1:91,23\n*E\n"})
/* loaded from: classes4.dex */
public final class HomeFragment$onTabReselected$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ HomeFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HomeFragment$onTabReselected$1(HomeFragment homeFragment, Continuation<? super HomeFragment$onTabReselected$1> continuation) {
        super(2, continuation);
        this.this$0 = homeFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new HomeFragment$onTabReselected$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        IntrinsicsKt.getCOROUTINE_SUSPENDED();
        if (this.label != 0) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        ResultKt.throwOnFailure(obj);
        View viewM9549S2 = this.this$0.m9549S2();
        KeyEvent.Callback callback = null;
        ViewGroup viewGroup = viewM9549S2 instanceof ViewGroup ? (ViewGroup) viewM9549S2 : null;
        if (viewGroup == null) {
            return Unit.INSTANCE;
        }
        if (!(viewGroup instanceof HomeVerticalScrollView)) {
            LinkedList linkedList = new LinkedList();
            CollectionsKt.addAll(linkedList, ViewGroupKt.m7411a(viewGroup));
            int i11 = 0;
            while (true) {
                KeyEvent.Callback callback2 = (View) linkedList.pollFirst();
                if (callback2 == null) {
                    break;
                }
                if (!(callback2 instanceof HomeVerticalScrollView)) {
                    if (callback2 instanceof ViewGroup) {
                        CollectionsKt.addAll(linkedList, ViewGroupKt.m7411a((ViewGroup) callback2));
                        i11++;
                    }
                    if (linkedList.isEmpty() && i11 != 10) {
                        break;
                    }
                } else {
                    callback = callback2;
                    break;
                }
            }
        } else {
            callback = viewGroup;
        }
        HomeVerticalScrollView homeVerticalScrollView = (HomeVerticalScrollView) callback;
        if (homeVerticalScrollView == null) {
            return Unit.INSTANCE;
        }
        if (homeVerticalScrollView.m22264S0()) {
            homeVerticalScrollView.m22269o1();
        } else if (homeVerticalScrollView.m22263R0()) {
            homeVerticalScrollView.m22270p1();
        } else {
            homeVerticalScrollView.m22270p1();
        }
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((HomeFragment$onTabReselected$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
