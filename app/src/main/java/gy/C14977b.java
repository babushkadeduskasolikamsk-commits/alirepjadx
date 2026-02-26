package gy;

import com.airbnb.lottie.AbstractC4022t0;
import com.fusion.lottie.atom.LottieAnimationView;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: gy.b */
/* loaded from: classes4.dex */
public final class C14977b extends AbstractC4022t0 {

    /* renamed from: e */
    public final Map f44285e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C14977b(LottieAnimationView animationView, Map textReplacerMap) {
        super(animationView);
        Intrinsics.checkNotNullParameter(animationView, "animationView");
        Intrinsics.checkNotNullParameter(textReplacerMap, "textReplacerMap");
        this.f44285e = textReplacerMap;
    }

    @Override // com.airbnb.lottie.AbstractC4022t0
    /* renamed from: b */
    public String mo16815b(String layerName, String input) {
        Intrinsics.checkNotNullParameter(layerName, "layerName");
        Intrinsics.checkNotNullParameter(input, "input");
        if (this.f44285e.containsKey(layerName)) {
            String str = (String) this.f44285e.get(layerName);
            return str == null ? "" : str;
        }
        String strM16814a = super.m16814a(input);
        Intrinsics.checkNotNull(strM16814a);
        return strM16814a;
    }
}
