package com.example.myapplication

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

internal class DeskModeActionSheetView :
    ComposeView<DeskModeSheetViewAttr, DeskModeActionSheetViewEvent>() {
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

    override fun createEvent(): DeskModeActionSheetViewEvent {
        return DeskModeActionSheetViewEvent()
    }

    override fun createAttr(): DeskModeSheetViewAttr {
        return DeskModeSheetViewAttr()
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
                        this@DeskModeActionSheetView.emit(DeskModeActionSheetViewEvent.CLOSE, ctx.chooseValue);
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
                        text("切换模式")
                        fontSize(16f)
                        marginTop(16f)
                        alignSelfCenter()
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


internal class DeskModeSheetViewAttr : ComposeAttr() {

}

internal class DeskModeActionSheetViewEvent : ComposeEvent() {
    fun close(handler: EventHandlerFn) {
        registerEvent(CLOSE, handler)
    }

    companion object {
        const val CLOSE = "close"
    }
}

internal fun ViewContainer<*, *>.DeskModeActionSheetViewEvent(init: DeskModeActionSheetView.() -> Unit) {
    addChild(DeskModeActionSheetView(), init)
}