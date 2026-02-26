package com.alibaba.aliexpresshd.home.p059ui;

import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import pe.C20167d;

@Metadata(m57992k = 3, m57993mv = {2, 1, 0}, m57995xi = 48)
@DebugMetadata(m58028c = "com.alibaba.aliexpresshd.home.ui.RealMainActivity", m58029f = "RealMainActivity.kt", m58030i = {}, m58031l = {1522}, m58032m = "waitCurrentAerPage-IphcMgA", m58033n = {}, m58034s = {})
/* loaded from: classes4.dex */
public final class RealMainActivity$waitCurrentAerPage$1 extends ContinuationImpl {
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ RealMainActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RealMainActivity$waitCurrentAerPage$1(RealMainActivity realMainActivity, Continuation<? super RealMainActivity$waitCurrentAerPage$1> continuation) {
        super(continuation);
        this.this$0 = realMainActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        Object objM17721u5 = this.this$0.m17721u5(null, this);
        if (objM17721u5 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return objM17721u5;
        }
        Map map = (Map) objM17721u5;
        if (map != null) {
            return C20167d.m75808boximpl(map);
        }
        return null;
    }
}
