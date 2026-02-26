package com.aliexpress.aer.core.navigation;

import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.view.AbstractC0472t;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5141d;
import com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j;
import com.aliexpress.aer.core.navigation.presenter.PresenterExtensionsKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import ru.aliexpress.buyer.core.activity.CoreActivity;
import sg.AbstractC21542i;

@Metadata(m57990d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0016\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB\u0011\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00072\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000e\u0010\tR\u001b\u0010\u0014\u001a\u00020\u000f8VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001b\u0010\u0019\u001a\u00020\u00158DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0011\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m57991d2 = {"Lcom/aliexpress/aer/core/navigation/NavigationActivity;", "Lru/aliexpress/buyer/core/activity/CoreActivity;", "Lcom/aliexpress/aer/core/navigation/presenter/j;", "", "contentLayoutId", "<init>", "(I)V", "", "i2", "()V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "j2", "Lcom/aliexpress/aer/core/navigation/presenter/d;", "D", "Lkotlin/Lazy;", "C0", "()Lcom/aliexpress/aer/core/navigation/presenter/d;", "presenter", "Lsg/e;", "E", "getNavigator", "()Lsg/e;", "navigator", "F", "a", "core-navigation_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@SourceDebugExtension({"SMAP\nNavigationActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NavigationActivity.kt\ncom/aliexpress/aer/core/navigation/NavigationActivity\n+ 2 PresenterDelegates.kt\ncom/aliexpress/aer/core/navigation/presenter/PresenterDelegatesKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,42:1\n8#2,6:43\n1#3:49\n*S KotlinDebug\n*F\n+ 1 NavigationActivity.kt\ncom/aliexpress/aer/core/navigation/NavigationActivity\n*L\n15#1:43,6\n*E\n"})
/* loaded from: classes.dex */
public class NavigationActivity extends CoreActivity implements InterfaceC5175j {

    /* renamed from: D, reason: from kotlin metadata */
    public final Lazy presenter;

    /* renamed from: E, reason: from kotlin metadata */
    public final Lazy navigator;

    /* renamed from: com.aliexpress.aer.core.navigation.NavigationActivity$b */
    /* loaded from: classes4.dex */
    public static final class C5123b extends AbstractC0472t {
        public C5123b() {
            super(true);
        }

        @Override // androidx.view.AbstractC0472t
        /* renamed from: d */
        public void mo1265d() {
            NavigationActivity.this.mo20627C0().mo20995d();
        }
    }

    /* renamed from: com.aliexpress.aer.core.navigation.NavigationActivity$c */
    /* loaded from: classes4.dex */
    public static final class C5124c implements Function0 {

        /* renamed from: a */
        public final /* synthetic */ FragmentActivity f17889a;

        /* renamed from: b */
        public final /* synthetic */ int f17890b;

        /* renamed from: c */
        public final /* synthetic */ FragmentActivity f17891c;

        public C5124c(FragmentActivity fragmentActivity, int i11, FragmentActivity fragmentActivity2) {
            this.f17889a = fragmentActivity;
            this.f17890b = i11;
            this.f17891c = fragmentActivity2;
        }

        @Override // kotlin.jvm.functions.Function0
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final InterfaceC5141d invoke() {
            return PresenterExtensionsKt.m20979e(InterfaceC5141d.f17912a, this.f17889a, this.f17891c.m9661l1(), this.f17890b);
        }
    }

    public NavigationActivity() {
        this(0, 1, null);
    }

    /* renamed from: i2 */
    private final void m20964i2() {
        mo1132N0().m1172i(this, new C5123b());
    }

    /* renamed from: k2 */
    public static final InterfaceC5141d m20965k2(NavigationActivity navigationActivity) {
        return navigationActivity.mo20627C0();
    }

    @Override // com.aliexpress.aer.core.navigation.presenter.InterfaceC5175j
    /* renamed from: C0 */
    public InterfaceC5141d mo20627C0() {
        return (InterfaceC5141d) this.presenter.getValue();
    }

    /* renamed from: j2 */
    public final void m20966j2() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        Integer numValueOf = Integer.valueOf(extras.getInt("theme", 0));
        if (numValueOf.intValue() == 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            setTheme(numValueOf.intValue());
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        m20966j2();
        super.onCreate(savedInstanceState);
        m20964i2();
    }

    public /* synthetic */ NavigationActivity(int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this((i12 & 1) != 0 ? AbstractC5128c.f17902b : i11);
    }

    public NavigationActivity(int i11) {
        super(i11);
        this.presenter = LazyKt.lazy(new C5124c(this, AbstractC5127b.f17900b, this));
        this.navigator = AbstractC21542i.m69149b(new Function0() { // from class: com.aliexpress.aer.core.navigation.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return NavigationActivity.m20965k2(this.f17898a);
            }
        });
    }
}
