package com.fusion;

import com.fusion.nodes.FusionScope;
import ea0.C14207g;
import ea0.C14208h;
import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import p536qy.AbstractC20555a;

/* loaded from: classes.dex */
public abstract class FusionLoggerKt {
    /* renamed from: a */
    public static final List m32439a(AbstractC20555a abstractC20555a, List list) {
        List listM32439a;
        List listPlus = CollectionsKt.plus((Collection<? extends String>) list, m32441c(abstractC20555a));
        AbstractC20555a abstractC20555aM65740g = abstractC20555a.m65740g();
        return (abstractC20555aM65740g == null || (listM32439a = m32439a(abstractC20555aM65740g, listPlus)) == null) ? listPlus : listM32439a;
    }

    /* renamed from: b */
    public static /* synthetic */ List m32440b(AbstractC20555a abstractC20555a, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        return m32439a(abstractC20555a, list);
    }

    /* renamed from: c */
    public static final String m32441c(AbstractC20555a abstractC20555a) {
        return Reflection.getOrCreateKotlinClass(abstractC20555a.getClass()).getSimpleName() + "(" + abstractC20555a.m65738e() + ")";
    }

    /* renamed from: d */
    public static final C14208h m32442d(C14208h c14208h, final String str, final String str2, final AbstractC20555a abstractC20555a) {
        Intrinsics.checkNotNullParameter(c14208h, "<this>");
        return C14208h.m50246b(c14208h, null, new Function1<C14207g, Unit>() { // from class: com.fusion.FusionLoggerKt$with$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(C14207g c14207g) {
                invoke2(c14207g);
                return Unit.INSTANCE;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(@NotNull C14207g acc) {
                Intrinsics.checkNotNullParameter(acc, "acc");
                String str3 = str;
                if (str3 != null) {
                    acc.m50242c("molecule-name", str3);
                }
                String str4 = str2;
                if (str4 != null) {
                    acc.m50242c("molecule-version", str4);
                }
                AbstractC20555a abstractC20555a2 = abstractC20555a;
                if (abstractC20555a2 != null) {
                    acc.m50242c("atoms-stack", CollectionsKt.joinToString$default(FusionLoggerKt.m32440b(abstractC20555a2, null, 1, null), "/", null, null, 0, null, null, 62, null));
                }
            }
        }, null, 5, null);
    }

    /* renamed from: e */
    public static final C14208h m32443e(C14208h c14208h, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(c14208h, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        return m32442d(c14208h, context.mo32416g(), context.mo32415f(), fusionScope != null ? fusionScope.m33122n() : null);
    }
}
