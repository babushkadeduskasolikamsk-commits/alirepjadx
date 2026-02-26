package com.yandex.pay.core.network.abtesting;

import com.yandex.pay.core.network.abtesting.AbTestExperiment;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22159q2;
import ua0.C22101f;

@Metadata(m57990d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u0000 \"2\u00020\u0001:\u0002\u001d\"B;\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ'\u0010\u0012\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b!\u0010 ¨\u0006#"}, m57991d2 = {"Lcom/yandex/pay/core/network/abtesting/ExperimentsConfig;", "", "", "seen0", "", "Lcom/yandex/pay/core/network/abtesting/AbTestExperiment;", "include", "exclude", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Ljava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "b", "(Lcom/yandex/pay/core/network/abtesting/ExperimentsConfig;Lta0/d;Lsa0/f;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "getInclude", "()Ljava/util/List;", "getExclude", "Companion", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class ExperimentsConfig {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c */
    public static final InterfaceC20417b[] f40180c;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List include;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final List exclude;

    @Metadata(m57990d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m57991d2 = {"Lcom/yandex/pay/core/network/abtesting/ExperimentsConfig$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/yandex/pay/core/network/abtesting/ExperimentsConfig;", "serializer", "()Lqa0/b;", "core-network_release"}, m57992k = 1, m57993mv = {2, 0, 0}, m57995xi = 48)
    public static final class Companion {
        public Companion() {
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C13502a.f40183a;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        AbTestExperiment.C13501a c13501a = AbTestExperiment.C13501a.f40179a;
        f40180c = new InterfaceC20417b[]{new C22101f(c13501a), new C22101f(c13501a)};
    }

    public /* synthetic */ ExperimentsConfig(int i11, List list, List list2, AbstractC22159q2 abstractC22159q2) {
        this.include = (i11 & 1) == 0 ? CollectionsKt.emptyList() : list;
        if ((i11 & 2) == 0) {
            this.exclude = CollectionsKt.emptyList();
        } else {
            this.exclude = list2;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ void m48024b(ExperimentsConfig self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        InterfaceC20417b[] interfaceC20417bArr = f40180c;
        if (output.mo60133u(serialDesc, 0) || !Intrinsics.areEqual(self.include, CollectionsKt.emptyList())) {
            output.mo69755k(serialDesc, 0, interfaceC20417bArr[0], self.include);
        }
        if (!output.mo60133u(serialDesc, 1) && Intrinsics.areEqual(self.exclude, CollectionsKt.emptyList())) {
            return;
        }
        output.mo69755k(serialDesc, 1, interfaceC20417bArr[1], self.exclude);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExperimentsConfig)) {
            return false;
        }
        ExperimentsConfig experimentsConfig = (ExperimentsConfig) other;
        return Intrinsics.areEqual(this.include, experimentsConfig.include) && Intrinsics.areEqual(this.exclude, experimentsConfig.exclude);
    }

    public int hashCode() {
        return (this.include.hashCode() * 31) + this.exclude.hashCode();
    }

    public String toString() {
        return "ExperimentsConfig(include=" + this.include + ", exclude=" + this.exclude + ")";
    }
}
