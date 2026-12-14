package com.example.xie.workbench;

import androidx.compose.runtime.MutableState;
import androidx.compose.runtime.SnapshotStateKt__SnapshotStateKt;
import com.example.xie.workbench.writing.CursiveLanguage;
import com.example.xie.workbench.writing.CursiveSetting;
import com.example.xie.workbench.writing.StrokeConnectionRule;
import com.example.xie.workbench.writing.WritingEffects;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.bouncycastle.i18n.TextBundle;

/* JADX INFO: compiled from: SessionLog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m443d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0005\u001aC\u0010\u0000\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\u0004\u0012\u0002H\u00030\u0001\"\u0004\b\u0000\u0010\u00032\u0006\u0010\u0004\u001a\u0002H\u00032\u0018\u0010\u0005\u001a\u0014\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u00020\u00070\u0006H\u0000¢\u0006\u0002\u0010\b\u001a\f\u0010\t\u001a\u00020\n*\u00020\u000bH\u0000\u001a\f\u0010\t\u001a\u00020\n*\u00020\fH\u0000\u001a\f\u0010\r\u001a\u00020\n*\u00020\fH\u0000\u001a\u0014\u0010\u000e\u001a\u00020\n*\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000bH\u0000\u001a\u0014\u0010\u000e\u001a\u00020\n*\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u0010H\u0000\" \u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014\" \u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\n0\u0012X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0014¨\u0006\u0017"}, m444d2 = {"loggedStateOf", "Lkotlin/properties/ReadWriteProperty;", "", "T", "initial", "changed", "Lkotlin/Function2;", "", "(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Lkotlin/properties/ReadWriteProperty;", "logDescription", "", "Lcom/example/xie/workbench/PageParameters;", "Lcom/example/xie/workbench/EditorDraft;", "logSummary", "logChanges", "previous", "Lcom/example/xie/workbench/writing/WritingEffects;", "settingLabels", "", "getSettingLabels", "()Ljava/util/Map;", "sheetLabels", "getSheetLabels", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
public final class SessionLogKt {
    private static final Map<String, String> settingLabels = MapsKt.mapOf(TuplesKt.m451to("completionPrompt", "写完弹出提示"), TuplesKt.m451to("completionSound", "写完提示音"), TuplesKt.m451to("returnHome", "写完回起点"), TuplesKt.m451to("autoConnect", "自动连接"), TuplesKt.m451to("pauseOnDisconnect", "断线暂停"), TuplesKt.m451to("saveBreakpoint", "保存断点"), TuplesKt.m451to("reverseX", "反转X轴"), TuplesKt.m451to("reverseY", "反转Y轴"), TuplesKt.m451to("swapXY", "对调XY轴"), TuplesKt.m451to("joinChinese", "中文连笔"), TuplesKt.m451to("joinEnglish", "英文连笔"), TuplesKt.m451to("joinJapanese", "日文连笔"), TuplesKt.m451to("liftHeight", "回起点抬笔高度(mm)"), TuplesKt.m451to("laserPower", "雕刻功率"), TuplesKt.m451to("boundaryPower", "边界功率"), TuplesKt.m451to("origin", "笔的起点"), TuplesKt.m451to("leftWidth", "字符左侧增加(mm)"), TuplesKt.m451to("rightWidth", "字符右侧增加(mm)"), TuplesKt.m451to("lineStart", "行首随机间隔(mm)"), TuplesKt.m451to("lineEnd", "行末随机间隔(mm)"), TuplesKt.m451to("pathMode", "路径模式"), TuplesKt.m451to("travelSpeed", "抬笔移动速度(mm/min)"), TuplesKt.m451to("writeSpeed", "书写速度(mm/min)"), TuplesKt.m451to("dropSpeed", "抬/落笔速度(mm/min)"), TuplesKt.m451to("dropHeight", "落笔高度(mm)"), TuplesKt.m451to("penDownVariation", "单笔力度渐变"), TuplesKt.m451to("penDownStart", "起笔力度(mm)"), TuplesKt.m451to("penDownEnd", "收笔力度(mm)"), TuplesKt.m451to("strokeDynamics", "三阶段笔触"), TuplesKt.m451to("strokeStartDepth", "起笔深度(mm)"), TuplesKt.m451to("strokeBodyDepth", "行笔深度(mm)"), TuplesKt.m451to("strokeEndDepth", "收笔深度(mm)"), TuplesKt.m451to("strokeStartSpeed", "起笔速度(%)"), TuplesKt.m451to("strokeBodySpeed", "行笔速度(%)"), TuplesKt.m451to("strokeEndSpeed", "收笔速度(%)"), TuplesKt.m451to("strokeStartLength", "起笔长度(%)"), TuplesKt.m451to("strokeEndLength", "收笔长度(%)"));
    private static final Map<String, String> sheetLabels = MapsKt.mapOf(TuplesKt.m451to(TextBundle.TEXT_ENTRY, "输入内容"), TuplesKt.m451to("parameters", "页面参数"), TuplesKt.m451to("fontSelection", "选择字体"), TuplesKt.m451to("asset", "打开素材"), TuplesKt.m451to("characters", "选择字符"), TuplesKt.m451to("joining", "字与字连笔"), TuplesKt.m451to("fontDeformation", "字体变形"), TuplesKt.m451to("strokeDeformation", "笔画变形"), TuplesKt.m451to("strokeConnections", "笔画连笔"), TuplesKt.m451to("writingEffects", "书写效果"), TuplesKt.m451to("confirm", "演示确认"), TuplesKt.m451to("trialConfirm", "试写确认"), TuplesKt.m451to("writingSetup", "书写准备"));

    public static final <T> ReadWriteProperty<Object, T> loggedStateOf(T t, Function2<? super T, ? super T, Unit> changed) {
        Intrinsics.checkNotNullParameter(changed, "changed");
        return new ReadWriteProperty<Object, T>(t, changed) { // from class: com.example.xie.workbench.SessionLogKt.loggedStateOf.1
            final /* synthetic */ Function2<T, T, Unit> $changed;
            private final MutableState<T> state;

            /* JADX WARN: Multi-variable type inference failed */
            {
                this.$changed = changed;
                this.state = SnapshotStateKt__SnapshotStateKt.mutableStateOf$default(t, null, 2, null);
            }

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public T getValue(Object thisRef, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                return this.state.getValue();
            }

            @Override // kotlin.properties.ReadWriteProperty
            public void setValue(Object thisRef, KProperty<?> property, T value) {
                Intrinsics.checkNotNullParameter(property, "property");
                T value2 = this.state.getValue();
                this.state.setValue(value);
                if (Intrinsics.areEqual(value2, value)) {
                    return;
                }
                this.$changed.invoke(value2, value);
            }
        };
    }

    public static final String logDescription(PageParameters pageParameters) {
        Intrinsics.checkNotNullParameter(pageParameters, "<this>");
        return "纸张=" + pageParameters.getWidth() + "×" + pageParameters.getHeight() + "mm，行=" + pageParameters.getRows() + "，列=" + pageParameters.getColumns() + "，字号=" + pageParameters.getFontScale() + "%，字距=" + pageParameters.getLetterSpacing() + "mm，行距=" + pageParameters.getRowSpacing() + "mm，列距=" + pageParameters.getColumnSpacing() + "mm，双线=" + pageParameters.getDoubleLine() + "mm，方向=" + pageParameters.getDirection() + "，首行=" + pageParameters.getFirstLine() + "，缩进=" + pageParameters.getIndent() + "，旋转=" + pageParameters.getRotation() + "°，锁定比例=" + pageParameters.getLockRatio();
    }

    public static final String logDescription(EditorDraft editorDraft) {
        Intrinsics.checkNotNullParameter(editorDraft, "<this>");
        return editorDraft.getMode().getLabel() + "，第" + (editorDraft.getPage() + 1) + "页，内容" + editorDraft.getText().codePointCount(0, editorDraft.getText().length()) + "字，字体=" + CollectionsKt.joinToString$default(editorDraft.getFontChoices(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.SessionLogKt$$ExternalSyntheticLambda1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionLogKt.logDescription$lambda$0((FontChoice) obj);
            }
        }, 31, null) + "；" + logDescription(editorDraft.getParameters());
    }

    static final CharSequence logDescription$lambda$0(FontChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName() + "(权重" + it.getPriority() + "，字号" + it.getSizePercent() + "%)";
    }

    public static final String logSummary(EditorDraft editorDraft) {
        Intrinsics.checkNotNullParameter(editorDraft, "<this>");
        return editorDraft.getMode().getLabel() + "第" + (editorDraft.getPage() + 1) + "页，内容" + editorDraft.getText().codePointCount(0, editorDraft.getText().length()) + "字，字体=" + CollectionsKt.joinToString$default(editorDraft.getFontChoices(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.SessionLogKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionLogKt.logSummary$lambda$1((FontChoice) obj);
            }
        }, 31, null) + "，纸张=" + editorDraft.getParameters().getWidth() + "×" + editorDraft.getParameters().getHeight() + "mm";
    }

    static final CharSequence logSummary$lambda$1(FontChoice it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getName();
    }

    private static final LinkedHashMap<String, ? extends Object> logChanges$fields(PageParameters pageParameters) {
        return MapsKt.linkedMapOf(TuplesKt.m451to("纸张", pageParameters.getWidth() + "×" + pageParameters.getHeight() + "mm"), TuplesKt.m451to("行", Integer.valueOf(pageParameters.getRows())), TuplesKt.m451to("列", Integer.valueOf(pageParameters.getColumns())), TuplesKt.m451to("字号(%)", Integer.valueOf(pageParameters.getFontScale())), TuplesKt.m451to("字距(mm)", Float.valueOf(pageParameters.getLetterSpacing())), TuplesKt.m451to("行距(mm)", Float.valueOf(pageParameters.getRowSpacing())), TuplesKt.m451to("列距(mm)", Float.valueOf(pageParameters.getColumnSpacing())), TuplesKt.m451to("双线(mm)", Float.valueOf(pageParameters.getDoubleLine())), TuplesKt.m451to("方向", pageParameters.getDirection()), TuplesKt.m451to("首行", pageParameters.getFirstLine()), TuplesKt.m451to("缩进", Integer.valueOf(pageParameters.getIndent())), TuplesKt.m451to("旋转(°)", Integer.valueOf(pageParameters.getRotation())), TuplesKt.m451to("锁定比例", Boolean.valueOf(pageParameters.getLockRatio())), TuplesKt.m451to("连续数字同格", Boolean.valueOf(pageParameters.getKeepDigitRunsInOneCell())));
    }

    public static final String logChanges(PageParameters pageParameters, PageParameters previous) {
        Intrinsics.checkNotNullParameter(pageParameters, "<this>");
        Intrinsics.checkNotNullParameter(previous, "previous");
        LinkedHashMap<String, ? extends Object> linkedHashMapLogChanges$fields = logChanges$fields(previous);
        LinkedHashMap<String, ? extends Object> linkedHashMapLogChanges$fields2 = logChanges$fields(pageParameters);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : linkedHashMapLogChanges$fields2.entrySet()) {
            if (!Intrinsics.areEqual(linkedHashMapLogChanges$fields.get(entry.getKey()), entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            arrayList.add(str + "=" + linkedHashMapLogChanges$fields.get(str) + " → " + entry2.getValue());
        }
        return CollectionsKt.joinToString$default(arrayList, "，", null, null, 0, null, null, 62, null);
    }

    private static final LinkedHashMap<String, ? extends Object> logChanges$fields$6(final WritingEffects writingEffects) {
        return MapsKt.linkedMapOf(TuplesKt.m451to("基准线", Integer.valueOf(writingEffects.getBaseline())), TuplesKt.m451to("浮动", Integer.valueOf(writingEffects.getJitter())), TuplesKt.m451to("行首间隔", Float.valueOf(writingEffects.getLineStart())), TuplesKt.m451to("行末间隔", Float.valueOf(writingEffects.getLineEnd())), TuplesKt.m451to("字号范围", writingEffects.getSizeMin() + "–" + writingEffects.getSizeMax()), TuplesKt.m451to("间距范围", writingEffects.getSpacingMin() + "–" + writingEffects.getSpacingMax()), TuplesKt.m451to("横向缩放", writingEffects.getHorizontalMin() + "–" + writingEffects.getHorizontalMax()), TuplesKt.m451to("纵向缩放", writingEffects.getVerticalMin() + "–" + writingEffects.getVerticalMax()), TuplesKt.m451to("旋转范围", writingEffects.getRotationMin() + "–" + writingEffects.getRotationMax()), TuplesKt.m451to("自然度", Integer.valueOf(writingEffects.getNaturalness())), TuplesKt.m451to("左侧增加", Float.valueOf(writingEffects.getLeftIncrease())), TuplesKt.m451to("右侧增加", Float.valueOf(writingEffects.getRightIncrease())), TuplesKt.m451to("宽度设置字符", writingEffects.getWidthCharacters()), TuplesKt.m451to("效果种子", Integer.valueOf(writingEffects.getSeed())), TuplesKt.m451to("字体种子", Integer.valueOf(writingEffects.getFontSeed())), TuplesKt.m451to("路径模式", writingEffects.getPathMode()), TuplesKt.m451to("中文连接笔势", writingEffects.getChineseCursiveStyle()), TuplesKt.m451to("笔画连笔", writingEffects.getStrokeConnections().getEnabled() + "/" + writingEffects.getStrokeConnections().getFrequency() + "%/" + CollectionsKt.joinToString$default(writingEffects.getStrokeConnections().getRules(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.SessionLogKt$$ExternalSyntheticLambda2
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionLogKt.logChanges$fields$6$lambda$4((StrokeConnectionRule) obj);
            }
        }, 31, null)), TuplesKt.m451to("连笔", CollectionsKt.joinToString$default(CursiveLanguage.getEntries(), null, null, null, 0, null, new Function1() { // from class: com.example.xie.workbench.SessionLogKt$$ExternalSyntheticLambda3
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return SessionLogKt.logChanges$fields$6$lambda$5(writingEffects, (CursiveLanguage) obj);
            }
        }, 31, null)));
    }

    static final CharSequence logChanges$fields$6$lambda$4(StrokeConnectionRule it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getLabel();
    }

    static final CharSequence logChanges$fields$6$lambda$5(WritingEffects writingEffects, CursiveLanguage language) {
        Intrinsics.checkNotNullParameter(language, "language");
        CursiveSetting cursiveSetting = language.setting(writingEffects);
        return language.getLabel() + ":" + (cursiveSetting.getEnabled() ? "开" : "关") + "/" + cursiveSetting.getFrequency() + "%";
    }

    public static final String logChanges(WritingEffects writingEffects, WritingEffects previous) {
        Intrinsics.checkNotNullParameter(writingEffects, "<this>");
        Intrinsics.checkNotNullParameter(previous, "previous");
        LinkedHashMap<String, ? extends Object> linkedHashMapLogChanges$fields$6 = logChanges$fields$6(previous);
        LinkedHashMap<String, ? extends Object> linkedHashMapLogChanges$fields$7 = logChanges$fields$6(writingEffects);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, ? extends Object> entry : linkedHashMapLogChanges$fields$7.entrySet()) {
            if (!Intrinsics.areEqual(linkedHashMapLogChanges$fields$6.get(entry.getKey()), entry.getValue())) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        ArrayList arrayList = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry2 : linkedHashMap.entrySet()) {
            String str = (String) entry2.getKey();
            arrayList.add(str + "=" + linkedHashMapLogChanges$fields$6.get(str) + " → " + entry2.getValue());
        }
        return CollectionsKt.joinToString$default(arrayList, "，", null, null, 0, null, null, 62, null);
    }

    public static final Map<String, String> getSettingLabels() {
        return settingLabels;
    }

    public static final Map<String, String> getSheetLabels() {
        return sheetLabels;
    }
}
