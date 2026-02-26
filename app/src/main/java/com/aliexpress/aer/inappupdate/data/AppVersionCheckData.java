package com.aliexpress.aer.inappupdate.data;

import androidx.annotation.Keep;
import com.aliexpress.aer.inappupdate.data.AppVersionCheckData;
import com.aliexpress.aer.inappupdate.data.Version;
import com.aliexpress.aer.install.source.service.InstallSource;
import io.appmetrica.analytics.coreutils.internal.system.ConstantDeviceInfo;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22078a1;
import ua0.C22109g2;
import ua0.InterfaceC22137m0;

@Keep
@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0081\b\u0018\u0000 %2\u00020\u0001:\u0002&%B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007B1\b\u0010\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0014\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0006\u0010\fJ'\u0010\u0015\u001a\u00020\u00122\u0006\u0010\r\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001c\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J&\u0010\u0018\u001a\u00020\u00002\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002HÆ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001b\u001a\u00020\u001aHÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010#\u001a\u0004\b$\u0010\u0017¨\u0006'"}, m57991d2 = {"Lcom/aliexpress/aer/inappupdate/data/AppVersionCheckData;", "", "", "Lcom/aliexpress/aer/install/source/service/InstallSource;", "Lcom/aliexpress/aer/inappupdate/data/Version;", ConstantDeviceInfo.APP_PLATFORM, "<init>", "(Ljava/util/Map;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILjava/util/Map;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "write$Self$module_inapp_update_release", "(Lcom/aliexpress/aer/inappupdate/data/AppVersionCheckData;Lta0/d;Lsa0/f;)V", "write$Self", "component1", "()Ljava/util/Map;", "copy", "(Ljava/util/Map;)Lcom/aliexpress/aer/inappupdate/data/AppVersionCheckData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/Map;", "getAndroid", "Companion", "a", "module-inapp-update_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final /* data */ class AppVersionCheckData {

    @NotNull
    private final Map<InstallSource, Version> android;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final Lazy<InterfaceC20417b>[] $childSerializers = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: gj.a
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return AppVersionCheckData._childSerializers$_anonymous_();
        }
    })};

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/inappupdate/data/AppVersionCheckData$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/inappupdate/data/AppVersionCheckData;", "serializer", "()Lqa0/b;", "module-inapp-update_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C5552a.f18986a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.aer.inappupdate.data.AppVersionCheckData$a */
    public /* synthetic */ class C5552a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C5552a f18986a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C5552a c5552a = new C5552a();
            f18986a = c5552a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.inappupdate.data.AppVersionCheckData", c5552a, 1);
            c22109g2.m70506o(ConstantDeviceInfo.APP_PLATFORM, false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AppVersionCheckData deserialize(InterfaceC21831e decoder) {
            Map map;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = AppVersionCheckData.$childSerializers;
            int i11 = 1;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                map = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), null);
            } else {
                Map map2 = null;
                boolean z11 = true;
                int i12 = 0;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else {
                        if (iMo60093w != 0) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        map2 = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), map2);
                        i12 = 1;
                    }
                }
                map = map2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new AppVersionCheckData(i11, map, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, AppVersionCheckData value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            AppVersionCheckData.write$Self$module_inapp_update_release(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{AppVersionCheckData.$childSerializers[0].getValue()};
        }

        @Override // qa0.InterfaceC20417b, qa0.InterfaceC20427l, qa0.InterfaceC20416a
        public final InterfaceC21492f getDescriptor() {
            return descriptor;
        }

        @Override // ua0.InterfaceC22137m0
        public InterfaceC20417b[] typeParametersSerializers() {
            return InterfaceC22137m0.a.m70582a(this);
        }
    }

    public /* synthetic */ AppVersionCheckData(int i11, Map map, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C5552a.f18986a.getDescriptor());
        }
        this.android = map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final /* synthetic */ InterfaceC20417b _childSerializers$_anonymous_() {
        return new C22078a1(InstallSource.INSTANCE.serializer(), Version.C5553a.f18987a);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AppVersionCheckData copy$default(AppVersionCheckData appVersionCheckData, Map map, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            map = appVersionCheckData.android;
        }
        return appVersionCheckData.copy(map);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$module_inapp_update_release(AppVersionCheckData self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, $childSerializers[0].getValue(), self.android);
    }

    @NotNull
    public final Map<InstallSource, Version> component1() {
        return this.android;
    }

    @NotNull
    public final AppVersionCheckData copy(@NotNull Map<InstallSource, Version> android2) {
        Intrinsics.checkNotNullParameter(android2, "android");
        return new AppVersionCheckData(android2);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AppVersionCheckData) && Intrinsics.areEqual(this.android, ((AppVersionCheckData) other).android);
    }

    @NotNull
    public final Map<InstallSource, Version> getAndroid() {
        return this.android;
    }

    public int hashCode() {
        return this.android.hashCode();
    }

    @NotNull
    public String toString() {
        return "AppVersionCheckData(android=" + this.android + ")";
    }

    public AppVersionCheckData(@NotNull Map<InstallSource, Version> android2) {
        Intrinsics.checkNotNullParameter(android2, "android");
        this.android = android2;
    }
}
