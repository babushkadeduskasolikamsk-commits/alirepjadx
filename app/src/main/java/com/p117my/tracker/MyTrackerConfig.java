package com.p117my.tracker;

import android.content.pm.PackageInfo;
import com.p117my.tracker.config.AntiFraudConfig;
import com.p117my.tracker.obfuscated.C12732w0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.List;
import okhttp3.C19769x;

/* loaded from: classes.dex */
public final class MyTrackerConfig {
    private final C12732w0 trackerConfig;

    /* loaded from: classes5.dex */
    public interface InstalledPackagesProvider {
        List<PackageInfo> getInstalledPackages();
    }

    /* loaded from: classes5.dex */
    public interface OkHttpClientProvider {
        C19769x getOkHttpClient();
    }

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes5.dex */
    public @interface Region {

        /* renamed from: EU */
        public static final int f37841EU = 1;

        /* renamed from: RU */
        public static final int f37842RU = 0;
    }

    private MyTrackerConfig(C12732w0 c12732w0) {
        this.trackerConfig = c12732w0;
    }

    public static MyTrackerConfig newConfig(C12732w0 c12732w0) {
        return new MyTrackerConfig(c12732w0);
    }

    public AntiFraudConfig getAntiFraudConfig() {
        return this.trackerConfig.m46451a();
    }

    public String getApkPreinstallParams() {
        return this.trackerConfig.m46460b();
    }

    public int getBufferingPeriod() {
        return this.trackerConfig.m46472e();
    }

    public int getForcingPeriod() {
        return this.trackerConfig.m46474f();
    }

    public String getId() {
        return this.trackerConfig.m46476g();
    }

    public int getLaunchTimeout() {
        return this.trackerConfig.m46478i();
    }

    @Deprecated
    public String getVendorAppPackage() {
        return this.trackerConfig.m46482m();
    }

    public boolean isAutotrackingPurchaseEnabled() {
        return this.trackerConfig.m46483n();
    }

    public boolean isTrackingEnvironmentEnabled() {
        return this.trackerConfig.m46484o();
    }

    public boolean isTrackingLaunchEnabled() {
        return this.trackerConfig.m46485p();
    }

    public boolean isTrackingLocationEnabled() {
        return this.trackerConfig.m46486q();
    }

    public boolean isTrackingPreinstallEnabled() {
        return this.trackerConfig.m46487r();
    }

    public boolean isTrackingPreinstallThirdPartyEnabled() {
        return this.trackerConfig.m46488s();
    }

    public void setAntiFraudConfig(AntiFraudConfig antiFraudConfig) {
        this.trackerConfig.m46456a(antiFraudConfig);
    }

    public MyTrackerConfig setApkPreinstallParams(String str) {
        this.trackerConfig.m46458a(str);
        return this;
    }

    public MyTrackerConfig setAutotrackingPurchaseEnabled(boolean z11) {
        this.trackerConfig.m46459a(z11);
        return this;
    }

    public MyTrackerConfig setBufferingPeriod(int i11) {
        this.trackerConfig.m46452a(i11);
        return this;
    }

    @Deprecated
    public MyTrackerConfig setDefaultVendorAppPackage() {
        this.trackerConfig.m46489u();
        return this;
    }

    public MyTrackerConfig setForcingPeriod(int i11) {
        this.trackerConfig.m46461b(i11);
        return this;
    }

    public MyTrackerConfig setInstalledPackagesProvider(InstalledPackagesProvider installedPackagesProvider) {
        this.trackerConfig.m46454a(installedPackagesProvider);
        return this;
    }

    public MyTrackerConfig setLaunchTimeout(int i11) {
        this.trackerConfig.m46465c(i11);
        return this;
    }

    public MyTrackerConfig setOkHttpClientProvider(OkHttpClientProvider okHttpClientProvider) {
        this.trackerConfig.m46455a(okHttpClientProvider);
        return this;
    }

    public MyTrackerConfig setProxyHost(String str) {
        this.trackerConfig.m46466c(str);
        return this;
    }

    public MyTrackerConfig setRegion(int i11) {
        this.trackerConfig.m46469d(i11);
        return this;
    }

    public MyTrackerConfig setTrackingEnvironmentEnabled(boolean z11) {
        this.trackerConfig.m46463b(z11);
        return this;
    }

    public MyTrackerConfig setTrackingLaunchEnabled(boolean z11) {
        this.trackerConfig.m46467c(z11);
        return this;
    }

    public MyTrackerConfig setTrackingLocationEnabled(boolean z11) {
        this.trackerConfig.m46471d(z11);
        return this;
    }

    public MyTrackerConfig setTrackingPreinstallEnabled(boolean z11) {
        this.trackerConfig.m46473e(z11);
        return this;
    }

    public MyTrackerConfig setTrackingPreinstallThirdPartyEnabled(boolean z11) {
        this.trackerConfig.m46475f(z11);
        return this;
    }

    @Deprecated
    public MyTrackerConfig setVendorAppPackage(String str) {
        this.trackerConfig.m46470d(str);
        return this;
    }
}
