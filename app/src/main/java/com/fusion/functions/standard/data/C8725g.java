package com.fusion.functions.standard.data;

import com.fusion.FusionContext;
import com.fusion.InterfaceC8554b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.FusionScope;
import kotlin.jvm.internal.Intrinsics;
import kw.AbstractC18807q;
import p661ux.C22295a;
import p724wx.C22840a;

/* renamed from: com.fusion.functions.standard.data.g */
/* loaded from: classes.dex */
public final class C8725g implements FusionFunction {

    /* renamed from: a */
    public static final C8725g f26957a = new C8725g();

    /* renamed from: b */
    public static final C22840a f26958b = C22295a.f66207d.m71055f0();

    /* renamed from: c */
    public static final boolean f26959c = true;

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: a */
    public Object mo15831a(FusionFunction.Args args, InterfaceC8554b context, FusionScope fusionScope) {
        Intrinsics.checkNotNullParameter(args, "args");
        Intrinsics.checkNotNullParameter(context, "context");
        Object objM32868b = args.m32868b(0, fusionScope);
        Object objM60518m = objM32868b != null ? AbstractC18807q.m60518m(objM32868b) : null;
        Object objM32868b2 = args.m32868b(1, fusionScope);
        return objM60518m == null ? objM32868b2 != null ? AbstractC18807q.m60518m(objM32868b2) : null : objM60518m;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: b */
    public boolean mo15832b() {
        return f26959c;
    }

    @Override // com.fusion.functions.FusionFunction
    /* renamed from: c */
    public Object mo15833c(FusionFunction.Args args, FusionContext fusionContext, FusionScope fusionScope) {
        return FusionFunction.C8681a.m32877b(this, args, fusionContext, fusionScope);
    }

    @Override // com.fusion.functions.FusionFunction
    public C22840a getId() {
        return f26958b;
    }
}
