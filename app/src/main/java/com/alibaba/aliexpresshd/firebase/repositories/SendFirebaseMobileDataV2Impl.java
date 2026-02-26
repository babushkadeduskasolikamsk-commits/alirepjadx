package com.alibaba.aliexpresshd.firebase.repositories;

import android.content.Context;
import android.util.Log;
import androidx.work.C2924c;
import androidx.work.C2926e;
import androidx.work.C2996n;
import androidx.work.ExistingWorkPolicy;
import androidx.work.NetworkType;
import androidx.work.WorkManager;
import com.aliexpress.aer.core.firebase.utils.AbstractC4882b;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import i10.InterfaceC15258d;
import i10.InterfaceC15262f;
import i10.InterfaceC15264g;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.AbstractC18452o0;
import kotlinx.coroutines.C18527z0;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.serialization.Serializable;
import kotlinx.serialization.UnknownFieldException;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p005a1.AbstractC0051k;
import qa0.InterfaceC20417b;
import s30.C21415i;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21829c;
import ta0.InterfaceC21830d;
import ta0.InterfaceC21831e;
import ta0.InterfaceC21832f;
import ua0.AbstractC22084b2;
import ua0.AbstractC22159q2;
import ua0.C22108g1;
import ua0.C22109g2;
import ua0.C22178v0;
import ua0.InterfaceC22137m0;

/* loaded from: classes.dex */
public final class SendFirebaseMobileDataV2Impl implements InterfaceC4167e {

    /* renamed from: d */
    public static final C4162a f14206d = new C4162a(null);

    /* renamed from: a */
    public final Context f14207a;

    /* renamed from: b */
    public final InterfaceC4165c f14208b;

    /* renamed from: c */
    public final InterfaceC18448n0 f14209c;

