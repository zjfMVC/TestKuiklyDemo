package com.example.myapplication

import com.example.myapplication.base.BasePager
import com.example.myapplication.base.NavBar
import com.tencent.kuikly.core.annotations.Page
import com.tencent.kuikly.core.base.Color
import com.tencent.kuikly.core.base.ViewBuilder
import com.tencent.kuikly.core.base.attr.ImageUri
import com.tencent.kuikly.core.directives.vfor
import com.tencent.kuikly.core.nvi.serialization.json.JSONObject
import com.tencent.kuikly.core.reactive.handler.observableList
import com.tencent.kuikly.core.views.Image
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

@Page("Setting")
internal class SettingPage : BasePager() {
    private var list by observableList<String>()
    override fun created() {
        super.created()
        list.add("模式设置")
        list.add("故障说明")
        list.add("设备名称")
        list.add("关于设备")
    }

    override fun body(): ViewBuilder {
        val ctx = this
        return {

            NavBar {
                attr {
                    title = "更多设置"
                    rightIconShow = false
                }
            }
            vfor({ ctx.list }) { item ->
                View {
                    attr {
                        flexDirectionRow()
                        alignItemsCenter()
                        margin(top = 8f)
                        backgroundColor(Color.GRAY)
                        size(ctx.pagerData.pageViewWidth, 60f)
                    }
                    Text {
                        attr {
                            margin(left = 16f)
                            text(item)
                        }
                    }
                    View { attr { flex(1f) } }
                    Image {
                        attr {

                            size(16f, 16f)
                            margin(right = 16f)
                            resizeContain()

                            src(ImageUri.commonAssets("ic_setting_arrow.png"))
                        }
                    }
                }
            }
        }
    }
}