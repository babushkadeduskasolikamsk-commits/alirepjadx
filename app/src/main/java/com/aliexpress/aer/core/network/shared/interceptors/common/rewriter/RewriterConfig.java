package com.aliexpress.aer.core.network.shared.interceptors.common.rewriter;

import com.aliexpress.aer.core.network.shared.interceptors.common.rewriter.RewriterConfig;
import java.util.Map;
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
import ua0.C22078a1;
import ua0.C22109g2;
import ua0.C22116i;
import ua0.C22180v2;
import ua0.InterfaceC22137m0;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\b\u0007\u0018\u0000 !2\u00020\u0001:\u0002\u0016!B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0014\u0010\u0006\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015R \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0018\u0010\u0019R,\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u0012\u0004\b \u0010\u001b\u001a\u0004\b\u001e\u0010\u001f¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/common/rewriter/RewriterConfig;", "", "", "enabled", "", "", "rewriteUrls", "<init>", "(ZLjava/util/Map;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(IZLjava/util/Map;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lcom/aliexpress/aer/core/network/shared/interceptors/common/rewriter/RewriterConfig;Lta0/d;Lsa0/f;)V", "a", "Z", "getEnabled", "()Z", "getEnabled$annotations", "()V", "b", "Ljava/util/Map;", "d", "()Ljava/util/Map;", "getRewriteUrls$annotations", "Companion", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes.dex */
public final class RewriterConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final Lazy[] f18079c = {null, LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: ih.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return RewriterConfig.m21248b();
        }
    })};

    /* renamed from: a, reason: from kotlin metadata */
    public final boolean enabled;

    /* renamed from: b, reason: from kotlin metadata */
    public final Map rewriteUrls;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/shared/interceptors/common/rewriter/RewriterConfig$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/core/network/shared/interceptors/common/rewriter/RewriterConfig;", "serializer", "()Lqa0/b;", "core-network-shared_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C5213a.f18082a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* renamed from: com.aliexpress.aer.core.network.shared.interceptors.common.rewriter.RewriterConfig$a */
    public /* synthetic */ class C5213a implements InterfaceC22137m0 {

        /* renamed from: a */
        public static final C5213a f18082a;

        @NotNull
        private static final InterfaceC21492f descriptor;

        static {
            C5213a c5213a = new C5213a();
            f18082a = c5213a;
            C22109g2 c22109g2 = new C22109g2("com.aliexpress.aer.core.network.shared.interceptors.common.rewriter.RewriterConfig", c5213a, 2);
            c22109g2.m70506o("android_enabled", false);
            c22109g2.m70506o("rewrite_urls", false);
            descriptor = c22109g2;
        }

        @Override // qa0.InterfaceC20416a
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final RewriterConfig deserialize(InterfaceC21831e decoder) {
            Map map;
            boolean zMo60361f;
            int i11;
            Intrinsics.checkNotNullParameter(decoder, "decoder");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
            Lazy[] lazyArr = RewriterConfig.f18079c;
            AbstractC22159q2 abstractC22159q2 = null;
            if (interfaceC21829cMo60071b.mo60364n()) {
                zMo60361f = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 0);
                map = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), null);
                i11 = 3;
            } else {
                Map map2 = null;
                boolean zMo60361f2 = false;
                int i12 = 0;
                boolean z11 = true;
                while (z11) {
                    int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                    if (iMo60093w == -1) {
                        z11 = false;
                    } else if (iMo60093w == 0) {
                        zMo60361f2 = interfaceC21829cMo60071b.mo60361f(interfaceC21492f, 0);
                        i12 |= 1;
                    } else {
                        if (iMo60093w != 1) {
                            throw new UnknownFieldException(iMo60093w);
                        }
                        map2 = (Map) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, (InterfaceC20416a) lazyArr[1].getValue(), map2);
                        i12 |= 2;
                    }
                }
                map = map2;
                zMo60361f = zMo60361f2;
                i11 = i12;
            }
            interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
            return new RewriterConfig(i11, zMo60361f, map, abstractC22159q2);
        }

        @Override // qa0.InterfaceC20427l
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final void serialize(InterfaceC21832f encoder, RewriterConfig value) {
            Intrinsics.checkNotNullParameter(encoder, "encoder");
            Intrinsics.checkNotNullParameter(value, "value");
            InterfaceC21492f interfaceC21492f = descriptor;
            InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
            RewriterConfig.m21250e(value, interfaceC21830dMo60114b, interfaceC21492f);
            interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // ua0.InterfaceC22137m0
        public final InterfaceC20417b[] childSerializers() {
            return new InterfaceC20417b[]{C22116i.f65724a, RewriterConfig.f18079c[1].getValue()};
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

    public /* synthetic */ RewriterConfig(int i11, boolean z11, Map map, AbstractC22159q2 abstractC22159q2) {
        if (3 != (i11 & 3)) {
            AbstractC22084b2.m70440a(i11, 3, C5213a.f18082a.getDescriptor());
        }
        this.enabled = z11;
        this.rewriteUrls = map;
    }

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC20417b m21248b() {
        C22180v2 c22180v2 = C22180v2.f65818a;
        return new C22078a1(c22180v2, c22180v2);
    }

    /* renamed from: e */
    public static final /* synthetic */ void m21250e(RewriterConfig self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        Lazy[] lazyArr = f18079c;
        output.mo69749C(serialDesc, 0, self.enabled);
        output.mo69755k(serialDesc, 1, (InterfaceC20427l) lazyArr[1].getValue(), self.rewriteUrls);
    }

    /* renamed from: d, reason: from getter */
    public final Map getRewriteUrls() {
        return this.rewriteUrls;
    }

    public RewriterConfig(boolean z11, Map rewriteUrls) {
        Intrinsics.checkNotNullParameter(rewriteUrls, "rewriteUrls");
        this.enabled = z11;
        this.rewriteUrls = rewriteUrls;
    }
}
