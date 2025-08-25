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
import com.tencent.kuikly.core.views.Switch
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

internal class ClockActionSheetView : ComposeView<ActionSheetViewAttr, ClockActionSheetEvent>() {
    var animated: Boolean by observable(false)
    var isLock: Boolean by observable(false)
    var selectedIndex by observable(-1)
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

    override fun createEvent(): ClockActionSheetEvent {
        return ClockActionSheetEvent()
    }

    override fun createAttr(): ActionSheetViewAttr {
        return ActionSheetViewAttr()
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
                        this@ClockActionSheetView.emit(ClockActionSheetEvent.CLOSE, it);
                    }
                }
            }
            View {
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
                event {
                    click {  }
                }
                Text {
                    attr {
                        text("闹铃提醒")
                        fontSize(16f)
                        marginTop(16f)
                        alignSelfCenter()
                    }
                }
                View {
                    attr {
                        marginLeft(16f)
                        flexDirectionColumn()
                    }
                    Text {
                        attr {
                            marginTop(22f)
                            text("闹铃提醒")
                        }

                    }
                    Text {
                        attr {
                            text("当到达定时时间，蜂鸣器响5声，手控器自动唤醒")
                            marginTop(2f)
                            fontSize(12f)
                            opacity(0.4f)
                        }
                    }

                }
                Switch {
                    attr {
                        positionAbsolute()
                        right(16f)
                        top(54f)
                        isOn(ctx.isLock)

                        marginRight(16f)
                    }
                    event {
                        switchOnChanged {
                            KLog.i("switch", "$it")
                            // ctx.sendNotify("lock", it)
                            ctx.acquireModule<NotifyModule>(NotifyModule.MODULE_NAME).postNotify(
                                "BLE_OP",
                                JSONObject().apply {
                                    put("lock", it)
                                })
                        }
                    }
                }
                View {
                    attr {
                        flexDirectionRow()
                        flexWrapWrap()
                        flex(0.5f)
                        marginTop(16f)
                        marginLeft(16f)
                        marginRight(16f)

                    }
                    vforIndex({ ctx.list }) { item,index,count ->
                        View {
                            attr {
                                size((ctx.pagerData.pageViewWidth - 88) / 3f, 45f)
                                if(index==ctx.selectedIndex){
                                    backgroundColor(Color.RED)
                                }else{
                                    backgroundColor(Color.parseString16ToLong("4de0e2e7"))
                                }

                                marginTop(8f)
                                marginRight(8f)
                                allCenter()
                                borderRadius(20f)
                            }
                            event {
                                click {
                                    ctx.selectedIndex=index
                                }
                            }
                            Text {
                                attr {
                                    text(item)
                                    textAlignCenter()
                                    alignSelfCenter()
                                    if(index==ctx.selectedIndex){
                                        color(Color.WHITE)
                                    }else{
                                        color(Color.BLACK)
                                    }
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


internal class ActionSheetViewAttr : ComposeAttr() {

}

internal class ClockActionSheetEvent : ComposeEvent() {
    fun close(handler: EventHandlerFn) {
        registerEvent(CLOSE, handler)
    }

    companion object {
        const val CLOSE = "close"
    }
}

internal fun ViewContainer<*, *>.ClockActionSheetEvent(init: ClockActionSheetView.() -> Unit) {
    addChild(ClockActionSheetView(), init)
}