    @Metadata(m57990d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\b\u0083\b\u0018\u0000 !2\u00020\u0001:\u0002\u001d!B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0005\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010\u001e\u001a\u0004\b\u001d\u0010 ¨\u0006\""}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$FirebaseDataSendSettings;", "", "Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;", "state", "lastOpen", "<init>", "(Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;)V", "", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(ILcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "c", "(Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$FirebaseDataSendSettings;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;", "b", "()Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;", "Companion", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class FirebaseDataSendSettings {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final RouteSettings state;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final RouteSettings lastOpen;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$FirebaseDataSendSettings$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$FirebaseDataSendSettings;", "serializer", "()Lqa0/b;", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C4160a.f14212a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl$FirebaseDataSendSettings$a */
        public /* synthetic */ class C4160a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C4160a f14212a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C4160a c4160a = new C4160a();
                f14212a = c4160a;
                C22109g2 c22109g2 = new C22109g2("com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl.FirebaseDataSendSettings", c4160a, 2);
                c22109g2.m70506o("state", false);
                c22109g2.m70506o("lastOpen", false);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final FirebaseDataSendSettings deserialize(InterfaceC21831e decoder) {
                RouteSettings routeSettings;
                int i11;
                RouteSettings routeSettings2;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                AbstractC22159q2 abstractC22159q2 = null;
                if (interfaceC21829cMo60071b.mo60364n()) {
                    RouteSettings.C4161a c4161a = RouteSettings.C4161a.f14217a;
                    routeSettings2 = (RouteSettings) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, c4161a, null);
                    routeSettings = (RouteSettings) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, c4161a, null);
                    i11 = 3;
                } else {
                    routeSettings = null;
                    RouteSettings routeSettings3 = null;
                    int i12 = 0;
                    boolean z11 = true;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            routeSettings3 = (RouteSettings) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 0, RouteSettings.C4161a.f14217a, routeSettings3);
                            i12 |= 1;
                        } else {
                            if (iMo60093w != 1) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            routeSettings = (RouteSettings) interfaceC21829cMo60071b.mo60215u(interfaceC21492f, 1, RouteSettings.C4161a.f14217a, routeSettings);
                            i12 |= 2;
                        }
                    }
                    i11 = i12;
                    routeSettings2 = routeSettings3;
                }
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new FirebaseDataSendSettings(i11, routeSettings2, routeSettings, abstractC22159q2);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, FirebaseDataSendSettings value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                FirebaseDataSendSettings.m17518c(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                RouteSettings.C4161a c4161a = RouteSettings.C4161a.f14217a;
                return new InterfaceC20417b[]{c4161a, c4161a};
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

        public /* synthetic */ FirebaseDataSendSettings(int i11, RouteSettings routeSettings, RouteSettings routeSettings2, AbstractC22159q2 abstractC22159q2) {
            if (3 != (i11 & 3)) {
                AbstractC22084b2.m70440a(i11, 3, C4160a.f14212a.getDescriptor());
            }
            this.state = routeSettings;
            this.lastOpen = routeSettings2;
        }

        /* renamed from: c */
        public static final /* synthetic */ void m17518c(FirebaseDataSendSettings self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            RouteSettings.C4161a c4161a = RouteSettings.C4161a.f14217a;
            output.mo69755k(serialDesc, 0, c4161a, self.state);
            output.mo69755k(serialDesc, 1, c4161a, self.lastOpen);
        }

        /* renamed from: a, reason: from getter */
        public final RouteSettings getLastOpen() {
            return this.lastOpen;
        }

        /* renamed from: b, reason: from getter */
        public final RouteSettings getState() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FirebaseDataSendSettings)) {
                return false;
            }
            FirebaseDataSendSettings firebaseDataSendSettings = (FirebaseDataSendSettings) other;
            return Intrinsics.areEqual(this.state, firebaseDataSendSettings.state) && Intrinsics.areEqual(this.lastOpen, firebaseDataSendSettings.lastOpen);
        }

        public int hashCode() {
            return (this.state.hashCode() * 31) + this.lastOpen.hashCode();
        }

        public String toString() {
            return "FirebaseDataSendSettings(state=" + this.state + ", lastOpen=" + this.lastOpen + ")";
        }

        public FirebaseDataSendSettings(RouteSettings state, RouteSettings lastOpen) {
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(lastOpen, "lastOpen");
            this.state = state;
            this.lastOpen = lastOpen;
        }
    }

    @Metadata(m57990d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0083\b\u0018\u0000 &2\u00020\u0001:\u0002\u001f&B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tB;\b\u0010\u0012\u0006\u0010\n\u001a\u00020\u0006\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\b\u0010\rJ'\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b#\u0010 \u001a\u0004\b#\u0010\"R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b!\u0010 \u001a\u0004\b$\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001f\u0010\u001a¨\u0006'"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;", "", "", "minDelayMillis", "maxDelayMillis", "minPeriodMillis", "", "maxAttemptsCount", "<init>", "(JJJI)V", "seen0", "Lua0/q2;", "serializationConstructorMarker", "(IJJJILua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "J", "c", "()J", "b", "d", "I", "Companion", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    @Serializable
    public static final /* data */ class RouteSettings {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final long minDelayMillis;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final long maxDelayMillis;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final long minPeriodMillis;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final int maxAttemptsCount;

        @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$RouteSettings;", "serializer", "()Lqa0/b;", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
        public static final class Companion {
            public Companion() {
            }

            @NotNull
            public final InterfaceC20417b serializer() {
                return C4161a.f14217a;
            }

            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }
        }

        /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl$RouteSettings$a */
        public /* synthetic */ class C4161a implements InterfaceC22137m0 {

            /* renamed from: a */
            public static final C4161a f14217a;

            @NotNull
            private static final InterfaceC21492f descriptor;

            static {
                C4161a c4161a = new C4161a();
                f14217a = c4161a;
                C22109g2 c22109g2 = new C22109g2("com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl.RouteSettings", c4161a, 4);
                c22109g2.m70506o("minDelayMillis", false);
                c22109g2.m70506o("maxDelayMillis", false);
                c22109g2.m70506o("minPeriodMillis", false);
                c22109g2.m70506o("maxAttemptsCount", false);
                descriptor = c22109g2;
            }

            @Override // qa0.InterfaceC20416a
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final RouteSettings deserialize(InterfaceC21831e decoder) {
                int iMo60356C;
                int i11;
                long j11;
                long j12;
                long j13;
                Intrinsics.checkNotNullParameter(decoder, "decoder");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21829c interfaceC21829cMo60071b = decoder.mo60071b(interfaceC21492f);
                if (interfaceC21829cMo60071b.mo60364n()) {
                    long jMo60365o = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 0);
                    long jMo60365o2 = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 1);
                    long jMo60365o3 = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 2);
                    iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                    j11 = jMo60365o3;
                    j12 = jMo60365o;
                    j13 = jMo60365o2;
                    i11 = 15;
                } else {
                    long jMo60365o4 = 0;
                    long jMo60365o5 = 0;
                    iMo60356C = 0;
                    boolean z11 = true;
                    long jMo60365o6 = 0;
                    int i12 = 0;
                    while (z11) {
                        int iMo60093w = interfaceC21829cMo60071b.mo60093w(interfaceC21492f);
                        if (iMo60093w == -1) {
                            z11 = false;
                        } else if (iMo60093w == 0) {
                            jMo60365o4 = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 0);
                            i12 |= 1;
                        } else if (iMo60093w == 1) {
                            jMo60365o5 = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 1);
                            i12 |= 2;
                        } else if (iMo60093w == 2) {
                            jMo60365o6 = interfaceC21829cMo60071b.mo60365o(interfaceC21492f, 2);
                            i12 |= 4;
                        } else {
                            if (iMo60093w != 3) {
                                throw new UnknownFieldException(iMo60093w);
                            }
                            iMo60356C = interfaceC21829cMo60071b.mo60356C(interfaceC21492f, 3);
                            i12 |= 8;
                        }
                    }
                    i11 = i12;
                    j11 = jMo60365o6;
                    j12 = jMo60365o4;
                    j13 = jMo60365o5;
                }
                int i13 = iMo60356C;
                interfaceC21829cMo60071b.mo60072c(interfaceC21492f);
                return new RouteSettings(i11, j12, j13, j11, i13, null);
            }

            @Override // qa0.InterfaceC20427l
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final void serialize(InterfaceC21832f encoder, RouteSettings value) {
                Intrinsics.checkNotNullParameter(encoder, "encoder");
                Intrinsics.checkNotNullParameter(value, "value");
                InterfaceC21492f interfaceC21492f = descriptor;
                InterfaceC21830d interfaceC21830dMo60114b = encoder.mo60114b(interfaceC21492f);
                RouteSettings.m17523e(value, interfaceC21830dMo60114b, interfaceC21492f);
                interfaceC21830dMo60114b.mo60221c(interfaceC21492f);
            }

            @Override // ua0.InterfaceC22137m0
            public final InterfaceC20417b[] childSerializers() {
                C22108g1 c22108g1 = C22108g1.f65701a;
                return new InterfaceC20417b[]{c22108g1, c22108g1, c22108g1, C22178v0.f65814a};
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

        public /* synthetic */ RouteSettings(int i11, long j11, long j12, long j13, int i12, AbstractC22159q2 abstractC22159q2) {
            if (15 != (i11 & 15)) {
                AbstractC22084b2.m70440a(i11, 15, C4161a.f14217a.getDescriptor());
            }
            this.minDelayMillis = j11;
            this.maxDelayMillis = j12;
            this.minPeriodMillis = j13;
            this.maxAttemptsCount = i12;
        }

        /* renamed from: e */
        public static final /* synthetic */ void m17523e(RouteSettings self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
            output.mo69753i(serialDesc, 0, self.minDelayMillis);
            output.mo69753i(serialDesc, 1, self.maxDelayMillis);
            output.mo69753i(serialDesc, 2, self.minPeriodMillis);
            output.mo69757m(serialDesc, 3, self.maxAttemptsCount);
        }

        /* renamed from: a, reason: from getter */
        public final int getMaxAttemptsCount() {
            return this.maxAttemptsCount;
        }

        /* renamed from: b, reason: from getter */
        public final long getMaxDelayMillis() {
            return this.maxDelayMillis;
        }

        /* renamed from: c, reason: from getter */
        public final long getMinDelayMillis() {
            return this.minDelayMillis;
        }

        /* renamed from: d, reason: from getter */
        public final long getMinPeriodMillis() {
            return this.minPeriodMillis;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RouteSettings)) {
                return false;
            }
            RouteSettings routeSettings = (RouteSettings) other;
            return this.minDelayMillis == routeSettings.minDelayMillis && this.maxDelayMillis == routeSettings.maxDelayMillis && this.minPeriodMillis == routeSettings.minPeriodMillis && this.maxAttemptsCount == routeSettings.maxAttemptsCount;
        }

        public int hashCode() {
            return (((((AbstractC0051k.m126a(this.minDelayMillis) * 31) + AbstractC0051k.m126a(this.maxDelayMillis)) * 31) + AbstractC0051k.m126a(this.minPeriodMillis)) * 31) + this.maxAttemptsCount;
        }

        public String toString() {
            return "RouteSettings(minDelayMillis=" + this.minDelayMillis + ", maxDelayMillis=" + this.maxDelayMillis + ", minPeriodMillis=" + this.minPeriodMillis + ", maxAttemptsCount=" + this.maxAttemptsCount + ")";
        }

        public RouteSettings(long j11, long j12, long j13, int i11) {
            this.minDelayMillis = j11;
            this.maxDelayMillis = j12;
            this.minPeriodMillis = j13;
            this.maxAttemptsCount = i11;
        }
    }

    @Metadata(m57990d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\b\u0002\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m57991d2 = {"Lcom/alibaba/aliexpresshd/firebase/repositories/SendFirebaseMobileDataV2Impl$SendFirebaseMobileDataImplException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "message", "", "cause", "", "<init>", "(Ljava/lang/String;Ljava/lang/Throwable;)V", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    /* loaded from: classes4.dex */
    public static final class SendFirebaseMobileDataImplException extends Exception {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public SendFirebaseMobileDataImplException(@NotNull String message, @Nullable Throwable th2) {
            super(message, th2);
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    /* renamed from: com.alibaba.aliexpresshd.firebase.repositories.SendFirebaseMobileDataV2Impl$a */
    public static final class C4162a {
        public /* synthetic */ C4162a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public C4162a() {
        }
    }

    public SendFirebaseMobileDataV2Impl(Context context, InterfaceC4165c firebaseTokenRepository) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(firebaseTokenRepository, "firebaseTokenRepository");
        this.f14207a = context;
        this.f14208b = firebaseTokenRepository;
        this.f14209c = AbstractC18452o0.m59180a(C18527z0.m59437b());
    }

    /* renamed from: j */
    public static final Unit m17510j(SendFirebaseMobileDataV2Impl sendFirebaseMobileDataV2Impl, boolean z11, String str) {
        if (str != null) {
            String str2 = "FB token: " + str;
        }
        sendFirebaseMobileDataV2Impl.f14208b.mo17534c(str);
        AbstractC18431j.m59116d(sendFirebaseMobileDataV2Impl.f14209c, null, null, new SendFirebaseMobileDataV2Impl$execute$1$2(sendFirebaseMobileDataV2Impl, z11, null), 3, null);
        return Unit.INSTANCE;
    }

    /* renamed from: k */
    public static final void m17511k(Function1 function1, Object obj) {
        function1.invoke(obj);
    }

    /* renamed from: l */
    public static final void m17512l(SendFirebaseMobileDataV2Impl sendFirebaseMobileDataV2Impl, Exception throwable) {
        Intrinsics.checkNotNullParameter(throwable, "throwable");
        sendFirebaseMobileDataV2Impl.m17517n("Can't obtain firebase token", throwable);
    }

    /* renamed from: m */
    public static final void m17513m(SendFirebaseMobileDataV2Impl sendFirebaseMobileDataV2Impl) {
        m17514o(sendFirebaseMobileDataV2Impl, "Firebase token task cancelled", null, 2, null);
    }

    /* renamed from: o */
    public static /* synthetic */ void m17514o(SendFirebaseMobileDataV2Impl sendFirebaseMobileDataV2Impl, String str, Throwable th2, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            th2 = null;
        }
        sendFirebaseMobileDataV2Impl.m17517n(str, th2);
    }

    @Override // com.alibaba.aliexpresshd.firebase.repositories.InterfaceC4167e
    /* renamed from: a */
    public void mo17501a(final boolean z11) {
        Task token = FirebaseMessaging.getInstance().getToken();
        final Function1 function1 = new Function1() { // from class: com.alibaba.aliexpresshd.firebase.repositories.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SendFirebaseMobileDataV2Impl.m17510j(this.f14224a, z11, (String) obj);
            }
        };
        token.mo37723g(new InterfaceC15264g() { // from class: com.alibaba.aliexpresshd.firebase.repositories.j
            @Override // i10.InterfaceC15264g
            public final void onSuccess(Object obj) {
                SendFirebaseMobileDataV2Impl.m17511k(function1, obj);
            }
        }).mo37721e(new InterfaceC15262f() { // from class: com.alibaba.aliexpresshd.firebase.repositories.k
            @Override // i10.InterfaceC15262f
            public final void onFailure(Exception exc) {
                SendFirebaseMobileDataV2Impl.m17512l(this.f14227a, exc);
            }
        }).mo37717a(new InterfaceC15258d() { // from class: com.alibaba.aliexpresshd.firebase.repositories.l
            @Override // i10.InterfaceC15258d
            /* renamed from: a */
            public final void mo17536a() {
                SendFirebaseMobileDataV2Impl.m17513m(this.f14228a);
            }
        });
    }

    /* renamed from: h */
    public final FirebaseDataSendSettings m17515h() {
        TimeUnit timeUnit = TimeUnit.SECONDS;
        RouteSettings routeSettings = new RouteSettings(timeUnit.toMillis(1L), timeUnit.toMillis(60L), TimeUnit.HOURS.toMillis(3L), 3);
        return new FirebaseDataSendSettings(routeSettings, routeSettings);
    }

    /* renamed from: i */
    public final void m17516i(Class cls, String str, RouteSettings routeSettings) throws Throwable {
        C2996n.a aVar = (C2996n.a) ((C2996n.a) new C2996n.a(cls).m14078h(new C2924c.a().m13765b(NetworkType.CONNECTED).m13764a())).m14080j(Random.INSTANCE.nextLong(routeSettings.getMinDelayMillis(), routeSettings.getMaxDelayMillis()), TimeUnit.MILLISECONDS);
        C2926e c2926eM13785a = new C2926e.a().m13790f("minPeriodMillis", routeSettings.getMinPeriodMillis()).m13789e("maxAttemptsCount", routeSettings.getMaxAttemptsCount()).m13785a();
        Intrinsics.checkNotNullExpressionValue(c2926eM13785a, "build(...)");
        WorkManager.m13716h(this.f14207a).m13722e(str, ExistingWorkPolicy.KEEP, (C2996n) ((C2996n.a) aVar.m14081k(c2926eM13785a)).m14073a());
    }

    /* renamed from: n */
    public final void m17517n(String str, Throwable th2) {
        Log.e("FBDataWorkerManager", str, th2);
        C21415i c21415iM68740b = C21415i.m68740b();
        Intrinsics.checkNotNullExpressionValue(c21415iM68740b, "getInstance(...)");
        AbstractC4882b.m20318f(c21415iM68740b, new SendFirebaseMobileDataImplException(str, th2), null, 2, null);
    }
}
