package com.aliexpress.aer.core.mediapicker.presentation.p073v3;

import android.view.View;
import androidx.core.view.ViewCompat;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p743xf.C22981b;

@Metadata(m57990d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0010\b\u001a\u00028\u0001\"\b\b\u0000\u0010\u0001*\u00020\u0000\"\b\b\u0001\u0010\u0003*\u00020\u00022\u0006\u0010\u0004\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m57991d2 = {"Landroidx/fragment/app/Fragment;", "F", "Lj4/a;", "T", "fragment", "invoke", "(Landroidx/fragment/app/Fragment;)Lj4/a;", "by/kirich1409/viewbindingdelegate/FragmentViewBindings$viewBinding$$inlined$viewBindingFragment$2", "<anonymous>"}, m57992k = 3, m57993mv = {2, 1, 0})
@SourceDebugExtension({"SMAP\nFragmentViewBindings.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings$viewBinding$2\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 Utils.kt\nby/kirich1409/viewbindingdelegate/internal/UtilsKt\n+ 4 MediaPickerBottomSheetFragmentV3.kt\ncom/aliexpress/aer/core/mediapicker/presentation/v3/MediaPickerBottomSheetFragmentV3\n*L\n1#1,98:1\n93#2:99\n17#3:100\n29#4:101\n*S KotlinDebug\n*F\n+ 1 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n*L\n93#1:100\n*E\n"})
/* renamed from: com.aliexpress.aer.core.mediapicker.presentation.v3.MediaPickerBottomSheetFragmentV3$special$$inlined$viewBindingFragment$2 */
/* loaded from: classes4.dex */
public final class C4919x3b2dda61 extends Lambda implements Function1<MediaPickerBottomSheetFragmentV3, C22981b> {
    final /* synthetic */ int $viewBindingRootId$inlined;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C4919x3b2dda61(int i11) {
        super(1);
        this.$viewBindingRootId$inlined = i11;
    }

    @Override // kotlin.jvm.functions.Function1
    @NotNull
    public final C22981b invoke(@NotNull MediaPickerBottomSheetFragmentV3 fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        View viewM9628u4 = fragment.m9628u4();
        Intrinsics.checkNotNullExpressionValue(viewM9628u4, "fragment.requireView()");
        View viewM7298w0 = ViewCompat.m7298w0(viewM9628u4, this.$viewBindingRootId$inlined);
        Intrinsics.checkNotNullExpressionValue(viewM7298w0, "ViewCompat.requireViewById(this, id)");
        return C22981b.m72837a(viewM7298w0);
    }
}
