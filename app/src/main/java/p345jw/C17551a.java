package p345jw;

import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.core.identifiers.RegistrationException;
import com.fusion.engine.C8634b;
import com.fusion.engine.FusionEngine;
import com.fusion.engine.FusionView;
import com.fusion.engine.render.Rendering;
import com.fusion.functions.FusionFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KClass;
import p536qy.InterfaceC20557c;
import p592rx.C21313d;
import p724wx.C22840a;

/* renamed from: jw.a */
/* loaded from: classes.dex */
public final class C17551a implements InterfaceC17554d, InterfaceC17557g {

    /* renamed from: a */
    public final List f50703a;

    /* renamed from: b */
    public final /* synthetic */ InterfaceC17557g f50704b;

    public C17551a(InterfaceC17557g runtimeRegistry, List plugins) {
        Intrinsics.checkNotNullParameter(runtimeRegistry, "runtimeRegistry");
        Intrinsics.checkNotNullParameter(plugins, "plugins");
        this.f50703a = plugins;
        this.f50704b = runtimeRegistry;
        Iterator it = plugins.iterator();
        while (it.hasNext()) {
            InterfaceC17553c interfaceC17553c = (InterfaceC17553c) it.next();
            Map mapMo685c = interfaceC17553c.mo685c(interfaceC17553c.mo691i());
            ArrayList arrayList = new ArrayList(mapMo685c.size());
            Iterator it2 = mapMo685c.entrySet().iterator();
            while (it2.hasNext()) {
                arrayList.add(Reflection.getOrCreateKotlinClass(((InterfaceC20557c) ((Map.Entry) it2.next()).getValue()).mo61809a(-1, -1).getClass()));
            }
            for (Map.Entry entry : interfaceC17553c.mo686d().m32458d().entrySet()) {
                KClass kClass = (KClass) entry.getKey();
                Rendering rendering = (Rendering) entry.getValue();
                if (!arrayList.contains(kClass)) {
                    throw new RegistrationException("Atom factory of type " + kClass + " must be registered inside plugin with id " + ((int) interfaceC17553c.mo688f()), null, 2, null);
                }
                C8634b.f26787a.m32734a(kClass, rendering);
            }
        }
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: a */
    public InterfaceC17555e mo57334a() {
        return this.f50704b.mo57334a();
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: b */
    public FusionFunction mo57335b(C22840a id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.f50704b.mo57335b(id2);
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: c */
    public InterfaceC20557c mo57336c(C21313d id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.f50704b.mo57336c(id2);
    }

    @Override // p345jw.InterfaceC17554d
    /* renamed from: d */
    public void mo57337d(FusionView view) {
        Intrinsics.checkNotNullParameter(view, "view");
        Iterator it = this.f50703a.iterator();
        while (it.hasNext()) {
            ((InterfaceC17553c) it.next()).mo690h(view);
        }
    }

    @Override // p345jw.InterfaceC17554d
    /* renamed from: e */
    public void mo57338e(FusionEngine engine) {
        Intrinsics.checkNotNullParameter(engine, "engine");
        Iterator it = this.f50703a.iterator();
        while (it.hasNext()) {
            ((InterfaceC17553c) it.next()).mo689g(engine);
        }
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: f */
    public InterfaceC8556a mo57339f() {
        return this.f50704b.mo57339f();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C17551a(List plugins) {
        this(new C17552b(plugins), plugins);
        Intrinsics.checkNotNullParameter(plugins, "plugins");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C17551a(InterfaceC17553c... plugins) {
        this(ArraysKt.toList(plugins));
        Intrinsics.checkNotNullParameter(plugins, "plugins");
    }
}
