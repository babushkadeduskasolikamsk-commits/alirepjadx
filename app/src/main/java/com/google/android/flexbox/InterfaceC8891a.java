package com.google.android.flexbox;

import android.view.View;
import java.util.List;

/* renamed from: com.google.android.flexbox.a */
/* loaded from: classes4.dex */
public interface InterfaceC8891a {
    /* renamed from: c */
    void mo33645c(View view, int i11, int i12, C8892b c8892b);

    /* renamed from: d */
    int mo33646d(int i11, int i12, int i13);

    /* renamed from: e */
    View mo33647e(int i11);

    /* renamed from: g */
    int mo33649g(int i11, int i12, int i13);

    int getAlignContent();

    int getAlignItems();

    int getFlexDirection();

    int getFlexItemCount();

    List getFlexLinesInternal();

    int getFlexWrap();

    int getLargestMainSize();

    int getPaddingBottom();

    int getPaddingEnd();

    int getPaddingLeft();

    int getPaddingRight();

    int getPaddingStart();

    int getPaddingTop();

    int getSumOfCrossSize();

    /* renamed from: i */
    int mo33651i(View view);

    /* renamed from: j */
    void mo33652j(C8892b c8892b);

    /* renamed from: k */
    View mo33653k(int i11);

    /* renamed from: l */
    void mo33654l(int i11, View view);

    /* renamed from: m */
    int mo33655m(View view, int i11, int i12);

    /* renamed from: n */
    boolean mo33656n();

    void setFlexLines(List list);
}
