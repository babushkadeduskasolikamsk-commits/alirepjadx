package je0;

import com.fusion.FusionContext;
import ke0.C17757b;
import kotlin.jvm.internal.Intrinsics;
import ru.aliexpress.mixer.experimental.InterfaceC20930h;
import ru.aliexpress.mixer.experimental.InterfaceC20933k;
import ru.aliexpress.mixer.experimental.viewModel.NewMixerViewModel;

/* renamed from: je0.a */
/* loaded from: classes3.dex */
public abstract class AbstractC17495a {
    /* renamed from: a */
    public static final FusionContext m57194a(NewMixerViewModel newMixerViewModel, InterfaceC20933k key) {
        Intrinsics.checkNotNullParameter(newMixerViewModel, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC20930h interfaceC20930hM67089G0 = newMixerViewModel.m67089G0(key);
        C17757b c17757b = interfaceC20930hM67089G0 instanceof C17757b ? (C17757b) interfaceC20930hM67089G0 : null;
        if (c17757b == null) {
            return null;
        }
        return c17757b.m57792f();
    }
}
