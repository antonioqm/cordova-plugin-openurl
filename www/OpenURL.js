var exec = require('cordova/exec');

exports.open = function (url, success, error) {
    exec(success, error, 'OpenURL', 'open', [url]);
};
