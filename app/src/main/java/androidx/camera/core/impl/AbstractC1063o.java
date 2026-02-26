package androidx.camera.core.impl;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;

/* renamed from: androidx.camera.core.impl.o */
/* loaded from: classes3.dex */
public abstract class AbstractC1063o {

    /* renamed from: androidx.camera.core.impl.o$a */
    public static final class a extends AbstractC1059n {

        /* renamed from: a */
        public final List f3780a = new ArrayList();

        public a(List list) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                AbstractC1059n abstractC1059n = (AbstractC1059n) it.next();
                if (!(abstractC1059n instanceof b)) {
                    this.f3780a.add(abstractC1059n);
                }
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: a */
        public void mo3350a(int i11) {
            Iterator it = this.f3780a.iterator();
            while (it.hasNext()) {
                ((AbstractC1059n) it.next()).mo3350a(i11);
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
            Iterator it = this.f3780a.iterator();
            while (it.hasNext()) {
                ((AbstractC1059n) it.next()).mo3351b(i11, interfaceC1071q);
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: c */
        public void mo3352c(int i11, CameraCaptureFailure cameraCaptureFailure) {
            Iterator it = this.f3780a.iterator();
            while (it.hasNext()) {
                ((AbstractC1059n) it.next()).mo3352c(i11, cameraCaptureFailure);
            }
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: d */
        public void mo4206d(int i11) {
            Iterator it = this.f3780a.iterator();
            while (it.hasNext()) {
                ((AbstractC1059n) it.next()).mo4206d(i11);
            }
        }

        /* renamed from: e */
        public List m4220e() {
            return this.f3780a;
        }
    }

    /* renamed from: androidx.camera.core.impl.o$b */
    public static final class b extends AbstractC1059n {
        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: b */
        public void mo3351b(int i11, InterfaceC1071q interfaceC1071q) {
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: c */
        public void mo3352c(int i11, CameraCaptureFailure cameraCaptureFailure) {
        }

        @Override // androidx.camera.core.impl.AbstractC1059n
        /* renamed from: d */
        public void mo4206d(int i11) {
        }
    }

    /* renamed from: a */
    public static AbstractC1059n m4217a(List list) {
        return list.isEmpty() ? m4219c() : list.size() == 1 ? (AbstractC1059n) list.get(0) : new a(list);
    }

    /* renamed from: b */
    public static AbstractC1059n m4218b(AbstractC1059n... abstractC1059nArr) {
        return m4217a(Arrays.asList(abstractC1059nArr));
    }

    /* renamed from: c */
    public static AbstractC1059n m4219c() {
        return new b();
    }
}
