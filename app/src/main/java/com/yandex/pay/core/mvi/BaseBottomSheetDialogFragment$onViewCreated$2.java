package com.yandex.pay.core.mvi;

import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: Add missing generic type declarations: [SIDE_EFFECT] */
@Metadata(m57992k = 3, m57993mv = {2, 0, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public /* synthetic */ class BaseBottomSheetDialogFragment$onViewCreated$2<SIDE_EFFECT> extends FunctionReferenceImpl implements Function1<SIDE_EFFECT, Unit> {
    public BaseBottomSheetDialogFragment$onViewCreated$2(Object obj) {
        super(1, obj, BaseBottomSheetDialogFragment.class, "sideEffect", "sideEffect(Ljava/lang/Object;)V", 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
        invoke2((BaseBottomSheetDialogFragment$onViewCreated$2<SIDE_EFFECT>) obj);
        return Unit.INSTANCE;
    }

    /* renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(SIDE_EFFECT p02) {
        Intrinsics.checkNotNullParameter(p02, "p0");
        ((BaseBottomSheetDialogFragment) this.receiver).m47991k5(p02);
    }
}
