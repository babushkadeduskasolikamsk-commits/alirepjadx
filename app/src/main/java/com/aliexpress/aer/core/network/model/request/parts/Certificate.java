package com.aliexpress.aer.core.network.model.request.parts;

import androidx.annotation.RawRes;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;

@Metadata(m57990d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u0010\u0010\u000f\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0013"}, m57991d2 = {"Lcom/aliexpress/aer/core/network/model/request/parts/Certificate;", "", "id", "", "constructor-impl", "(I)I", "getId", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "core-network_release"}, m57992k = 1, m57993mv = {2, 1, 0}, m57995xi = 48)
@JvmInline
/* loaded from: classes4.dex */
public final class Certificate {
    private final int id;

    private /* synthetic */ Certificate(@RawRes int i11) {
        this.id = i11;
    }

    /* renamed from: box-impl, reason: not valid java name */
    public static final /* synthetic */ Certificate m74266boximpl(int i11) {
        return new Certificate(i11);
    }

    /* renamed from: constructor-impl, reason: not valid java name */
    public static int m74267constructorimpl(@RawRes int i11) {
        return i11;
    }

    /* renamed from: equals-impl, reason: not valid java name */
    public static boolean m74268equalsimpl(int i11, Object obj) {
        return (obj instanceof Certificate) && i11 == ((Certificate) obj).m74272unboximpl();
    }

    /* renamed from: equals-impl0, reason: not valid java name */
    public static final boolean m74269equalsimpl0(int i11, int i12) {
        return i11 == i12;
    }

    /* renamed from: hashCode-impl, reason: not valid java name */
    public static int m74270hashCodeimpl(int i11) {
        return i11;
    }

    /* renamed from: toString-impl, reason: not valid java name */
    public static String m74271toStringimpl(int i11) {
        return "Certificate(id=" + i11 + ")";
    }

    public boolean equals(Object obj) {
        return m74268equalsimpl(this.id, obj);
    }

    public final int getId() {
        return this.id;
    }

    public int hashCode() {
        return m74270hashCodeimpl(this.id);
    }

    public String toString() {
        return m74271toStringimpl(this.id);
    }

    /* renamed from: unbox-impl, reason: not valid java name */
    public final /* synthetic */ int m74272unboximpl() {
        return this.id;
    }
}
