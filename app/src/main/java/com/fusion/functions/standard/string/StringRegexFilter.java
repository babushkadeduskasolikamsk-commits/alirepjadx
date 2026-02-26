package com.fusion.functions.standard.string;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import ea0.C14208h;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kw.AbstractC18807q;
import org.jetbrains.annotations.NotNull;
import p661ux.C22295a;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class StringRegexFilter implements FusionFunction {

    /* renamed from: a */
    public static final StringRegexFilter f27049a = new StringRegexFilter();

    /* renamed from: b */
    public static final C22840a f27050b = C22295a.f66207d.m71056f1();

    /* renamed from: c */
    public static final boolean f27051c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        String strM32919d = m32919d(args, fusionScope);
        String strM32922g = strM32919d != null ? m32922g(strM32919d) : null;
        String strM32920e = m32920e(args, fusionScope);
        if (strM32922g == null) {
            return null;
        }
        if (strM32920e == null) {
            return strM32922g;
        }
        try {
            return SequencesKt.joinToString$default(Regex.findAll$default(new Regex(strM32920e), strM32922g, 0, 2, null), "", null, null, 0, null, new Function1<MatchResult, CharSequence>() { // from class: com.fusion.functions.standard.string.StringRegexFilter$eval$result$1
                @Override // kotlin.jvm.functions.Function1
                @NotNull
                public final CharSequence invoke(@NotNull MatchResult it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    return it.getValue();
                }
            }, 30, null);
        } catch (Exception e11) {
            C14208h.m50248g(context.getLogger(), "Unable to filter", null, m32921f(e11, strM32922g, strM32920e), null, 10, null);
            return strM32922g;
        }
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f27051c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final String m32919d(FusionFunction.Args args, FusionScope fusionScope) {
        return AbstractC18807q.m60513h(args.m32868b(0, fusionScope));
    }

    /* renamed from: e */
    public final String m32920e(FusionFunction.Args args, FusionScope fusionScope) {
        return AbstractC18807q.m60513h(args.m32868b(1, fusionScope));
    }

    /* renamed from: f */
    public final Exception m32921f(Exception exc, String str, String str2) {
        return new IllegalStateException("Unable to filter string " + str + " with regex " + str2, exc);
    }

    /* renamed from: g */
    public final String m32922g(String str) {
        return SequencesKt.joinToString$default(Regex.findAll$default(new Regex("[^\\uD83C-\\uDBFF\\uDC00-\\uDFFF]+|-"), str, 0, 2, null), "", null, null, 0, null, new Function1<MatchResult, CharSequence>() { // from class: com.fusion.functions.standard.string.StringRegexFilter$removeAllEmojis$1
            @Override // kotlin.jvm.functions.Function1
            @NotNull
            public final CharSequence invoke(@NotNull MatchResult it) {
                Intrinsics.checkNotNullParameter(it, "it");
                return it.getValue();
            }
        }, 30, null);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f27050b;
    }
}
