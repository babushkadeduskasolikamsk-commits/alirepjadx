package com.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.nodes.FusionScope;
import com.fusion.nodes.InterfaceC8820b;
import java.util.Arrays;
import kotlin.NotImplementedError;
import kotlin.collections.ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.Nullable;
import p200ey.AbstractC14313b;
import p724wx.C22840a;

/* loaded from: classes.dex */
public interface FusionFunction {

    public static final class Args {

        /* renamed from: a */
        public final FusionContext f26831a;

        /* renamed from: b */
        public final InterfaceC8820b[] f26832b;

        public Args(FusionContext context, InterfaceC8820b[] expressions) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(expressions, "expressions");
            this.f26831a = context;
            this.f26832b = expressions;
        }

        /* renamed from: d */
        public static /* synthetic */ void m32866d(Args args, FusionScope fusionScope, int i11, int i12, Function1 function1, int i13, Object obj) {
            if ((i13 & 2) != 0) {
                i11 = 0;
            }
            if ((i13 & 4) != 0) {
                i12 = 0;
            }
            args.m32869c(fusionScope, i11, i12, function1);
        }

        /* renamed from: a */
        public final Args m32867a(int i11) {
            FusionContext fusionContext = this.f26831a;
            InterfaceC8820b[] interfaceC8820bArr = this.f26832b;
            if (i11 < 0) {
                throw new IllegalArgumentException(("Requested element count " + i11 + " is less than zero.").toString());
            }
            int iCoerceAtLeast = RangesKt.coerceAtLeast(interfaceC8820bArr.length - i11, 0);
            InterfaceC8820b[] interfaceC8820bArr2 = new InterfaceC8820b[iCoerceAtLeast];
            for (int i12 = 0; i12 < iCoerceAtLeast; i12++) {
                interfaceC8820bArr2[i12] = interfaceC8820bArr[i11 + i12];
            }
            return new Args(fusionContext, interfaceC8820bArr2);
        }

        /* renamed from: b */
        public final Object m32868b(int i11, FusionScope fusionScope) {
            InterfaceC8820b interfaceC8820b = (InterfaceC8820b) ArraysKt.getOrNull(this.f26832b, i11);
            if (interfaceC8820b == null) {
                return null;
            }
            AbstractC14313b.m50467b(this.f26831a, i11);
            Object objMo33178a = interfaceC8820b.mo33178a(this.f26831a, fusionScope);
            AbstractC14313b.m50466a(this.f26831a, i11);
            return objMo33178a;
        }

        /* renamed from: c */
        public final void m32869c(FusionScope fusionScope, int i11, int i12, Function1 action) {
            Intrinsics.checkNotNullParameter(action, "action");
            int iM32872g = m32872g() - i12;
            if (i11 > iM32872g) {
                return;
            }
            while (true) {
                action.invoke(m32870e(i11, fusionScope));
                if (i11 == iM32872g) {
                    return;
                } else {
                    i11++;
                }
            }
        }

        /* renamed from: e */
        public final Object m32870e(final int i11, final FusionScope fusionScope) {
            return this.f26831a.mo32421m().m60478f(new Function0<Object>() { // from class: com.fusion.functions.FusionFunction$Args$evalToIterate$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                @Nullable
                public final Object invoke() {
                    return this.this$0.m32868b(i11, fusionScope);
                }
            });
        }

        /* renamed from: f */
        public final InterfaceC8820b m32871f(int i11) {
            return (InterfaceC8820b) ArraysKt.getOrNull(this.f26832b, i11);
        }

        /* renamed from: g */
        public final int m32872g() {
            return ArraysKt.getLastIndex(this.f26832b);
        }

        /* renamed from: h */
        public final int m32873h() {
            return this.f26832b.length;
        }

        /* renamed from: i */
        public final boolean m32874i() {
            return this.f26832b.length == 0;
        }

        /* renamed from: j */
        public final boolean m32875j() {
            return !(this.f26832b.length == 0);
        }

        public String toString() {
            String string = Arrays.toString(this.f26832b);
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            return "Args(expressions=" + string + ")";
        }
    }

    /* renamed from: com.fusion.functions.FusionFunction$a */
    /* loaded from: classes4.dex */
    public static final class C8681a {
        /* renamed from: a */
        public static Object m32876a(FusionFunction fusionFunction, Args args, InterfaceC8554b context, FusionScope fusionScope) {
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(context, "context");
            throw new NotImplementedError(null, 1, 0 == true ? 1 : 0);
        }

        /* renamed from: b */
        public static Object m32877b(FusionFunction fusionFunction, Args args, FusionContext context, FusionScope fusionScope) {
            Intrinsics.checkNotNullParameter(args, "args");
            Intrinsics.checkNotNullParameter(context, "context");
            return fusionFunction.mo15831a(args, context, fusionScope);
        }
    }

    /* renamed from: a */
    Object mo15831a(Args args, InterfaceC8554b interfaceC8554b, FusionScope fusionScope);

    /* renamed from: b */
    boolean mo15832b();

    /* renamed from: c */
    Object mo15833c(Args args, FusionContext fusionContext, FusionScope fusionScope);

    C22840a getId();
}
