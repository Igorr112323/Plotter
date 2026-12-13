package com.example.xie.workbench.localization;

import android.content.res.AssetManager;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.IntIterator;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.p010io.CloseableKt;
import kotlin.p010io.TextStreamsKt;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;
import kotlin.text.Charsets;
import kotlin.text.MatchGroup;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.RegexOption;
import kotlin.text.StringsKt;
import kotlin.text.jdk8.RegexExtensionsJDK8Kt;
import org.json.JSONObject;

/* JADX INFO: compiled from: UiCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0013\u001a\u00020\bJ\u0016\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bJ \u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010#\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001d0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/localization/UiCatalog;", "", "assets", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "tables", "", "Lcom/example/xie/workbench/localization/UiLanguage;", "", "", "aliases", "getAliases", "()Ljava/util/Map;", "aliases$delegate", "Lkotlin/Lazy;", "json", "file", "table", "language", "slot", "Lkotlin/text/Regex;", "rules", "", "Lcom/example/xie/workbench/localization/UiCatalog$Rule;", "getRules", "()Ljava/util/List;", "rules$delegate", "scopes", "", "androidScopes", "displaySlots", "", "translate", "source", "depth", "Rule", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
public final class UiCatalog {
    public static final int $stable = 8;

    /* JADX INFO: renamed from: aliases$delegate, reason: from kotlin metadata */
    private final Lazy aliases;
    private final Set<String> androidScopes;
    private final AssetManager assets;
    private final Map<String, Set<Integer>> displaySlots;

    /* JADX INFO: renamed from: rules$delegate, reason: from kotlin metadata */
    private final Lazy rules;
    private final Set<String> scopes;
    private final Regex slot;
    private final Map<UiLanguage, Map<String, String>> tables;

    /* JADX INFO: compiled from: UiCatalog.kt */
    @Metadata(m445k = 3, m446mv = {2, 2, 0}, m448xi = 48)
    public static final /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[UiLanguage.values().length];
            try {
                iArr[UiLanguage.TraditionalChinese.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[UiLanguage.Japanese.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[UiLanguage.German.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[UiLanguage.Russian.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[UiLanguage.Italian.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    public UiCatalog(AssetManager assets) {
        Intrinsics.checkNotNullParameter(assets, "assets");
        this.assets = assets;
        this.tables = new LinkedHashMap();
        this.aliases = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UiCatalog.aliases_delegate$lambda$1(this.f$0);
            }
        });
        this.slot = new Regex("(?<!\\{)\\{(\\d+)(?:,-?\\d+)?(?::[^{}]+)?\\}(?!\\})");
        this.rules = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UiCatalog.rules_delegate$lambda$9(this.f$0);
            }
        });
        this.scopes = SetsKt.setOf((Object[]) new String[]{"字体（{0}）", "字号（{0}）", "排版（{0}）", "缩进（{0}）", "字间隔（{0}）", "行间隔（{0}）", "生成命令（{0}）", "当前方向：{0}", "导入{0}内容", "删除{0}模板", "覆盖{0}模板", "请先在“{0}”页面选择文件。", "当前方案还有未保存的字形修改。{0}后这些修改会丢失，是否继续？", "{0}会放弃当前字体中尚未保存的修改，是否继续？"});
        this.androidScopes = SetsKt.setOf((Object[]) new String[]{"随机{0}最大值（%）", "随机{0}最小值（%）", "{0}连笔频率", "向{0}移动", "{0}真实笔画预览，第{1}页，{2}笔。{3}", "{0}示意预览，第 {1} 页。{2}"});
        this.displaySlots = MapsKt.mapOf(TuplesKt.m451to("关闭{0}", SetsKt.setOf(0)), TuplesKt.m451to("{0}页面参数", SetsKt.setOf(0)), TuplesKt.m451to("{0}创作", SetsKt.setOf(0)), TuplesKt.m451to("{0}连笔", SetsKt.setOf(0)), TuplesKt.m451to("{0}列表", SetsKt.setOf(0)), TuplesKt.m451to("{0} {1} 字", SetsKt.setOf(0)), TuplesKt.m451to("没有{0} 字根", SetsKt.setOf(0)), TuplesKt.m451to("个人 · {0}{1}", SetsKt.setOf(1)), TuplesKt.m451to("{0} · 当前 {1} 笔{2}", SetsKt.setOf(2)), TuplesKt.m451to("{0} · {1} 字{2}", SetsKt.setOf(0)), TuplesKt.m451to("机器坐标：{0}\n工作坐标：{1}", SetsKt.setOf((Object[]) new Integer[]{0, 1})), TuplesKt.m451to("来源：{0}", SetsKt.setOf(0)), TuplesKt.m451to("已停稳，请换{0}笔。", SetsKt.setOf(0)), TuplesKt.m451to("请先装{0}笔。换色时自动停稳。", SetsKt.setOf(0)), TuplesKt.m451to("先装{0}笔。换色时自动停稳，换笔后继续。", SetsKt.setOf(0)), TuplesKt.m451to("笔的起点：{0}，X正方向：{1}，Y正方向：{2}", SetsKt.setOf((Object[]) new Integer[]{0, 1, 2})), TuplesKt.m451to("笔起点：{0} · X+向{1} · Y+向{2}", SetsKt.setOf((Object[]) new Integer[]{0, 1, 2})), TuplesKt.m451to("优先级：{0}", SetsKt.setOf(0)), TuplesKt.m451to("字体大小：{0}", SetsKt.setOf(0)), TuplesKt.m451to("请输入有效数字：{0}", SetsKt.setOf(0)), TuplesKt.m451to("{0} 需要整数", SetsKt.setOf(0)), TuplesKt.m451to("{0} 范围 {1}–{2}", SetsKt.setOf(0)), TuplesKt.m451to("请填写{0}", SetsKt.setOf(0)), TuplesKt.m451to("暂无{0}任务", SetsKt.setOf(0)), TuplesKt.m451to("{0} · 演示进度 {1}%", SetsKt.setOf(0)), TuplesKt.m451to("{0}回到纸张起点（{1}）", SetsKt.setOf((Object[]) new Integer[]{0, 1})), TuplesKt.m451to("{0}第{1}页{2}边界预览", SetsKt.setOf((Object[]) new Integer[]{0, 2})), TuplesKt.m451to("向{0}点动 {1} mm", SetsKt.setOf(0)), TuplesKt.m451to("模拟向{0}移动 {1} mm", SetsKt.setOf(0)), TuplesKt.m451to("{0} · 第 {1} 页", SetsKt.setOf(0)), TuplesKt.m451to("{0}固定内容试写", SetsKt.setOf(0)), TuplesKt.m451to("演示任务{0}", SetsKt.setOf(0)), TuplesKt.m451to("第{0}页：{1}", SetsKt.setOf(1)), TuplesKt.m451to("已自动保存 {0} 字{1}", SetsKt.setOf(1)), TuplesKt.m451to("已导入 {0} 字{1}", SetsKt.setOf(1)), TuplesKt.m451to("{0}字含结构模板，需复核{1}", SetsKt.setOf(1)), TuplesKt.m451to("笔划部件 · {0}", SetsKt.setOf(0)), TuplesKt.m451to("本机已保存，发布失败：{0}", SetsKt.setOf(0)), TuplesKt.m451to("模板保存失败：{0}", SetsKt.setOf(0)), TuplesKt.m451to("无法打开打印：{0}", SetsKt.setOf(0)), TuplesKt.m451to("正在停稳，准备更换{0}笔…", SetsKt.setOf(0)), TuplesKt.m451to("已停稳，请换{0}笔后继续", SetsKt.setOf(0)), TuplesKt.m451to("停止后抬笔{0}", SetsKt.setOf(0)), TuplesKt.m451to("警报未解除：{0}", SetsKt.setOf(0)), TuplesKt.m451to("设备{0}，暂不能解除警报", SetsKt.setOf(0)), TuplesKt.m451to("抬笔{0} · 点动{1} · 落笔{2} · 短线{3}", SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 3})), TuplesKt.m451to("自动续费首期 ¥{0}\n后续每{1} ¥{2}", SetsKt.setOf(1)));
    }

    static final Map aliases_delegate$lambda$1(UiCatalog uiCatalog) {
        Object objM8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(uiCatalog.json("aliases.json"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        Map mapEmptyMap = MapsKt.emptyMap();
        if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
            objM8696constructorimpl = mapEmptyMap;
        }
        return (Map) objM8696constructorimpl;
    }

    private final Map<String, String> getAliases() {
        return (Map) this.aliases.getValue();
    }

    private final Map<String, String> json(String file) throws IOException {
        InputStream inputStreamOpen = this.assets.open("localization/" + file);
        Intrinsics.checkNotNullExpressionValue(inputStreamOpen, "open(...)");
        Reader inputStreamReader = new InputStreamReader(inputStreamOpen, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String text = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JSONObject jSONObject = new JSONObject(text);
            Iterator<String> itKeys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
            Sequence<String> sequenceAsSequence = SequencesKt.asSequence(itKeys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : sequenceAsSequence) {
                Pair pairM451to = TuplesKt.m451to(str, jSONObject.getString(str));
                linkedHashMap.put(pairM451to.getFirst(), pairM451to.getSecond());
            }
            return linkedHashMap;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                CloseableKt.closeFinally(bufferedReader, th);
                throw th2;
            }
        }
    }

    public final synchronized Map<String, String> table(UiLanguage language) {
        Map<String, String> mapPlus;
        Object objM8696constructorimpl;
        Intrinsics.checkNotNullParameter(language, "language");
        Map<UiLanguage, Map<String, String>> map = this.tables;
        mapPlus = map.get(language);
        if (mapPlus == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                UiCatalog uiCatalog = this;
                objM8696constructorimpl = Result.m8696constructorimpl(json("android-" + language.getCode() + ".json"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                objM8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            Map mapEmptyMap = MapsKt.emptyMap();
            if (Result.m8702isFailureimpl(objM8696constructorimpl)) {
                objM8696constructorimpl = mapEmptyMap;
            }
            mapPlus = MapsKt.plus((Map) objM8696constructorimpl, json(language.getCode() + ".json"));
            map.put(language, mapPlus);
        }
        return mapPlus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: compiled from: UiCatalog.kt */
    @Metadata(m443d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0082\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0004\b\t\u0010\nJ\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u0007HÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f¨\u0006\u001c"}, m444d2 = {"Lcom/example/xie/workbench/localization/UiCatalog$Rule;", "", "source", "", "regex", "Lkotlin/text/Regex;", "slots", "", "prefix", "<init>", "(Ljava/lang/String;Lkotlin/text/Regex;ILjava/lang/String;)V", "getSource", "()Ljava/lang/String;", "getRegex", "()Lkotlin/text/Regex;", "getSlots", "()I", "getPrefix", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
    static final /* data */ class Rule {
        private final String prefix;
        private final Regex regex;
        private final int slots;
        private final String source;

        public static /* synthetic */ Rule copy$default(Rule rule, String str, Regex regex, int i, String str2, int i2, Object obj) {
            if ((i2 & 1) != 0) {
                str = rule.source;
            }
            if ((i2 & 2) != 0) {
                regex = rule.regex;
            }
            if ((i2 & 4) != 0) {
                i = rule.slots;
            }
            if ((i2 & 8) != 0) {
                str2 = rule.prefix;
            }
            return rule.copy(str, regex, i, str2);
        }

        /* JADX INFO: renamed from: component1, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* JADX INFO: renamed from: component2, reason: from getter */
        public final Regex getRegex() {
            return this.regex;
        }

        /* JADX INFO: renamed from: component3, reason: from getter */
        public final int getSlots() {
            return this.slots;
        }

        /* JADX INFO: renamed from: component4, reason: from getter */
        public final String getPrefix() {
            return this.prefix;
        }

        public final Rule copy(String source, Regex regex, int slots, String prefix) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(regex, "regex");
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            return new Rule(source, regex, slots, prefix);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Rule)) {
                return false;
            }
            Rule rule = (Rule) other;
            return Intrinsics.areEqual(this.source, rule.source) && Intrinsics.areEqual(this.regex, rule.regex) && this.slots == rule.slots && Intrinsics.areEqual(this.prefix, rule.prefix);
        }

        public int hashCode() {
            return (((((this.source.hashCode() * 31) + this.regex.hashCode()) * 31) + Integer.hashCode(this.slots)) * 31) + this.prefix.hashCode();
        }

        public String toString() {
            return "Rule(source=" + this.source + ", regex=" + this.regex + ", slots=" + this.slots + ", prefix=" + this.prefix + ")";
        }

        public Rule(String source, Regex regex, int i, String prefix) {
            Intrinsics.checkNotNullParameter(source, "source");
            Intrinsics.checkNotNullParameter(regex, "regex");
            Intrinsics.checkNotNullParameter(prefix, "prefix");
            this.source = source;
            this.regex = regex;
            this.slots = i;
            this.prefix = prefix;
        }

        public final String getPrefix() {
            return this.prefix;
        }

        public final Regex getRegex() {
            return this.regex;
        }

        public final int getSlots() {
            return this.slots;
        }

        public final String getSource() {
            return this.source;
        }
    }

    private final List<Rule> getRules() {
        return (List) this.rules.getValue();
    }

    static final List rules_delegate$lambda$9(UiCatalog uiCatalog) {
        char c;
        StringBuilder sbAppend;
        Set<String> setKeySet = uiCatalog.table(UiLanguage.English).keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : setKeySet) {
            String str2 = str;
            Rule rule = null;
            List<MatchResult> list = SequencesKt.toList(Regex.findAll$default(uiCatalog.slot, str2, 0, 2, null));
            if (!list.isEmpty()) {
                StringBuilder sb = new StringBuilder("\\A");
                HashSet hashSet = new HashSet();
                int last = 0;
                for (MatchResult matchResult : list) {
                    Regex.Companion companion = Regex.INSTANCE;
                    String strSubstring = str.substring(last, matchResult.getRange().getFirst());
                    Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                    sb.append(companion.escape(strSubstring));
                    String str3 = matchResult.getGroupValues().get(1);
                    if (hashSet.add(str3)) {
                        c = 2;
                        sbAppend = new StringBuilder("(?<arg").append(str3).append(">").append(StringsKt.contains$default((CharSequence) str2, '\n', false, 2, (Object) rule) ? ".*?" : "[^\\r\\n]*?").append(")");
                    } else {
                        c = 2;
                        sbAppend = new StringBuilder("\\k<arg").append(str3).append(">");
                    }
                    sb.append(sbAppend.toString());
                    last = matchResult.getRange().getLast() + 1;
                    rule = null;
                }
                Regex.Companion companion2 = Regex.INSTANCE;
                String strSubstring2 = str.substring(last);
                Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                sb.append(companion2.escape(strSubstring2)).append("\\z");
                String string = sb.toString();
                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                Regex regex = new Regex(string, RegexOption.DOT_MATCHES_ALL);
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                int i = Integer.parseInt(((MatchResult) it.next()).getGroupValues().get(1));
                while (it.hasNext()) {
                    int i2 = Integer.parseInt(((MatchResult) it.next()).getGroupValues().get(1));
                    if (i < i2) {
                        i = i2;
                    }
                }
                String strSubstring3 = str.substring(0, ((MatchResult) CollectionsKt.first(list)).getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(strSubstring3, "substring(...)");
                rule = new Rule(str, regex, i + 1, strSubstring3);
            }
            if (rule != null) {
                arrayList.add(rule);
            }
        }
        return CollectionsKt.sortedWith(arrayList, new Comparator() { // from class: com.example.xie.workbench.localization.UiCatalog$rules_delegate$lambda$9$$inlined$sortedByDescending$1
            /* JADX WARN: Multi-variable type inference failed */
            @Override // java.util.Comparator
            public final int compare(T t, T t2) {
                UiCatalog.Rule rule2 = (UiCatalog.Rule) t2;
                UiCatalog.Rule rule3 = (UiCatalog.Rule) t;
                return ComparisonsKt.compareValues(Integer.valueOf(rule2.getSource().length() - (rule2.getSlots() * 3)), Integer.valueOf(rule3.getSource().length() - (rule3.getSlots() * 3)));
            }
        });
    }

    public final String translate(String source, UiLanguage language) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(language, "language");
        return translate(source, language, 0);
    }

    /* JADX WARN: Code duplicated, block: B:88:0x0277  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v13 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r17v9 */
    /* JADX WARN: Type inference failed for: r1v0, types: [java.lang.Object, java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v14, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v15 */
    /* JADX WARN: Type inference failed for: r1v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v22, types: [boolean] */
    /* JADX WARN: Type inference failed for: r7v47 */
    private final String translate(String source, final UiLanguage language, final int depth) {
        ?? r11;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        MatchResult matchResultMatchEntire;
        ?? r17;
        String str8;
        ?? Replace$default = source;
        CharSequence charSequence = (CharSequence) Replace$default;
        if (charSequence.length() != 0 && language != UiLanguage.SimplifiedChinese && depth <= 8) {
            Map<String, String> mapTable = table(language);
            String str9 = mapTable.get(Replace$default);
            if (str9 != null) {
                return str9;
            }
            String str10 = getAliases().get(Replace$default);
            if (str10 != null && (str8 = mapTable.get(str10)) != null) {
                return str8;
            }
            String string = StringsKt.trim(charSequence).toString();
            if (!Intrinsics.areEqual(string, (Object) Replace$default)) {
                String strTranslate = translate(string, language, depth + 1);
                if (!Intrinsics.areEqual(strTranslate, string)) {
                    return StringsKt.take((String) Replace$default, Replace$default.length() - StringsKt.trimStart(charSequence).toString().length()) + strTranslate + StringsKt.takeLast((String) Replace$default, Replace$default.length() - StringsKt.trimEnd(charSequence).toString().length());
                }
            }
            ?? r7 = 0;
            if (Replace$default.length() < 16000) {
                for (Rule rule : getRules()) {
                    if (StringsKt.startsWith$default((String) Replace$default, rule.getPrefix(), false, 2, (Object) null) && (str7 = mapTable.get(rule.getSource())) != null && (matchResultMatchEntire = rule.getRegex().matchEntire(charSequence)) != null) {
                        IntRange intRangeUntil = RangesKt.until(0, rule.getSlots());
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(intRangeUntil, 10));
                        Iterator<Integer> it = intRangeUntil.iterator();
                        while (it.hasNext()) {
                            int iNextInt = ((IntIterator) it).nextInt();
                            MatchGroup matchGroup = RegexExtensionsJDK8Kt.get(matchResultMatchEntire.getGroups(), "arg" + iNextInt);
                            String value = matchGroup != null ? matchGroup.getValue() : null;
                            if (value == null) {
                                value = "";
                            }
                            boolean zStartsWith$default = StringsKt.startsWith$default(rule.getSource(), "第 {0} 页{1}第 {2} 笔超出纸张", (boolean) r7, 2, (Object) null);
                            if (iNextInt == 0) {
                                String[] strArr = new String[2];
                                strArr[r7] = "用笔：{0}";
                                strArr[1] = "用笔顺序：{0}";
                                r17 = r7;
                                r17 = r17;
                                if (SetsKt.setOf((Object[]) strArr).contains(rule.getSource())) {
                                    char[] cArr = new char[1];
                                    cArr[r17 == true ? 1 : 0] = 8594;
                                    value = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) value, cArr, false, 0, 6, (Object) null), " → ", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj) {
                                            return UiCatalog.translate$lambda$15$lambda$13(this.f$0, language, depth, (String) obj);
                                        }
                                    }, 30, null);
                                }
                                arrayList.add(value);
                                r7 = r17;
                            } else {
                                r17 = r7;
                            }
                            Set<Integer> setEmptySet = this.displaySlots.get(rule.getSource());
                            if (setEmptySet == null) {
                                setEmptySet = SetsKt.emptySet();
                            }
                            if (setEmptySet.contains(Integer.valueOf(iNextInt))) {
                                value = translate(value, language, depth + 1);
                            } else if (zStartsWith$default && iNextInt == 3) {
                                char[] cArr2 = new char[1];
                                cArr2[r17 == true ? 1 : 0] = 12289;
                                List listSplit$default = StringsKt.split$default((CharSequence) value, cArr2, false, 0, 6, (Object) null);
                                UiLanguage[] uiLanguageArr = new UiLanguage[2];
                                uiLanguageArr[r17 == true ? 1 : 0] = UiLanguage.TraditionalChinese;
                                uiLanguageArr[1] = UiLanguage.Japanese;
                                value = CollectionsKt.joinToString$default(listSplit$default, CollectionsKt.listOf((Object[]) uiLanguageArr).contains(language) ? "、" : ", ", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return UiCatalog.translate$lambda$15$lambda$14(this.f$0, language, depth, (String) obj);
                                    }
                                }, 30, null);
                            } else if ((iNextInt == 0 && (this.scopes.contains(rule.getSource()) || this.androidScopes.contains(rule.getSource()))) || ((Intrinsics.areEqual(rule.getSource(), "“{0}”｜{1}") && iNextInt == 1) || ((Intrinsics.areEqual(rule.getSource(), "{0}共 {1} 个可录入字符，当前方案已录入 {2} 个。") && iNextInt == 0) || ((zStartsWith$default && iNextInt == 1) || (Intrinsics.areEqual(rule.getSource(), "请通过左上角的“{0}”编辑书写内容。") && iNextInt == 0))))) {
                                value = translate(value, language, depth + 1);
                            } else if (Intrinsics.areEqual(rule.getSource(), "无法加载字体：{0}\n文件：{1}\n原因：{2}")) {
                                if (iNextInt == 2) {
                                    value = translate(value, language, depth + 1);
                                } else if (iNextInt == 1) {
                                    String[] strArr2 = new String[2];
                                    strArr2[r17 == true ? 1 : 0] = "内置字体";
                                    strArr2[1] = "系统字体";
                                    if (SetsKt.setOf((Object[]) strArr2).contains(value)) {
                                        value = translate(value, language, depth + 1);
                                    }
                                }
                            }
                            arrayList.add(value);
                            r7 = r17;
                        }
                        final ArrayList arrayList2 = arrayList;
                        return this.slot.replace(str7, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return UiCatalog.translate$lambda$17(arrayList2, (MatchResult) obj);
                            }
                        });
                    }
                }
            }
            if (StringsKt.contains$default(charSequence, '|', false, 2, (Object) null) && StringsKt.contains$default(charSequence, '*', false, 2, (Object) null)) {
                r11 = 0;
                List listSplit$default2 = StringsKt.split$default(charSequence, new char[]{'|'}, false, 0, 6, (Object) null);
                if (listSplit$default2.size() % 2 == 0) {
                    List list = listSplit$default2;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    int i = 0;
                    for (Object obj : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String strTranslate2 = (String) obj;
                        if (i % 2 == 0) {
                            strTranslate2 = translate(strTranslate2, language, depth + 1);
                        }
                        arrayList3.add(strTranslate2);
                        i = i2;
                    }
                    return CollectionsKt.joinToString$default(arrayList3, "|", null, null, 0, null, null, 62, null);
                }
            } else {
                r11 = 0;
            }
            int iIndexOf$default = StringsKt.indexOf$default(charSequence, (char) 65306, 0, false, 6, (Object) null);
            if (iIndexOf$default > 0 && !StringsKt.contains$default(charSequence, '\n', (boolean) r11, 2, (Object) null)) {
                String strSubstring = Replace$default.substring(r11, iIndexOf$default);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                String str11 = mapTable.get(strSubstring);
                if (str11 != null) {
                    String strSubstring2 = Replace$default.substring(iIndexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(strSubstring2, "substring(...)");
                    return str11 + ":" + strSubstring2;
                }
            }
            if (StringsKt.contains$default(charSequence, '\n', (boolean) r11, 2, (Object) null)) {
                char[] cArr3 = new char[1];
                cArr3[r11] = '\n';
                str = "substring(...)";
                String strJoinToString$default = CollectionsKt.joinToString$default(StringsKt.split$default(charSequence, cArr3, false, 0, 6, (Object) null), "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj2) {
                        return UiCatalog.translate$lambda$20(this.f$0, language, depth, (String) obj2);
                    }
                }, 30, null);
                if (!Intrinsics.areEqual(strJoinToString$default, (Object) Replace$default)) {
                    return strJoinToString$default;
                }
            } else {
                str = "substring(...)";
            }
            if (StringsKt.endsWith$default(charSequence, (char) 65306, (boolean) r11, 2, (Object) null) && (str6 = mapTable.get(StringsKt.dropLast((String) Replace$default, 1))) != null) {
                return str6 + ":";
            }
            char c = 4;
            if (StringsKt.startsWith$default((String) Replace$default, "/ ", (boolean) r11, 2, (Object) null) && StringsKt.endsWith$default((String) Replace$default, " 页", (boolean) r11, 2, (Object) null)) {
                String strSubstring3 = Replace$default.substring(2, Replace$default.length() - 2);
                Intrinsics.checkNotNullExpressionValue(strSubstring3, str);
                int i3 = WhenMappings.$EnumSwitchMapping$0[language.ordinal()];
                if (i3 == 1) {
                    str5 = "頁";
                } else if (i3 == 2) {
                    str5 = "ページ";
                } else if (i3 == 3) {
                    str5 = "Seiten";
                } else if (i3 != 4) {
                    str5 = i3 != 5 ? "pages" : "pagine";
                } else {
                    str5 = "стр.";
                }
                return "/ " + strSubstring3 + " " + str5;
            }
            String str12 = str;
            String[] strArr3 = new String[2];
            strArr3[r11] = "缩放 ";
            strArr3[1] = "背景透明度 ";
            for (String str13 : CollectionsKt.listOf((Object[]) strArr3)) {
                if (StringsKt.startsWith$default((String) Replace$default, str13, (boolean) r11, 2, (Object) null)) {
                    String str14 = str13;
                    char c2 = c;
                    String str15 = mapTable.get(StringsKt.trimEnd((CharSequence) str14).toString());
                    if (str15 != null) {
                        String strSubstring4 = Replace$default.substring(StringsKt.trimEnd((CharSequence) str14).toString().length());
                        Intrinsics.checkNotNullExpressionValue(strSubstring4, str12);
                        return str15 + strSubstring4;
                    }
                    c = c2;
                }
            }
            char c3 = c;
            if (StringsKt.startsWith$default((String) Replace$default, "已更新 · ", (boolean) r11, 2, (Object) null) && StringsKt.contains$default(charSequence, "列 ×", (boolean) r11, 2, (Object) null) && StringsKt.contains$default(charSequence, "行 · 页面 ", (boolean) r11, 2, (Object) null)) {
                String[] strArr4 = new String[5];
                strArr4[r11] = "已更新";
                strArr4[1] = "列";
                strArr4[2] = "行";
                strArr4[3] = "页面";
                strArr4[c3] = "单格";
                for (String str16 : CollectionsKt.listOf((Object[]) strArr4)) {
                    String str17 = mapTable.get(str16);
                    if (str17 != null) {
                        Replace$default = StringsKt.replace$default((String) Replace$default, str16, str17, false, 4, (Object) null);
                    }
                }
                return Replace$default;
            }
            if (StringsKt.startsWith$default((String) Replace$default, "缺少字符，需手动录入：", (boolean) r11, 2, (Object) null) && (str4 = mapTable.get(StringsKt.dropLast("缺少字符，需手动录入：", 1))) != null) {
                return str4 + ": " + StringsKt.removePrefix((String) Replace$default, (CharSequence) "缺少字符，需手动录入：");
            }
            int iIndexOf$default2 = StringsKt.indexOf$default(charSequence, (char) 65288, 0, false, 6, (Object) null);
            if (iIndexOf$default2 > 0 && StringsKt.endsWith$default(charSequence, (char) 65289, (boolean) r11, 2, (Object) null) && (str3 = mapTable.get(StringsKt.take((String) Replace$default, iIndexOf$default2))) != null) {
                String strSubstring5 = Replace$default.substring(iIndexOf$default2 + 1, Replace$default.length() - 1);
                Intrinsics.checkNotNullExpressionValue(strSubstring5, str12);
                return str3 + " (" + translate(strSubstring5, language, depth + 1) + ")";
            }
            int iIndexOf$default3 = StringsKt.indexOf$default(charSequence, " (*", 0, false, 6, (Object) null);
            if (iIndexOf$default3 > 0 && StringsKt.endsWith$default(charSequence, ')', (boolean) r11, 2, (Object) null) && (str2 = mapTable.get(StringsKt.take((String) Replace$default, iIndexOf$default3))) != null) {
                String strSubstring6 = Replace$default.substring(iIndexOf$default3);
                Intrinsics.checkNotNullExpressionValue(strSubstring6, str12);
                return str2 + strSubstring6;
            }
            if (StringsKt.endsWith$default((String) Replace$default, "说明", (boolean) r11, 2, (Object) null)) {
                String str18 = mapTable.get(StringsKt.dropLast((String) Replace$default, 2));
                String str19 = mapTable.get("说明");
                if (str18 != null && str19 != null) {
                    return str18 + " " + str19;
                }
            }
        }
        return Replace$default;
    }

    static final CharSequence translate$lambda$15$lambda$13(UiCatalog uiCatalog, UiLanguage uiLanguage, int i, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return uiCatalog.translate(StringsKt.trim((CharSequence) it).toString(), uiLanguage, i + 1);
    }

    static final CharSequence translate$lambda$15$lambda$14(UiCatalog uiCatalog, UiLanguage uiLanguage, int i, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return uiCatalog.translate(it, uiLanguage, i + 1);
    }

    static final CharSequence translate$lambda$17(List list, MatchResult matchSlot) {
        Intrinsics.checkNotNullParameter(matchSlot, "matchSlot");
        int i = Integer.parseInt(matchSlot.getGroupValues().get(1));
        return (CharSequence) ((i < 0 || i >= list.size()) ? matchSlot.getValue() : list.get(i));
    }

    static final CharSequence translate$lambda$20(UiCatalog uiCatalog, UiLanguage uiLanguage, int i, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return uiCatalog.translate(it, uiLanguage, i + 1);
    }
}
