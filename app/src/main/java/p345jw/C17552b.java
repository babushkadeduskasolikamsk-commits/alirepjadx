package p345jw;

import androidx.collection.AbstractC1395j;
import androidx.collection.C1405s;
import com.fusion.InterfaceC8680f;
import com.fusion.compiler.runtime.expressions.CompositeExpressionReplacer;
import com.fusion.compiler.runtime.expressions.InterfaceC8556a;
import com.fusion.core.identifiers.RegistrationException;
import com.fusion.functions.C8683b;
import com.fusion.functions.FusionFunction;
import com.fusion.nodes.InterfaceC8820b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import p536qy.C20556b;
import p536qy.InterfaceC20557c;
import p592rx.C21313d;
import p592rx.C21316g;
import p724wx.C22840a;
import p761xx.C23048a;

/* renamed from: jw.b */
/* loaded from: classes.dex */
public final class C17552b implements InterfaceC17557g {

    /* renamed from: a */
    public final List f50705a;

    /* renamed from: b */
    public final C1405s f50706b;

    /* renamed from: c */
    public final C8683b f50707c;

    /* renamed from: d */
    public final C20556b f50708d;

    /* renamed from: e */
    public final InterfaceC8556a f50709e;

    /* renamed from: jw.b$a */
    public static final class a implements InterfaceC17555e {

        /* renamed from: a */
        public final /* synthetic */ List f50710a;

        public a(List list) {
            this.f50710a = list;
        }

        @Override // p345jw.InterfaceC17555e
        /* renamed from: a */
        public void mo57340a(InterfaceC8680f extensions) {
            Intrinsics.checkNotNullParameter(extensions, "extensions");
            Iterator it = this.f50710a.iterator();
            while (it.hasNext()) {
                ((InterfaceC17555e) it.next()).mo57340a(extensions);
            }
        }

        @Override // p345jw.InterfaceC17555e
        /* renamed from: b */
        public void mo57341b(C21316g attributeId, InterfaceC8820b node) {
            Intrinsics.checkNotNullParameter(attributeId, "attributeId");
            Intrinsics.checkNotNullParameter(node, "node");
            Iterator it = this.f50710a.iterator();
            while (it.hasNext()) {
                ((InterfaceC17555e) it.next()).mo57341b(attributeId, node);
            }
        }
    }

    public C17552b(List pluginList) {
        Intrinsics.checkNotNullParameter(pluginList, "pluginList");
        this.f50705a = pluginList;
        this.f50706b = AbstractC1395j.m5550a();
        this.f50707c = new C8683b();
        this.f50708d = new C20556b();
        ArrayList arrayList = new ArrayList();
        Iterator it = pluginList.iterator();
        while (true) {
            if (!it.hasNext()) {
                this.f50709e = arrayList.isEmpty() ? null : new CompositeExpressionReplacer(arrayList);
                return;
            }
            InterfaceC17556f interfaceC17556f = (InterfaceC17556f) it.next();
            InterfaceC17556f interfaceC17556f2 = (InterfaceC17556f) this.f50706b.m5584n(interfaceC17556f.mo688f(), interfaceC17556f);
            if (interfaceC17556f2 != null) {
                throw new RegistrationException("Plugin with id " + C23048a.m73012f(interfaceC17556f2.mo688f()) + " has already been registered", null, 2, null);
            }
            this.f50707c.m32881b(interfaceC17556f.mo684b(interfaceC17556f.mo692j()));
            this.f50708d.m65743b(interfaceC17556f.mo685c(interfaceC17556f.mo691i()));
            arrayList.addAll(interfaceC17556f.mo687e(this));
        }
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: a */
    public InterfaceC17555e mo57334a() {
        List list = this.f50705a;
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            InterfaceC17555e interfaceC17555eMo683a = ((InterfaceC17556f) it.next()).mo683a();
            if (interfaceC17555eMo683a != null) {
                arrayList.add(interfaceC17555eMo683a);
            }
        }
        return new a(arrayList);
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: b */
    public FusionFunction mo57335b(C22840a id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.f50707c.m32880a(id2);
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: c */
    public InterfaceC20557c mo57336c(C21313d id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        return this.f50708d.m65742a(id2);
    }

    @Override // p345jw.InterfaceC17557g
    /* renamed from: f */
    public InterfaceC8556a mo57339f() {
        return this.f50709e;
    }
}
