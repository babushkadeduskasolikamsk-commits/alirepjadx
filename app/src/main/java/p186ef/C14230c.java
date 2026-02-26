package p186ef;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.InterfaceC2770e;
import com.alibaba.aliexpress.masonry.track.InterfaceC4085d;
import com.alibaba.aliexpress.masonry.track.TrackUtil;
import java.util.Locale;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: ef.c */
/* loaded from: classes.dex */
public final class C14230c {

    /* renamed from: a */
    public static final C14230c f42043a = new C14230c();

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final String m50295a(Activity activity, Map params) {
        InterfaceC4085d interfaceC4085d;
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(params, "params");
        if (activity instanceof FragmentActivity) {
            FragmentManager fragmentManagerM9661l1 = ((FragmentActivity) activity).m9661l1();
            Intrinsics.checkNotNullExpressionValue(fragmentManagerM9661l1, "getSupportFragmentManager(...)");
            InterfaceC2770e lastValidFragment = TrackUtil.getLastValidFragment(fragmentManagerM9661l1);
            interfaceC4085d = lastValidFragment instanceof InterfaceC4085d ? (InterfaceC4085d) lastValidFragment : null;
            if (interfaceC4085d == null) {
                return null;
            }
        } else {
            if (!(activity instanceof InterfaceC4085d)) {
                return null;
            }
            interfaceC4085d = (InterfaceC4085d) activity;
        }
        String strMo17154B0 = interfaceC4085d.mo17154B0();
        if (strMo17154B0 == null) {
            strMo17154B0 = "a2g2l";
        }
        String spm_b = interfaceC4085d.getSPM_B();
        if (spm_b == null) {
            spm_b = "Extend".toLowerCase(Locale.ROOT);
            Intrinsics.checkNotNullExpressionValue(spm_b, "toLowerCase(...)");
        }
        Object obj = params.get("spmC");
        String str = "0";
        if (obj == null || (string = obj.toString()) == null) {
            string = "0";
        }
        Object obj2 = params.get("spmD");
        if (obj2 != null && (string2 = obj2.toString()) != null) {
            str = string2;
        }
        return strMo17154B0 + "." + spm_b + "." + string + "." + str;
    }
}
