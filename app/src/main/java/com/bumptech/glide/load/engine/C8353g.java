package com.bumptech.glide.load.engine;

import android.util.Log;
import androidx.core.util.InterfaceC1611f;
import com.bumptech.glide.load.data.InterfaceC8317e;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import p197ev.C14301e;
import p197ev.InterfaceC14302f;
import p315j$.util.Objects;
import p439nv.InterfaceC19519e;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.g */
/* loaded from: classes.dex */
public class C8353g {

    /* renamed from: a */
    public final Class f25765a;

    /* renamed from: b */
    public final List f25766b;

    /* renamed from: c */
    public final InterfaceC19519e f25767c;

    /* renamed from: d */
    public final InterfaceC1611f f25768d;

    /* renamed from: e */
    public final String f25769e;

    /* renamed from: com.bumptech.glide.load.engine.g$a */
    public interface a {
        /* renamed from: a */
        InterfaceC8365s mo31424a(InterfaceC8365s interfaceC8365s);
    }

    public C8353g(Class cls, Class cls2, Class cls3, List list, InterfaceC19519e interfaceC19519e, InterfaceC1611f interfaceC1611f) {
        this.f25765a = cls;
        this.f25766b = list;
        this.f25767c = interfaceC19519e;
        this.f25768d = interfaceC1611f;
        this.f25769e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public InterfaceC8365s m31540a(InterfaceC8317e interfaceC8317e, int i11, int i12, C14301e c14301e, a aVar) {
        return this.f25767c.mo62533a(aVar.mo31424a(m31541b(interfaceC8317e, i11, i12, c14301e)), c14301e);
    }

    /* renamed from: b */
    public final InterfaceC8365s m31541b(InterfaceC8317e interfaceC8317e, int i11, int i12, C14301e c14301e) {
        List list = (List) AbstractC21945k.m70053d(this.f25768d.mo7160b());
        try {
            return m31542c(interfaceC8317e, i11, i12, c14301e, list);
        } finally {
            this.f25768d.mo7159a(list);
        }
    }

    /* renamed from: c */
    public final InterfaceC8365s m31542c(InterfaceC8317e interfaceC8317e, int i11, int i12, C14301e c14301e, List list) throws GlideException {
        int size = this.f25766b.size();
        InterfaceC8365s interfaceC8365sMo31647b = null;
        for (int i13 = 0; i13 < size; i13++) {
            InterfaceC14302f interfaceC14302f = (InterfaceC14302f) this.f25766b.get(i13);
            try {
                if (interfaceC14302f.mo31646a(interfaceC8317e.mo31356a(), c14301e)) {
                    interfaceC8365sMo31647b = interfaceC14302f.mo31647b(interfaceC8317e.mo31356a(), i11, i12, c14301e);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e11) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Objects.toString(interfaceC14302f);
                }
                list.add(e11);
            }
            if (interfaceC8365sMo31647b != null) {
                break;
            }
        }
        if (interfaceC8365sMo31647b != null) {
            return interfaceC8365sMo31647b;
        }
        throw new GlideException(this.f25769e, new ArrayList(list));
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.f25765a + ", decoders=" + this.f25766b + ", transcoder=" + this.f25767c + '}';
    }
}
