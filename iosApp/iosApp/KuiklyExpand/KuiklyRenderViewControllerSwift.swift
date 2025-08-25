//
//  KuiklyRenderViewControllerSwift.swift
//  iosApp
//
//  Created by 郑钧丰 on 2025/8/19.
//  Copyright © 2025 orgName. All rights reserved.
//

import UIKit
import OpenKuiklyIOSRender

class KuiklyRenderViewControllerSwift: UIViewController {

    var delegator: KuiklyRenderViewControllerBaseDelegator?
    
    var pageName: String?
    
    var pageData: [String: Any]?
    
    init(pageName: String, pageData: [String: Any]) {
        super.init(nibName: nil, bundle: nil)
        self.pageData = pageData
        delegator = KuiklyRenderViewControllerBaseDelegator.init(pageName: pageName, pageData: pageData)
        delegator?.delegate = self
    }
    
    required init?(coder: NSCoder) {
        fatalError("init(coder:) has not been implemented")
    }
    
    override func viewDidLoad() {
        super.viewDidLoad()

        // Do any additional setup after loading the view.
        self.fd_prefersNavigationBarHidden = true
        self.view.backgroundColor = .white
        self.delegator?.viewDidLoad(with: self.view)
        self.navigationController?.setNavigationBarHidden(true, animated: false)
    }
    
    override func viewDidLayoutSubviews() {
        super.viewDidLayoutSubviews()
        self.delegator?.viewDidLayoutSubviews()
    }
    
    override func viewWillAppear(_ animated: Bool) {
        super.viewWillAppear(animated)
        self.navigationController?.setNavigationBarHidden(true, animated: false)
    }
    
    override func viewDidAppear(_ animated: Bool) {
        super.viewDidAppear(animated)
        self.navigationController?.setNavigationBarHidden(true, animated: false)
    }
    
    override func viewWillDisappear(_ animated: Bool) {
        super.viewWillDisappear(animated)
        self.delegator?.viewWillDisappear()
    }
    
    override func viewDidDisappear(_ animated: Bool) {
        super.viewDidDisappear(animated)
        self.delegator?.viewDidDisappear()
    }
    
    deinit {
        NotificationCenter.default.removeObserver(self)
    }
}


extension KuiklyRenderViewControllerSwift: KuiklyRenderViewControllerBaseDelegatorDelegate {
    
    func createLoadingView() -> UIView {
        let loadingView = UIView()
        loadingView.backgroundColor = .white
        return loadingView
    }
    
    func createErrorView() -> UIView {
        let errorView = UIView()
        errorView.backgroundColor = .white
        return errorView;
    }
    
    func fetchContextCode(withPageName pageName: String, resultCallback callback: @escaping KuiklyContextCodeCallback) {
        // 返回对应framework名字
        callback("shared", nil)
    }
}

