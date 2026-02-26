package androidx.fragment.app;

import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.FragmentManager;
import java.io.PrintWriter;
import java.util.ArrayList;
import p315j$.util.Objects;

/* renamed from: androidx.fragment.app.a */
/* loaded from: classes.dex */
public final class C2046a extends AbstractC2075o0 implements FragmentManager.InterfaceC2026j, FragmentManager.InterfaceC2031o {

    /* renamed from: t */
    public final FragmentManager f7452t;

    /* renamed from: u */
    public boolean f7453u;

    /* renamed from: v */
    public int f7454v;

    /* renamed from: w */
    public boolean f7455w;

    public C2046a(FragmentManager fragmentManager) {
        super(fragmentManager.m9699D0(), fragmentManager.m9708G0() != null ? fragmentManager.m9708G0().m10110f().getClassLoader() : null);
        this.f7454v = -1;
        this.f7455w = false;
        this.f7452t = fragmentManager;
    }

    /* renamed from: A */
    public void m9913A(String str, PrintWriter printWriter, boolean z11) {
        String str2;
        if (z11) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.f7537k);
            printWriter.print(" mIndex=");
            printWriter.print(this.f7454v);
            printWriter.print(" mCommitted=");
            printWriter.println(this.f7453u);
            if (this.f7534h != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f7534h));
            }
            if (this.f7530d != 0 || this.f7531e != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7530d));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7531e));
            }
            if (this.f7532f != 0 || this.f7533g != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f7532f));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f7533g));
            }
            if (this.f7538l != 0 || this.f7539m != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7538l));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.f7539m);
            }
            if (this.f7540n != 0 || this.f7541o != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.f7540n));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.f7541o);
            }
        }
        if (this.f7529c.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.f7529c.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC2075o0.a aVar = (AbstractC2075o0.a) this.f7529c.get(i11);
            switch (aVar.f7546a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.f7546a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i11);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f7547b);
            if (z11) {
                if (aVar.f7549d != 0 || aVar.f7550e != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f7549d));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f7550e));
                }
                if (aVar.f7551f != 0 || aVar.f7552g != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f7551f));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f7552g));
                }
            }
        }
    }

    /* renamed from: B */
    public void m9914B() {
        int size = this.f7529c.size();
        for (int i11 = 0; i11 < size; i11++) {
            AbstractC2075o0.a aVar = (AbstractC2075o0.a) this.f7529c.get(i11);
            Fragment fragment = aVar.f7547b;
            if (fragment != null) {
                fragment.f7266o = this.f7455w;
                fragment.m9513D4(false);
                fragment.m9510C4(this.f7534h);
                fragment.m9519F4(this.f7542p, this.f7543q);
            }
            switch (aVar.f7546a) {
                case 1:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9709G1(fragment, false);
                    this.f7452t.m9777l(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f7546a);
                case 3:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9800t1(fragment);
                    break;
                case 4:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9737Q0(fragment);
                    break;
                case 5:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9709G1(fragment, false);
                    this.f7452t.m9727M1(fragment);
                    break;
                case 6:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9695C(fragment);
                    break;
                case 7:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9709G1(fragment, false);
                    this.f7452t.m9791q(fragment);
                    break;
                case 8:
                    this.f7452t.m9721K1(fragment);
                    break;
                case 9:
                    this.f7452t.m9721K1(null);
                    break;
                case 10:
                    this.f7452t.m9718J1(fragment, aVar.f7554i);
                    break;
            }
        }
    }

    /* renamed from: C */
    public void m9915C() {
        for (int size = this.f7529c.size() - 1; size >= 0; size--) {
            AbstractC2075o0.a aVar = (AbstractC2075o0.a) this.f7529c.get(size);
            Fragment fragment = aVar.f7547b;
            if (fragment != null) {
                fragment.f7266o = this.f7455w;
                fragment.m9513D4(true);
                fragment.m9510C4(FragmentManager.m9672B1(this.f7534h));
                fragment.m9519F4(this.f7543q, this.f7542p);
            }
            switch (aVar.f7546a) {
                case 1:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9709G1(fragment, true);
                    this.f7452t.m9800t1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.f7546a);
                case 3:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9777l(fragment);
                    break;
                case 4:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9727M1(fragment);
                    break;
                case 5:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9709G1(fragment, true);
                    this.f7452t.m9737Q0(fragment);
                    break;
                case 6:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9791q(fragment);
                    break;
                case 7:
                    fragment.m9639y4(aVar.f7549d, aVar.f7550e, aVar.f7551f, aVar.f7552g);
                    this.f7452t.m9709G1(fragment, true);
                    this.f7452t.m9695C(fragment);
                    break;
                case 8:
                    this.f7452t.m9721K1(null);
                    break;
                case 9:
                    this.f7452t.m9721K1(fragment);
                    break;
                case 10:
                    this.f7452t.m9718J1(fragment, aVar.f7553h);
                    break;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x00b6  */
    /* renamed from: D */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.fragment.app.Fragment m9916D(java.util.ArrayList r17, androidx.fragment.app.Fragment r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r3 = r18
            r4 = 0
        L7:
            java.util.ArrayList r5 = r0.f7529c
            int r5 = r5.size()
            if (r4 >= r5) goto Lbe
            java.util.ArrayList r5 = r0.f7529c
            java.lang.Object r5 = r5.get(r4)
            androidx.fragment.app.o0$a r5 = (androidx.fragment.app.AbstractC2075o0.a) r5
            int r6 = r5.f7546a
            r7 = 1
            if (r6 == r7) goto Lb6
            r8 = 2
            r9 = 0
            r10 = 3
            r11 = 9
            if (r6 == r8) goto L5a
            if (r6 == r10) goto L43
            r8 = 6
            if (r6 == r8) goto L43
            r8 = 7
            if (r6 == r8) goto Lb6
            r8 = 8
            if (r6 == r8) goto L31
            goto Lbb
        L31:
            java.util.ArrayList r6 = r0.f7529c
            androidx.fragment.app.o0$a r8 = new androidx.fragment.app.o0$a
            r8.<init>(r11, r3, r7)
            r6.add(r4, r8)
            r5.f7548c = r7
            int r4 = r4 + 1
            androidx.fragment.app.Fragment r3 = r5.f7547b
            goto Lbb
        L43:
            androidx.fragment.app.Fragment r6 = r5.f7547b
            r1.remove(r6)
            androidx.fragment.app.Fragment r5 = r5.f7547b
            if (r5 != r3) goto Lbb
            java.util.ArrayList r3 = r0.f7529c
            androidx.fragment.app.o0$a r6 = new androidx.fragment.app.o0$a
            r6.<init>(r11, r5)
            r3.add(r4, r6)
            int r4 = r4 + 1
            r3 = r9
            goto Lbb
        L5a:
            androidx.fragment.app.Fragment r6 = r5.f7547b
            int r8 = r6.f7280z
            int r12 = r1.size()
            int r12 = r12 - r7
            r13 = 0
        L64:
            if (r12 < 0) goto La4
            java.lang.Object r14 = r1.get(r12)
            androidx.fragment.app.Fragment r14 = (androidx.fragment.app.Fragment) r14
            int r15 = r14.f7280z
            if (r15 != r8) goto La1
            if (r14 != r6) goto L74
            r13 = 1
            goto La1
        L74:
            if (r14 != r3) goto L83
            java.util.ArrayList r3 = r0.f7529c
            androidx.fragment.app.o0$a r15 = new androidx.fragment.app.o0$a
            r15.<init>(r11, r14, r7)
            r3.add(r4, r15)
            int r4 = r4 + 1
            r3 = r9
        L83:
            androidx.fragment.app.o0$a r15 = new androidx.fragment.app.o0$a
            r15.<init>(r10, r14, r7)
            int r2 = r5.f7549d
            r15.f7549d = r2
            int r2 = r5.f7551f
            r15.f7551f = r2
            int r2 = r5.f7550e
            r15.f7550e = r2
            int r2 = r5.f7552g
            r15.f7552g = r2
            java.util.ArrayList r2 = r0.f7529c
            r2.add(r4, r15)
            r1.remove(r14)
            int r4 = r4 + r7
        La1:
            int r12 = r12 + (-1)
            goto L64
        La4:
            if (r13 == 0) goto Lae
            java.util.ArrayList r2 = r0.f7529c
            r2.remove(r4)
            int r4 = r4 + (-1)
            goto Lbb
        Lae:
            r5.f7546a = r7
            r5.f7548c = r7
            r1.add(r6)
            goto Lbb
        Lb6:
            androidx.fragment.app.Fragment r2 = r5.f7547b
            r1.add(r2)
        Lbb:
            int r4 = r4 + r7
            goto L7
        Lbe:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C2046a.m9916D(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    /* renamed from: E */
    public void m9917E() {
        if (this.f7545s != null) {
            for (int i11 = 0; i11 < this.f7545s.size(); i11++) {
                ((Runnable) this.f7545s.get(i11)).run();
            }
            this.f7545s = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0027  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x002d  */
    /* renamed from: F */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public androidx.fragment.app.Fragment m9918F(java.util.ArrayList r6, androidx.fragment.app.Fragment r7) {
        /*
            r5 = this;
            java.util.ArrayList r0 = r5.f7529c
            int r0 = r0.size()
            r1 = 1
            int r0 = r0 - r1
        L8:
            if (r0 < 0) goto L35
            java.util.ArrayList r2 = r5.f7529c
            java.lang.Object r2 = r2.get(r0)
            androidx.fragment.app.o0$a r2 = (androidx.fragment.app.AbstractC2075o0.a) r2
            int r3 = r2.f7546a
            if (r3 == r1) goto L2d
            r4 = 3
            if (r3 == r4) goto L27
            switch(r3) {
                case 6: goto L27;
                case 7: goto L2d;
                case 8: goto L25;
                case 9: goto L22;
                case 10: goto L1d;
                default: goto L1c;
            }
        L1c:
            goto L32
        L1d:
            androidx.lifecycle.Lifecycle$State r3 = r2.f7553h
            r2.f7554i = r3
            goto L32
        L22:
            androidx.fragment.app.Fragment r7 = r2.f7547b
            goto L32
        L25:
            r7 = 0
            goto L32
        L27:
            androidx.fragment.app.Fragment r2 = r2.f7547b
            r6.add(r2)
            goto L32
        L2d:
            androidx.fragment.app.Fragment r2 = r2.f7547b
            r6.remove(r2)
        L32:
            int r0 = r0 + (-1)
            goto L8
        L35:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.fragment.app.C2046a.m9918F(java.util.ArrayList, androidx.fragment.app.Fragment):androidx.fragment.app.Fragment");
    }

    @Override // androidx.fragment.app.FragmentManager.InterfaceC2031o
    /* renamed from: a */
    public boolean mo9849a(ArrayList arrayList, ArrayList arrayList2) {
        if (FragmentManager.m9674T0(2)) {
            toString();
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.f7535i) {
            return true;
        }
        this.f7452t.m9774k(this);
        return true;
    }

    @Override // androidx.fragment.app.FragmentManager.InterfaceC2026j
    public String getName() {
        return this.f7537k;
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: h */
    public int mo9919h() {
        return m9930y(false);
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: i */
    public int mo9920i() {
        return m9930y(true);
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: j */
    public void mo9921j() {
        m10023l();
        this.f7452t.m9771i0(this, false);
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: k */
    public void mo9922k() {
        m10023l();
        this.f7452t.m9771i0(this, true);
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: m */
    public void mo9923m(int i11, Fragment fragment, String str, int i12) {
        super.mo9923m(i11, fragment, str, i12);
        fragment.f7275u = this.f7452t;
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: n */
    public AbstractC2075o0 mo9924n(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f7275u;
        if (fragmentManager == null || fragmentManager == this.f7452t) {
            return super.mo9924n(fragment);
        }
        throw new IllegalStateException("Cannot hide Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: o */
    public AbstractC2075o0 mo9925o(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f7275u;
        if (fragmentManager == null || fragmentManager == this.f7452t) {
            return super.mo9925o(fragment);
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: t */
    public AbstractC2075o0 mo9926t(Fragment fragment) {
        FragmentManager fragmentManager;
        if (fragment == null || (fragmentManager = fragment.f7275u) == null || fragmentManager == this.f7452t) {
            return super.mo9926t(fragment);
        }
        throw new IllegalStateException("Cannot setPrimaryNavigation for Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder(128);
        sb2.append("BackStackEntry{");
        sb2.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.f7454v >= 0) {
            sb2.append(" #");
            sb2.append(this.f7454v);
        }
        if (this.f7537k != null) {
            sb2.append(" ");
            sb2.append(this.f7537k);
        }
        sb2.append("}");
        return sb2.toString();
    }

    @Override // androidx.fragment.app.AbstractC2075o0
    /* renamed from: v */
    public AbstractC2075o0 mo9927v(Fragment fragment) {
        FragmentManager fragmentManager = fragment.f7275u;
        if (fragmentManager == null || fragmentManager == this.f7452t) {
            return super.mo9927v(fragment);
        }
        throw new IllegalStateException("Cannot show Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    /* renamed from: w */
    public void m9928w(int i11) {
        if (this.f7535i) {
            if (FragmentManager.m9674T0(2)) {
                toString();
            }
            int size = this.f7529c.size();
            for (int i12 = 0; i12 < size; i12++) {
                AbstractC2075o0.a aVar = (AbstractC2075o0.a) this.f7529c.get(i12);
                Fragment fragment = aVar.f7547b;
                if (fragment != null) {
                    fragment.f7274t += i11;
                    if (FragmentManager.m9674T0(2)) {
                        Objects.toString(aVar.f7547b);
                        int i13 = aVar.f7547b.f7274t;
                    }
                }
            }
        }
    }

    /* renamed from: x */
    public void m9929x() {
        int size = this.f7529c.size() - 1;
        while (size >= 0) {
            AbstractC2075o0.a aVar = (AbstractC2075o0.a) this.f7529c.get(size);
            if (aVar.f7548c) {
                if (aVar.f7546a == 8) {
                    aVar.f7548c = false;
                    this.f7529c.remove(size - 1);
                    size--;
                } else {
                    int i11 = aVar.f7547b.f7280z;
                    aVar.f7546a = 2;
                    aVar.f7548c = false;
                    for (int i12 = size - 1; i12 >= 0; i12--) {
                        AbstractC2075o0.a aVar2 = (AbstractC2075o0.a) this.f7529c.get(i12);
                        if (aVar2.f7548c && aVar2.f7547b.f7280z == i11) {
                            this.f7529c.remove(i12);
                            size--;
                        }
                    }
                }
            }
            size--;
        }
    }

    /* renamed from: y */
    public int m9930y(boolean z11) {
        if (this.f7453u) {
            throw new IllegalStateException("commit already called");
        }
        if (FragmentManager.m9674T0(2)) {
            toString();
            PrintWriter printWriter = new PrintWriter(new C2087t0("FragmentManager"));
            m9931z("  ", printWriter);
            printWriter.close();
        }
        this.f7453u = true;
        if (this.f7535i) {
            this.f7454v = this.f7452t.m9786o();
        } else {
            this.f7454v = -1;
        }
        this.f7452t.m9765f0(this, z11);
        return this.f7454v;
    }

    /* renamed from: z */
    public void m9931z(String str, PrintWriter printWriter) {
        m9913A(str, printWriter, true);
    }

    public C2046a(C2046a c2046a) {
        super(c2046a.f7452t.m9699D0(), c2046a.f7452t.m9708G0() != null ? c2046a.f7452t.m9708G0().m10110f().getClassLoader() : null, c2046a);
        this.f7454v = -1;
        this.f7455w = false;
        this.f7452t = c2046a.f7452t;
        this.f7453u = c2046a.f7453u;
        this.f7454v = c2046a.f7454v;
        this.f7455w = c2046a.f7455w;
    }
}
