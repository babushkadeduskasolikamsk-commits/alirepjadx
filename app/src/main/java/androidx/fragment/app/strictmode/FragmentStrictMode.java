package androidx.fragment.app.strictmode;

import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class FragmentStrictMode {

    /* renamed from: a */
    public static final FragmentStrictMode f7595a = new FragmentStrictMode();

    /* renamed from: b */
    public static C2085b f7596b = C2085b.f7598d;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000b\b\u0080\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m57991d2 = {"Landroidx/fragment/app/strictmode/FragmentStrictMode$Flag;", "", "(Ljava/lang/String;I)V", "PENALTY_LOG", "PENALTY_DEATH", "DETECT_FRAGMENT_REUSE", "DETECT_FRAGMENT_TAG_USAGE", "DETECT_WRONG_NESTED_HIERARCHY", "DETECT_RETAIN_INSTANCE_USAGE", "DETECT_SET_USER_VISIBLE_HINT", "DETECT_TARGET_FRAGMENT_USAGE", "DETECT_WRONG_FRAGMENT_CONTAINER", "fragment_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
    public enum Flag {
        PENALTY_LOG,
        PENALTY_DEATH,
        DETECT_FRAGMENT_REUSE,
        DETECT_FRAGMENT_TAG_USAGE,
        DETECT_WRONG_NESTED_HIERARCHY,
        DETECT_RETAIN_INSTANCE_USAGE,
        DETECT_SET_USER_VISIBLE_HINT,
        DETECT_TARGET_FRAGMENT_USAGE,
        DETECT_WRONG_FRAGMENT_CONTAINER
    }

    /* renamed from: androidx.fragment.app.strictmode.FragmentStrictMode$a */
    public interface InterfaceC2084a {
    }

    /* renamed from: androidx.fragment.app.strictmode.FragmentStrictMode$b */
    public static final class C2085b {

        /* renamed from: c */
        public static final a f7597c = new a(null);

        /* renamed from: d */
        public static final C2085b f7598d = new C2085b(SetsKt.emptySet(), null, MapsKt.emptyMap());

        /* renamed from: a */
        public final Set f7599a;

        /* renamed from: b */
        public final Map f7600b;

        /* renamed from: androidx.fragment.app.strictmode.FragmentStrictMode$b$a */
        public static final class a {
            public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public a() {
            }
        }

        public C2085b(Set flags, InterfaceC2084a interfaceC2084a, Map allowedViolations) {
            Intrinsics.checkNotNullParameter(flags, "flags");
            Intrinsics.checkNotNullParameter(allowedViolations, "allowedViolations");
            this.f7599a = flags;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : allowedViolations.entrySet()) {
                linkedHashMap.put((String) entry.getKey(), (Set) entry.getValue());
            }
            this.f7600b = linkedHashMap;
        }

        /* renamed from: a */
        public final Set m10101a() {
            return this.f7599a;
        }

        /* renamed from: b */
        public final InterfaceC2084a m10102b() {
            return null;
        }

        /* renamed from: c */
        public final Map m10103c() {
            return this.f7600b;
        }
    }

    /* renamed from: d */
    public static final void m10089d(String str, Violation violation) {
        Intrinsics.checkNotNullParameter(violation, "$violation");
        Log.e("FragmentStrictMode", "Policy violation with PENALTY_DEATH in " + str, violation);
        throw violation;
    }

    /* renamed from: f */
    public static final void m10090f(Fragment fragment, String previousFragmentId) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(previousFragmentId, "previousFragmentId");
        FragmentReuseViolation fragmentReuseViolation = new FragmentReuseViolation(fragment, previousFragmentId);
        FragmentStrictMode fragmentStrictMode = f7595a;
        fragmentStrictMode.m10098e(fragmentReuseViolation);
        C2085b c2085bM10096b = fragmentStrictMode.m10096b(fragment);
        if (c2085bM10096b.m10101a().contains(Flag.DETECT_FRAGMENT_REUSE) && fragmentStrictMode.m10100m(c2085bM10096b, fragment.getClass(), fragmentReuseViolation.getClass())) {
            fragmentStrictMode.m10097c(c2085bM10096b, fragmentReuseViolation);
        }
    }

    /* renamed from: g */
    public static final void m10091g(Fragment fragment, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        FragmentTagUsageViolation fragmentTagUsageViolation = new FragmentTagUsageViolation(fragment, viewGroup);
        FragmentStrictMode fragmentStrictMode = f7595a;
        fragmentStrictMode.m10098e(fragmentTagUsageViolation);
        C2085b c2085bM10096b = fragmentStrictMode.m10096b(fragment);
        if (c2085bM10096b.m10101a().contains(Flag.DETECT_FRAGMENT_TAG_USAGE) && fragmentStrictMode.m10100m(c2085bM10096b, fragment.getClass(), fragmentTagUsageViolation.getClass())) {
            fragmentStrictMode.m10097c(c2085bM10096b, fragmentTagUsageViolation);
        }
    }

    /* renamed from: h */
    public static final void m10092h(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        GetRetainInstanceUsageViolation getRetainInstanceUsageViolation = new GetRetainInstanceUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f7595a;
        fragmentStrictMode.m10098e(getRetainInstanceUsageViolation);
        C2085b c2085bM10096b = fragmentStrictMode.m10096b(fragment);
        if (c2085bM10096b.m10101a().contains(Flag.DETECT_RETAIN_INSTANCE_USAGE) && fragmentStrictMode.m10100m(c2085bM10096b, fragment.getClass(), getRetainInstanceUsageViolation.getClass())) {
            fragmentStrictMode.m10097c(c2085bM10096b, getRetainInstanceUsageViolation);
        }
    }

    /* renamed from: i */
    public static final void m10093i(Fragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        GetTargetFragmentUsageViolation getTargetFragmentUsageViolation = new GetTargetFragmentUsageViolation(fragment);
        FragmentStrictMode fragmentStrictMode = f7595a;
        fragmentStrictMode.m10098e(getTargetFragmentUsageViolation);
        C2085b c2085bM10096b = fragmentStrictMode.m10096b(fragment);
        if (c2085bM10096b.m10101a().contains(Flag.DETECT_TARGET_FRAGMENT_USAGE) && fragmentStrictMode.m10100m(c2085bM10096b, fragment.getClass(), getTargetFragmentUsageViolation.getClass())) {
            fragmentStrictMode.m10097c(c2085bM10096b, getTargetFragmentUsageViolation);
        }
    }

    /* renamed from: j */
    public static final void m10094j(Fragment fragment, ViewGroup container) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(container, "container");
        WrongFragmentContainerViolation wrongFragmentContainerViolation = new WrongFragmentContainerViolation(fragment, container);
        FragmentStrictMode fragmentStrictMode = f7595a;
        fragmentStrictMode.m10098e(wrongFragmentContainerViolation);
        C2085b c2085bM10096b = fragmentStrictMode.m10096b(fragment);
        if (c2085bM10096b.m10101a().contains(Flag.DETECT_WRONG_FRAGMENT_CONTAINER) && fragmentStrictMode.m10100m(c2085bM10096b, fragment.getClass(), wrongFragmentContainerViolation.getClass())) {
            fragmentStrictMode.m10097c(c2085bM10096b, wrongFragmentContainerViolation);
        }
    }

    /* renamed from: k */
    public static final void m10095k(Fragment fragment, Fragment expectedParentFragment, int i11) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(expectedParentFragment, "expectedParentFragment");
        WrongNestedHierarchyViolation wrongNestedHierarchyViolation = new WrongNestedHierarchyViolation(fragment, expectedParentFragment, i11);
        FragmentStrictMode fragmentStrictMode = f7595a;
        fragmentStrictMode.m10098e(wrongNestedHierarchyViolation);
        C2085b c2085bM10096b = fragmentStrictMode.m10096b(fragment);
        if (c2085bM10096b.m10101a().contains(Flag.DETECT_WRONG_NESTED_HIERARCHY) && fragmentStrictMode.m10100m(c2085bM10096b, fragment.getClass(), wrongNestedHierarchyViolation.getClass())) {
            fragmentStrictMode.m10097c(c2085bM10096b, wrongNestedHierarchyViolation);
        }
    }

    /* renamed from: b */
    public final C2085b m10096b(Fragment fragment) {
        while (fragment != null) {
            if (fragment.m9562Y2()) {
                FragmentManager fragmentManagerM9502A2 = fragment.m9502A2();
                Intrinsics.checkNotNullExpressionValue(fragmentManagerM9502A2, "declaringFragment.parentFragmentManager");
                if (fragmentManagerM9502A2.m9726M0() != null) {
                    C2085b c2085bM9726M0 = fragmentManagerM9502A2.m9726M0();
                    Intrinsics.checkNotNull(c2085bM9726M0);
                    return c2085bM9726M0;
                }
            }
            fragment = fragment.m9640z2();
        }
        return f7596b;
    }

    /* renamed from: c */
    public final void m10097c(C2085b c2085b, final Violation violation) {
        Fragment fragment = violation.getFragment();
        final String name = fragment.getClass().getName();
        c2085b.m10101a().contains(Flag.PENALTY_LOG);
        c2085b.m10102b();
        if (c2085b.m10101a().contains(Flag.PENALTY_DEATH)) {
            m10099l(fragment, new Runnable() { // from class: l3.a
                @Override // java.lang.Runnable
                public final void run() {
                    FragmentStrictMode.m10089d(name, violation);
                }
            });
        }
    }

    /* renamed from: e */
    public final void m10098e(Violation violation) {
        if (FragmentManager.m9674T0(3)) {
            violation.getFragment().getClass();
        }
    }

    /* renamed from: l */
    public final void m10099l(Fragment fragment, Runnable runnable) {
        if (!fragment.m9562Y2()) {
            runnable.run();
            return;
        }
        Handler handlerM10112h = fragment.m9502A2().m9708G0().m10112h();
        if (Intrinsics.areEqual(handlerM10112h.getLooper(), Looper.myLooper())) {
            runnable.run();
        } else {
            handlerM10112h.post(runnable);
        }
    }

    /* renamed from: m */
    public final boolean m10100m(C2085b c2085b, Class cls, Class cls2) {
        Set set = (Set) c2085b.m10103c().get(cls.getName());
        if (set == null) {
            return true;
        }
        if (Intrinsics.areEqual(cls2.getSuperclass(), Violation.class) || !CollectionsKt.contains(set, cls2.getSuperclass())) {
            return !set.contains(cls2);
        }
        return false;
    }
}
