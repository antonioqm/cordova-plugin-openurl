package com.openurl;

import org.apache.cordova.*;
import org.json.JSONArray;
import org.json.JSONException;
import android.content.Intent;
import android.net.Uri;

public class OpenURL extends CordovaPlugin {
    @Override
    public boolean execute(String action, JSONArray args, CallbackContext callbackContext) throws JSONException {
        if ("open".equals(action)) {
            String url = args.getString(0);
            this.open(url, callbackContext);
            return true;
        }
        return false;
    }

    private void open(String url, CallbackContext callbackContext) {
        if (url != null && url.length() > 0) {
            try {
                Intent intent = new Intent(Intent.ACTION_VIEW, Uri.parse(url));
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);

                if (intent.resolveActivity(this.cordova.getActivity().getPackageManager()) != null) {
                    this.cordova.getActivity().startActivity(intent);
                    callbackContext.success();
                } else {
                    callbackContext.error("Nenhum aplicativo disponível para abrir: " + url);
                }
            } catch (Exception e) {
                callbackContext.error("Erro ao abrir: " + e.getMessage());
            }
        } else {
            callbackContext.error("URL inválida ou vazia.");
        }
    }
}
