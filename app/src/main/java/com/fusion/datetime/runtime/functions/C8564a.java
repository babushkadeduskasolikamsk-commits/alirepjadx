package com.fusion.datetime.runtime.functions;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.datetime.runtime.instant.Instant;
import com.fusion.datetime.runtime.units.LocalDate;
import com.fusion.datetime.runtime.units.LocalDateTime;
import com.fusion.datetime.runtime.units.LocalTime;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import kw.AbstractC18807q;
import mw.C19252a;
import p724wx.C22840a;

/* renamed from: com.fusion.datetime.runtime.functions.a */
/* loaded from: classes.dex */
public final class C8564a implements FusionFunction {

    /* renamed from: a */
    public static final C8564a f26569a = new C8564a();

    /* renamed from: b */
    public static final C22840a f26570b = C19252a.f56374d.m61783d();

    /* renamed from: c */
    public static final boolean f26571c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        String strM60513h = AbstractC18807q.m60513h(args.m32868b(1, fusionScope));
        if (objM32868b != null && strM60513h != null && m32472d(strM60513h)) {
            if (objM32868b instanceof LocalDateTime) {
                return LocalDateTime.m32526p(((LocalDateTime) objM32868b).m32527q(), strM60513h);
            }
            if (objM32868b instanceof LocalDate) {
                return LocalDate.m32507j(((LocalDate) objM32868b).m32508k(), strM60513h);
            }
            if (objM32868b instanceof LocalTime) {
                return LocalTime.m32540k(((LocalTime) objM32868b).m32541l(), strM60513h);
            }
            if (objM32868b instanceof Instant) {
                Long lM60512g = AbstractC18807q.m60512g(args.m32868b(2, fusionScope));
                return Instant.m32493l(((Instant) objM32868b).m32494m(), strM60513h, (int) (lM60512g != null ? lM60512g.longValue() : 0L));
            }
        }
        return null;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26571c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    /* renamed from: d */
    public final boolean m32472d(String str) {
        List listListOf = CollectionsKt.listOf((Object[]) new Character[]{'d', 'M', 'y', 'u', 'L', 'H', 'm', 's', 'S', 'Z', 'X', 'V'});
        if ((listListOf instanceof Collection) && listListOf.isEmpty()) {
            return false;
        }
        Iterator it = listListOf.iterator();
        while (it.hasNext()) {
            if (StringsKt.contains$default((CharSequence) str, ((Character) it.next()).charValue(), false, 2, (Object) null)) {
                return true;
            }
        }
        return false;
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26570b;
    }
}
