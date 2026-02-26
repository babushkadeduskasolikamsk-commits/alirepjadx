package com.aliexpress.aer.debug.mixerAbTests;

import com.aliexpress.aer.debug.mixerAbTests.MixerAbTest;
import com.taobao.accs.AccsClientConfig;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;

/* renamed from: com.aliexpress.aer.debug.mixerAbTests.g0 */
/* loaded from: classes4.dex */
public final class C5338g0 {

    /* renamed from: a */
    public static final C5338g0 f18428a;

    /* renamed from: b */
    public static final Set f18429b;

    /* renamed from: c */
    public static final MixerAbTest f18430c;

    /* renamed from: d */
    public static final MixerAbTest f18431d;

    /* renamed from: e */
    public static final MixerAbTest f18432e;

    /* renamed from: f */
    public static final MixerAbTest f18433f;

    /* renamed from: g */
    public static final MixerAbTest f18434g;

    /* renamed from: h */
    public static final MixerAbTest f18435h;

    static {
        C5338g0 c5338g0 = new C5338g0();
        f18428a = c5338g0;
        f18429b = new LinkedHashSet();
        f18430c = c5338g0.m21724a(new MixerAbTest.C5319a("cartSpendAndSaveWeb").m21661d("АБ тест включает акцию \"Больше = дешевле\" на корзине").m21662e(MapsKt.mapOf(TuplesKt.m57998to(3, AccsClientConfig.DEFAULT_CONFIGTAG), TuplesKt.m57998to(1, "control"), TuplesKt.m57998to(2, "spendAndSaveOn"))).m21660c(2).m21659b(true));
        f18431d = c5338g0.m21724a(new MixerAbTest.C5319a("redesignReviewMediaGallery").m21661d("Новая галерея для отзывов").m21663f("control (отключена)", "test (включена)", "testt").m21660c(2).m21659b(true));
        f18432e = c5338g0.m21724a(new MixerAbTest.C5319a("redesignReviewsAtPDP").m21661d("АБ-тест для редизайна отзывов на PDP").m21662e(MapsKt.mapOf(TuplesKt.m57998to(1, "выкл"), TuplesKt.m57998to(2, "вкл"))).m21660c(1));
        f18433f = c5338g0.m21724a(new MixerAbTest.C5319a("searchMobileGrouping").m21663f("control", "searchMobileGrouping1"));
        f18434g = c5338g0.m21724a(new MixerAbTest.C5319a("reviewPostingFormMobile").m21661d("Новая форма постинга отзывов").m21662e(MapsKt.mapOf(TuplesKt.m57998to(1, "Старая форма"), TuplesKt.m57998to(2, "Новая, вариант"), TuplesKt.m57998to(3, "Новая, вариант"), TuplesKt.m57998to(4, "Новая, вариант"))).m21660c(1));
        f18435h = c5338g0.m21724a(new MixerAbTest.C5319a("libverifyPhoneEntryFlow").m21661d("Тест включает использование libverify для авторизации пользователя").m21662e(MapsKt.mapOf(TuplesKt.m57998to(1, "Обычный флоу"), TuplesKt.m57998to(2, "Libverify + Resend libverify"), TuplesKt.m57998to(3, "Libverify + Resend sms/call"), TuplesKt.m57998to(4, "Контрольная группа"))).m21660c(1));
    }

    /* renamed from: a */
    public final MixerAbTest m21724a(MixerAbTest.C5319a c5319a) {
        MixerAbTest mixerAbTestM21658a = c5319a.m21658a();
        mixerAbTestM21658a.setPredefined(true);
        f18429b.add(mixerAbTestM21658a);
        return mixerAbTestM21658a;
    }

    /* renamed from: b */
    public final Set m21725b() {
        return f18429b;
    }
}
