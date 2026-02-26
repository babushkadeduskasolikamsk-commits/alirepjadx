package io.appmetrica.analytics.impl;

import androidx.annotation.NonNull;
import io.appmetrica.analytics.coreapi.internal.data.ProtobufConverter;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: io.appmetrica.analytics.impl.Be */
/* loaded from: classes6.dex */
public final class C15524Be implements ProtobufConverter {

    /* renamed from: a */
    public final C15820Ne f45920a;

    /* renamed from: b */
    public final C16682we f45921b;

    public C15524Be() {
        this(new C15820Ne(), new C16682we());
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C15724Je fromModel(@NonNull C16757ze c16757ze) {
        C15724Je c15724Je = new C15724Je();
        c15724Je.f46348a = this.f45920a.fromModel(c16757ze.f48926a);
        c15724Je.f46349b = new C15699Ie[c16757ze.f48927b.size()];
        Iterator<C16732ye> it = c16757ze.f48927b.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            c15724Je.f46349b[i11] = this.f45921b.fromModel(it.next());
            i11++;
        }
        return c15724Je;
    }

    public C15524Be(C15820Ne c15820Ne, C16682we c16682we) {
        this.f45920a = c15820Ne;
        this.f45921b = c16682we;
    }

    @Override // io.appmetrica.analytics.coreapi.internal.data.Converter
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final C16757ze toModel(@NonNull C15724Je c15724Je) {
        C15796Me model;
        ArrayList arrayList = new ArrayList(c15724Je.f46349b.length);
        for (C15699Ie c15699Ie : c15724Je.f46349b) {
            arrayList.add(this.f45921b.toModel(c15699Ie));
        }
        C15674He c15674He = c15724Je.f46348a;
        if (c15674He == null) {
            model = this.f45920a.toModel(new C15674He());
        } else {
            model = this.f45920a.toModel(c15674He);
        }
        return new C16757ze(model, arrayList);
    }
}
