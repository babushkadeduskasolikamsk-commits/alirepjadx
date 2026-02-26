package com.p130vk.api.sdk.utils;

import android.graphics.Point;
import android.os.Build;
import java.util.Arrays;
import java.util.Locale;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.StringCompanionObject;
import org.jetbrains.annotations.NotNull;

/* loaded from: classes5.dex */
public final class DefaultUserAgent implements InterfaceC13370g {

    /* renamed from: a */
    public final String f39788a;

    /* renamed from: b */
    public final String f39789b;

    /* renamed from: c */
    public final String f39790c;

    /* renamed from: d */
    public final Point f39791d;

    /* renamed from: e */
    public final Lazy f39792e;

    public DefaultUserAgent(String prefix, String appVersion, String appBuild, Point displaySize) {
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(appVersion, "appVersion");
        Intrinsics.checkNotNullParameter(appBuild, "appBuild");
        Intrinsics.checkNotNullParameter(displaySize, "displaySize");
        this.f39788a = prefix;
        this.f39789b = appVersion;
        this.f39790c = appBuild;
        this.f39791d = displaySize;
        this.f39792e = LazyKt.lazy(new Function0<String>() { // from class: com.vk.api.sdk.utils.DefaultUserAgent$stringify$2
            {
                super(0);
            }

            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final String invoke() {
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(Locale.US, "%s/%s-%s (Android %s; SDK %d; %s; %s %s; %s; %dx%d)", Arrays.copyOf(new Object[]{this.this$0.m47747d(), this.this$0.m47745b(), this.this$0.m47744a(), Build.VERSION.RELEASE, Integer.valueOf(Build.VERSION.SDK_INT), Build.CPU_ABI, Build.MANUFACTURER, Build.MODEL, System.getProperty("user.language"), Integer.valueOf(Math.max(this.this$0.m47746c().x, this.this$0.m47746c().y)), Integer.valueOf(Math.min(this.this$0.m47746c().x, this.this$0.m47746c().y))}, 11));
                Intrinsics.checkNotNullExpressionValue(str, "format(locale, format, *args)");
                return VKUtils.m47762j(str);
            }
        });
    }

    /* renamed from: a */
    public final String m47744a() {
        return this.f39790c;
    }

    /* renamed from: b */
    public final String m47745b() {
        return this.f39789b;
    }

    /* renamed from: c */
    public final Point m47746c() {
        return this.f39791d;
    }

    /* renamed from: d */
    public final String m47747d() {
        return this.f39788a;
    }

    /* renamed from: e */
    public final String m47748e() {
        return (String) this.f39792e.getValue();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultUserAgent)) {
            return false;
        }
        DefaultUserAgent defaultUserAgent = (DefaultUserAgent) obj;
        return Intrinsics.areEqual(this.f39788a, defaultUserAgent.f39788a) && Intrinsics.areEqual(this.f39789b, defaultUserAgent.f39789b) && Intrinsics.areEqual(this.f39790c, defaultUserAgent.f39790c) && Intrinsics.areEqual(this.f39791d, defaultUserAgent.f39791d);
    }

    @Override // com.p130vk.api.sdk.utils.InterfaceC13370g
    public String getUserAgent() {
        return m47748e();
    }

    public int hashCode() {
        return (((((this.f39788a.hashCode() * 31) + this.f39789b.hashCode()) * 31) + this.f39790c.hashCode()) * 31) + this.f39791d.hashCode();
    }

    public String toString() {
        return "DefaultUserAgent(prefix=" + this.f39788a + ", appVersion=" + this.f39789b + ", appBuild=" + this.f39790c + ", displaySize=" + this.f39791d + ')';
    }
}
