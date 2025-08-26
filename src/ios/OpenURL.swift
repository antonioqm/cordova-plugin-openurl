import Foundation

@objc(OpenURL) class OpenURL: CDVPlugin {
    @objc(open:)
    func open(command: CDVInvokedUrlCommand) {
        if let urlString = command.arguments[0] as? String,
           let url = URL(string: urlString) {
            
            UIApplication.shared.open(url, options: [:]) { success in
                let pluginResult: CDVPluginResult
                if success {
                    pluginResult = CDVPluginResult(status: CDVCommandStatus_OK)
                } else {
                    pluginResult = CDVPluginResult(status: CDVCommandStatus_ERROR, messageAs: "Não foi possível abrir: \(urlString)")
                }
                self.commandDelegate.send(pluginResult, callbackId: command.callbackId)
            }
        } else {
            let pluginResult = CDVPluginResult(status: CDVCommandStatus_ERROR, messageAs: "URL inválida")
            self.commandDelegate.send(pluginResult, callbackId: command.callbackId)
        }
    }
}
