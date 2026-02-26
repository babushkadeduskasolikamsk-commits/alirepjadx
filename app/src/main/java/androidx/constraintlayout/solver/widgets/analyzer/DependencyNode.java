package androidx.constraintlayout.solver.widgets.analyzer;

import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes.dex */
public class DependencyNode implements InterfaceC1468d {

    /* renamed from: d */
    public WidgetRun f5408d;

    /* renamed from: f */
    public int f5410f;

    /* renamed from: g */
    public int f5411g;

    /* renamed from: a */
    public InterfaceC1468d f5405a = null;

    /* renamed from: b */
    public boolean f5406b = false;

    /* renamed from: c */
    public boolean f5407c = false;

    /* renamed from: e */
    public Type f5409e = Type.UNKNOWN;

    /* renamed from: h */
    public int f5412h = 1;

    /* renamed from: i */
    public C1470f f5413i = null;

    /* renamed from: j */
    public boolean f5414j = false;

    /* renamed from: k */
    public List f5415k = new ArrayList();

    /* renamed from: l */
    public List f5416l = new ArrayList();

    /* loaded from: classes3.dex */
    public enum Type {
        UNKNOWN,
        HORIZONTAL_DIMENSION,
        VERTICAL_DIMENSION,
        LEFT,
        RIGHT,
        TOP,
        BOTTOM,
        BASELINE
    }

    public DependencyNode(WidgetRun widgetRun) {
        this.f5408d = widgetRun;
    }

    @Override // androidx.constraintlayout.solver.widgets.analyzer.InterfaceC1468d
    /* renamed from: a */
    public void mo6155a(InterfaceC1468d interfaceC1468d) {
        Iterator it = this.f5416l.iterator();
        while (it.hasNext()) {
            if (!((DependencyNode) it.next()).f5414j) {
                return;
            }
        }
        this.f5407c = true;
        InterfaceC1468d interfaceC1468d2 = this.f5405a;
        if (interfaceC1468d2 != null) {
            interfaceC1468d2.mo6155a(this);
        }
        if (this.f5406b) {
            this.f5408d.mo6155a(this);
            return;
        }
        DependencyNode dependencyNode = null;
        int i11 = 0;
        for (DependencyNode dependencyNode2 : this.f5416l) {
            if (!(dependencyNode2 instanceof C1470f)) {
                i11++;
                dependencyNode = dependencyNode2;
            }
        }
        if (dependencyNode != null && i11 == 1 && dependencyNode.f5414j) {
            C1470f c1470f = this.f5413i;
            if (c1470f != null) {
                if (!c1470f.f5414j) {
                    return;
                } else {
                    this.f5410f = this.f5412h * c1470f.f5411g;
                }
            }
            mo6158d(dependencyNode.f5411g + this.f5410f);
        }
        InterfaceC1468d interfaceC1468d3 = this.f5405a;
        if (interfaceC1468d3 != null) {
            interfaceC1468d3.mo6155a(this);
        }
    }

    /* renamed from: b */
    public void m6156b(InterfaceC1468d interfaceC1468d) {
        this.f5415k.add(interfaceC1468d);
        if (this.f5414j) {
            interfaceC1468d.mo6155a(interfaceC1468d);
        }
    }

    /* renamed from: c */
    public void m6157c() {
        this.f5416l.clear();
        this.f5415k.clear();
        this.f5414j = false;
        this.f5411g = 0;
        this.f5407c = false;
        this.f5406b = false;
    }

    /* renamed from: d */
    public void mo6158d(int i11) {
        if (this.f5414j) {
            return;
        }
        this.f5414j = true;
        this.f5411g = i11;
        for (InterfaceC1468d interfaceC1468d : this.f5415k) {
            interfaceC1468d.mo6155a(interfaceC1468d);
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(this.f5408d.f5418b.m6134u());
        sb2.append(StringUtils.PROCESS_POSTFIX_DELIMITER);
        sb2.append(this.f5409e);
        sb2.append("(");
        sb2.append(this.f5414j ? Integer.valueOf(this.f5411g) : "unresolved");
        sb2.append(") <t=");
        sb2.append(this.f5416l.size());
        sb2.append(":d=");
        sb2.append(this.f5415k.size());
        sb2.append(">");
        return sb2.toString();
    }
}
