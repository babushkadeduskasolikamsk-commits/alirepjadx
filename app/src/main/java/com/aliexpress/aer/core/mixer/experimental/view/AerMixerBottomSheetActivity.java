package com.aliexpress.aer.core.mixer.experimental.view;

import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import com.aliexpress.aer.core.localization.LocaleActivity;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000  2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001!B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0011\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u0011\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013R$\u0010\u0019\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\r\"\u0004\b\u0017\u0010\u0018R\u001b\u0010\u001f\u001a\u00020\u001a8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "Lcom/aliexpress/aer/core/mixer/experimental/view/e0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment;", "o2", "()Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment;", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "p2", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerBottomSheetSettings;", "r2", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerBottomSheetSettings;", "F", "Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment;", "q2", "setBottomSheetDialog", "(Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerBottomSheetFragment;)V", "bottomSheetDialog", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "G", "Lkotlin/Lazy;", "z0", "()Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "H", "a", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public class AerMixerBottomSheetActivity extends LocaleActivity implements InterfaceC5095q0, InterfaceC5022e0 {

    /* renamed from: H, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    public AerMixerBottomSheetFragment bottomSheetDialog;

    /* renamed from: G, reason: from kotlin metadata */
    public final Lazy mixerNavigationController;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerBottomSheetActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Bundle m20600a(MixerArgs mixerArgs, MixerBottomSheetSettings mixerBottomSheetSettings) {
            Bundle bundle = new Bundle();
            if (mixerArgs != null) {
                bundle.putParcelable("args_key", mixerArgs);
            }
            if (mixerBottomSheetSettings != null) {
                bundle.putParcelable("settings_key", mixerBottomSheetSettings);
            }
            return bundle;
        }

        /* renamed from: b */
        public final Intent m20601b(Context context, MixerArgs args, MixerBottomSheetSettings mixerBottomSheetSettings) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(args, "args");
            Intent intent = new Intent(context, (Class<?>) AerMixerBottomSheetActivity.class);
            intent.putExtras(AerMixerBottomSheetActivity.INSTANCE.m20600a(args, mixerBottomSheetSettings));
            intent.addFlags(65536);
            return intent;
        }

        public Companion() {
        }
    }

    public AerMixerBottomSheetActivity() {
        super(0, 1, null);
        this.mixerNavigationController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerBottomSheetActivity.m20595s2(this.f17685a);
            }
        });
    }

    /* renamed from: s2 */
    public static final InterfaceC5091o0 m20595s2(AerMixerBottomSheetActivity aerMixerBottomSheetActivity) {
        AerMixerBottomSheetFragment aerMixerBottomSheetFragment = aerMixerBottomSheetActivity.bottomSheetDialog;
        InterfaceC5091o0 interfaceC5091o0Mo17727z0 = aerMixerBottomSheetFragment != null ? aerMixerBottomSheetFragment.mo17727z0() : null;
        if (interfaceC5091o0Mo17727z0 != null) {
            return interfaceC5091o0Mo17727z0;
        }
        throw new IllegalArgumentException("bottomSheetDialog?.mixerNavigationController is null");
    }

    /* renamed from: o2 */
    public AerMixerBottomSheetFragment m20596o2() {
        MixerArgs mixerArgsM20597p2 = m20597p2();
        if (mixerArgsM20597p2 == null) {
            return null;
        }
        return AerMixerBottomSheetFragment.INSTANCE.m20637b(mixerArgsM20597p2, m20599r2());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        if (savedInstanceState != null) {
            finish();
            return;
        }
        AerMixerBottomSheetFragment aerMixerBottomSheetFragmentM20596o2 = m20596o2();
        if (aerMixerBottomSheetFragmentM20596o2 == null) {
            finish();
        } else {
            this.bottomSheetDialog = aerMixerBottomSheetFragmentM20596o2;
            aerMixerBottomSheetFragmentM20596o2.mo75d5(m9661l1(), "AerMixerBottomSheetFragment");
        }
    }

    /* renamed from: p2 */
    public MixerArgs m20597p2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return null;
        }
        return (MixerArgs) extras.getParcelable("args_key");
    }

    /* renamed from: q2, reason: from getter */
    public final AerMixerBottomSheetFragment getBottomSheetDialog() {
        return this.bottomSheetDialog;
    }

    /* renamed from: r2 */
    public MixerBottomSheetSettings m20599r2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return null;
        }
        return (MixerBottomSheetSettings) extras.getParcelable("settings_key");
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0
    /* renamed from: z0 */
    public InterfaceC5091o0 mo17727z0() {
        return (InterfaceC5091o0) this.mixerNavigationController.getValue();
    }
}
