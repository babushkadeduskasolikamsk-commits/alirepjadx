package com.alibaba.global.locale.language.model;

import java.io.Serializable;

/* loaded from: classes4.dex */
public class Language implements Serializable {
    private String code;
    private String name;

    /* renamed from: EN */
    public static final Language f15954EN = new Language("en");

    /* renamed from: ES */
    public static final Language f15955ES = new Language("es");

    /* renamed from: RU */
    public static final Language f15965RU = new Language("ru");

    /* renamed from: TR */
    public static final Language f15967TR = new Language("tr");

    /* renamed from: PT */
    public static final Language f15964PT = new Language("pt");

    /* renamed from: IT */
    public static final Language f15959IT = new Language("it");

    /* renamed from: FR */
    public static final Language f15956FR = new Language("fr");

    /* renamed from: DE */
    public static final Language f15953DE = new Language("de");

    /* renamed from: NL */
    public static final Language f15963NL = new Language("nl");

    /* renamed from: TH */
    public static final Language f15966TH = new Language("th");

    /* renamed from: JA */
    public static final Language f15961JA = new Language("ja");

    /* renamed from: VI */
    public static final Language f15968VI = new Language("vi");

    /* renamed from: KO */
    public static final Language f15962KO = new Language("ko");

    /* renamed from: IN */
    public static final Language f15958IN = new Language("in");

    /* renamed from: AR */
    public static final Language f15952AR = new Language("ar");

    /* renamed from: IW */
    public static final Language f15960IW = new Language("iw");

    /* renamed from: ZH */
    public static final Language f15969ZH = new Language("zh");
    public static final Language ZH_TW = new Language("zh-TW");

    /* renamed from: HI */
    public static final Language f15957HI = new Language("hi");

    public Language(String str) {
        this.code = str;
    }

    public String getCode() {
        return this.code;
    }

    public String getName() {
        return this.name;
    }

    public void setCode(String str) {
        this.code = str;
    }

    public void setName(String str) {
        this.name = str;
    }
}
