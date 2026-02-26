package fusion.biz.common;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import fusion.biz.structure.C14569a;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p724wx.C22840a;

/* renamed from: fusion.biz.common.g */
/* loaded from: classes3.dex */
public final class C14561g implements FusionFunction {

    /* renamed from: a */
    public static final C14561g f42975a = new C14561g();

    /* renamed from: b */
    public static final C22840a f42976b = C14569a.f43033d.m51171k();

    /* renamed from: c */
    public static final boolean f42977c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) throws IOException {
        String strM60513h;
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        if (objM32868b != null && (strM60513h = AbstractC18807q.m60513h(objM32868b)) != null) {
            StringBuilder sb2 = new StringBuilder();
            int length = strM60513h.length();
            for (int i11 = 0; i11 < length; i11++) {
                char cCharAt = strM60513h.charAt(i11);
                if (Character.isDigit(cCharAt)) {
                    sb2.append(cCharAt);
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
            if (string != null) {
                if (string.length() <= 0) {
                    string = null;
                }
                if (string != null) {
                    return Integer.valueOf(Integer.parseInt(string));
                }
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f42977c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f42976b;
    }
}
