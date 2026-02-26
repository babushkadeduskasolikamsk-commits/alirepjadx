package androidx.navigation;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.net.Uri;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.navigation.Navigator;
import com.p125uc.webview.export.extension.UCCore;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.sequences.SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Navigator.Name("activity")
@Metadata(m57990d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u001f B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ7\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\f\u001a\u00020\u00022\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00038\u0007¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u001a8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006!"}, m57991d2 = {"Landroidx/navigation/ActivityNavigator;", "Landroidx/navigation/Navigator;", "Landroidx/navigation/ActivityNavigator$b;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "l", "()Landroidx/navigation/ActivityNavigator$b;", "", "k", "()Z", "destination", "Landroid/os/Bundle;", "args", "Landroidx/navigation/n;", "navOptions", "Landroidx/navigation/Navigator$a;", "navigatorExtras", "Landroidx/navigation/NavDestination;", "m", "(Landroidx/navigation/ActivityNavigator$b;Landroid/os/Bundle;Landroidx/navigation/n;Landroidx/navigation/Navigator$a;)Landroidx/navigation/NavDestination;", "c", "Landroid/content/Context;", "getContext", "()Landroid/content/Context;", "Landroid/app/Activity;", "d", "Landroid/app/Activity;", "hostActivity", "e", "a", "b", "navigation-runtime_release"}, m57992k = 1, m57993mv = {1, 8, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nActivityNavigator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ActivityNavigator.kt\nandroidx/navigation/ActivityNavigator\n+ 2 _Sequences.kt\nkotlin/sequences/SequencesKt___SequencesKt\n*L\n1#1,531:1\n179#2,2:532\n*S KotlinDebug\n*F\n+ 1 ActivityNavigator.kt\nandroidx/navigation/ActivityNavigator\n*L\n48#1:532,2\n*E\n"})
/* loaded from: classes3.dex */
public class ActivityNavigator extends Navigator {

    /* renamed from: c, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: d, reason: from kotlin metadata */
    public final Activity hostActivity;

    /* renamed from: androidx.navigation.ActivityNavigator$b */
    public static class C2211b extends NavDestination {

        /* renamed from: l */
        public Intent f8021l;

        /* renamed from: m */
        public String f8022m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C2211b(Navigator activityNavigator) {
            super(activityNavigator);
            Intrinsics.checkNotNullParameter(activityNavigator, "activityNavigator");
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: D */
        public boolean mo10529D() {
            return false;
        }

        /* renamed from: F */
        public final String m10530F() {
            Intent intent = this.f8021l;
            if (intent != null) {
                return intent.getAction();
            }
            return null;
        }

        /* renamed from: H */
        public final ComponentName m10531H() {
            Intent intent = this.f8021l;
            if (intent != null) {
                return intent.getComponent();
            }
            return null;
        }

        /* renamed from: I */
        public final String m10532I() {
            return this.f8022m;
        }

        /* renamed from: J */
        public final Intent m10533J() {
            return this.f8021l;
        }

        /* renamed from: K */
        public final String m10534K(Context context, String str) {
            if (str == null) {
                return null;
            }
            String packageName = context.getPackageName();
            Intrinsics.checkNotNullExpressionValue(packageName, "context.packageName");
            return StringsKt.replace$default(str, "${applicationId}", packageName, false, 4, (Object) null);
        }

        /* renamed from: L */
        public final C2211b m10535L(String str) {
            if (this.f8021l == null) {
                this.f8021l = new Intent();
            }
            Intent intent = this.f8021l;
            Intrinsics.checkNotNull(intent);
            intent.setAction(str);
            return this;
        }

        /* renamed from: M */
        public final C2211b m10536M(ComponentName componentName) {
            if (this.f8021l == null) {
                this.f8021l = new Intent();
            }
            Intent intent = this.f8021l;
            Intrinsics.checkNotNull(intent);
            intent.setComponent(componentName);
            return this;
        }

        /* renamed from: N */
        public final C2211b m10537N(Uri uri) {
            if (this.f8021l == null) {
                this.f8021l = new Intent();
            }
            Intent intent = this.f8021l;
            Intrinsics.checkNotNull(intent);
            intent.setData(uri);
            return this;
        }

        /* renamed from: O */
        public final C2211b m10538O(String str) {
            this.f8022m = str;
            return this;
        }

        /* renamed from: P */
        public final C2211b m10539P(String str) {
            if (this.f8021l == null) {
                this.f8021l = new Intent();
            }
            Intent intent = this.f8021l;
            Intrinsics.checkNotNull(intent);
            intent.setPackage(str);
            return this;
        }

        @Override // androidx.navigation.NavDestination
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj != null && (obj instanceof C2211b) && super.equals(obj)) {
                Intent intent = this.f8021l;
                if ((intent != null ? intent.filterEquals(((C2211b) obj).f8021l) : ((C2211b) obj).f8021l == null) && Intrinsics.areEqual(this.f8022m, ((C2211b) obj).f8022m)) {
                    return true;
                }
            }
            return false;
        }

        @Override // androidx.navigation.NavDestination
        public int hashCode() {
            int iHashCode = super.hashCode() * 31;
            Intent intent = this.f8021l;
            int iFilterHashCode = (iHashCode + (intent != null ? intent.filterHashCode() : 0)) * 31;
            String str = this.f8022m;
            return iFilterHashCode + (str != null ? str.hashCode() : 0);
        }

        @Override // androidx.navigation.NavDestination
        public String toString() {
            ComponentName componentNameM10531H = m10531H();
            StringBuilder sb2 = new StringBuilder();
            sb2.append(super.toString());
            if (componentNameM10531H != null) {
                sb2.append(" class=");
                sb2.append(componentNameM10531H.getClassName());
            } else {
                String strM10530F = m10530F();
                if (strM10530F != null) {
                    sb2.append(" action=");
                    sb2.append(strM10530F);
                }
            }
            String string = sb2.toString();
            Intrinsics.checkNotNullExpressionValue(string, "sb.toString()");
            return string;
        }

        @Override // androidx.navigation.NavDestination
        /* renamed from: y */
        public void mo10540y(Context context, AttributeSet attrs) {
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(attrs, "attrs");
            super.mo10540y(context, attrs);
            TypedArray typedArrayObtainAttributes = context.getResources().obtainAttributes(attrs, AbstractC2268w.f8268a);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainAttributes, "context.resources.obtain…tyNavigator\n            )");
            m10539P(m10534K(context, typedArrayObtainAttributes.getString(AbstractC2268w.f8273f)));
            String string = typedArrayObtainAttributes.getString(AbstractC2268w.f8269b);
            if (string != null) {
                if (string.charAt(0) == '.') {
                    string = context.getPackageName() + string;
                }
                m10536M(new ComponentName(context, string));
            }
            m10535L(typedArrayObtainAttributes.getString(AbstractC2268w.f8270c));
            String strM10534K = m10534K(context, typedArrayObtainAttributes.getString(AbstractC2268w.f8271d));
            if (strM10534K != null) {
                m10537N(Uri.parse(strM10534K));
            }
            m10538O(m10534K(context, typedArrayObtainAttributes.getString(AbstractC2268w.f8272e)));
            typedArrayObtainAttributes.recycle();
        }
    }

    public ActivityNavigator(Context context) {
        Object next;
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        Iterator it = SequencesKt.generateSequence(context, new Function1<Context, Context>() { // from class: androidx.navigation.ActivityNavigator$hostActivity$1
            @Override // kotlin.jvm.functions.Function1
            @Nullable
            public final Context invoke(@NotNull Context it2) {
                Intrinsics.checkNotNullParameter(it2, "it");
                if (it2 instanceof ContextWrapper) {
                    return ((ContextWrapper) it2).getBaseContext();
                }
                return null;
            }
        }).iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((Context) next) instanceof Activity) {
                    break;
                }
            }
        }
        this.hostActivity = (Activity) next;
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: k */
    public boolean mo10526k() {
        Activity activity = this.hostActivity;
        if (activity == null) {
            return false;
        }
        activity.finish();
        return true;
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public C2211b mo10524a() {
        return new C2211b(this);
    }

    @Override // androidx.navigation.Navigator
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public NavDestination mo10525d(C2211b destination, Bundle args, C2259n navOptions, Navigator.InterfaceC2227a navigatorExtras) throws Resources.NotFoundException {
        Intent intent;
        int intExtra;
        Intrinsics.checkNotNullParameter(destination, "destination");
        if (destination.m10533J() == null) {
            throw new IllegalStateException(("Destination " + destination.m10689q() + " does not have an Intent set.").toString());
        }
        Intent intent2 = new Intent(destination.m10533J());
        if (args != null) {
            intent2.putExtras(args);
            String strM10532I = destination.m10532I();
            if (strM10532I != null && strM10532I.length() != 0) {
                StringBuffer stringBuffer = new StringBuffer();
                Matcher matcher = Pattern.compile("\\{(.+?)\\}").matcher(strM10532I);
                while (matcher.find()) {
                    String strGroup = matcher.group(1);
                    if (!args.containsKey(strGroup)) {
                        throw new IllegalArgumentException("Could not find " + strGroup + " in " + args + " to fill data pattern " + strM10532I);
                    }
                    matcher.appendReplacement(stringBuffer, "");
                    stringBuffer.append(Uri.encode(String.valueOf(args.get(strGroup))));
                }
                matcher.appendTail(stringBuffer);
                intent2.setData(Uri.parse(stringBuffer.toString()));
            }
        }
        if (this.hostActivity == null) {
            intent2.addFlags(268435456);
        }
        if (navOptions != null && navOptions.m10829h()) {
            intent2.addFlags(UCCore.VERIFY_POLICY_PAK_QUICK);
        }
        Activity activity = this.hostActivity;
        if (activity != null && (intent = activity.getIntent()) != null && (intExtra = intent.getIntExtra("android-support-navigation:ActivityNavigator:current", 0)) != 0) {
            intent2.putExtra("android-support-navigation:ActivityNavigator:source", intExtra);
        }
        intent2.putExtra("android-support-navigation:ActivityNavigator:current", destination.m10689q());
        Resources resources = this.context.getResources();
        if (navOptions != null) {
            int iM10824c = navOptions.m10824c();
            int iM10825d = navOptions.m10825d();
            if ((iM10824c <= 0 || !Intrinsics.areEqual(resources.getResourceTypeName(iM10824c), "animator")) && (iM10825d <= 0 || !Intrinsics.areEqual(resources.getResourceTypeName(iM10825d), "animator"))) {
                intent2.putExtra("android-support-navigation:ActivityNavigator:popEnterAnim", iM10824c);
                intent2.putExtra("android-support-navigation:ActivityNavigator:popExitAnim", iM10825d);
            } else {
                resources.getResourceName(iM10824c);
                resources.getResourceName(iM10825d);
                destination.toString();
            }
        }
        this.context.startActivity(intent2);
        if (navOptions == null || this.hostActivity == null) {
            return null;
        }
        int iM10822a = navOptions.m10822a();
        int iM10823b = navOptions.m10823b();
        if ((iM10822a > 0 && Intrinsics.areEqual(resources.getResourceTypeName(iM10822a), "animator")) || (iM10823b > 0 && Intrinsics.areEqual(resources.getResourceTypeName(iM10823b), "animator"))) {
            resources.getResourceName(iM10822a);
            resources.getResourceName(iM10823b);
            destination.toString();
            return null;
        }
        if (iM10822a < 0 && iM10823b < 0) {
            return null;
        }
        this.hostActivity.overridePendingTransition(RangesKt.coerceAtLeast(iM10822a, 0), RangesKt.coerceAtLeast(iM10823b, 0));
        return null;
    }
}
