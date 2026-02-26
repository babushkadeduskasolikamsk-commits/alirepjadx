package com.aliexpress.app.navigation;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC0472t;
import com.aliexpress.aer.core.localization.LocaleActivity;
import com.aliexpress.aer.core.navigation.AbstractC5127b;
import com.aliexpress.aer.core.navigation.AbstractC5128c;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import pd0.InterfaceC20163l;
import sg.AbstractC21542i;
import sg.InterfaceC21538e;

@Metadata(m57990d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u00012\u00020\u0002B\u0011\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\f\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0014¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\tH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0014\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u0018\u0010#\u001a\u0004\u0018\u00010 8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b!\u0010\"R\u001a\u0010)\u001a\u00020$8\u0016X\u0096D¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m57991d2 = {"Lcom/aliexpress/app/navigation/NavigationLocaleActivity;", "Lcom/aliexpress/aer/core/localization/LocaleActivity;", "Lcom/aliexpress/aer/core/navigation/presenter/j;", "", "contentLayoutId", "<init>", "(I)V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "onPostCreate", "Landroid/content/Intent;", "intent", "onNewIntent", "(Landroid/content/Intent;)V", "s2", "o2", "()V", "p2", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "F", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/e;", "G", "r2", "()Lsg/e;", "navigator", "Lpd0/l;", "H", "Lpd0/l;", "forwardListener", "", "I", "Z", "q2", "()Z", "handleOriginalIntentInActivity", "-no-jdk"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNavigationLocaleActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationLocaleActivity.kt\ncom/aliexpress/app/navigation/NavigationLocaleActivity\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,74:1\n8#2,6:75\n1#3:81\n*S KotlinDebug\n*F\n+ 1 NavigationLocaleActivity.kt\ncom/aliexpress/app/navigation/NavigationLocaleActivity\n*L\n18#1:75,6\n*E\n"})
/* loaded from: classes.dex */
public class NavigationLocaleActivity extends LocaleActivity implements InterfaceC5175j {

    /* renamed from: F, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: G, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: H, reason: from kotlin metadata */
    public InterfaceC20163l forwardListener;

    /* renamed from: I, reason: from kotlin metadata */
    public final boolean handleOriginalIntentInActivity;

    /* renamed from: com.aliexpress.app.navigation.NavigationLocaleActivity$a */
    /* loaded from: classes4.dex */
    public static final class C7795a extends AbstractC0472t {
        public C7795a() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            NavigationLocaleActivity.this.mo20627C0().mo20995d();
        }
    }

    /* renamed from: com.aliexpress.app.navigation.NavigationLocaleActivity$b */
    /* loaded from: classes4.dex */
    public static final class C7796b implements InterfaceC20163l {
        public C7796b() {
        }

        @Override // pd0.InterfaceC20163l
        /* renamed from: a */
        public void mo21091a(Intent intent) {
            Intrinsics.checkNotNullParameter(intent, "intent");
            NavigationLocaleActivity.this.finish();
        }

        @Override // pd0.InterfaceC20163l
        /* renamed from: b */
        public void mo21092b(Intent intent) {
            InterfaceC20163l.a.m64616b(this, intent);
        }
    }

    /* renamed from: com.aliexpress.app.navigation.NavigationLocaleActivity$c */
    /* loaded from: classes4.dex */
    public static final class C7797c implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f23924a;

        /* renamed from: b */
        public final /* synthetic */ int f23925b;

        /* renamed from: c */
        public final /* synthetic */ FragmentActivity f23926c;

        public C7797c(FragmentActivity fragmentActivity, int i11, FragmentActivity fragmentActivity2) {
            this.f23924a = fragmentActivity;
            this.f23925b = i11;
            this.f23926c = fragmentActivity2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20979e(InterfaceC5141d.f17912a, this.f23924a, this.f23926c.m9661l1(), this.f23925b);
        }
    }

    public NavigationLocaleActivity() {
        this(0, 1, null);
    }

    /* renamed from: t2 */
    public static final InterfaceC5141d m29366t2(NavigationLocaleActivity navigationLocaleActivity) {
        return navigationLocaleActivity.mo20627C0();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* renamed from: o2 */
    public void m29367o2() {
        mo1132N0().m1172i(this, new C7795a());
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        m29367o2();
        m29368p2();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onNewIntent(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        super.onNewIntent(intent);
        mo29305s2(intent);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle savedInstanceState) {
        super.onPostCreate(savedInstanceState);
        if (savedInstanceState == null) {
            if (getHandleOriginalIntentInActivity()) {
                Intent intent = getIntent();
                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                mo29305s2(intent);
            }
            InterfaceC20163l interfaceC20163l = this.forwardListener;
            if (interfaceC20163l != null) {
                mo29114f0(interfaceC20163l);
                this.forwardListener = null;
            }
        }
    }

    /* renamed from: p2 */
    public final void m29368p2() {
        if (Intrinsics.areEqual(getClass(), NavigationLocaleActivity.class)) {
            C7796b c7796b = new C7796b();
            mo29106S(c7796b);
            this.forwardListener = c7796b;
        }
    }

    /* renamed from: q2, reason: from getter */
    public boolean getHandleOriginalIntentInActivity() {
        return this.handleOriginalIntentInActivity;
    }

    /* renamed from: r2 */
    public final InterfaceC21538e m29369r2() {
        return (InterfaceC21538e) this.navigator.getValue();
    }

    /* renamed from: s2 */
    public void mo29305s2(Intent intent) {
        Intrinsics.checkNotNullParameter(intent, "intent");
        AbstractC7804g.m29388a(m29369r2(), intent);
    }

    public /* synthetic */ NavigationLocaleActivity(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? AbstractC5128c.f17902b : i11);
    }

    public NavigationLocaleActivity(int i11) {
        super(i11);
        this.presenter = LazyKt.lazy(new C7797c(this, AbstractC5127b.f17900b, this));
        this.navigator = AbstractC21542i.m69149b(new Function0() { // from class: com.aliexpress.app.navigation.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationLocaleActivity.m29366t2(this.f23941a);
            }
        });
        this.handleOriginalIntentInActivity = true;
    }
}
