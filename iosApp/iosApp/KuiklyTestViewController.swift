//
//  KuiklyTestViewController.swift
//  iosApp
//
//  Created by 郑钧丰 on 2025/8/19.
//  Copyright © 2025 orgName. All rights reserved.
//

import UIKit

class KuiklyTestViewController: KuiklyRenderViewControllerSwift {

    override func viewDidLoad() {
        super.viewDidLoad()

        // Do any additional setup after loading the view.
    }
    
    override func viewWillAppear(_ animated: Bool) {
        super.viewWillAppear(animated)
        self.setupD07KuiklyDeviceNotify()
    }
    
    override func viewDidAppear(_ animated: Bool) {
        super.viewDidAppear(animated)
        self.fd_interactivePopDisabled = true
    }
    
    override func viewWillDisappear(_ animated: Bool) {
        super.viewWillDisappear(animated)
        self.fd_interactivePopDisabled = false
    }
    
    override func viewDidDisappear(_ animated: Bool) {
        super.viewDidDisappear(animated)
        self.removeD07KuiklyNotify()
        NotificationCenter.default.removeObserver(self)
    }
    
    //MARK: Kuikly跨平台相关
    func setupD07KuiklyDeviceNotify() {
        let ble_op_notifyName = Notification.Name("BLE_OP")
        NotificationCenter.default.addObserver(forName: ble_op_notifyName, object: nil, queue: nil) {
            [weak self] notify in
            guard let `self` = self else { return }
            NSLog("收到来自Kuikly侧事件通知名为：\(notify.name)")
            if let message = notify.userInfo as? Dictionary<String, Any> {
                if message.keys.contains(where: {$0 == "sendValue"}) {
                    NSLog("收到来自Kuikly侧传递参数为sendValue")
                    let sendValue = message["sendValue"] as! String
                    let hexStr: String = self.jsonStringToHexString(sendValue) ?? ""
                    NSLog("sendValue-----\(hexStr)")
                }
            }
        }
        
        let ble_op_list_notifyName = Notification.Name("BLE_OP_LIST")
        NotificationCenter.default.addObserver(forName: ble_op_list_notifyName, object: nil, queue: nil) {
            [weak self] notify in
            guard let `self` = self else { return }
            NSLog("收到来自Kuikly侧事件通知名为：\(notify.name)")
            if let message = notify.userInfo as? Dictionary<String, Any> {
                if message.keys.contains(where: {$0 == "sendValueArray"}) {
                    NSLog("收到来自Kuikly侧传递参数为sendValueArray")
                    let sendValues = message["sendValueArray"] as! [String]
                    NSLog("\(sendValues)")
                    for i in sendValues.indices {
                        let sendValue = sendValues[i]
                        let hexStr: String = self.jsonStringToHexString(sendValue) ?? ""
                        NSLog("sendValue_\(i)-----\(hexStr)")
                    }
                }
            }
        }
    }
    
    func jsonStringToHexString(_ jsonString: String) -> String? {
        // 将 JSON 字符串转换为 Data 对象
        guard let data = jsonString.data(using: .utf8) else {
            return nil
        }
        
        // 解析 JSON 数据为整数数组
        do {
            let numbers = try JSONDecoder().decode([Int].self, from: data)
            var hexString = ""
            
            for number in numbers {
                // 将数字转换为无符号 8 位整数，处理负数情况
                let unsignedNumber = UInt8(truncatingIfNeeded: number)
                // 转换为 16 进制字符串并补零
                hexString += String(format: "%02x", unsignedNumber)
            }
            
            return hexString
        } catch {
            print("JSON 解析错误: (error)")
            return nil
        }
    }
    
    func removeD07KuiklyNotify () {
        let ble_op_notifyName = Notification.Name("BLE_OP")
        NotificationCenter.default.removeObserver(self, name: ble_op_notifyName, object: nil)
        
        let ble_op_list_notifyName = Notification.Name("BLE_OP_LIST")
        NotificationCenter.default.removeObserver(self, name: ble_op_list_notifyName, object: nil)
    }
}
