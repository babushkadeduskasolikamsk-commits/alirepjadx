package p716wo;

import android.os.SystemClock;
import com.aliexpress.service.eventcenter.EventBean;
import com.aliexpress.service.eventcenter.EventCenter;
import com.aliexpress.service.eventcenter.EventType;
import com.aliexpress.service.eventcenter.InterfaceC8163a;
import com.aliexpress.service.utils.AbstractC8190i;
import gb.AbstractC14807a;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SpreadBuilder;
import org.jetbrains.annotations.Nullable;
import p625tp.AbstractC21915c;

/* renamed from: wo.a */
/* loaded from: classes4.dex */
public final class C22791a implements InterfaceC8163a {

    /* renamed from: h */
    public static final a f67681h = new a(null);

    /* renamed from: i */
    public static final String f67682i = C22791a.class.getSimpleName();

    /* renamed from: a */
    public final Function1 f67683a;

    /* renamed from: b */
    public final Function1 f67684b;

    /* renamed from: c */
    public long f67685c;

    /* renamed from: d */
    public boolean f67686d;

    /* renamed from: e */
    public final AtomicLong f67687e;

    /* renamed from: f */
    public final EventType[] f67688f;

    /* renamed from: g */
    public final EventType[] f67689g;

    /* renamed from: wo.a$a */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public a() {
        }
    }

    public C22791a(Function1 reloadTemplate, Function1 reloadData) {
        Intrinsics.checkNotNullParameter(reloadTemplate, "reloadTemplate");
        Intrinsics.checkNotNullParameter(reloadData, "reloadData");
        this.f67683a = reloadTemplate;
        this.f67684b = reloadData;
        this.f67687e = new AtomicLong(0L);
        EventType[] eventTypeArr = {EventType.build(AbstractC14807a.f43793a, 106), EventType.build(AbstractC14807a.f43793a, 102), EventType.build(AbstractC14807a.f43793a, 100), EventType.build(AbstractC14807a.f43793a, 104), EventType.build("APP_SETTING_CHANGE", 500), EventType.build("APP_SETTING_CHANGE", 400), EventType.build("SettingsEvent", 1002)};
        this.f67688f = eventTypeArr;
        EventType[] eventTypeArr2 = {EventType.build(AbstractC21915c.f65249a, 100), EventType.build("shipToEvent", 100), EventType.build("ShopCartEvent", 100), EventType.build("ShopCartEvent", 101), EventType.build("ShopCartEvent", 105), EventType.build("ShopCartEvent", 106)};
        this.f67689g = eventTypeArr2;
        EventCenter eventCenterM30729a = EventCenter.m30729a();
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        spreadBuilder.addSpread(eventTypeArr);
        spreadBuilder.addSpread(eventTypeArr2);
        eventCenterM30729a.m30735g(this, (EventType[]) spreadBuilder.toArray(new EventType[spreadBuilder.size()]));
    }

    /* renamed from: a */
    public final void m72444a(String str, int i11) {
        EventType eventType;
        if (SystemClock.uptimeMillis() - this.f67685c > 1000) {
            this.f67685c = SystemClock.uptimeMillis();
            int i12 = 0;
            AbstractC8190i.m30863a(f67682i, "Reload cart by event: " + m72445b(str, i11), new Object[0]);
            this.f67687e.incrementAndGet();
            EventType[] eventTypeArr = this.f67688f;
            int length = eventTypeArr.length;
            while (true) {
                if (i12 >= length) {
                    eventType = null;
                    break;
                }
                eventType = eventTypeArr[i12];
                if (Intrinsics.areEqual(eventType.name, str)) {
                    break;
                } else {
                    i12++;
                }
            }
            if (eventType != null) {
                this.f67683a.invoke(Long.valueOf(this.f67687e.get()));
            } else {
                this.f67684b.invoke(Long.valueOf(this.f67687e.get()));
            }
        }
    }

    /* renamed from: b */
    public final String m72445b(String str, int i11) {
        return (Intrinsics.areEqual(str, AbstractC14807a.f43793a) && i11 == 106) ? "ACCOUNT_ID_COOKIE_SET" : (Intrinsics.areEqual(str, AbstractC14807a.f43793a) && i11 == 102) ? "ACCOUNT_ID_LOGOUT" : (Intrinsics.areEqual(str, AbstractC14807a.f43793a) && i11 == 100) ? "ACCOUNT_ID_LOGIN_SUCCESS" : (Intrinsics.areEqual(str, AbstractC14807a.f43793a) && i11 == 104) ? "ACCOUNT_ID_PROFILE_UPDATE" : (Intrinsics.areEqual(str, AbstractC21915c.f65249a) && i11 == 100) ? "SHIPPING_METHOD_UPDATE_CART_SHIPPING_EVENT_ID" : (Intrinsics.areEqual(str, "shipToEvent") && i11 == 100) ? "ID_SHIP_TO_CHANGED" : (Intrinsics.areEqual(str, "APP_SETTING_CHANGE") && i11 == 500) ? "APP_CURRENCY_CHANGE" : (Intrinsics.areEqual(str, "APP_SETTING_CHANGE") && i11 == 400) ? "APP_LANGUAGE_CHANGE" : (Intrinsics.areEqual(str, "ShopCartEvent") && i11 == 100) ? "SHOP_CART_REFRESH_CART_AFTER_ORDER_EVENT_ID" : (Intrinsics.areEqual(str, "ShopCartEvent") && i11 == 101) ? "SHOP_CART_REFRESH_CART_AFTER_ADD_CART_EVENT_ID" : (Intrinsics.areEqual(str, "ShopCartEvent") && i11 == 105) ? "MINI_CART_SEND_CART_IDS_TO_HOME_CART" : (Intrinsics.areEqual(str, "ShopCartEvent") && i11 == 106) ? "MINI_CART_SEND_CART_IDS_TO_ACTIVITY_CART" : String.valueOf(i11);
    }

    @Override // com.aliexpress.service.eventcenter.InterfaceC8163a
    public void onEventHandler(@Nullable EventBean eventBean) {
        if (eventBean == null) {
            return;
        }
        int eventId = eventBean.getEventId();
        String eventName = eventBean.getEventName();
        String str = f67682i;
        Intrinsics.checkNotNull(eventName);
        AbstractC8190i.m30863a(str, "Event in shopcart: " + m72445b(eventName, eventId), new Object[0]);
        if (Intrinsics.areEqual(eventName, AbstractC14807a.f43793a) && eventId == 102) {
            this.f67686d = true;
            return;
        }
        if (!Intrinsics.areEqual(eventName, AbstractC14807a.f43793a) || eventId != 106) {
            m72444a(eventName, eventId);
        } else if (this.f67686d) {
            this.f67686d = false;
            m72444a(eventName, eventId);
        }
    }
}
