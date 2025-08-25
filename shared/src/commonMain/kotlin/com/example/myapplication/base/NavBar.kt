package com.example.myapplication.base

import com.tencent.kuikly.core.base.*
import com.tencent.kuikly.core.base.attr.ImageUri
import com.tencent.kuikly.core.module.RouterModule
import com.tencent.kuikly.core.views.Image
import com.tencent.kuikly.core.views.Text
import com.tencent.kuikly.core.views.View

internal class NavBarView : ComposeView<NavBarViewAttr, NavBarViewEvent>() {

    override fun createEvent(): NavBarViewEvent {
        return NavBarViewEvent()
    }

    override fun createAttr(): NavBarViewAttr {
        return NavBarViewAttr()
    }

    override fun body(): ViewBuilder {
        val ctx = this
        return {
            View {
                attr {
                    size(pagerData.pageViewWidth,44f)
                    marginTop(pagerData.statusBarHeight)
                    allCenter()
                    backgroundColor(Color.TRANSPARENT)
                }
                Image {
                    attr {
                        size(16f,16f)
                        src(BASE_64)
                        resizeContain()
                        absolutePosition(left = 15f, top =  (44f - 16f) / 2)
                    }
                    event {
                        click {
                            if(ctx.event.finishClickHandler==null){
                                ctx.acquireModule<RouterModule>(RouterModule.MODULE_NAME).closePage()
                            }else{
                                ctx.event.finishClickHandler?.invoke()
                            }

                        }
                    }
                }
                Image {
                    attr {
                        size(16f,16f)
                        src(ImageUri.commonAssets("ic_d04_more.png"))
                        resizeContain()
                        absolutePosition(right = 15f, top =  (44f - 16f) / 2)
                        visibility(ctx.attr.rightIconShow)
                    }
                    event {
                        click {
                            ctx.event.rightClickHandler?.invoke()
                        }
                    }
                }
                Text {
                    attr {
                        fontWeightBold()
                        fontSize(16f)
                        text(ctx.attr.title)
                    }
                }
            }
        }

    }
    companion object {
        private const val BASE_64 = "data:image/png;base64,iVBORw0KGgoAAAANSUhEUgAAAAsAAAASBAMAAAB/WzlGAAAAElBMVEUAAAAAAAAAAAAAAAAAAAAAAADgKxmiAAAABXRSTlMAIN/PELVZAGcAAAAkSURBVAjXYwABQTDJqCQAooSCHUAcVROCHBiFECTMhVoEtRYA6UMHzQlOjQIAAAAASUVORK5CYII="
    }
}


internal class NavBarViewAttr : ComposeAttr() {
    var title = ""
    var rightIconShow=true
}

internal class NavBarViewEvent : ComposeEvent() {
    var finishClickHandler: (() -> Unit)? = null
    var rightClickHandler: (() -> Unit)? = null

    fun onClick(handler: () -> Unit) {
        finishClickHandler = handler
    }
    fun onRightClick(handler: () -> Unit) {
        rightClickHandler = handler
    }
}

internal fun ViewContainer<*, *>.NavBar(init: NavBarView.() -> Unit) {
    addChild(NavBarView(), init)
}
