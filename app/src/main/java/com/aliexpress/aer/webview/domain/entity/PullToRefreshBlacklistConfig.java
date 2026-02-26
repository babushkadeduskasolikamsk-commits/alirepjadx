package com.aliexpress.aer.webview.domain.entity;

import com.aliexpress.aer.webview.domain.entity.PullToRefreshBlacklistConfig;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20416a;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22109g2;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002\u001b!B+\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/webview/domain/entity/PullToRefreshBlacklistConfig;", "", "", "seen0", "", "", "urls", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lcom/aliexpress/aer/webview/domain/entity/PullToRefreshBlacklistConfig;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "getUrls$annotations", "()V", "Companion", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class PullToRefreshBlacklistConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final Lazy[] f23361b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: eo.f
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return PullToRefreshBlacklistConfig.m28504b();
        }
    })};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List urls;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/webview/domain/entity/PullToRefreshBlacklistConfig$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/webview/domain/entity/PullToRefreshBlacklistConfig;", "serializer", "()Lqa0/b;", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C7530a.f23363a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.aer.webview.domain.entity.PullToRefreshBlacklistConfig$a */
    public /* synthetic */ class C7530a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C7530a f23363a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C7530a c7530a = new C7530a();
            f23363a = c7530a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.webview.domain.entity.PullToRefreshBlacklistConfig", c7530a, 1);
            c22109g2.m70506o("urls", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final PullToRefreshBlacklistConfig deserialize(InterfaceC21831e decoder) {
            List list;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = PullToRefreshBlacklistConfig.f23361b;
            int i11 = 1;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                list = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), null);
            } else {
                List list2 = null;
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
                        list2 = (List) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, (InterfaceC20416a) lazyArr[0].getValue(), list2);
                        i12 = 1;
                    }
                }
                list = list2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new PullToRefreshBlacklistConfig(i11, list, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, PullToRefreshBlacklistConfig value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            PullToRefreshBlacklistConfig.m28506e(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{PullToRefreshBlacklistConfig.f23361b[0].getValue()};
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

    public /* synthetic */ PullToRefreshBlacklistConfig(int i11, List list, AbstractC22159q2 abstractC22159q2) {
        if (1 != (i11 & 1)) {
            AbstractC22084b2.m70440a(i11, 1, C7530a.f23363a.getDescriptor());
        }
        this.urls = list;
    }

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC20417b m28504b() {
        return new C22101f(C22180v2.f65818a);
    }

    /* renamed from: e */
    public static final /* synthetic */ void m28506e(PullToRefreshBlacklistConfig self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        output.mo69755k(serialDesc, 0, (InterfaceC20427l) f23361b[0].getValue(), self.urls);
    }

    /* renamed from: d, reason: from getter */
    public final List getUrls() {
        return this.urls;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PullToRefreshBlacklistConfig) && Intrinsics.areEqual(this.urls, ((PullToRefreshBlacklistConfig) other).urls);
    }

    public int hashCode() {
        return this.urls.hashCode();
    }

    public String toString() {
        return "PullToRefreshBlacklistConfig(urls=" + this.urls + ")";
    }
}
