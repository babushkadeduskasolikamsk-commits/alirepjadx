package p332jg;

import android.content.Context;
import android.os.Build;
import android.os.Vibrator;
import androidx.core.content.ContextCompat;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.NewAerMixerView;
import com.aliexpress.aer.core.mixer.experimental.view.functions.hapticEngine.VibrateType;
import com.fusion.functions.InterfaceC8684c;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kw.C18797g;
import kw.InterfaceC18801k;

/* renamed from: jg.b */
/* loaded from: classes.dex */
public final class C17501b implements InterfaceC8684c {

    /* renamed from: a */
    public final WeakReference f50577a;

    /* renamed from: b */
    public final String f50578b;

    /* renamed from: c */
    public final AerMixerFragment f50579c;

    /* renamed from: d */
    public final Context f50580d;

    /* renamed from: e */
    public final Lazy f50581e;

    /* renamed from: jg.b$a */
    /* loaded from: classes4.dex */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f50582a;

        static {
            int[] iArr = new int[VibrateType.values().length];
            try {
                iArr[VibrateType.SUCCESS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[VibrateType.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[VibrateType.ERROR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[VibrateType.IMPACT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f50582a = iArr;
        }
    }

    public C17501b(WeakReference weakFragment) {
        Intrinsics.checkNotNullParameter(weakFragment, "weakFragment");
        this.f50577a = weakFragment;
        this.f50578b = "hapticEngineVibrate";
        AerMixerFragment aerMixerFragment = (AerMixerFragment) weakFragment.get();
        this.f50579c = aerMixerFragment;
        this.f50580d = aerMixerFragment != null ? aerMixerFragment.m9619r4() : null;
        this.f50581e = LazyKt.lazy(new Function0() { // from class: jg.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C17501b.m57206e(this.f50576a);
            }
        });
    }

    /* renamed from: e */
    public static final Vibrator m57206e(C17501b c17501b) {
        Context context = c17501b.f50580d;
        if (context == null) {
            return null;
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return (Vibrator) context.getSystemService(Vibrator.class);
        }
        Object objM6908l = ContextCompat.m6908l(context, Vibrator.class);
        Intrinsics.checkNotNull(objM6908l, "null cannot be cast to non-null type android.os.Vibrator");
        return (Vibrator) objM6908l;
    }

    @Override // com.fusion.functions.InterfaceC8684c
    /* renamed from: a */
    public InterfaceC18801k mo20860a(InterfaceC8684c.a args, InterfaceC8684c.b uiController) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(uiController, "uiController");
        InterfaceC18801k interfaceC18801kM32886e = args.m32886e(0);
        C18797g c18797g = interfaceC18801kM32886e instanceof C18797g ? (C18797g) interfaceC18801kM32886e : null;
        if (c18797g != null) {
            m57208d(VibrateType.getEntries().get((int) c18797g.m60486c()));
        }
        return null;
    }

    /* renamed from: c */
    public final Vibrator m57207c() {
        return (Vibrator) this.f50581e.getValue();
    }

    /* renamed from: d */
    public final void m57208d(VibrateType vibrateType) {
        NewAerMixerView newAerMixerViewM20676K5;
        NewAerMixerView newAerMixerViewM20676K52;
        NewAerMixerView newAerMixerViewM20676K53;
        int i11 = a.f50582a[vibrateType.ordinal()];
        if (i11 == 1) {
            if (Build.VERSION.SDK_INT < 30) {
                Vibrator vibratorM57207c = m57207c();
                if (vibratorM57207c != null) {
                    vibratorM57207c.vibrate(40L);
                    return;
                }
                return;
            }
            AerMixerFragment aerMixerFragment = this.f50579c;
            if (aerMixerFragment == null || (newAerMixerViewM20676K5 = aerMixerFragment.getMixerView()) == null) {
                return;
            }
            newAerMixerViewM20676K5.performHapticFeedback(16);
            return;
        }
        if (i11 == 2) {
            Vibrator vibratorM57207c2 = m57207c();
            if (vibratorM57207c2 != null) {
                vibratorM57207c2.vibrate(new long[]{0, 20, 100, 50}, -1);
                return;
            }
            return;
        }
        if (i11 == 3) {
            if (Build.VERSION.SDK_INT < 30) {
                Vibrator vibratorM57207c3 = m57207c();
                if (vibratorM57207c3 != null) {
                    vibratorM57207c3.vibrate(100L);
                    return;
                }
                return;
            }
            AerMixerFragment aerMixerFragment2 = this.f50579c;
            if (aerMixerFragment2 == null || (newAerMixerViewM20676K52 = aerMixerFragment2.getMixerView()) == null) {
                return;
            }
            newAerMixerViewM20676K52.performHapticFeedback(17);
            return;
        }
        if (i11 != 4) {
            throw new NoWhenBranchMatchedException();
        }
        if (Build.VERSION.SDK_INT < 30) {
            Vibrator vibratorM57207c4 = m57207c();
            if (vibratorM57207c4 != null) {
                vibratorM57207c4.vibrate(20L);
                return;
            }
            return;
        }
        AerMixerFragment aerMixerFragment3 = this.f50579c;
        if (aerMixerFragment3 == null || (newAerMixerViewM20676K53 = aerMixerFragment3.getMixerView()) == null) {
            return;
        }
        newAerMixerViewM20676K53.performHapticFeedback(1);
    }

    @Override // com.fusion.functions.InterfaceC8684c
    public String getName() {
        return this.f50578b;
    }
}
