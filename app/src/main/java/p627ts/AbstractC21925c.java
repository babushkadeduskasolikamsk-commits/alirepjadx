package p627ts;

import androidx.fragment.app.Fragment;
import com.aliexpress.aer.core.mixer.experimental.view.AerMixerFragment;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5294f;

/* renamed from: ts.c */
/* loaded from: classes4.dex */
public abstract class AbstractC21925c {
    /* renamed from: a */
    public static final Fragment m70005a() {
        String str = "mobile-layout/" + C5294f.m21558k().m21517b();
        AerMixerFragment.Companion companion = AerMixerFragment.INSTANCE;
        MixerArgs.Builder builder = new MixerArgs.Builder(str);
        builder.m20727h(new MixerArgs.Builder.C4989a("Account_Main", true));
        builder.m20732m("https://aliexpress.ru/account");
        return AerMixerFragment.Companion.m20700b(companion, builder.m20722b(), false, false, 6, null);
    }
}
