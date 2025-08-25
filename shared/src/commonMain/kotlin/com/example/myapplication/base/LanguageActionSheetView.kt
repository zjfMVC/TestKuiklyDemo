package com.example.myapplication.base

import com.tencent.kuikly.core.base.Animation
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ComposeView
import com.tencent.kuikly.core.base.ComposeAttr
import com.tencent.kuikly.core.base.ComposeEvent
import com.tencent.kuikly.core.base.Translate
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.base.ViewContainer
import com.tencent.kuikly.core.base.event.EventHandlerFn
import com.tencent.kuikly.core.directives.vforIndex
import com.tencent.kuikly.core.log.KLog
import com.tencent.kuikly.core.module.NotifyModule
import com.tencent.kuikly.core.nvi.serialization.json.JSONObject
import com.tencent.kuikly.core.reactive.handler.observable
import com.tencent.kuikly.core.reactive.handler.observableList
import com.tencent.kuikly.core.views.ScrollPicker
import com.tencent.kuikly.core.views.Switch
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View
import com.tencent.kuikly.core.views.compose.Button

internal class LanguageActionSheetView :
    ComposeView<LanguageActionSheetViewAttr, LanguageActionSheetEvent>() {
    var animated: Boolean by observable(false)
    private var chooseIdx: Int by observable(0)
    private var chooseValue: String by observable("")
    var didFirstLayout = false
    private var list by observableList<String>()
    override fun created() {
        super.created()
        list.add("30分钟")
        list.add("60分钟")
        list.add("90分钟")
        list.add("120分钟")
        list.add("150分钟")
    }

    override fun createEvent(): LanguageActionSheetEvent {
        return LanguageActionSheetEvent()
    }

    override fun createAttr(): LanguageActionSheetViewAttr {
        return LanguageActionSheetViewAttr()
    }

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            attr {
                absolutePosition(0f, 0f, 0f, 0f)
                justifyContentFlexEnd()
                if (ctx.animated) {
                    backgroundColor(Color(0, 0, 0, 0.5f))
                } else {
                    backgroundColor(Color(0, 0, 0, 0f))
                }
                animation(Animation.springEaseIn(0.5f, 0.92f, 1f), ctx.animated)
                padding(16f)

            }
            event {
                click {
                    ctx.animated = false
                }
                animationCompletion {
                    if (!ctx.animated) {
                        KLog.i("ActionSheetView", "animationCompletion $it")
                        this@LanguageActionSheetView.emit(LanguageActionSheetEvent.CLOSE, ctx.chooseValue);
                    }
                }
            }
            View {
                event {
                    click {  }
                }
                attr {

                    backgroundColor(Color.WHITE)
                    paddingBottom(30f)
                    borderRadius(16f)
                    if (ctx.animated) {
                        transform(Translate(0f, 0f))
                    } else {
                        transform(Translate(0f, 1f))
                    }
                    animation(Animation.springEaseIn(0.5f, 0.92f, 1f), ctx.animated)
                }
                Text {
                    attr {
                        text("语言切换")
                        fontSize(16f)
                        marginTop(16f)
                        alignSelfCenter()
                    }
                }
                ScrollPicker(
                    arrayOf(
                        "中文",
                        "英文",
                        "法语",
                        "德语",
                        "荷兰语",
                        "意大利语",
                        "西班牙语",
                        "波兰语"
                    )
                ) {
                    attr {
                        borderRadius(8f)
                        itemWidth = 100f
                        itemHeight = 40f
                        countPerScreen = 5
                        itemBackGroundColor = Color.TRANSPARENT
                        itemTextColor = Color.BLACK
                        alignSelfCenter()

                    }
                    event {
                        dragEndEvent { centerValue, centerItemIndex ->
                            ctx.chooseIdx = centerItemIndex
                            ctx.chooseValue = centerValue
                        }
                    }
                }
                View {
                    attr {
                        flexDirectionRow()
                       marginTop(8f)
                    }
                    Button {

                        attr {
                            titleAttr { text("取消") }
                            size((ctx.pagerData.pageViewWidth - 80) / 2f, 45f)
                            marginRight(16f)
                            marginLeft(16f)
                            borderRadius(20f)
                            backgroundColor(Color.parseString16ToLong("4de0e2e7"))
                        }
                        event {
                            click {
                                ctx.animated = false
                            }
                            animationCompletion {
                                if (!ctx.animated) {
                                    KLog.i("ActionSheetView", "animationCompletion $it")
                                    this@LanguageActionSheetView.emit(LanguageActionSheetEvent.CLOSE, ctx.chooseValue);
                                }
                            }
                        }
                    }
                    Button {

                        attr {
                            titleAttr {
                                text("确定")
                                color(Color.WHITE)
                            }
                            marginRight(16f)
                            size((ctx.pagerData.pageViewWidth - 80) / 2f, 45f)
                            backgroundColor(Color.RED)
                            borderRadius(20f)

                        }
                        event {
                            click {
                                ctx.animated = false
                            }
                            animationCompletion {
                                if (!ctx.animated) {
                                    KLog.i("ActionSheetView", "animationCompletion $it")
                                    this@LanguageActionSheetView.emit(LanguageActionSheetEvent.CLOSE, ctx.chooseValue);
                                }
                            }
                        }
                    }
                }
            }


        }
    }

    override fun viewDidLayout() {
        super.viewDidLayout()
        animated = true
    }
}


internal class LanguageActionSheetViewAttr : ComposeAttr() {

}

internal class LanguageActionSheetEvent : ComposeEvent() {
    fun close(handler: EventHandlerFn) {
        registerEvent(CLOSE, handler)
    }

    companion object {
        const val CLOSE = "close"
    }
}

internal fun ViewContainer<*, *>.LanguageActionSheetEvent(init: LanguageActionSheetView.() -> Unit) {
    addChild(LanguageActionSheetView(), init)
}