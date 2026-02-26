package ru.aliexpress.mixer.fusion.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.external.InterfaceC8679c;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.serialization.json.C18668a;
import kotlinx.serialization.json.JsonElement;
import kw.AbstractC18807q;
import ne0.AbstractC19432a;
import p661ux.C22296b;
import p724wx.C22840a;

/* renamed from: ru.aliexpress.mixer.fusion.functions.v */
/* loaded from: classes3.dex */
public final class C20965v implements FusionFunction {

    /* renamed from: a */
    public static final C20965v f62214a = new C20965v();

    /* renamed from: b */
    public static final C22840a f62215b = C22296b.f66285d.m71142v();

    /* renamed from: c */
    public static final boolean f62216c = false;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Object objM60518m = objM32868b != null ? AbstractC18807q.m60518m(objM32868b) : null;
        String str = objM60518m instanceof String ? (String) objM60518m : null;
        if (str == null) {
            return null;
        }
        Object objM32868b2 = args.m32868b(1, fusionScope);
        Object objM60518m2 = objM32868b2 != null ? AbstractC18807q.m60518m(objM32868b2) : null;
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(2, fusionScope));
        JsonElement jsonElementM60506a = AbstractC18807q.m60506a(objM60518m2);
        InterfaceC8679c interfaceC8679cM62329a = AbstractC19432a.m62329a(context);
        if (jsonElementM60506a == null) {
            jsonElementM60506a = C18668a.INSTANCE;
        }
        interfaceC8679cM62329a.mo32864d(str, jsonElementM60506a, strM60513h);
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f62216c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f62215b;
    }
}
