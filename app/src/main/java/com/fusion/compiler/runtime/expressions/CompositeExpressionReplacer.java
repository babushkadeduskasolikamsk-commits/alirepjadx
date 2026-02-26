package com.fusion.compiler.runtime.expressions;

import com.fusion.nodes.InterfaceC8820b;
import com.taobao.alivfssdk.utils.AVFSCacheConstants;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import p536qy.AbstractC20555a;
import p592rx.C21313d;
import p724wx.C22840a;

/* loaded from: classes.dex */
public final class CompositeExpressionReplacer implements InterfaceC8556a {

    /* renamed from: a */
    public final List f26557a;

    public CompositeExpressionReplacer(List replacers) {
        Intrinsics.checkNotNullParameter(replacers, "replacers");
        this.f26557a = replacers;
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: a */
    public C21313d mo32446a(final C21313d original) {
        Intrinsics.checkNotNullParameter(original, "original");
        return (C21313d) m32450e(original, new Function1<InterfaceC8556a, C21313d>() { // from class: com.fusion.compiler.runtime.expressions.CompositeExpressionReplacer$replaceAtomId$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final C21313d invoke(@NotNull InterfaceC8556a replace) {
                Intrinsics.checkNotNullParameter(replace, "$this$replace");
                return replace.mo32446a(original);
            }
        });
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: b */
    public C22840a mo32447b(final C22840a original) {
        Intrinsics.checkNotNullParameter(original, "original");
        return (C22840a) m32450e(original, new Function1<InterfaceC8556a, C22840a>() { // from class: com.fusion.compiler.runtime.expressions.CompositeExpressionReplacer$replaceFunctionId$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final C22840a invoke(@NotNull InterfaceC8556a replace) {
                Intrinsics.checkNotNullParameter(replace, "$this$replace");
                return replace.mo32447b(original);
            }
        });
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: c */
    public AbstractC20555a mo32448c(final AbstractC20555a original) {
        Intrinsics.checkNotNullParameter(original, "original");
        return (AbstractC20555a) m32450e(original, new Function1<InterfaceC8556a, AbstractC20555a>() { // from class: com.fusion.compiler.runtime.expressions.CompositeExpressionReplacer$replaceAtomNodeFactory$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final AbstractC20555a invoke(@NotNull InterfaceC8556a replace) {
                Intrinsics.checkNotNullParameter(replace, "$this$replace");
                return replace.mo32448c(original);
            }
        });
    }

    @Override // com.fusion.compiler.runtime.expressions.InterfaceC8556a
    /* renamed from: d */
    public InterfaceC8820b.c mo32449d(final InterfaceC8820b.c original) {
        Intrinsics.checkNotNullParameter(original, "original");
        return (InterfaceC8820b.c) m32450e(original, new Function1<InterfaceC8556a, InterfaceC8820b.c>() { // from class: com.fusion.compiler.runtime.expressions.CompositeExpressionReplacer$replaceFunction$1
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final InterfaceC8820b.c invoke(@NotNull InterfaceC8556a replace) {
                Intrinsics.checkNotNullParameter(replace, "$this$replace");
                return replace.mo32449d(original);
            }
        });
    }

    /* renamed from: e */
    public final Object m32450e(Object obj, Function1 function1) {
        Object obj2 = null;
        InterfaceC8556a interfaceC8556a = null;
        for (InterfaceC8556a interfaceC8556a2 : this.f26557a) {
            Object objInvoke = function1.invoke(interfaceC8556a2);
            if (objInvoke != null && !Intrinsics.areEqual(objInvoke, obj)) {
                if (interfaceC8556a != null && obj2 != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append("Original " + obj + " is attempted to be changed ");
                    sb2.append("by both " + interfaceC8556a + " and " + interfaceC8556a2 + ". ");
                    sb2.append("That's not illegal. ");
                    sb2.append(interfaceC8556a2 + "'s value: " + objInvoke + AVFSCacheConstants.COMMA_SEP);
                    StringBuilder sb3 = new StringBuilder();
                    sb3.append(interfaceC8556a);
                    sb3.append("'s value: ");
                    sb3.append(obj2);
                    sb2.append(sb3.toString());
                    String string = sb2.toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    throw new IllegalStateException(string.toString());
                }
                interfaceC8556a = interfaceC8556a2;
                obj2 = objInvoke;
            }
        }
        return obj2;
    }
}
