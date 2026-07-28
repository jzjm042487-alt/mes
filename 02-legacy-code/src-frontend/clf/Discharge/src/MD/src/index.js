// 1.引入需要的模块
import * as XLSX from "xlsx";
/**====默认的逻辑功能====**/
(function (global, factory) {
  typeof exports === 'object' && typeof module !== 'undefined' ? module.exports = factory :
    typeof define === 'function' && define.amd ? define(factory) :
      (global = typeof globalThis !== 'undefined' ? globalThis : global || self, global.mymodule = factory);
})(this, (function () {
  var mymodule = {};
  function extend(to, _from) {
    for (var key in _from) {
      to[key] = _from[key];
    }
    return to;
  }
  var vca = {
    // 声明需要的模块
    XLSX: XLSX,
  }
  extend(mymodule, vca)
  return mymodule;
})())
