package com.bumptech.glide.load.engine;

import androidx.core.util.InterfaceC1611f;
import com.bumptech.glide.load.data.InterfaceC8317e;
import com.bumptech.glide.load.engine.C8353g;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import p197ev.C14301e;
import tv.AbstractC21945k;

/* renamed from: com.bumptech.glide.load.engine.q */
/* loaded from: classes.dex */
public class C8363q {

    /* renamed from: a */
    public final Class f25852a;

    /* renamed from: b */
    public final InterfaceC1611f f25853b;

    /* renamed from: c */
    public final List f25854c;

    /* renamed from: d */
    public final String f25855d;

    public C8363q(Class cls, Class cls2, Class cls3, List list, InterfaceC1611f interfaceC1611f) {
        this.f25852a = cls;
        this.f25853b = interfaceC1611f;
        this.f25854c = (List) AbstractC21945k.m70052c(list);
        this.f25855d = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    /* renamed from: a */
    public InterfaceC8365s m31598a(InterfaceC8317e interfaceC8317e, C14301e c14301e, int i11, int i12, C8353g.a aVar) {
        List list = (List) AbstractC21945k.m70053d(this.f25853b.mo7160b());
        try {
            return m31599b(interfaceC8317e, c14301e, i11, i12, aVar, list);
        } finally {
            this.f25853b.mo7159a(list);
        }
    }

    /* renamed from: b */
    public final InterfaceC8365s m31599b(InterfaceC8317e interfaceC8317e, C14301e c14301e, int i11, int i12, C8353g.a aVar, List list) throws GlideException {
        int size = this.f25854c.size();
        InterfaceC8365s interfaceC8365sM31540a = null;
        for (int i13 = 0; i13 < size; i13++) {
            try {
                interfaceC8365sM31540a = ((C8353g) this.f25854c.get(i13)).m31540a(interfaceC8317e, i11, i12, c14301e, aVar);
            } catch (GlideException e11) {
                list.add(e11);
            }
            if (interfaceC8365sM31540a != null) {
                break;
            }
        }
        if (interfaceC8365sM31540a != null) {
            return interfaceC8365sM31540a;
        }
        throw new GlideException(this.f25855d, new ArrayList(list));
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f25854c.toArray()) + '}';
    }
}
