package fusion.biz.common;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: fusion.biz.common.f */
/* loaded from: classes3.dex */
public final class C14560f implements FusionFunction {

    /* renamed from: a */
    public static final C14560f f42972a = new C14560f();

    /* renamed from: b */
    public static final C22840a f42973b = C14569a.f43033d.m51170j();

    /* renamed from: c */
    public static final boolean f42974c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        String strM60513h;
        Object objM32868b;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b2 = args.m32868b(0, fusionScope);
        if (objM32868b2 == null || (strM60513h = AbstractC18807q.m60513h(objM32868b2)) == null || (objM32868b = args.m32868b(1, fusionScope)) == null) {
            return null;
        }
        boolean zM60508c = AbstractC18807q.m60508c(objM32868b);
        StringBuilder sb2 = new StringBuilder();
        if (!zM60508c) {
            sb2.append(EncodeUrlQueryComponentKt.m51119g(strM60513h));
        } else if (StringsKt.contains$default((CharSequence) strM60513h, '?', false, 2, (Object) null)) {
            sb2.append(StringsKt.substringBefore$default(strM60513h, '?', (String) null, 2, (Object) null));
            String strSubstringAfter$default = StringsKt.substringAfter$default(strM60513h, '?', (String) null, 2, (Object) null);
            sb2.append('?');
            if (StringsKt.contains$default((CharSequence) strSubstringAfter$default, '=', false, 2, (Object) null)) {
                sb2.append(EncodeUrlQueryComponentKt.m51115c(strSubstringAfter$default));
            } else {
                sb2.append(EncodeUrlQueryComponentKt.m51119g(strSubstringAfter$default));
            }
        } else {
            sb2.append(strM60513h);
        }
        String string = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42974c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42973b;
    }
}
