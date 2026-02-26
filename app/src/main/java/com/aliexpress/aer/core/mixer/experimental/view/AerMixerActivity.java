package com.aliexpress.aer.core.mixer.experimental.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import eg.C14237a;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(m57990d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0016\u0018\u0000 \u001d2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u001eB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0014¢\u0006\u0004\b\t\u0010\nJ\u0011\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000e\u0010\u0005R\"\u0010\u0016\u001a\u00020\u000f8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001c\u001a\u00020\u00178VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b¨\u0006\u001f"}, m57991d2 = {"Lcom/aliexpress/aer/core/mixer/experimental/view/AerMixerActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lcom/aliexpress/aer/core/mixer/experimental/view/q0;", "Lcom/aliexpress/aer/core/mixer/experimental/view/e0;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "q2", "()Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "p2", "Leg/a;", "F", "Leg/a;", "r2", "()Leg/a;", "u2", "(Leg/a;)V", "binding", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "G", "Lkotlin/Lazy;", "z0", "()Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "mixerNavigationController", "H", "a", "core-mixer_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes4.dex */
public class AerMixerActivity extends LocaleActivity implements InterfaceC5095q0, InterfaceC5022e0 {

    /* renamed from: H, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: F, reason: from kotlin metadata */
    public C14237a binding;

    /* renamed from: G, reason: from kotlin metadata */
    public final Lazy mixerNavigationController;

    /* renamed from: com.aliexpress.aer.core.mixer.experimental.view.AerMixerActivity$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final Bundle m20592a(MixerArgs mixerArgs) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("args_key", mixerArgs);
            return bundle;
        }

        /* renamed from: b */
        public final Intent m20593b(Context context, MixerArgs args) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(args, "args");
            Intent intent = new Intent(context, (Class<?>) AerMixerActivity.class);
            intent.putExtras(AerMixerActivity.INSTANCE.m20592a(args));
            return intent;
        }

        public Companion() {
        }
    }

    public AerMixerActivity() {
        super(0, 1, null);
        this.mixerNavigationController = LazyKt.lazy(new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerActivity.m20586s2(this.f17681a);
            }
        });
    }

    /* renamed from: s2 */
    public static final MixerNavigationControllerImpl m20586s2(final AerMixerActivity aerMixerActivity) {
        return new MixerNavigationControllerImpl(aerMixerActivity, null, null, null, new Function0() { // from class: com.aliexpress.aer.core.mixer.experimental.view.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AerMixerActivity.m20587t2(this.f17683a);
            }
        }, 14, null);
    }

    /* renamed from: t2 */
    public static final Integer m20587t2(AerMixerActivity aerMixerActivity) {
        return Integer.valueOf(aerMixerActivity.m20590r2().f42058b.getId());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m20591u2(C14237a.m50297c(getLayoutInflater()));
        setContentView(m20590r2().getRoot());
        if (savedInstanceState == null) {
            m20588p2();
        }
    }

    /* renamed from: p2 */
    public void m20588p2() {
        MixerArgs mixerArgsM20589q2 = m20589q2();
        if (mixerArgsM20589q2 == null) {
            finish();
        } else {
            mo17727z0().mo20757c(mixerArgsM20589q2);
            m9661l1().m9794r().m10024p(m20590r2().f42058b.getId(), AerMixerFragment.Companion.m20700b(AerMixerFragment.INSTANCE, mixerArgsM20589q2, false, false, 6, null)).mo9919h();
        }
    }

    /* renamed from: q2 */
    public MixerArgs m20589q2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return null;
        }
        return (MixerArgs) extras.getParcelable("args_key");
    }

    /* renamed from: r2 */
    public final C14237a m20590r2() {
        C14237a c14237a = this.binding;
        if (c14237a != null) {
            return c14237a;
        }
        Intrinsics.throwUninitializedPropertyAccessException("binding");
        return null;
    }

    /* renamed from: u2 */
    public final void m20591u2(C14237a c14237a) {
        Intrinsics.checkNotNullParameter(c14237a, "<set-?>");
        this.binding = c14237a;
    }

    @Override // com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0
    /* renamed from: z0 */
    public InterfaceC5091o0 mo17727z0() {
        return (InterfaceC5091o0) this.mixerNavigationController.getValue();
    }
}
