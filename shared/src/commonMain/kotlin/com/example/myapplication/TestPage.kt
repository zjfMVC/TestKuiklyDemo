package com.example.myapplication


import com.example.myapplication.base.ClockActionSheetEvent
import com.example.myapplication.base.LanguageActionSheetEvent

import com.example.myapplication.base.NavBar
import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Border
import com.tencent.kuikly.core.base.BorderStyle
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.base.attr.ImageUri
import com.tencent.kuikly.core.directives.vif
import com.tencent.kuikly.core.layout.Frame
import com.tencent.kuikly.core.log.KLog
import com.tencent.kuikly.core.module.CallbackRef
import com.tencent.kuikly.core.module.NotifyModule
import com.tencent.kuikly.core.module.RouterModule
import com.tencent.kuikly.core.nvi.serialization.json.JSONObject
import com.tencent.kuikly.core.pager.Pager
import com.tencent.kuikly.core.reactive.handler.observable
import com.tencent.kuikly.core.views.Image
import com.tencent.kuikly.core.views.Modal
import com.tencent.kuikly.core.views.Switch
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

@Page("test")
class TestPage : Pager() {
    companion object {

        private const val VIEW_PADDING = 15.0f
        private const val VIEW_SPACING = 2

    }

    lateinit var eventCallbackRef: CallbackRef
    private var viewWidth: Float by observable(0.0f)
    var heightValue: Int by observable(0)
    var isLock: Boolean by observable(false)
    var showAlarmDialog: Boolean by observable(false)
    var showLanguageDialog: Boolean by observable(false)
    var showDeskModeDialog: Boolean by observable(false)
    var diyModeSelectedIndex:Int by observable(0)
    override fun body(): ViewBuilder {
        val ctx = this
        return {
            attr {
                flexDirectionColumn()

                backgroundColor(Color.WHITE)
            }
            Image {
                attr {
                    absolutePosition(0f, 0f, 0f, 0f)
                    src(ImageUri.commonAssets("device_home_bg.png"))
                }
            }
            NavBar {
                attr {
                    title = "设备管理页"
                }
                event {
                    onClick {

                        ctx.acquireModule<RouterModule>(RouterModule.MODULE_NAME).closePage()
                        KLog.i("333333", "点击")
                    }
                    onRightClick {
                        ctx.acquireModule<RouterModule>(RouterModule.MODULE_NAME)
                            .openPage("Setting", JSONObject().apply {
                                put("fromFirstPage", "heihei")
                            })
                    }
                }
            }
            View {
                attr { flexDirectionRow() }
                Image {
                    attr {
                        margin(top = 25f, left = 20f)
                        size(210f, 245f)
                        resizeContain()
                        src(ImageUri.commonAssets("bg_desk_top.png"))
                    }


                }
                Image {
                    attr {
                        positionAbsolute()
                        top(20f)
                        bottom(0f)
                        size(210f, 245f)
                        margin(left = 20f)
                        resizeContain()
                        src(ImageUri.commonAssets("bg_desk_bottom.png"))
                    }

                }
                View {
                    attr {
                        flex(1f)
                    }
                }
                View {
                    attr {
                        marginRight(24f)
                        top(63f)
                        flexDirectionColumn()
                    }
                    Text {
                        attr {
                            right(32f)
                            text("当前高度")
                            color(Color.parseString16ToLong("ff98A2AC"))
                        }
                    }
                    Text {
                        attr {

                            text("${ctx.heightValue}cm")
                            fontSize(28f)
                        }
                    }
                    Image {

                        attr {
                            marginTop(24f)

                            size(54f, 54f)
                            src(ImageUri.commonAssets("device_home_deup.png"))
                        }
                        event {
                            click {
                                ctx.sendNotify("height", "rise")
                            }
                        }
                    }
                    Image {

                        attr {

                            size(
                                54f,
                                54f
                            )
                            src(ImageUri.commonAssets("device_home_defooter.png"))
                        }
                        event {
                            click {
                                ctx.sendNotify("height", "down")
                            }
                        }
                    }
                }
            }
            View {
                attr {
                    flexDirectionRow()

                    size(ctx.pagerData.pageViewWidth, 80f)
                    margin(left = VIEW_PADDING, right = VIEW_PADDING)
                }
                View {
                    attr {

                        size(ctx.viewWidth, 80f)
                        marginRight(VIEW_SPACING.toFloat())
                        backgroundColor(Color.WHITE)
                        flexDirectionRow()
                        borderRadius(8f)
                    }
                    event {
                        click {
                            ctx.showDeskModeDialog = true
                        }
                    }
                    Image {
                        attr {
                            alignSelfCenter()
                            marginLeft(24f)
                            size(32f, 32f)
                            resizeContain()
                            src(ImageUri.commonAssets("desk_device_home_mode.png"))
                        }
                    }
                    View {
                        attr {
                            marginLeft(2f)
                            flexDirectionColumn()
                        }
                        Text {
                            attr {
                                marginTop(22f)
                                text("切换模式")
                            }
                        }
                        Text {
                            attr {
                                text("智能模式")
                                marginTop(2f)
                                fontSize(12f)
                                opacity(0.4f)
                            }
                        }
                        vif({ ctx.showDeskModeDialog }) {
                            Modal {
                                DeskModeActionSheetViewEvent {
                                    event {
                                        close {
                                            ctx.showDeskModeDialog = false
                                        }
                                    }
                                }
                            }
                        }

                    }
                }
                View {
                    attr {

                        size(ctx.viewWidth, 80f)
                        marginLeft(VIEW_SPACING.toFloat())
                        backgroundColor(Color.WHITE)
                        borderRadius(8f)
                        flexDirectionRow()
                    }
                    event {
                        click {
                            ctx.showAlarmDialog = true
                        }
                    }
                    Image {
                        attr {
                            alignSelfCenter()
                            marginLeft(24f)
                            size(32f, 32f)
                            resizeContain()
                            src(ImageUri.commonAssets("desk_device_home_sound.png"))
                        }
                    }
                    View {
                        attr {
                            marginLeft(2f)
                            flexDirectionColumn()
                        }
                        Text {
                            attr {
                                marginTop(22f)
                                text("闹钟提醒")
                            }
                        }
                        Text {
                            attr {
                                text("已开启")
                                marginTop(2f)
                                fontSize(12f)
                                opacity(0.4f)
                            }
                        }

                        vif({ ctx.showAlarmDialog }) {
                            Modal {
                                ClockActionSheetEvent {
                                    event {
                                        close {
                                            ctx.showAlarmDialog = false
                                            KLog.i("close", it.toString())
                                        }
                                    }
                                }
                            }
                        }

                    }
                }
            }
            View {
                attr {
                    marginTop(12f)

                    margin(left = VIEW_PADDING, right = VIEW_PADDING)
                    size(ctx.pagerData.pageViewWidth - VIEW_PADDING * 2, 80f)
                    backgroundColor(Color.WHITE)
                    flexDirectionRow()
                    borderRadius(8f)
                }
                event {
                    click {
                        ctx.showLanguageDialog = true
                    }
                }
                Image {
                    attr {
                        size(36f, 36f)
                        alignSelfCenter()
                        marginLeft(24f)
                        src(ImageUri.commonAssets("desk_device_home_lanuage.png"))
                    }
                }
                View {
                    attr {
                        marginLeft(2f)
                        flexDirectionColumn()
                    }

                    Text {
                        attr {
                            marginTop(22f)
                            text("语言切换")
                        }

                    }
                    Text {
                        attr {
                            text("快速切换电动桌语言")
                            marginTop(2f)
                            fontSize(12f)
                            opacity(0.4f)
                        }
                    }
                    vif({ ctx.showLanguageDialog }) {
                        Modal {
                            LanguageActionSheetEvent {
                                event {
                                    close {
                                        ctx.showLanguageDialog = false
                                        KLog.i("close", it.toString())
                                    }
                                }
                            }
                        }
                    }
                }
            }
            View {
                attr {
                    marginTop(12f)

                    margin(left = VIEW_PADDING, right = VIEW_PADDING)
                    size(ctx.pagerData.pageViewWidth - VIEW_PADDING * 2, 80f)
                    backgroundColor(Color.WHITE)
                    flexDirectionRow()
                    borderRadius(8f)
                }
                Image {
                    attr {
                        size(36f, 36f)
                        alignSelfCenter()
                        marginLeft(24f)
                        src(ImageUri.commonAssets("desk_device_home_lock.png"))
                    }
                }
                View {
                    attr {
                        marginLeft(2f)
                        flexDirectionColumn()
                    }
                    Text {
                        attr {
                            marginTop(22f)
                            text("童锁")
                        }

                    }
                    Text {
                        attr {
                            text("锁定后智能电动升降桌不可升降")
                            marginTop(2f)
                            fontSize(12f)
                            opacity(0.4f)
                        }
                    }

                }
                View {
                    attr { flex(1f) }
                }
                Switch {
                    attr {
                        isOn(ctx.isLock)
                        alignSelfCenter()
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
            }
            View {
                attr {
                    marginTop(12f)
                    justifyContentSpaceEvenly()
                    margin(left = VIEW_PADDING, right = VIEW_PADDING)
                    size(ctx.pagerData.pageViewWidth - VIEW_PADDING * 2, 91f)
                    backgroundColor(Color.WHITE)
                    flexDirectionRow()
                    borderRadius(50f)
                }
                View {
                    attr {
                        if(ctx.diyModeSelectedIndex==1){
                            border(Border(2f, BorderStyle.SOLID, Color(Color.parseString16ToLong("ffF6C57F"))))
                        }else{
                            border(Border(2f, BorderStyle.SOLID, Color.TRANSPARENT))
                        }
                        borderRadius(8f)
                        size(80f, 80f)
                        alignSelfCenter()
                        allCenter()
                    }
                    Image {
                        attr {
                            size(60f, 60f)
                            alignSelfCenter()
                            src(ImageUri.commonAssets("sittingposture_1.png"))

                        }
                    }
                    event {
                        click {
                            ctx.diyModeSelectedIndex=1
                        }
                    }
                }
                View {
                    attr {
                        if(ctx.diyModeSelectedIndex==2){
                            border(Border(2f, BorderStyle.SOLID, Color(Color.parseString16ToLong("ff74B0F1"))))
                        }else{
                            border(Border(2f, BorderStyle.SOLID, Color.TRANSPARENT))
                        }

                        borderRadius(8f)
                        size(80f, 80f)
                        alignSelfCenter()
                        allCenter()
                    }
                    Image {
                        attr {
                            size(60f, 60f)
                            alignSelfCenter()
                            src(ImageUri.commonAssets("sittingposture_2.png"))
                        }
                    }
                    event {
                        click {
                            ctx.diyModeSelectedIndex=2
                        }
                    }
                }
                View {
                    attr {
                        if(ctx.diyModeSelectedIndex==3){
                            border(Border(2f, BorderStyle.SOLID, Color(Color.parseString16ToLong("ff7F9DEF"))))
                        }else{
                            border(Border(2f, BorderStyle.SOLID, Color.TRANSPARENT))
                        }
                        borderRadius(8f)
                        size(80f, 80f)
                        alignSelfCenter()
                        allCenter()
                    }
                    event {
                        click {
                            ctx.diyModeSelectedIndex=3
                        }
                    }
                    Image {
                        attr {
                            size(60f, 60f)
                            alignSelfCenter()
                            src(ImageUri.commonAssets("sittingposture_3.png"))
                        }
                    }
                }
            }
        }
    }

    fun sendNotify(opName: String, value: Any?) {
        acquireModule<NotifyModule>(NotifyModule.MODULE_NAME).postNotify(
            "BLE_OP",
            JSONObject().apply {
                put(opName, value)
            })
    }

    override fun created() {
        super.created()
        eventCallbackRef =
            acquireModule<NotifyModule>(NotifyModule.MODULE_NAME).addNotify("BleData") { data ->
                var isLockData = data?.opt("isLock")
                var heightValue = data?.opt("heightValue")
                isLockData?.let {
                    this.isLock = it as Boolean
                }
                heightValue?.let {
                    this.heightValue = it as Int
                }
                KLog.i("TestPage", "$data ${this.heightValue}")
            }
    }

    override fun pageWillDestroy() {
        super.pageWillDestroy()
        acquireModule<NotifyModule>(NotifyModule.MODULE_NAME).removeNotify(
            "BleData",
            eventCallbackRef
        )
    }

    override fun layoutFrameDidChanged(frame: Frame) {
        super.layoutFrameDidChanged(frame)
        updateViewWidth(frame.width)
    }

    private fun updateViewWidth(containerWidth: Float) {

        viewWidth = (containerWidth - VIEW_PADDING * 2 - VIEW_SPACING) / 2
    }
}
