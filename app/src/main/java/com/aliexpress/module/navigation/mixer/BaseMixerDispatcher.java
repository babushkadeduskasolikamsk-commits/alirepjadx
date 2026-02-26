package com.aliexpress.module.navigation.mixer;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import com.adjust.sdk.Constants;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5022e0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5091o0;
import com.aliexpress.aer.core.mixer.experimental.view.InterfaceC5095q0;
import com.aliexpress.aer.core.mixer.experimental.view.MixerArgs;
import com.aliexpress.aer.core.utils.C5291c;
import com.aliexpress.common.util.AbstractC7863e;
import com.aliexpress.module.navigation.AEDispatcher;
import com.aliexpress.module.navigation.AbstractC8031h;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import p317j0.InterfaceC17370c;

@Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\b&\u0018\u0000 \u001e2\u00020\u0001:\u0001\u001fB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J5\u0010\r\u001a\u00020\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ?\u0010\u0013\u001a\u00020\f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H&¢\u0006\u0004\b\u0013\u0010\u0014J\u0015\u0010\u0016\u001a\u0004\u0018\u00010\u0015*\u00020\bH\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u001b\u0010\u0019\u001a\n \u0018*\u0004\u0018\u00010\n0\n*\u00020\nH\u0002¢\u0006\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082D¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006 "}, m57991d2 = {"Lcom/aliexpress/module/navigation/mixer/BaseMixerDispatcher;", "Lcom/aliexpress/module/navigation/AEDispatcher;", "<init>", "()V", "Lj0/c;", "webView", "Landroid/app/Activity;", "activity", "Landroid/content/Context;", "context", "", "url", "", "k", "(Lj0/c;Landroid/app/Activity;Landroid/content/Context;Ljava/lang/String;)V", "", "paramMap", "Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;", "args", "o", "(Landroid/app/Activity;Landroid/content/Context;Ljava/util/Map;Lcom/aliexpress/aer/core/mixer/experimental/view/MixerArgs;)V", "Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "p", "(Landroid/content/Context;)Lcom/aliexpress/aer/core/mixer/experimental/view/o0;", "kotlin.jvm.PlatformType", "n", "(Ljava/lang/String;)Ljava/lang/String;", "e", "Ljava/lang/String;", "tag", "f", "a", "module-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nBaseMixerDispatcher.kt\nKotlin\n*S Kotlin\n*F\n+ 1 BaseMixerDispatcher.kt\ncom/aliexpress/module/navigation/mixer/BaseMixerDispatcher\n+ 2 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,77:1\n465#2:78\n415#2:79\n1252#3,4:80\n*S KotlinDebug\n*F\n+ 1 BaseMixerDispatcher.kt\ncom/aliexpress/module/navigation/mixer/BaseMixerDispatcher\n*L\n24#1:78\n24#1:79\n24#1:80,4\n*E\n"})
/* loaded from: classes.dex */
public abstract class BaseMixerDispatcher extends AEDispatcher {

    /* renamed from: f, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e, reason: from kotlin metadata */
    public final String tag = "MixerDispatcher";

    /* renamed from: com.aliexpress.module.navigation.mixer.BaseMixerDispatcher$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final String m30230a(String str) {
            return "mixer/" + str;
        }

        /* renamed from: b */
        public final void m30231b(String prefix, BaseMixerDispatcher dispatcher) {
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
            AbstractC8031h.m30202a(m30230a(prefix), dispatcher);
        }

        public Companion() {
        }
    }

    @Override // com.aliexpress.module.navigation.AEDispatcher
    /* renamed from: k */
    public final void mo30107k(InterfaceC17370c webView, Activity activity, Context context, String url) {
        try {
            HashMap mapM29441c = AbstractC7863e.m29441c(url);
            Intrinsics.checkNotNullExpressionValue(mapM29441c, "getParams(...)");
            LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt.mapCapacity(mapM29441c.size()));
            for (Object obj : mapM29441c.entrySet()) {
                Object key = ((Map.Entry) obj).getKey();
                Object value = ((Map.Entry) obj).getValue();
                Intrinsics.checkNotNullExpressionValue(value, "<get-value>(...)");
                linkedHashMap.put(key, m30229n((String) value));
            }
            mo30226o(activity, context, linkedHashMap, MixerArgs.INSTANCE.m20740d(url, linkedHashMap));
        } catch (Exception e11) {
            Log.e(this.tag, "Error occured on parsing MixerArgs and dispatching", e11);
        }
    }

    /* renamed from: n */
    public final String m30229n(String str) {
        return URLDecoder.decode(str, Constants.ENCODING);
    }

    /* renamed from: o */
    public abstract void mo30226o(Activity activity, Context context, Map paramMap, MixerArgs args);

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: p */
    public InterfaceC5091o0 mo30227p(Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        if (C5291c.m21537t().m21498c() && (context instanceof InterfaceC5095q0)) {
            return ((InterfaceC5095q0) context).mo17727z0();
        }
        if (context instanceof InterfaceC5091o0) {
            return (InterfaceC5091o0) context;
        }
        if (context instanceof InterfaceC5022e0) {
            InterfaceC5095q0 interfaceC5095q0 = context instanceof InterfaceC5095q0 ? (InterfaceC5095q0) context : null;
            if (interfaceC5095q0 != null) {
                return interfaceC5095q0.mo17727z0();
            }
            return null;
        }
        if (!(context instanceof ContextWrapper)) {
            return null;
        }
        Context baseContext = ((ContextWrapper) context).getBaseContext();
        Intrinsics.checkNotNullExpressionValue(baseContext, "getBaseContext(...)");
        return mo30227p(baseContext);
    }
}
