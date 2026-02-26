package p466on;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import zd0.InterfaceC23395a;

/* renamed from: on.a */
/* loaded from: classes4.dex */
public final class C19836a implements InterfaceC23395a {

    /* renamed from: a */
    public final Function0 f58567a;

    /* renamed from: b */
    public final String f58568b;

    /* renamed from: c */
    public final String f58569c;

    /* renamed from: d */
    public final String f58570d;

    /* renamed from: e */
    public final KClass f58571e;

    public C19836a(Function0 handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.f58567a = handler;
        this.f58568b = Reflection.getOrCreateKotlinClass(C19836a.class).toString();
        this.f58569c = "searchImage.adultProductDetected";
        this.f58571e = Reflection.getOrCreateKotlinClass(Object.class);
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: a */
    public KClass mo698a() {
        return this.f58571e;
    }

    @Override // zd0.InterfaceC23395a
    /* renamed from: b */
    public String mo699b() {
        return this.f58570d;
    }

    @Override // zd0.InterfaceC23395a
    public String getId() {
        return this.f58568b;
    }

    @Override // zd0.InterfaceC23395a
    public String getKey() {
        return this.f58569c;
    }

    @Override // zd0.InterfaceC23395a
    public void onEvent(@NotNull Object params) {
        Intrinsics.checkNotNullParameter(params, "params");
        this.f58567a.invoke();
    }
}
