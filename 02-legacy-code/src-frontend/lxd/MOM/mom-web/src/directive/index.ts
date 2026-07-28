/**
 * @author: lxd
 * @description: vue3 自定义指令 
*/

import drag from './drag'
const install = function (Vue: any) {
  Vue.directive('drag', drag)
}
export default install
