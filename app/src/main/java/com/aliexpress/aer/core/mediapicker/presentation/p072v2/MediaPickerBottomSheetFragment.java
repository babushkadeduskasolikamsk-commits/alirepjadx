package com.aliexpress.aer.core.mediapicker.presentation.p072v2;

import android.content.DialogInterface;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.os.AbstractC1586d;
import androidx.core.view.InterfaceC1706u;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.AbstractC2094x;
import androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k;
import by.kirich1409.viewbindingdelegate.AbstractC3468e;
import by.kirich1409.viewbindingdelegate.InterfaceC3469f;
import com.aliexpress.aer.core.mediapicker.AbstractC4933q;
import com.aliexpress.aer.core.mediapicker.AbstractC4934r;
import com.aliexpress.aer.core.mediapicker.AbstractC4935s;
import com.aliexpress.aer.core.mediapicker.C4903p;
import com.aliexpress.aer.core.mediapicker.ExtensionsKt;
import com.aliexpress.aer.core.mediapicker.InterfaceC4891d;
import com.aliexpress.aer.core.mediapicker.InterfaceC4892e;
import com.aliexpress.aer.core.mediapicker.InterfaceC4902o;
import com.aliexpress.aer.core.mediapicker.model.MediaFile;
import com.aliexpress.aer.core.mediapicker.model.MediaInputType;
import com.aliexpress.aer.core.mediapicker.model.MediaResult;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p259h6.AbstractC15050a;
import p350k0.C17622e;
import p365kj.AbstractC17781e;
import p598s2.C21374c;
import p743xf.C22980a;
import p743xf.C22982c;
import sj.C21572q;

