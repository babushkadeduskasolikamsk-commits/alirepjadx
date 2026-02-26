package com.aliexpress.aer.search.image;

import androidx.fragment.app.FragmentActivity;
import androidx.view.result.AbstractC0470g;
import com.aliexpress.aer.search.image.gallery.GalleryFragment;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.InterfaceC18448n0;
import p350k0.C17622e;
import p525qn.C20505i;

@Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
@DebugMetadata(m58028c = "com.aliexpress.aer.search.image.MainCameraFragment$initListener$1$4$1", m58029f = "MainCameraFragment.kt", m58030i = {}, m58031l = {238}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class MainCameraFragment$initListener$1$4$1 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
    int label;
    final /* synthetic */ MainCameraFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MainCameraFragment$initListener$1$4$1(MainCameraFragment mainCameraFragment, Continuation<? super MainCameraFragment$initListener$1$4$1> continuation) {
        super(2, continuation);
        this.this$0 = mainCameraFragment;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
        return new MainCameraFragment$initListener$1$4$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    public final Object invokeSuspend(Object obj) {
        Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        int i11 = this.label;
        if (i11 == 0) {
            ResultKt.throwOnFailure(obj);
            this.this$0.m28178J5().f53140i.setClickable(false);
            C20505i c20505i = this.this$0.permissionsUtils;
            if (c20505i == null) {
                Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
                c20505i = null;
            }
            if (c20505i.m65541i()) {
                this.this$0.m28182P5();
                GalleryFragment galleryFragmentM28181N5 = this.this$0.m28181N5();
                if (galleryFragmentM28181N5 != null) {
                    galleryFragmentM28181N5.m28237C5();
                }
            } else {
                C20505i c20505i2 = this.this$0.permissionsUtils;
                if (c20505i2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
                    c20505i2 = null;
                }
                if (c20505i2.m65540h()) {
                    this.this$0.pickMediaResultLauncher.m1256a(AbstractC0470g.m1261a(C17622e.c.f50816a));
                } else {
                    C20505i c20505i3 = this.this$0.permissionsUtils;
                    if (c20505i3 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
                        c20505i3 = null;
                    }
                    FragmentActivity fragmentActivityM9613p4 = this.this$0.m9613p4();
                    Intrinsics.checkNotNullExpressionValue(fragmentActivityM9613p4, "requireActivity(...)");
                    if (c20505i3.m65546o(fragmentActivityM9613p4)) {
                        this.this$0.m28192l6(true, false);
                    } else {
                        C20505i c20505i4 = this.this$0.permissionsUtils;
                        if (c20505i4 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("permissionsUtils");
                            c20505i4 = null;
                        }
                        C20505i.m65534n(c20505i4, C20505i.f60287f.m65547a(), null, 2, null);
                    }
                }
            }
            this.label = 1;
            if (DelayKt.m58190b(1000L, this) == coroutine_suspended) {
                return coroutine_suspended;
            }
        } else {
            if (i11 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        this.this$0.m28178J5().f53140i.setClickable(true);
        return Unit.INSTANCE;
    }

    @Override // kotlin.jvm.functions.Function2
    public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
        return ((MainCameraFragment$initListener$1$4$1) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
    }
}
