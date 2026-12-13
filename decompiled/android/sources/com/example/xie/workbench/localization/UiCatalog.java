package com.example.xie.workbench.localization;

import android.content.res.AssetManager;
import com.example.xie.workbench.localization.UiCatalog;
import java.io.BufferedReader;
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

/* compiled from: UiCatalog.kt */
@Metadata(m443d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001:\u0001$B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001c\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0011\u001a\u00020\nH\u0002J\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t2\u0006\u0010\u0013\u001a\u00020\bJ\u0016\u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\bJ \u0010!\u001a\u00020\n2\u0006\u0010\"\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\b2\u0006\u0010#\u001a\u00020 H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\u0006\u001a\u001a\u0012\u0004\u0012\u00020\b\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t0\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R'\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004¢\u0006\u0002\n\u0000R!\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00180\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u000f\u001a\u0004\b\u0019\u0010\u001aR\u0014\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\n0\u001dX\u0082\u0004¢\u0006\u0002\n\u0000R \u0010\u001f\u001a\u0014\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001d0\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"}, m444d2 = {"Lcom/example/xie/workbench/localization/UiCatalog;", "", "assets", "Landroid/content/res/AssetManager;", "<init>", "(Landroid/content/res/AssetManager;)V", "tables", "", "Lcom/example/xie/workbench/localization/UiLanguage;", "", "", "aliases", "getAliases", "()Ljava/util/Map;", "aliases$delegate", "Lkotlin/Lazy;", "json", "file", "table", "language", "slot", "Lkotlin/text/Regex;", "rules", "", "Lcom/example/xie/workbench/localization/UiCatalog$Rule;", "getRules", "()Ljava/util/List;", "rules$delegate", "scopes", "", "androidScopes", "displaySlots", "", "translate", "source", "depth", "Rule", "app"}, m445k = 1, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class UiCatalog {
    public static final int $stable = 8;

    /* renamed from: aliases$delegate, reason: from kotlin metadata */
    private final Lazy aliases;
    private final Set<String> androidScopes;
    private final AssetManager assets;
    private final Map<String, Set<Integer>> displaySlots;

    /* renamed from: rules$delegate, reason: from kotlin metadata */
    private final Lazy rules;
    private final Set<String> scopes;
    private final Regex slot;
    private final Map<UiLanguage, Map<String, String>> tables;

    /* compiled from: UiCatalog.kt */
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
                return UiCatalog.aliases_delegate$lambda$1(UiCatalog.this);
            }
        });
        this.slot = new Regex("(?<!\\{)\\{(\\d+)(?:,-?\\d+)?(?::[^{}]+)?\\}(?!\\})");
        this.rules = LazyKt.lazy(new Function0() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UiCatalog.rules_delegate$lambda$9(UiCatalog.this);
            }
        });
        this.scopes = SetsKt.setOf((Object[]) new String[]{"字体（{0}）", "字号（{0}）", "排版（{0}）", "缩进（{0}）", "字间隔（{0}）", "行间隔（{0}）", "生成命令（{0}）", "当前方向：{0}", "导入{0}内容", "删除{0}模板", "覆盖{0}模板", "请先在“{0}”页面选择文件。", "当前方案还有未保存的字形修改。{0}后这些修改会丢失，是否继续？", "{0}会放弃当前字体中尚未保存的修改，是否继续？"});
        this.androidScopes = SetsKt.setOf((Object[]) new String[]{"随机{0}最大值（%）", "随机{0}最小值（%）", "{0}连笔频率", "向{0}移动", "{0}真实笔画预览，第{1}页，{2}笔。{3}", "{0}示意预览，第 {1} 页。{2}"});
        this.displaySlots = MapsKt.mapOf(TuplesKt.m451to("关闭{0}", SetsKt.setOf(0)), TuplesKt.m451to("{0}页面参数", SetsKt.setOf(0)), TuplesKt.m451to("{0}创作", SetsKt.setOf(0)), TuplesKt.m451to("{0}连笔", SetsKt.setOf(0)), TuplesKt.m451to("{0}列表", SetsKt.setOf(0)), TuplesKt.m451to("{0} {1} 字", SetsKt.setOf(0)), TuplesKt.m451to("没有{0} 字根", SetsKt.setOf(0)), TuplesKt.m451to("个人 · {0}{1}", SetsKt.setOf(1)), TuplesKt.m451to("{0} · 当前 {1} 笔{2}", SetsKt.setOf(2)), TuplesKt.m451to("{0} · {1} 字{2}", SetsKt.setOf(0)), TuplesKt.m451to("机器坐标：{0}\n工作坐标：{1}", SetsKt.setOf((Object[]) new Integer[]{0, 1})), TuplesKt.m451to("来源：{0}", SetsKt.setOf(0)), TuplesKt.m451to("已停稳，请换{0}笔。", SetsKt.setOf(0)), TuplesKt.m451to("请先装{0}笔。换色时自动停稳。", SetsKt.setOf(0)), TuplesKt.m451to("先装{0}笔。换色时自动停稳，换笔后继续。", SetsKt.setOf(0)), TuplesKt.m451to("笔的起点：{0}，X正方向：{1}，Y正方向：{2}", SetsKt.setOf((Object[]) new Integer[]{0, 1, 2})), TuplesKt.m451to("笔起点：{0} · X+向{1} · Y+向{2}", SetsKt.setOf((Object[]) new Integer[]{0, 1, 2})), TuplesKt.m451to("优先级：{0}", SetsKt.setOf(0)), TuplesKt.m451to("字体大小：{0}", SetsKt.setOf(0)), TuplesKt.m451to("请输入有效数字：{0}", SetsKt.setOf(0)), TuplesKt.m451to("{0} 需要整数", SetsKt.setOf(0)), TuplesKt.m451to("{0} 范围 {1}–{2}", SetsKt.setOf(0)), TuplesKt.m451to("请填写{0}", SetsKt.setOf(0)), TuplesKt.m451to("暂无{0}任务", SetsKt.setOf(0)), TuplesKt.m451to("{0} · 演示进度 {1}%", SetsKt.setOf(0)), TuplesKt.m451to("{0}回到纸张起点（{1}）", SetsKt.setOf((Object[]) new Integer[]{0, 1})), TuplesKt.m451to("{0}第{1}页{2}边界预览", SetsKt.setOf((Object[]) new Integer[]{0, 2})), TuplesKt.m451to("向{0}点动 {1} mm", SetsKt.setOf(0)), TuplesKt.m451to("模拟向{0}移动 {1} mm", SetsKt.setOf(0)), TuplesKt.m451to("{0} · 第 {1} 页", SetsKt.setOf(0)), TuplesKt.m451to("{0}固定内容试写", SetsKt.setOf(0)), TuplesKt.m451to("演示任务{0}", SetsKt.setOf(0)), TuplesKt.m451to("第{0}页：{1}", SetsKt.setOf(1)), TuplesKt.m451to("已自动保存 {0} 字{1}", SetsKt.setOf(1)), TuplesKt.m451to("已导入 {0} 字{1}", SetsKt.setOf(1)), TuplesKt.m451to("{0}字含结构模板，需复核{1}", SetsKt.setOf(1)), TuplesKt.m451to("笔划部件 · {0}", SetsKt.setOf(0)), TuplesKt.m451to("本机已保存，发布失败：{0}", SetsKt.setOf(0)), TuplesKt.m451to("模板保存失败：{0}", SetsKt.setOf(0)), TuplesKt.m451to("无法打开打印：{0}", SetsKt.setOf(0)), TuplesKt.m451to("正在停稳，准备更换{0}笔…", SetsKt.setOf(0)), TuplesKt.m451to("已停稳，请换{0}笔后继续", SetsKt.setOf(0)), TuplesKt.m451to("停止后抬笔{0}", SetsKt.setOf(0)), TuplesKt.m451to("警报未解除：{0}", SetsKt.setOf(0)), TuplesKt.m451to("设备{0}，暂不能解除警报", SetsKt.setOf(0)), TuplesKt.m451to("抬笔{0} · 点动{1} · 落笔{2} · 短线{3}", SetsKt.setOf((Object[]) new Integer[]{0, 1, 2, 3})), TuplesKt.m451to("自动续费首期 ¥{0}\n后续每{1} ¥{2}", SetsKt.setOf(1)));
    }

    static final Map aliases_delegate$lambda$1(UiCatalog uiCatalog) {
        Object m8696constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(uiCatalog.json("aliases.json"));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
        }
        Map emptyMap = MapsKt.emptyMap();
        if (Result.m8702isFailureimpl(m8696constructorimpl)) {
            m8696constructorimpl = emptyMap;
        }
        return (Map) m8696constructorimpl;
    }

    private final Map<String, String> getAliases() {
        return (Map) this.aliases.getValue();
    }

    private final Map<String, String> json(String file) {
        InputStream open = this.assets.open("localization/" + file);
        Intrinsics.checkNotNullExpressionValue(open, "open(...)");
        Reader inputStreamReader = new InputStreamReader(open, Charsets.UTF_8);
        BufferedReader bufferedReader = inputStreamReader instanceof BufferedReader ? (BufferedReader) inputStreamReader : new BufferedReader(inputStreamReader, 8192);
        try {
            String readText = TextStreamsKt.readText(bufferedReader);
            CloseableKt.closeFinally(bufferedReader, null);
            JSONObject jSONObject = new JSONObject(readText);
            Iterator<String> keys = jSONObject.keys();
            Intrinsics.checkNotNullExpressionValue(keys, "keys(...)");
            Sequence<String> asSequence = SequencesKt.asSequence(keys);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (String str : asSequence) {
                Pair m451to = TuplesKt.m451to(str, jSONObject.getString(str));
                linkedHashMap.put(m451to.getFirst(), m451to.getSecond());
            }
            return linkedHashMap;
        } finally {
        }
    }

    public final synchronized Map<String, String> table(UiLanguage language) {
        Map<String, String> map;
        Object m8696constructorimpl;
        Intrinsics.checkNotNullParameter(language, "language");
        Map<UiLanguage, Map<String, String>> map2 = this.tables;
        map = map2.get(language);
        if (map == null) {
            try {
                Result.Companion companion = Result.INSTANCE;
                UiCatalog uiCatalog = this;
                m8696constructorimpl = Result.m8696constructorimpl(json("android-" + language.getCode() + ".json"));
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                m8696constructorimpl = Result.m8696constructorimpl(ResultKt.createFailure(th));
            }
            Map emptyMap = MapsKt.emptyMap();
            if (Result.m8702isFailureimpl(m8696constructorimpl)) {
                m8696constructorimpl = emptyMap;
            }
            map = MapsKt.plus((Map) m8696constructorimpl, json(language.getCode() + ".json"));
            map2.put(language, map);
        }
        return map;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* compiled from: UiCatalog.kt */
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

        /* renamed from: component1, reason: from getter */
        public final String getSource() {
            return this.source;
        }

        /* renamed from: component2, reason: from getter */
        public final Regex getRegex() {
            return this.regex;
        }

        /* renamed from: component3, reason: from getter */
        public final int getSlots() {
            return this.slots;
        }

        /* renamed from: component4, reason: from getter */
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
        StringBuilder append;
        Set<String> keySet = uiCatalog.table(UiLanguage.English).keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : keySet) {
            String str2 = str;
            Rule rule = null;
            List<MatchResult> list = SequencesKt.toList(Regex.findAll$default(uiCatalog.slot, str2, 0, 2, null));
            if (!list.isEmpty()) {
                StringBuilder sb = new StringBuilder("\\A");
                HashSet hashSet = new HashSet();
                int i = 0;
                for (MatchResult matchResult : list) {
                    Regex.Companion companion = Regex.INSTANCE;
                    String substring = str.substring(i, matchResult.getRange().getFirst());
                    Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                    sb.append(companion.escape(substring));
                    String str3 = matchResult.getGroupValues().get(1);
                    if (hashSet.add(str3)) {
                        c = 2;
                        append = new StringBuilder("(?<arg").append(str3).append(">").append(StringsKt.contains$default((CharSequence) str2, '\n', false, 2, (Object) rule) ? ".*?" : "[^\\r\\n]*?").append(")");
                    } else {
                        c = 2;
                        append = new StringBuilder("\\k<arg").append(str3).append(">");
                    }
                    sb.append(append.toString());
                    i = matchResult.getRange().getLast() + 1;
                    rule = null;
                }
                Regex.Companion companion2 = Regex.INSTANCE;
                String substring2 = str.substring(i);
                Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                sb.append(companion2.escape(substring2)).append("\\z");
                String sb2 = sb.toString();
                Intrinsics.checkNotNullExpressionValue(sb2, "toString(...)");
                Regex regex = new Regex(sb2, RegexOption.DOT_MATCHES_ALL);
                Iterator it = list.iterator();
                if (!it.hasNext()) {
                    throw new NoSuchElementException();
                }
                int parseInt = Integer.parseInt(((MatchResult) it.next()).getGroupValues().get(1));
                while (it.hasNext()) {
                    int parseInt2 = Integer.parseInt(((MatchResult) it.next()).getGroupValues().get(1));
                    if (parseInt < parseInt2) {
                        parseInt = parseInt2;
                    }
                }
                String substring3 = str.substring(0, ((MatchResult) CollectionsKt.first(list)).getRange().getFirst());
                Intrinsics.checkNotNullExpressionValue(substring3, "substring(...)");
                rule = new Rule(str, regex, parseInt + 1, substring3);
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

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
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
        MatchResult matchEntire;
        char c;
        String str8;
        String str9 = source;
        String str10 = str9;
        if (str10.length() != 0 && language != UiLanguage.SimplifiedChinese && depth <= 8) {
            Map<String, String> table = table(language);
            String str11 = table.get(str9);
            if (str11 != null) {
                return str11;
            }
            String str12 = getAliases().get(str9);
            if (str12 != null && (str8 = table.get(str12)) != null) {
                return str8;
            }
            String obj = StringsKt.trim((CharSequence) str10).toString();
            if (!Intrinsics.areEqual(obj, str9)) {
                String translate = translate(obj, language, depth + 1);
                if (!Intrinsics.areEqual(translate, obj)) {
                    return StringsKt.take(str9, str9.length() - StringsKt.trimStart((CharSequence) str10).toString().length()) + translate + StringsKt.takeLast(str9, str9.length() - StringsKt.trimEnd((CharSequence) str10).toString().length());
                }
            }
            ?? r7 = 0;
            if (str9.length() < 16000) {
                for (Rule rule : getRules()) {
                    if (StringsKt.startsWith$default(str9, rule.getPrefix(), false, 2, (Object) null) && (str7 = table.get(rule.getSource())) != null && (matchEntire = rule.getRegex().matchEntire(str10)) != null) {
                        IntRange until = RangesKt.until(0, rule.getSlots());
                        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(until, 10));
                        Iterator<Integer> it = until.iterator();
                        while (it.hasNext()) {
                            int nextInt = ((IntIterator) it).nextInt();
                            MatchGroup matchGroup = RegexExtensionsJDK8Kt.get(matchEntire.getGroups(), "arg" + nextInt);
                            String value = matchGroup != null ? matchGroup.getValue() : null;
                            if (value == null) {
                                value = "";
                            }
                            boolean startsWith$default = StringsKt.startsWith$default(rule.getSource(), "第 {0} 页{1}第 {2} 笔超出纸张", (boolean) r7, 2, (Object) null);
                            if (nextInt == 0) {
                                String[] strArr = new String[2];
                                strArr[r7] = "用笔：{0}";
                                strArr[1] = "用笔顺序：{0}";
                                c = r7;
                                if (SetsKt.setOf((Object[]) strArr).contains(rule.getSource())) {
                                    char[] cArr = new char[1];
                                    cArr[c] = 8594;
                                    value = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) value, cArr, false, 0, 6, (Object) null), " → ", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda2
                                        @Override // kotlin.jvm.functions.Function1
                                        public final Object invoke(Object obj2) {
                                            return UiCatalog.translate$lambda$15$lambda$13(UiCatalog.this, language, depth, (String) obj2);
                                        }
                                    }, 30, null);
                                    arrayList.add(value);
                                    r7 = c;
                                }
                            } else {
                                c = r7;
                            }
                            Set<Integer> set = this.displaySlots.get(rule.getSource());
                            if (set == null) {
                                set = SetsKt.emptySet();
                            }
                            if (set.contains(Integer.valueOf(nextInt))) {
                                value = translate(value, language, depth + 1);
                            } else if (startsWith$default && nextInt == 3) {
                                char[] cArr2 = new char[1];
                                cArr2[c] = 12289;
                                List split$default = StringsKt.split$default((CharSequence) value, cArr2, false, 0, 6, (Object) null);
                                UiLanguage[] uiLanguageArr = new UiLanguage[2];
                                uiLanguageArr[c] = UiLanguage.TraditionalChinese;
                                uiLanguageArr[1] = UiLanguage.Japanese;
                                value = CollectionsKt.joinToString$default(split$default, CollectionsKt.listOf((Object[]) uiLanguageArr).contains(language) ? "、" : ", ", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda3
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj2) {
                                        return UiCatalog.translate$lambda$15$lambda$14(UiCatalog.this, language, depth, (String) obj2);
                                    }
                                }, 30, null);
                            } else {
                                if ((nextInt != 0 || (!this.scopes.contains(rule.getSource()) && !this.androidScopes.contains(rule.getSource()))) && ((!Intrinsics.areEqual(rule.getSource(), "“{0}”｜{1}") || nextInt != 1) && ((!Intrinsics.areEqual(rule.getSource(), "{0}共 {1} 个可录入字符，当前方案已录入 {2} 个。") || nextInt != 0) && ((!startsWith$default || nextInt != 1) && (!Intrinsics.areEqual(rule.getSource(), "请通过左上角的“{0}”编辑书写内容。") || nextInt != 0))))) {
                                    if (Intrinsics.areEqual(rule.getSource(), "无法加载字体：{0}\n文件：{1}\n原因：{2}")) {
                                        if (nextInt != 2) {
                                            if (nextInt == 1) {
                                                String[] strArr2 = new String[2];
                                                strArr2[c] = "内置字体";
                                                strArr2[1] = "系统字体";
                                                if (!SetsKt.setOf((Object[]) strArr2).contains(value)) {
                                                }
                                            }
                                        }
                                    }
                                }
                                value = translate(value, language, depth + 1);
                            }
                            arrayList.add(value);
                            r7 = c;
                        }
                        final ArrayList arrayList2 = arrayList;
                        return this.slot.replace(str7, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda4
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj2) {
                                return UiCatalog.translate$lambda$17(arrayList2, (MatchResult) obj2);
                            }
                        });
                    }
                }
            }
            if (StringsKt.contains$default((CharSequence) str10, '|', false, 2, (Object) null) && StringsKt.contains$default((CharSequence) str10, '*', false, 2, (Object) null)) {
                r11 = 0;
                List split$default2 = StringsKt.split$default((CharSequence) str10, new char[]{'|'}, false, 0, 6, (Object) null);
                if (split$default2.size() % 2 == 0) {
                    List list = split$default2;
                    ArrayList arrayList3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                    int i = 0;
                    for (Object obj2 : list) {
                        int i2 = i + 1;
                        if (i < 0) {
                            CollectionsKt.throwIndexOverflow();
                        }
                        String str13 = (String) obj2;
                        if (i % 2 == 0) {
                            str13 = translate(str13, language, depth + 1);
                        }
                        arrayList3.add(str13);
                        i = i2;
                    }
                    return CollectionsKt.joinToString$default(arrayList3, "|", null, null, 0, null, null, 62, null);
                }
            } else {
                r11 = 0;
            }
            int indexOf$default = StringsKt.indexOf$default((CharSequence) str10, (char) 65306, 0, false, 6, (Object) null);
            if (indexOf$default > 0 && !StringsKt.contains$default((CharSequence) str10, '\n', (boolean) r11, 2, (Object) null)) {
                String substring = str9.substring(r11, indexOf$default);
                Intrinsics.checkNotNullExpressionValue(substring, "substring(...)");
                String str14 = table.get(substring);
                if (str14 != null) {
                    String substring2 = str9.substring(indexOf$default + 1);
                    Intrinsics.checkNotNullExpressionValue(substring2, "substring(...)");
                    return str14 + ":" + substring2;
                }
            }
            if (StringsKt.contains$default((CharSequence) str10, '\n', (boolean) r11, 2, (Object) null)) {
                char[] cArr3 = new char[1];
                cArr3[r11] = '\n';
                str = ":";
                str2 = "substring(...)";
                String joinToString$default = CollectionsKt.joinToString$default(StringsKt.split$default((CharSequence) str10, cArr3, false, 0, 6, (Object) null), "\n", null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.localization.UiCatalog$$ExternalSyntheticLambda5
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj3) {
                        return UiCatalog.translate$lambda$20(UiCatalog.this, language, depth, (String) obj3);
                    }
                }, 30, null);
                if (!Intrinsics.areEqual(joinToString$default, str9)) {
                    return joinToString$default;
                }
            } else {
                str = ":";
                str2 = "substring(...)";
            }
            if (StringsKt.endsWith$default((CharSequence) str10, (char) 65306, (boolean) r11, 2, (Object) null) && (str6 = table.get(StringsKt.dropLast(str9, 1))) != null) {
                return str6 + str;
            }
            char c2 = 4;
            if (StringsKt.startsWith$default(str9, "/ ", (boolean) r11, 2, (Object) null) && StringsKt.endsWith$default(str9, " 页", (boolean) r11, 2, (Object) null)) {
                String substring3 = str9.substring(2, str9.length() - 2);
                Intrinsics.checkNotNullExpressionValue(substring3, str2);
                int i3 = WhenMappings.$EnumSwitchMapping$0[language.ordinal()];
                return "/ " + substring3 + " " + (i3 != 1 ? i3 != 2 ? i3 != 3 ? i3 != 4 ? i3 != 5 ? "pages" : "pagine" : "стр." : "Seiten" : "ページ" : "頁");
            }
            String str15 = str2;
            String[] strArr3 = new String[2];
            strArr3[r11] = "缩放 ";
            strArr3[1] = "背景透明度 ";
            for (String str16 : CollectionsKt.listOf((Object[]) strArr3)) {
                if (StringsKt.startsWith$default(str9, str16, (boolean) r11, 2, (Object) null)) {
                    String str17 = str16;
                    char c3 = c2;
                    String str18 = table.get(StringsKt.trimEnd((CharSequence) str17).toString());
                    if (str18 != null) {
                        String substring4 = str9.substring(StringsKt.trimEnd((CharSequence) str17).toString().length());
                        Intrinsics.checkNotNullExpressionValue(substring4, str15);
                        return str18 + substring4;
                    }
                    c2 = c3;
                }
            }
            char c4 = c2;
            if (StringsKt.startsWith$default(str9, "已更新 · ", (boolean) r11, 2, (Object) null) && StringsKt.contains$default(str10, "列 ×", (boolean) r11, 2, (Object) null) && StringsKt.contains$default(str10, "行 · 页面 ", (boolean) r11, 2, (Object) null)) {
                String[] strArr4 = new String[5];
                strArr4[r11] = "已更新";
                strArr4[1] = "列";
                strArr4[2] = "行";
                strArr4[3] = "页面";
                strArr4[c4] = "单格";
                for (String str19 : CollectionsKt.listOf((Object[]) strArr4)) {
                    String str20 = table.get(str19);
                    if (str20 != null) {
                        str9 = StringsKt.replace$default(str9, str19, str20, false, 4, (Object) null);
                    }
                }
                return str9;
            }
            if (StringsKt.startsWith$default(str9, "缺少字符，需手动录入：", (boolean) r11, 2, (Object) null) && (str5 = table.get(StringsKt.dropLast("缺少字符，需手动录入：", 1))) != null) {
                return str5 + ": " + StringsKt.removePrefix(str9, (CharSequence) "缺少字符，需手动录入：");
            }
            int indexOf$default2 = StringsKt.indexOf$default((CharSequence) str10, (char) 65288, 0, false, 6, (Object) null);
            if (indexOf$default2 > 0 && StringsKt.endsWith$default((CharSequence) str10, (char) 65289, (boolean) r11, 2, (Object) null) && (str4 = table.get(StringsKt.take(str9, indexOf$default2))) != null) {
                String substring5 = str9.substring(indexOf$default2 + 1, str9.length() - 1);
                Intrinsics.checkNotNullExpressionValue(substring5, str15);
                return str4 + " (" + translate(substring5, language, depth + 1) + ")";
            }
            int indexOf$default3 = StringsKt.indexOf$default((CharSequence) str10, " (*", 0, false, 6, (Object) null);
            if (indexOf$default3 > 0 && StringsKt.endsWith$default((CharSequence) str10, ')', (boolean) r11, 2, (Object) null) && (str3 = table.get(StringsKt.take(str9, indexOf$default3))) != null) {
                String substring6 = str9.substring(indexOf$default3);
                Intrinsics.checkNotNullExpressionValue(substring6, str15);
                return str3 + substring6;
            }
            if (StringsKt.endsWith$default(str9, "说明", (boolean) r11, 2, (Object) null)) {
                String str21 = table.get(StringsKt.dropLast(str9, 2));
                String str22 = table.get("说明");
                if (str21 != null && str22 != null) {
                    return str21 + " " + str22;
                }
            }
        }
        return str9;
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
        int parseInt = Integer.parseInt(matchSlot.getGroupValues().get(1));
        return (CharSequence) ((parseInt < 0 || parseInt >= list.size()) ? matchSlot.getValue() : list.get(parseInt));
    }

    static final CharSequence translate$lambda$20(UiCatalog uiCatalog, UiLanguage uiLanguage, int i, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return uiCatalog.translate(it, uiLanguage, i + 1);
    }
}
