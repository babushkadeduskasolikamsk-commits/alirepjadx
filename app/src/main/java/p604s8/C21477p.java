package p604s8;

import android.os.Bundle;
import androidx.fragment.app.AbstractC2059g0;
import androidx.fragment.app.AbstractC2075o0;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.view.BackEventCompat;
import com.alibaba.aliexpresshd.C4145R;
import com.alibaba.aliexpresshd.home.p059ui.RealMainActivity;
import com.aliexpress.service.app.AbstractC8160a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import rd0.C20766f;
import se.AbstractC21520b;

@Metadata(m57990d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0016\u0018\u0000 :2\u00020\u0001:\u0001;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J\u0019\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\u0001H\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0014\u001a\u00020\u00042\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J)\u0010\u0019\u001a\u00020\u00042\n\u0010\u0018\u001a\u00060\u0016j\u0002`\u00172\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00120\u0011H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0019\u0010\u001b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u001d\u0010\fJ\r\u0010\u001e\u001a\u00020\b¢\u0006\u0004\b\u001e\u0010\u001fJ\r\u0010 \u001a\u00020\b¢\u0006\u0004\b \u0010\u001fJ\u0015\u0010\"\u001a\u00020\u00042\u0006\u0010!\u001a\u00020\u0001¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u0012H\u0016¢\u0006\u0004\b$\u0010%R\u0017\u0010+\u001a\u00020&8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0014\u0010.\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u001b\u00102\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u0010*R#\u00106\u001a\n 3*\u0004\u0018\u00010\u00120\u00128BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b4\u00100\u001a\u0004\b5\u0010%R\u0016\u00109\u001a\u0004\u0018\u00010\r8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b7\u00108¨\u0006<"}, m57991d2 = {"Ls8/p;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "", "l5", "Landroid/os/Bundle;", "savedInstanceState", "", "o5", "(Landroid/os/Bundle;)Z", "c5", "()Landroidx/fragment/app/Fragment;", "Landroidx/fragment/app/FragmentManager;", "fragmentManager", "r5", "(Landroidx/fragment/app/FragmentManager;)V", "Lkotlin/Function0;", "", "message", "q5", "(Lkotlin/jvm/functions/Function0;)V", "Ljava/lang/Exception;", "Lkotlin/Exception;", "e", "p5", "(Ljava/lang/Exception;Lkotlin/jvm/functions/Function0;)V", "o3", "(Landroid/os/Bundle;)V", "e5", "f5", "()Z", "v5", "fragment", "y5", "(Landroidx/fragment/app/Fragment;)V", "toString", "()Ljava/lang/String;", "", "t0", "I", "V0", "()I", "fragmentContainerId", "u0", "Ljava/lang/String;", "loggingTag", "v0", "Lkotlin/Lazy;", "j5", "rootId", "kotlin.jvm.PlatformType", "w0", "k5", "rootName", "i5", "()Landroidx/fragment/app/FragmentManager;", "innerChildFragmentManager", "x0", "a", "AliExpressHD_playRelease"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
/* renamed from: s8.p */
/* loaded from: classes.dex */
public final class C21477p extends Fragment {

    /* renamed from: x0, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: t0, reason: from kotlin metadata */
    public final int fragmentContainerId;

    /* renamed from: u0, reason: from kotlin metadata */
    public final String loggingTag;

    /* renamed from: v0, reason: from kotlin metadata */
    public final Lazy rootId;

    /* renamed from: w0, reason: from kotlin metadata */
    public final Lazy rootName;

    /* renamed from: s8.p$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final C21477p m68929b(int i11) {
            C21477p c21477p = new C21477p();
            Bundle bundle = new Bundle();
            bundle.putInt("root_fragment_id", i11);
            c21477p.m9642z4(bundle);
            return c21477p;
        }

        /* renamed from: c */
        public final List m68930c(FragmentManager fragmentManager) {
            IntRange intRangeUntil = RangesKt.until(0, fragmentManager.m9817z0());
            ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
            Iterator<Integer> it = intRangeUntil.iterator();
            while (it.hasNext()) {
                arrayList.add(fragmentManager.m9814y0(((IntIterator) it).nextInt()).getName());
            }
            return arrayList;
        }

        public Companion() {
        }
    }

    public C21477p() {
        super(C4145R.d.f14146e);
        this.fragmentContainerId = C4145R.c.f14140s;
        String simpleName = Reflection.getOrCreateKotlinClass(C21477p.class).getSimpleName();
        Intrinsics.checkNotNull(simpleName);
        this.loggingTag = simpleName;
        this.rootId = LazyKt.lazy(new Function0() { // from class: s8.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return Integer.valueOf(C21477p.m68885B5(this.f63665a));
            }
        });
        this.rootName = LazyKt.lazy(new Function0() { // from class: s8.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21477p.m68886C5(this.f63666a);
            }
        });
    }

    /* renamed from: A5 */
    public static final String m68884A5() {
        return "failed to push fragment";
    }

    /* renamed from: B5 */
    public static final int m68885B5(C21477p c21477p) {
        Bundle bundleM9588h2 = c21477p.m9588h2();
        if (bundleM9588h2 != null) {
            return bundleM9588h2.getInt("root_fragment_id");
        }
        return 0;
    }

    /* renamed from: C5 */
    public static final String m68886C5(C21477p c21477p) {
        return c21477p.m68919j5() != 0 ? AbstractC8160a.m30717b().getResources().getResourceEntryName(c21477p.m68919j5()) : "BrokenFragment";
    }

    /* renamed from: b5 */
    public static final String m68902b5() {
        return "failed to get childFragmentManager";
    }

    /* renamed from: d5 */
    public static final String m68903d5() {
        return "no fragment id";
    }

    /* renamed from: g5 */
    public static final String m68904g5() {
        return "drop backstack";
    }

    /* renamed from: h5 */
    public static final String m68905h5() {
        return "failed to dropBackstack fragment";
    }

    /* renamed from: m5 */
    public static final String m68906m5() {
        return "failed to add root fragment";
    }

    /* renamed from: n5 */
    public static final String m68907n5(C21477p c21477p) {
        return c21477p.m68920k5() + ": add root fragment";
    }

    /* renamed from: s5 */
    public static final String m68908s5(C21477p c21477p, FragmentManager fragmentManager) {
        return c21477p.m68920k5() + ":\n\tfragments: (" + fragmentManager.m9705F0().size() + ") " + fragmentManager.m9705F0() + "\n\tbackstack: (" + fragmentManager.m9817z0() + ") " + INSTANCE.m68930c(fragmentManager);
    }

    /* renamed from: t5 */
    public static final void m68909t5(C21477p c21477p, FragmentManager fragmentManager) {
        c21477p.m68925r5(fragmentManager);
    }

    /* renamed from: u5 */
    public static final String m68910u5() {
        return "restoring fragments";
    }

    /* renamed from: w5 */
    public static final String m68911w5() {
        return "pop backstack";
    }

    /* renamed from: x5 */
    public static final String m68912x5() {
        return "failed to popBackstack fragment";
    }

    /* renamed from: z5 */
    public static final String m68913z5(Fragment fragment) {
        return "push to backstack: " + fragment;
    }

    /* renamed from: V0, reason: from getter */
    public final int getFragmentContainerId() {
        return this.fragmentContainerId;
    }

    /* renamed from: c5 */
    public final Fragment m68915c5() {
        if (m68919j5() == 0) {
            m68923p5(new IllegalStateException(), new Function0() { // from class: s8.f
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C21477p.m68903d5();
                }
            });
            return new Fragment();
        }
        FragmentActivity fragmentActivityM9613p4 = m9613p4();
        Intrinsics.checkNotNull(fragmentActivityM9613p4, "null cannot be cast to non-null type com.alibaba.aliexpresshd.home.ui.RealMainActivity");
        return ((RealMainActivity) fragmentActivityM9613p4).m17709q3(m68919j5());
    }

    /* renamed from: e5 */
    public final Fragment m68916e5() {
        List listM9705F0;
        try {
            FragmentManager fragmentManagerM68918i5 = m68918i5();
            if (fragmentManagerM68918i5 != null && (listM9705F0 = fragmentManagerM68918i5.m9705F0()) != null) {
                return (Fragment) CollectionsKt.lastOrNull(listM9705F0);
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    /* renamed from: f5 */
    public final boolean m68917f5() {
        if (m9583f3()) {
            return false;
        }
        m68924q5(new Function0() { // from class: s8.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21477p.m68904g5();
            }
        });
        try {
            FragmentManager fragmentManagerM68918i5 = m68918i5();
            if (fragmentManagerM68918i5 != null) {
                return fragmentManagerM68918i5.m9785n1(null, 1);
            }
            return false;
        } catch (Exception e11) {
            m68923p5(e11, new Function0() { // from class: s8.n
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C21477p.m68905h5();
                }
            });
            return false;
        }
    }

    /* renamed from: i5 */
    public final FragmentManager m68918i5() {
        try {
            return m9591i2();
        } catch (IllegalStateException e11) {
            m68923p5(e11, new Function0() { // from class: s8.a
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C21477p.m68902b5();
                }
            });
            return null;
        }
    }

    /* renamed from: j5 */
    public final int m68919j5() {
        return ((Number) this.rootId.getValue()).intValue();
    }

    /* renamed from: k5 */
    public final String m68920k5() {
        return (String) this.rootName.getValue();
    }

    /* renamed from: l5 */
    public final void m68921l5() throws Exception {
        m68924q5(new Function0() { // from class: s8.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21477p.m68907n5(this.f63662a);
            }
        });
        try {
            Fragment fragmentM68915c5 = m68915c5();
            AbstractC21520b.m69059d(fragmentM68915c5, AbstractC21520b.m69057b(this));
            FragmentManager fragmentManagerM68918i5 = m68918i5();
            if (fragmentManagerM68918i5 != null) {
                AbstractC2075o0 abstractC2075o0M10017b = fragmentManagerM68918i5.m9794r().m10017b(this.fragmentContainerId, fragmentM68915c5);
                (m9568a3() ? abstractC2075o0M10017b.mo9924n(fragmentM68915c5) : abstractC2075o0M10017b.mo9927v(fragmentM68915c5)).mo9921j();
            }
        } catch (Exception e11) {
            m68923p5(e11, new Function0() { // from class: s8.e
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C21477p.m68906m5();
                }
            });
            throw e11;
        }
    }

    @Override // androidx.fragment.app.Fragment
    /* renamed from: o3 */
    public void mo791o3(Bundle savedInstanceState) throws Exception {
        super.mo791o3(savedInstanceState);
        C20766f.f61365a.m66502f(this);
        final FragmentManager fragmentManagerM68918i5 = m68918i5();
        if (fragmentManagerM68918i5 != null) {
            fragmentManagerM68918i5.m9783n(new FragmentManager.InterfaceC2030n() { // from class: s8.g
                @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
                /* renamed from: a */
                public /* synthetic */ void mo9845a(BackEventCompat backEventCompat) {
                    AbstractC2059g0.m9934c(this, backEventCompat);
                }

                @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
                /* renamed from: b */
                public /* synthetic */ void mo9846b(Fragment fragment, boolean z11) {
                    AbstractC2059g0.m9933b(this, fragment, z11);
                }

                @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
                /* renamed from: c */
                public /* synthetic */ void mo9847c(Fragment fragment, boolean z11) {
                    AbstractC2059g0.m9935d(this, fragment, z11);
                }

                @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
                /* renamed from: d */
                public /* synthetic */ void mo9848d() {
                    AbstractC2059g0.m9932a(this);
                }

                @Override // androidx.fragment.app.FragmentManager.InterfaceC2030n
                public final void onBackStackChanged() {
                    C21477p.m68909t5(this.f63663a, fragmentManagerM68918i5);
                }
            });
        }
        if (m68922o5(savedInstanceState)) {
            m68921l5();
            return;
        }
        m68924q5(new Function0() { // from class: s8.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21477p.m68910u5();
            }
        });
        FragmentManager fragmentManagerM68918i52 = m68918i5();
        if (fragmentManagerM68918i52 != null) {
            m68925r5(fragmentManagerM68918i52);
        }
    }

    /* renamed from: o5 */
    public final boolean m68922o5(Bundle savedInstanceState) {
        FragmentManager fragmentManagerM68918i5;
        List listM9705F0;
        return savedInstanceState == null && (fragmentManagerM68918i5 = m68918i5()) != null && (listM9705F0 = fragmentManagerM68918i5.m9705F0()) != null && listM9705F0.size() == 0;
    }

    /* renamed from: r5 */
    public final void m68925r5(final FragmentManager fragmentManager) {
        m68924q5(new Function0() { // from class: s8.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21477p.m68908s5(this.f63660a, fragmentManager);
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public String toString() {
        return "[" + m68920k5() + "]" + super.toString();
    }

    /* renamed from: v5 */
    public final boolean m68926v5() {
        if (m9583f3()) {
            return false;
        }
        m68924q5(new Function0() { // from class: s8.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21477p.m68911w5();
            }
        });
        try {
            FragmentManager fragmentManagerM68918i5 = m68918i5();
            if (fragmentManagerM68918i5 != null) {
                return fragmentManagerM68918i5.m9779l1();
            }
            return false;
        } catch (Exception e11) {
            m68923p5(e11, new Function0() { // from class: s8.b
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C21477p.m68912x5();
                }
            });
            return false;
        }
    }

    /* renamed from: y5 */
    public final void m68927y5(final Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        m68924q5(new Function0() { // from class: s8.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C21477p.m68913z5(fragment);
            }
        });
        try {
            FragmentManager fragmentManagerM68918i5 = m68918i5();
            if (fragmentManagerM68918i5 != null) {
                fragmentManagerM68918i5.m9794r().m10024p(this.fragmentContainerId, fragment).m10022g(fragment.toString()).mo9920i();
                fragmentManagerM68918i5.m9778l0();
            }
        } catch (Exception e11) {
            m68923p5(e11, new Function0() { // from class: s8.l
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C21477p.m68884A5();
                }
            });
            throw e11;
        }
    }

    /* renamed from: q5 */
    public final void m68924q5(Function0 message) {
    }

    /* renamed from: p5 */
    public final void m68923p5(Exception e11, Function0 message) {
    }
}
