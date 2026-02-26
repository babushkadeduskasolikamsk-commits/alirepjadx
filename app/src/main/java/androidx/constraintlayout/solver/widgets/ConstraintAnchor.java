package androidx.constraintlayout.solver.widgets;

import androidx.constraintlayout.solver.SolverVariable;
import androidx.constraintlayout.solver.widgets.analyzer.AbstractC1472h;
import androidx.constraintlayout.solver.widgets.analyzer.C1478n;
import io.appmetrica.analytics.coreutils.internal.StringUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import p286i2.C15291a;

/* loaded from: classes.dex */
public class ConstraintAnchor {

    /* renamed from: b */
    public int f5299b;

    /* renamed from: c */
    public boolean f5300c;

    /* renamed from: d */
    public final ConstraintWidget f5301d;

    /* renamed from: e */
    public final Type f5302e;

    /* renamed from: f */
    public ConstraintAnchor f5303f;

    /* renamed from: i */
    public SolverVariable f5306i;

    /* renamed from: a */
    public HashSet f5298a = null;

    /* renamed from: g */
    public int f5304g = 0;

    /* renamed from: h */
    public int f5305h = -1;

    public enum Type {
        NONE,
        LEFT,
        TOP,
        RIGHT,
        BOTTOM,
        BASELINE,
        CENTER,
        CENTER_X,
        CENTER_Y
    }

    /* renamed from: androidx.constraintlayout.solver.widgets.ConstraintAnchor$a */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class C1461a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f5307a;

