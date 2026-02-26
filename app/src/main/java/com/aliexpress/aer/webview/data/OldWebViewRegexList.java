package com.aliexpress.aer.webview.data;

import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.Serializable;
import org.jetbrains.annotations.NotNull;
import qa0.InterfaceC20417b;
import qa0.InterfaceC20427l;
import sa0.InterfaceC21492f;
import ta0.InterfaceC21830d;
import ua0.AbstractC22159q2;
import ua0.C22101f;
import ua0.C22180v2;

@Metadata(m57990d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 !2\u00020\u0001:\u0002!\u001bB+\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ'\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\u00002\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u0012\u0004\b\u001f\u0010 \u001a\u0004\b\u001d\u0010\u001e¨\u0006\""}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/OldWebViewRegexList;", "", "", "seen0", "", "", "patterns", "Lua0/q2;", "serializationConstructorMarker", "<init>", "(ILjava/util/List;Lua0/q2;)V", "self", "Lta0/d;", "output", "Lsa0/f;", "serialDesc", "", "e", "(Lcom/aliexpress/aer/webview/data/OldWebViewRegexList;Lta0/d;Lsa0/f;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/util/List;", "d", "()Ljava/util/List;", "getPatterns$annotations", "()V", "Companion", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@Serializable
/* loaded from: classes4.dex */
public final /* data */ class OldWebViewRegexList {

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: b */
    public static final Lazy[] f23284b = {LazyKt.lazy(LazyThreadSafetyMode.PUBLICATION, new Function0() { // from class: com.aliexpress.aer.webview.data.b
        @Override // kotlin.jvm.functions.Function0
        public final Object invoke() {
            return OldWebViewRegexList.m28491b();
        }
    })};

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final List patterns;

    @Metadata(m57990d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\t\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m57991d2 = {"Lcom/aliexpress/aer/webview/data/OldWebViewRegexList$Companion;", "", "<init>", "()V", "Lqa0/b;", "Lcom/aliexpress/aer/webview/data/OldWebViewRegexList;", "serializer", "()Lqa0/b;", "", "KEY", "Ljava/lang/String;", "module-aer-webview_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final InterfaceC20417b serializer() {
            return C7501a.f23286a;
        }

        public Companion() {
        }
    }

    public /* synthetic */ OldWebViewRegexList(int i11, List list, AbstractC22159q2 abstractC22159q2) {
        if ((i11 & 1) == 0) {
            this.patterns = CollectionsKt.emptyList();
        } else {
            this.patterns = list;
        }
    }

    /* renamed from: b */
    public static final /* synthetic */ InterfaceC20417b m28491b() {
        return new C22101f(C22180v2.f65818a);
    }

    /* renamed from: e */
    public static final /* synthetic */ void m28493e(OldWebViewRegexList self, InterfaceC21830d output, InterfaceC21492f serialDesc) {
        Lazy[] lazyArr = f23284b;
        if (!output.mo60133u(serialDesc, 0) && Intrinsics.areEqual(self.patterns, CollectionsKt.emptyList())) {
            return;
        }
        output.mo69755k(serialDesc, 0, (InterfaceC20427l) lazyArr[0].getValue(), self.patterns);
    }

    /* renamed from: d, reason: from getter */
    public final List getPatterns() {
        return this.patterns;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof OldWebViewRegexList) && Intrinsics.areEqual(this.patterns, ((OldWebViewRegexList) other).patterns);
    }

    public int hashCode() {
        return this.patterns.hashCode();
    }

    public String toString() {
        return "OldWebViewRegexList(patterns=" + this.patterns + ")";
    }
}
