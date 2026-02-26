package com.aliexpress.module.navigation.mixer;

import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.taobao.accs.common.Constants;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(m57990d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \f2\u00020\u0001:\u0001\rB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00070\u0006H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\u000e"}, m57991d2 = {"Lcom/aliexpress/module/navigation/mixer/MixerBackToDispatcher;", "Lcom/aliexpress/module/navigation/mixer/BaseMixerBackDispatcher;", "<init>", "()V", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", Constants.KEY_HOST, "", "", "paramMap", "", "q", "(Lcom/aliexpress/aer/core/mixer/experimental/view/o0;Ljava/util/Map;)V", "g", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* loaded from: classes.dex */
public final class MixerBackToDispatcher extends BaseMixerBackDispatcher {

    /* renamed from: g, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: com.aliexpress.module.navigation.mixer.MixerBackToDispatcher$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final void m30235a() {
            BaseMixerDispatcher.INSTANCE.m30231b("backTo/screen", new MixerBackToDispatcher());
        }

        public Companion() {
        }
    }

    /* renamed from: r */
    public static final void m30234r() {
        INSTANCE.m30235a();
    }

    @Override // com.aliexpress.module.navigation.mixer.BaseMixerBackDispatcher
    /* renamed from: q */
    public void mo30228q(InterfaceC5091o0 host, Map paramMap) {
        Boolean booleanStrictOrNull;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        String str = (String) paramMap.get("path");
        if (str == null) {
            return;
        }
        String str2 = (String) paramMap.get("supportOldFlow");
        host.mo20762h(str, (str2 == null || (booleanStrictOrNull = StringsKt.toBooleanStrictOrNull(str2)) == null) ? false : booleanStrictOrNull.booleanValue());
    }
}
