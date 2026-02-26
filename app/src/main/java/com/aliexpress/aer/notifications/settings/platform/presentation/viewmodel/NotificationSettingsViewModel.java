package com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel;

import androidx.view.AbstractC2165o0;
import androidx.view.AbstractC2167p0;
import com.aliexpress.aer.notifications.settings.platform.data.model.SettingEvent;
import com.aliexpress.aer.notifications.settings.platform.data.repository.InterfaceC7157a;
import com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.AbstractC18431j;
import kotlinx.coroutines.InterfaceC18448n0;
import kotlinx.coroutines.flow.AbstractC18290b1;
import kotlinx.coroutines.flow.AbstractC18300f;
import kotlinx.coroutines.flow.InterfaceC18294d;
import kotlinx.coroutines.flow.InterfaceC18297e;
import kotlinx.coroutines.flow.InterfaceC18367v0;
import om.InterfaceC19834d;

/* loaded from: classes4.dex */
public final class NotificationSettingsViewModel extends AbstractC2165o0 {

    /* renamed from: d */
    public final InterfaceC7157a f22560d;

    /* renamed from: e */
    public final InterfaceC19834d f22561e;

    /* renamed from: f */
    public final long f22562f;

    /* renamed from: g */
    public final InterfaceC18367v0 f22563g;

    /* renamed from: h */
    public final InterfaceC18367v0 f22564h;

    /* renamed from: i */
    public final Map f22565i;

    /* renamed from: j */
    public List f22566j;

    @Metadata(m57990d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m57991d2 = {"Lkotlinx/coroutines/n0;", "", "<anonymous>", "(Lkotlinx/coroutines/n0;)V"}, m57992k = 3, m57993mv = {2, 1, 0})
    @DebugMetadata(m58028c = "com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$1", m58029f = "NotificationSettingsViewModel.kt", m58030i = {}, m58031l = {28}, m58032m = "invokeSuspend", m58033n = {}, m58034s = {})
    /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$1 */
    public static final class C71771 extends SuspendLambda implements Function2<InterfaceC18448n0, Continuation<? super Unit>, Object> {
        int label;

        /* renamed from: com.aliexpress.aer.notifications.settings.platform.presentation.viewmodel.NotificationSettingsViewModel$1$a */
        public static final class a implements InterfaceC18297e {

            /* renamed from: a */
            public final /* synthetic */ NotificationSettingsViewModel f22567a;

            public a(NotificationSettingsViewModel notificationSettingsViewModel) {
                this.f22567a = notificationSettingsViewModel;
            }

            @Override // kotlinx.coroutines.flow.InterfaceC18297e
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object emit(SettingEvent settingEvent, Continuation continuation) {
                int iM27366c0 = this.f22567a.m27366c0(settingEvent.getSubscriptionCode());
                if (iM27366c0 >= 0) {
                    Object obj = this.f22567a.f22566j.get(iM27366c0);
                    Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle");
                    if (((SettingToggle) obj).getIsChecked() != settingEvent.getIsChecked()) {
                        this.f22567a.m27367d0(settingEvent, iM27366c0);
                    }
                }
                return Unit.INSTANCE;
            }
        }

        public C71771(Continuation<? super C71771> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return NotificationSettingsViewModel.this.new C71771(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object coroutine_suspended = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int i11 = this.label;
            if (i11 == 0) {
                ResultKt.throwOnFailure(obj);
                NotificationSettingsViewModel notificationSettingsViewModel = NotificationSettingsViewModel.this;
                InterfaceC18294d interfaceC18294dM27364a0 = notificationSettingsViewModel.m27364a0(notificationSettingsViewModel.f22564h, NotificationSettingsViewModel.this.f22562f);
                a aVar = new a(NotificationSettingsViewModel.this);
                this.label = 1;
                if (interfaceC18294dM27364a0.mo7947a(aVar, this) == coroutine_suspended) {
                    return coroutine_suspended;
                }
            } else {
                if (i11 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            return Unit.INSTANCE;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC18448n0 interfaceC18448n0, Continuation<? super Unit> continuation) {
            return ((C71771) create(interfaceC18448n0, continuation)).invokeSuspend(Unit.INSTANCE);
        }
    }

    public NotificationSettingsViewModel(InterfaceC7157a repository, InterfaceC19834d analytics, long j11) {
        Intrinsics.checkNotNullParameter(repository, "repository");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        this.f22560d = repository;
        this.f22561e = analytics;
        this.f22562f = j11;
        this.f22563g = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f22564h = AbstractC18290b1.m58764b(0, 0, null, 7, null);
        this.f22565i = new LinkedHashMap();
        this.f22566j = CollectionsKt.emptyList();
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new C71771(null), 3, null);
    }

    /* renamed from: a0 */
    public final InterfaceC18294d m27364a0(InterfaceC18294d interfaceC18294d, long j11) {
        return AbstractC18300f.m58786J(new NotificationSettingsViewModel$debounceByCode$1(interfaceC18294d, this, j11, null));
    }

    /* renamed from: b0 */
    public final InterfaceC18367v0 m27365b0() {
        return this.f22563g;
    }

    /* renamed from: c0 */
    public final int m27366c0(int i11) {
        if (this.f22566j.isEmpty()) {
            return -1;
        }
        int size = this.f22566j.size();
        for (int i12 = 0; i12 < size; i12++) {
            if (this.f22566j.get(i12) instanceof SettingToggle) {
                Object obj = this.f22566j.get(i12);
                Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.aliexpress.aer.notifications.settings.platform.presentation.model.SettingToggle");
                if (((SettingToggle) obj).getSubscriptionCode() == i11) {
                    return i12;
                }
            }
        }
        return -1;
    }

    /* renamed from: d0 */
    public final void m27367d0(SettingEvent settingEvent, int i11) {
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new NotificationSettingsViewModel$handleSettingToggleRequest$1(this, settingEvent, i11, null), 3, null);
    }

    /* renamed from: e0 */
    public final InterfaceC18294d m27368e0() {
        return AbstractC18300f.m58786J(new NotificationSettingsViewModel$initNotificationSettings$1(this, null));
    }

    /* renamed from: f0 */
    public final void m27369f0(boolean z11, String notificationType) {
        Intrinsics.checkNotNullParameter(notificationType, "notificationType");
        this.f22561e.mo64057b(z11, notificationType);
    }

    /* renamed from: g0 */
    public final void m27370g0() {
        this.f22561e.mo64056a();
    }

    /* renamed from: h0 */
    public final void m27371h0(SettingToggle toggle) {
        Intrinsics.checkNotNullParameter(toggle, "toggle");
        AbstractC18431j.m59116d(AbstractC2167p0.m10401a(this), null, null, new NotificationSettingsViewModel$setSettingsToggle$1(this, new SettingEvent(toggle.getSubscriptionCode(), toggle.getIsChecked(), toggle.getNotificationType()), null), 3, null);
    }
}
