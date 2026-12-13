package com.example.xie.workbench;

import androidx.compose.foundation.interaction.MutableInteractionSource;
import androidx.compose.foundation.layout.SizeKt;
import androidx.compose.foundation.lazy.LazyItemScope;
import androidx.compose.foundation.lazy.LazyListScope;
import androidx.compose.foundation.text.KeyboardActions;
import androidx.compose.foundation.text.KeyboardOptions;
import androidx.compose.material3.OutlinedTextFieldKt;
import androidx.compose.material3.TextFieldColors;
import androidx.compose.p000ui.Modifier;
import androidx.compose.p000ui.graphics.Shape;
import androidx.compose.p000ui.platform.TestTagKt;
import androidx.compose.p000ui.text.TextStyle;
import androidx.compose.p000ui.text.input.KeyboardType;
import androidx.compose.p000ui.text.input.PlatformImeOptions;
import androidx.compose.p000ui.text.input.VisualTransformation;
import androidx.compose.p000ui.text.intl.LocaleList;
import androidx.compose.runtime.Composer;
import androidx.compose.runtime.ComposerKt;
import androidx.compose.runtime.RecomposeScopeImplKt;
import androidx.compose.runtime.internal.ComposableLambda;
import androidx.compose.runtime.internal.ComposableLambdaKt;
import androidx.compose.runtime.snapshots.SnapshotStateMap;
import com.example.xie.workbench.localization.LocalizedUiKt;
import com.example.xie.workbench.machine.BoardParameter;
import com.example.xie.workbench.machine.MachineConnectionState;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: BoardSettingsScreen.kt */
@Metadata(m443d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007¢\u0006\u0002\u0010\u0004¨\u0006\u0005"}, m444d2 = {"BoardSettingsScreen", "", "state", "Lcom/example/xie/workbench/WorkbenchState;", "(Lcom/example/xie/workbench/WorkbenchState;Landroidx/compose/runtime/Composer;I)V", "app"}, m445k = 2, m446mv = {2, 2, 0}, m448xi = 48)
/* loaded from: classes2.dex */
public final class BoardSettingsScreenKt {
    static final Unit BoardSettingsScreen$lambda$22(WorkbenchState workbenchState, int i, Composer composer, int i2) {
        BoardSettingsScreen(workbenchState, composer, RecomposeScopeImplKt.updateChangedFlags(i | 1));
        return Unit.INSTANCE;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0075, code lost:
    
        if (r5 == androidx.compose.runtime.Composer.INSTANCE.getEmpty()) goto L29;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void BoardSettingsScreen(final com.example.xie.workbench.WorkbenchState r40, androidx.compose.runtime.Composer r41, final int r42) {
        /*
            Method dump skipped, instructions count: 1629
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.example.xie.workbench.BoardSettingsScreenKt.BoardSettingsScreen(com.example.xie.workbench.WorkbenchState, androidx.compose.runtime.Composer, int):void");
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$11$lambda$8$lambda$7(MachineConnectionState machineConnectionState) {
        if (machineConnectionState != null) {
            machineConnectionState.readBoardParameters();
        }
        return Unit.INSTANCE;
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$11$lambda$10$lambda$9(MachineConnectionState machineConnectionState, SnapshotStateMap snapshotStateMap) {
        if (machineConnectionState != null) {
            machineConnectionState.saveBoardParameters(snapshotStateMap.toMap());
        }
        return Unit.INSTANCE;
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$13$lambda$12(WorkbenchState workbenchState) {
        workbenchState.navigate(Route.DEVICE_DETAIL);
        return Unit.INSTANCE;
    }

    static final Unit BoardSettingsScreen$lambda$21$lambda$20$lambda$19(final List list, final SnapshotStateMap snapshotStateMap, final boolean z, final Map map, LazyListScope LazyColumn) {
        Intrinsics.checkNotNullParameter(LazyColumn, "$this$LazyColumn");
        final Function1 function1 = new Function1() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$$ExternalSyntheticLambda0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return BoardSettingsScreenKt.BoardSettingsScreen$lambda$21$lambda$20$lambda$19$lambda$15((BoardParameter) obj);
            }
        };
        final C1134x9790a452 c1134x9790a452 = new Function1() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$1
            @Override // kotlin.jvm.functions.Function1
            public final Void invoke(BoardParameter boardParameter) {
                return null;
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                return invoke((BoardParameter) obj);
            }
        };
        LazyColumn.items(list.size(), new Function1<Integer, Object>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$2
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, new Function1<Integer, Object>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$3
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Object invoke(Integer num) {
                return invoke(num.intValue());
            }

            public final Object invoke(int i) {
                return Function1.this.invoke(list.get(i));
            }
        }, ComposableLambdaKt.composableLambdaInstance(802480018, true, new Function4<LazyItemScope, Integer, Composer, Integer, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$lambda$21$lambda$20$lambda$19$$inlined$items$default$4
            @Override // kotlin.jvm.functions.Function4
            public /* bridge */ /* synthetic */ Unit invoke(LazyItemScope lazyItemScope, Integer num, Composer composer, Integer num2) {
                invoke(lazyItemScope, num.intValue(), composer, num2.intValue());
                return Unit.INSTANCE;
            }

            public final void invoke(LazyItemScope lazyItemScope, int i, Composer composer, int i2) {
                int i3;
                ComposerKt.sourceInformation(composer, "CN(it)178@8834L22:LazyDsl.kt#428nma");
                if ((i2 & 6) == 0) {
                    i3 = i2 | (composer.changed(lazyItemScope) ? 4 : 2);
                } else {
                    i3 = i2;
                }
                if ((i2 & 48) == 0) {
                    i3 |= composer.changed(i) ? 32 : 16;
                }
                boolean z2 = false;
                if (!composer.shouldExecute((i3 & 147) != 146, i3 & 1)) {
                    composer.skipToGroupEnd();
                    return;
                }
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventStart(802480018, i3, -1, "androidx.compose.foundation.lazy.items.<anonymous> (LazyDsl.kt:178)");
                }
                final BoardParameter boardParameter = (BoardParameter) list.get(i);
                composer.startReplaceGroup(-416105898);
                ComposerKt.sourceInformation(composer, "CN(row)*43@2607L22,46@2808L65,43@2561L523:BoardSettingsScreen.kt#o00eoc");
                String str = (String) snapshotStateMap.get(Integer.valueOf(boardParameter.getNumber()));
                if (str == null) {
                    str = "";
                }
                ComposableLambda composableLambda = null;
                Modifier testTag = TestTagKt.testTag(SizeKt.fillMaxWidth$default(Modifier.INSTANCE, 0.0f, 1, null), "board_value_" + boardParameter.getNumber());
                if (z && boardParameter.getEditable()) {
                    z2 = true;
                }
                KeyboardOptions keyboardOptions = new KeyboardOptions(0, (Boolean) null, KeyboardType.INSTANCE.m7833getDecimalPjHm6EE(), 0, (PlatformImeOptions) null, (Boolean) null, (LocaleList) null, 123, (DefaultConstructorMarker) null);
                boolean containsKey = map.containsKey(Integer.valueOf(boardParameter.getNumber()));
                final String str2 = (String) map.get(Integer.valueOf(boardParameter.getNumber()));
                if (str2 == null) {
                    composer.startReplaceGroup(-415638885);
                } else {
                    composer.startReplaceGroup(-415638884);
                    ComposerKt.sourceInformation(composer, "*48@3059L23");
                    composableLambda = ComposableLambdaKt.rememberComposableLambda(1064227141, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$1$4$1$2$1$1
                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                            invoke(composer2, num.intValue());
                            return Unit.INSTANCE;
                        }

                        public final void invoke(Composer composer2, int i4) {
                            ComposerKt.sourceInformation(composer2, "C48@3060L21:BoardSettingsScreen.kt#o00eoc");
                            if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                                composer2.skipToGroupEnd();
                                return;
                            }
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventStart(1064227141, i4, -1, "com.example.xie.workbench.BoardSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BoardSettingsScreen.kt:48)");
                            }
                            String str3 = str2;
                            if (str3 == null) {
                                str3 = "";
                            }
                            LocalizedUiKt.m8673UiTextIbK3jfQ(str3, null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer2, 0, 0, 262142);
                            if (ComposerKt.isTraceInProgress()) {
                                ComposerKt.traceEventEnd();
                            }
                        }
                    }, composer, 54);
                }
                composer.endReplaceGroup();
                ComposableLambda composableLambda2 = composableLambda;
                ComposerKt.sourceInformationMarkerStart(composer, -13421800, "CC(remember):BoardSettingsScreen.kt#9igjgp");
                boolean changed = composer.changed(snapshotStateMap) | composer.changed(boardParameter);
                Object rememberedValue = composer.rememberedValue();
                if (changed || rememberedValue == Composer.INSTANCE.getEmpty()) {
                    final SnapshotStateMap snapshotStateMap2 = snapshotStateMap;
                    rememberedValue = (Function1) new Function1<String, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$1$4$1$2$2$1
                        @Override // kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str3) {
                            invoke2(str3);
                            return Unit.INSTANCE;
                        }

                        /* renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2(String it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            snapshotStateMap2.put(Integer.valueOf(boardParameter.getNumber()), it);
                        }
                    };
                    composer.updateRememberedValue(rememberedValue);
                }
                ComposerKt.sourceInformationMarkerEnd(composer);
                OutlinedTextFieldKt.OutlinedTextField(str, (Function1<? super String, Unit>) rememberedValue, testTag, z2, false, (TextStyle) null, (Function2<? super Composer, ? super Integer, Unit>) ComposableLambdaKt.rememberComposableLambda(1871402760, true, new Function2<Composer, Integer, Unit>() { // from class: com.example.xie.workbench.BoardSettingsScreenKt$BoardSettingsScreen$1$4$1$2$3
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Composer composer2, Integer num) {
                        invoke(composer2, num.intValue());
                        return Unit.INSTANCE;
                    }

                    public final void invoke(Composer composer2, int i4) {
                        ComposerKt.sourceInformation(composer2, "C46@2830L23,46@2809L63:BoardSettingsScreen.kt#o00eoc");
                        if (!composer2.shouldExecute((i4 & 3) != 2, i4 & 1)) {
                            composer2.skipToGroupEnd();
                            return;
                        }
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventStart(1871402760, i4, -1, "com.example.xie.workbench.BoardSettingsScreen.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (BoardSettingsScreen.kt:46)");
                        }
                        LocalizedUiKt.m8673UiTextIbK3jfQ(BoardParameter.this.getKey() + " · " + LocalizedUiKt.uiText(BoardParameter.this.getDescription(), composer2, 0), null, 0L, 0L, null, null, null, 0L, null, null, 0L, 0, false, 0, 0, null, null, false, composer2, 0, 12582912, 131070);
                        if (ComposerKt.isTraceInProgress()) {
                            ComposerKt.traceEventEnd();
                        }
                    }
                }, composer, 54), (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) null, (Function2<? super Composer, ? super Integer, Unit>) composableLambda2, containsKey, (VisualTransformation) null, keyboardOptions, (KeyboardActions) null, true, 0, 0, (MutableInteractionSource) null, (Shape) null, (TextFieldColors) null, composer, 1572864, 12779520, 0, 8212400);
                composer.endReplaceGroup();
                if (ComposerKt.isTraceInProgress()) {
                    ComposerKt.traceEventEnd();
                }
            }
        }));
        return Unit.INSTANCE;
    }

    static final Object BoardSettingsScreen$lambda$21$lambda$20$lambda$19$lambda$15(BoardParameter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Integer.valueOf(it.getNumber());
    }
}