        static {
            int[] iArr = new int[Type.values().length];
            f5307a = iArr;
            try {
                iArr[Type.CENTER.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f5307a[Type.LEFT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f5307a[Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f5307a[Type.TOP.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f5307a[Type.BOTTOM.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f5307a[Type.BASELINE.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f5307a[Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f5307a[Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f5307a[Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    public ConstraintAnchor(ConstraintWidget constraintWidget, Type type) {
        this.f5301d = constraintWidget;
        this.f5302e = type;
    }

    /* renamed from: a */
    public boolean m6020a(ConstraintAnchor constraintAnchor, int i11) {
        return m6021b(constraintAnchor, i11, -1, false);
    }

    /* renamed from: b */
    public boolean m6021b(ConstraintAnchor constraintAnchor, int i11, int i12, boolean z11) {
        if (constraintAnchor == null) {
            m6036q();
            return true;
        }
        if (!z11 && !m6035p(constraintAnchor)) {
            return false;
        }
        this.f5303f = constraintAnchor;
        if (constraintAnchor.f5298a == null) {
            constraintAnchor.f5298a = new HashSet();
        }
        HashSet hashSet = this.f5303f.f5298a;
        if (hashSet != null) {
            hashSet.add(this);
        }
        if (i11 > 0) {
            this.f5304g = i11;
        } else {
            this.f5304g = 0;
        }
        this.f5305h = i12;
        return true;
    }

    /* renamed from: c */
    public void m6022c(int i11, ArrayList arrayList, C1478n c1478n) {
        HashSet hashSet = this.f5298a;
        if (hashSet != null) {
            Iterator it = hashSet.iterator();
            while (it.hasNext()) {
                AbstractC1472h.m6207a(((ConstraintAnchor) it.next()).f5301d, i11, arrayList, c1478n);
            }
        }
    }

    /* renamed from: d */
    public HashSet m6023d() {
        return this.f5298a;
    }

    /* renamed from: e */
    public int m6024e() {
        if (this.f5300c) {
            return this.f5299b;
        }
        return 0;
    }

    /* renamed from: f */
    public int m6025f() {
        ConstraintAnchor constraintAnchor;
        if (this.f5301d.m6079T() == 8) {
            return 0;
        }
        return (this.f5305h <= -1 || (constraintAnchor = this.f5303f) == null || constraintAnchor.f5301d.m6079T() != 8) ? this.f5304g : this.f5305h;
    }

    /* renamed from: g */
    public final ConstraintAnchor m6026g() {
        switch (C1461a.f5307a[this.f5302e.ordinal()]) {
            case 1:
            case 6:
            case 7:
            case 8:
            case 9:
                return null;
            case 2:
                return this.f5301d.f5331L;
            case 3:
                return this.f5301d.f5327J;
            case 4:
                return this.f5301d.f5333M;
            case 5:
                return this.f5301d.f5329K;
            default:
                throw new AssertionError(this.f5302e.name());
        }
    }

    /* renamed from: h */
    public ConstraintWidget m6027h() {
        return this.f5301d;
    }

    /* renamed from: i */
    public SolverVariable m6028i() {
        return this.f5306i;
    }

    /* renamed from: j */
    public ConstraintAnchor m6029j() {
        return this.f5303f;
    }

    /* renamed from: k */
    public Type m6030k() {
        return this.f5302e;
    }

    /* renamed from: l */
    public boolean m6031l() {
        HashSet hashSet = this.f5298a;
        if (hashSet == null) {
            return false;
        }
        Iterator it = hashSet.iterator();
        while (it.hasNext()) {
            if (((ConstraintAnchor) it.next()).m6026g().m6034o()) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public boolean m6032m() {
        HashSet hashSet = this.f5298a;
        return hashSet != null && hashSet.size() > 0;
    }

    /* renamed from: n */
    public boolean m6033n() {
        return this.f5300c;
    }

    /* renamed from: o */
    public boolean m6034o() {
        return this.f5303f != null;
    }

    /* renamed from: p */
    public boolean m6035p(ConstraintAnchor constraintAnchor) {
        if (constraintAnchor == null) {
            return false;
        }
        Type typeM6030k = constraintAnchor.m6030k();
        Type type = this.f5302e;
        if (typeM6030k == type) {
            return type != Type.BASELINE || (constraintAnchor.m6027h().m6087X() && m6027h().m6087X());
        }
        switch (C1461a.f5307a[type.ordinal()]) {
            case 1:
                return (typeM6030k == Type.BASELINE || typeM6030k == Type.CENTER_X || typeM6030k == Type.CENTER_Y) ? false : true;
            case 2:
            case 3:
                boolean z11 = typeM6030k == Type.LEFT || typeM6030k == Type.RIGHT;
                return constraintAnchor.m6027h() instanceof C1483f ? z11 || typeM6030k == Type.CENTER_X : z11;
            case 4:
            case 5:
                boolean z12 = typeM6030k == Type.TOP || typeM6030k == Type.BOTTOM;
                return constraintAnchor.m6027h() instanceof C1483f ? z12 || typeM6030k == Type.CENTER_Y : z12;
            case 6:
            case 7:
            case 8:
            case 9:
                return false;
            default:
                throw new AssertionError(this.f5302e.name());
        }
    }

    /* renamed from: q */
    public void m6036q() {
        HashSet hashSet;
        ConstraintAnchor constraintAnchor = this.f5303f;
        if (constraintAnchor != null && (hashSet = constraintAnchor.f5298a) != null) {
            hashSet.remove(this);
            if (this.f5303f.f5298a.size() == 0) {
                this.f5303f.f5298a = null;
            }
        }
        this.f5298a = null;
        this.f5303f = null;
        this.f5304g = 0;
        this.f5305h = -1;
        this.f5300c = false;
        this.f5299b = 0;
    }

    /* renamed from: r */
    public void m6037r() {
        this.f5300c = false;
        this.f5299b = 0;
    }

    /* renamed from: s */
    public void m6038s(C15291a c15291a) {
        SolverVariable solverVariable = this.f5306i;
        if (solverVariable == null) {
            this.f5306i = new SolverVariable(SolverVariable.Type.UNRESTRICTED, null);
        } else {
            solverVariable.m5929d();
        }
    }

    /* renamed from: t */
    public void m6039t(int i11) {
        this.f5299b = i11;
        this.f5300c = true;
    }

    public String toString() {
        return this.f5301d.m6134u() + StringUtils.PROCESS_POSTFIX_DELIMITER + this.f5302e.toString();
    }

    /* renamed from: u */
    public void m6040u(int i11) {
        if (m6034o()) {
            this.f5305h = i11;
        }
    }
}