@Metadata(m57990d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 (2\u00020\u00012\u00020\u0002:\u0001)B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0004J!\u0010\u000b\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0011\u0010\u0004R\u001b\u0010\u0017\u001a\u00020\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u001d\u001a\u00020\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0016\u0010!\u001a\u00020\u001e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001a\u0010'\u001a\u00020\"8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&¨\u0006*"}, m57991d2 = {"Lcom/aliexpress/aer/core/mediapicker/presentation/v2/MediaPickerBottomSheetFragment;", "Lsj/q;", "Lcom/aliexpress/aer/core/mediapicker/d;", "<init>", "()V", "", "P5", "Landroid/view/View;", "view", "Landroid/os/Bundle;", "savedInstanceState", "M3", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroid/content/DialogInterface;", "dialog", "onDismiss", "(Landroid/content/DialogInterface;)V", "W5", "Lxf/a;", "Z0", "Lby/kirich1409/viewbindingdelegate/f;", "N5", "()Lxf/a;", "binding", "Lcom/aliexpress/aer/core/mediapicker/o;", "a1", "Lkotlin/Lazy;", "O5", "()Lcom/aliexpress/aer/core/mediapicker/o;", "mediaResultListener", "", "b1", "I", "initialBottomMargin", "Lcom/aliexpress/aer/core/mediapicker/e;", "c1", "Lcom/aliexpress/aer/core/mediapicker/e;", "j0", "()Lcom/aliexpress/aer/core/mediapicker/e;", "mediaRequestLauncher", "d1", "a", "core-mediapicker_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nMediaPickerBottomSheetFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MediaPickerBottomSheetFragment.kt\ncom/aliexpress/aer/core/mediapicker/presentation/v2/MediaPickerBottomSheetFragment\n+ 2 FragmentViewBindings.kt\nby/kirich1409/viewbindingdelegate/FragmentViewBindings\n+ 3 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,108:1\n85#2,3:109\n70#2:112\n92#2:113\n70#2:114\n368#3:115\n329#3,4:116\n*S KotlinDebug\n*F\n+ 1 MediaPickerBottomSheetFragment.kt\ncom/aliexpress/aer/core/mediapicker/presentation/v2/MediaPickerBottomSheetFragment\n*L\n29#1:109,3\n29#1:112\n29#1:113\n29#1:114\n83#1:115\n94#1:116,4\n*E\n"})
/* loaded from: classes4.dex */
public final class MediaPickerBottomSheetFragment extends C21572q implements InterfaceC4891d {

    /* renamed from: Z0, reason: from kotlin metadata */
    public final InterfaceC3469f binding;

    /* renamed from: a1, reason: from kotlin metadata */
    public final Lazy mediaResultListener;

    /* renamed from: b1, reason: from kotlin metadata */
    public int initialBottomMargin;

    /* renamed from: c1, reason: from kotlin metadata */
    public final InterfaceC4892e mediaRequestLauncher;

    /* renamed from: e1 */
    public static final /* synthetic */ KProperty[] f17429e1 = {Reflection.property1(new PropertyReference1Impl(MediaPickerBottomSheetFragment.class, "binding", "getBinding()Lcom/aliexpress/aer/core/mediapicker/databinding/MediaPickerBottomSheetFragmentBinding;", 0))};

    /* renamed from: d1, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.aer.core.mediapicker.presentation.v2.MediaPickerBottomSheetFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final MediaPickerBottomSheetFragment m20410a() {
            return new MediaPickerBottomSheetFragment();
        }

        public Companion() {
        }
    }

    public MediaPickerBottomSheetFragment() {
        super(Integer.valueOf(AbstractC4934r.f17479c), false, 2, null);
        final int i11 = AbstractC4933q.f17470i;
        InterfaceC3469f interfaceC3469fM15365a = AbstractC3468e.m15365a(this, new Function1<DialogInterfaceOnCancelListenerC2066k, C22980a>() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.MediaPickerBottomSheetFragment$special$$inlined$viewBindingFragment$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final C22980a invoke(@NotNull DialogInterfaceOnCancelListenerC2066k fragment) {
                Intrinsics.checkNotNullParameter(fragment, "fragment");
                return C22980a.m72835a(AbstractC15050a.m52596b(fragment, i11));
            }
        });
        if (interfaceC3469fM15365a == null) {
            throw new NullPointerException("null cannot be cast to non-null type by.kirich1409.viewbindingdelegate.ViewBindingProperty<F, T>");
        }
        this.binding = interfaceC3469fM15365a;
        this.mediaResultListener = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaPickerBottomSheetFragment.m20404U5(this.f17440a);
            }
        });
        this.mediaRequestLauncher = ExtensionsKt.m20354k(this, new C4903p(new Function0() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return MediaPickerBottomSheetFragment.m20403T5(this.f17441a);
            }
        }));
    }

    /* renamed from: P5 */
    private final void m20399P5() {
        m69197F5(AbstractC4935s.f17487f);
        C22982c c22982c = m20407N5().f68248c;
        c22982c.f68258b.setImageResource(AbstractC17781e.f52823K);
        c22982c.f68259c.setText(AbstractC4935s.f17486e);
        c22982c.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaPickerBottomSheetFragment.m20400Q5(this.f17436a, view);
            }
        });
        C22982c c22982c2 = m20407N5().f68251f;
        c22982c2.f68258b.setImageResource(AbstractC17781e.f52824L);
        c22982c2.f68259c.setText(AbstractC4935s.f17484c);
        c22982c2.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaPickerBottomSheetFragment.m20401R5(this.f17437a, view);
            }
        });
        C22982c c22982c3 = m20407N5().f68247b;
        c22982c3.f68258b.setImageResource(AbstractC17781e.f52822J);
        c22982c3.f68259c.setText(AbstractC4935s.f17485d);
        c22982c3.getRoot().setOnClickListener(new View.OnClickListener() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MediaPickerBottomSheetFragment.m20402S5(this.f17438a, view);
            }
        });
        ConstraintLayout root = m20407N5().getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        ViewGroup.LayoutParams layoutParams = root.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        this.initialBottomMargin = marginLayoutParams != null ? marginLayoutParams.bottomMargin : 0;
    }

    /* renamed from: Q5 */
    public static final void m20400Q5(MediaPickerBottomSheetFragment mediaPickerBottomSheetFragment, View view) {
        mediaPickerBottomSheetFragment.getMediaRequestLauncher().mo20360c(C17622e.c.f50816a, false);
    }

    /* renamed from: R5 */
    public static final void m20401R5(MediaPickerBottomSheetFragment mediaPickerBottomSheetFragment, View view) {
        mediaPickerBottomSheetFragment.getMediaRequestLauncher().mo20359b();
    }

    /* renamed from: S5 */
    public static final void m20402S5(MediaPickerBottomSheetFragment mediaPickerBottomSheetFragment, View view) {
        mediaPickerBottomSheetFragment.getMediaRequestLauncher().mo20361d(CollectionsKt.listOf(MediaInputType.IMAGE));
    }

    /* renamed from: T5 */
    public static final InterfaceC4902o m20403T5(MediaPickerBottomSheetFragment mediaPickerBottomSheetFragment) {
        return mediaPickerBottomSheetFragment.m20408O5();
    }

    /* renamed from: U5 */
    public static final InterfaceC4902o m20404U5(final MediaPickerBottomSheetFragment mediaPickerBottomSheetFragment) {
        return new InterfaceC4902o() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.i
            @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4902o
            /* renamed from: u */
            public final void mo20381u(MediaResult mediaResult) {
                MediaPickerBottomSheetFragment.m20405V5(this.f17442a, mediaResult);
            }
        };
    }

    /* renamed from: V5 */
    public static final void m20405V5(MediaPickerBottomSheetFragment mediaPickerBottomSheetFragment, MediaResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        if (result instanceof MediaResult.Success) {
            MediaResult.Success success = (MediaResult.Success) result;
            if (!success.getFiles().isEmpty()) {
                AbstractC2094x.m10117b(mediaPickerBottomSheetFragment, "mediaRequest", AbstractC1586d.m7068b(TuplesKt.m57998to("pickedMediaFile", ((MediaFile) CollectionsKt.first((List) success.getFiles())).getFile().getPath())));
                return;
            }
        }
        mediaPickerBottomSheetFragment.mo9955P4();
    }

    /* renamed from: X5 */
    public static final WindowInsetsCompat m20406X5(MediaPickerBottomSheetFragment mediaPickerBottomSheetFragment, View v11, WindowInsetsCompat insets) {
        Intrinsics.checkNotNullParameter(v11, "v");
        Intrinsics.checkNotNullParameter(insets, "insets");
        C21374c c21374cM7460f = insets.m7460f(WindowInsetsCompat.Type.m7483g());
        Intrinsics.checkNotNullExpressionValue(c21374cM7460f, "getInsets(...)");
        ViewGroup.LayoutParams layoutParams = v11.getLayoutParams();
        if (layoutParams == null) {
            throw new NullPointerException("null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        }
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        marginLayoutParams.bottomMargin = mediaPickerBottomSheetFragment.initialBottomMargin + c21374cM7460f.f63319d;
        v11.setLayoutParams(marginLayoutParams);
        return insets;
    }

    @Override // sj.C21572q, androidx.fragment.app.Fragment
    /* renamed from: M3 */
    public void mo9538M3(View view, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.mo9538M3(view, savedInstanceState);
        m20399P5();
        m20409W5();
    }

    /* renamed from: N5 */
    public final C22980a m20407N5() {
        return (C22980a) this.binding.getValue(this, f17429e1[0]);
    }

    /* renamed from: O5 */
    public final InterfaceC4902o m20408O5() {
        return (InterfaceC4902o) this.mediaResultListener.getValue();
    }

    /* renamed from: W5 */
    public final void m20409W5() {
        ViewCompat.m7230R0(m20407N5().getRoot(), new InterfaceC1706u() { // from class: com.aliexpress.aer.core.mediapicker.presentation.v2.f
            @Override // androidx.core.view.InterfaceC1706u
            /* renamed from: x0 */
            public final WindowInsetsCompat mo1472x0(View view, WindowInsetsCompat windowInsetsCompat) {
                return MediaPickerBottomSheetFragment.m20406X5(this.f17439a, view, windowInsetsCompat);
            }
        });
    }

    @Override // com.aliexpress.aer.core.mediapicker.InterfaceC4891d
    /* renamed from: j0, reason: from getter */
    public InterfaceC4892e getMediaRequestLauncher() {
        return this.mediaRequestLauncher;
    }

    @Override // androidx.fragment.app.DialogInterfaceOnCancelListenerC2066k, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        AbstractC2094x.m10117b(this, "mediaRequest", AbstractC1586d.m7067a());
        super.onDismiss(dialog);
    }
}
