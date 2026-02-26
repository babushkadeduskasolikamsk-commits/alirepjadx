package p486p6;

import android.graphics.Path;
import com.airbnb.lottie.model.content.MergePaths;
import java.util.ArrayList;
import java.util.List;
import java.util.ListIterator;

/* renamed from: p6.l */
/* loaded from: classes3.dex */
public class C20077l implements InterfaceC20078m, InterfaceC20075j {

    /* renamed from: d */
    public final String f58929d;

    /* renamed from: f */
    public final MergePaths f58931f;

    /* renamed from: a */
    public final Path f58926a = new Path();

    /* renamed from: b */
    public final Path f58927b = new Path();

    /* renamed from: c */
    public final Path f58928c = new Path();

    /* renamed from: e */
    public final List f58930e = new ArrayList();

    /* renamed from: p6.l$a */
    public static /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f58932a;

        static {
            int[] iArr = new int[MergePaths.MergePathsMode.values().length];
            f58932a = iArr;
            try {
                iArr[MergePaths.MergePathsMode.MERGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f58932a[MergePaths.MergePathsMode.ADD.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f58932a[MergePaths.MergePathsMode.SUBTRACT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f58932a[MergePaths.MergePathsMode.INTERSECT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f58932a[MergePaths.MergePathsMode.EXCLUDE_INTERSECTIONS.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public C20077l(MergePaths mergePaths) {
        this.f58929d = mergePaths.getName();
        this.f58931f = mergePaths;
    }

    @Override // p486p6.InterfaceC20075j
    /* renamed from: c */
    public void mo64410c(ListIterator listIterator) {
        while (listIterator.hasPrevious() && listIterator.previous() != this) {
        }
        while (listIterator.hasPrevious()) {
            InterfaceC20068c interfaceC20068c = (InterfaceC20068c) listIterator.previous();
            if (interfaceC20068c instanceof InterfaceC20078m) {
                this.f58930e.add((InterfaceC20078m) interfaceC20068c);
                listIterator.remove();
            }
        }
    }

    /* renamed from: d */
    public final void m64411d() {
        for (int i11 = 0; i11 < this.f58930e.size(); i11++) {
            this.f58928c.addPath(((InterfaceC20078m) this.f58930e.get(i11)).getPath());
        }
    }

    /* renamed from: e */
    public final void m64412e(Path.Op op2) {
        this.f58927b.reset();
        this.f58926a.reset();
        for (int size = this.f58930e.size() - 1; size >= 1; size--) {
            InterfaceC20078m interfaceC20078m = (InterfaceC20078m) this.f58930e.get(size);
            if (interfaceC20078m instanceof C20069d) {
                C20069d c20069d = (C20069d) interfaceC20078m;
                List listM64398f = c20069d.m64398f();
                for (int size2 = listM64398f.size() - 1; size2 >= 0; size2--) {
                    Path path = ((InterfaceC20078m) listM64398f.get(size2)).getPath();
                    path.transform(c20069d.m64399g());
                    this.f58927b.addPath(path);
                }
            } else {
                this.f58927b.addPath(interfaceC20078m.getPath());
            }
        }
        InterfaceC20078m interfaceC20078m2 = (InterfaceC20078m) this.f58930e.get(0);
        if (interfaceC20078m2 instanceof C20069d) {
            C20069d c20069d2 = (C20069d) interfaceC20078m2;
            List listM64398f2 = c20069d2.m64398f();
            for (int i11 = 0; i11 < listM64398f2.size(); i11++) {
                Path path2 = ((InterfaceC20078m) listM64398f2.get(i11)).getPath();
                path2.transform(c20069d2.m64399g());
                this.f58926a.addPath(path2);
            }
        } else {
            this.f58926a.set(interfaceC20078m2.getPath());
        }
        this.f58928c.op(this.f58926a, this.f58927b, op2);
    }

    @Override // p486p6.InterfaceC20078m
    public Path getPath() {
        this.f58928c.reset();
        if (this.f58931f.isHidden()) {
            return this.f58928c;
        }
        int i11 = a.f58932a[this.f58931f.getMode().ordinal()];
        if (i11 == 1) {
            m64411d();
        } else if (i11 == 2) {
            m64412e(Path.Op.UNION);
        } else if (i11 == 3) {
            m64412e(Path.Op.REVERSE_DIFFERENCE);
        } else if (i11 == 4) {
            m64412e(Path.Op.INTERSECT);
        } else if (i11 == 5) {
            m64412e(Path.Op.XOR);
        }
        return this.f58928c;
    }

    @Override // p486p6.InterfaceC20068c
    public void setContents(List list, List list2) {
        for (int i11 = 0; i11 < this.f58930e.size(); i11++) {
            ((InterfaceC20078m) this.f58930e.get(i11)).setContents(list, list2);
        }
    }
}
