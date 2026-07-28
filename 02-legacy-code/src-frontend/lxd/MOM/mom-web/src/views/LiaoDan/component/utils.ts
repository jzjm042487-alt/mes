import { deepClone } from '@/utils/tool'
import { DrawItem } from '../types/liaodan'
import { v4 as uuidv4 } from 'uuid';

// 默认参数模板
export const drawTemp: DrawItem = {
  id: "",
  type: "rect",//类型 rect 次大屏  kong 孔组件 gas 气割结果  gasrect 气割管 tipline 标注线
  kongType: 0, // 孔类型 0 常规 1 图片
  momkzjsketchid: "", // 孔组件附件id
  tip: "", // 提示信息
  active: false, // 是否选中
  parent: "", //父级id
  momlefttiltdirection: 0, //左侧斜率类型
  momrighttiltdirection: 0, //右侧斜率类型
  momdesignlength: 0,// 设计长度
  momrequiredlength: 0,// 实际长度
  marginType: 1, // 余量类型
  momleftmargin: 0,// 余量
  momrightmargin: 0,
  momuppermargin: 0,
  momlowermargin: 0,
  momrequirednumber: 1,// 管子数
  mombendingend: '',// 管型
  momisbending: 0,// 弯曲半径
  momdatumterminal: "左",// 基准
  momoffsetdirection: "左",// （左/右）标注
  momspacingside: "",// 标记值
  momindentationdistance: 0,// 缩进量
  momslope: 0,// 斜率
  momsectiondistance: 0,// 节距
  momflatsteelwidth: 0, // 扁钢宽度
  // 焊接距离
  momweldingposition1: 0,
  momweldingposition2: 0,
  momweldingposition3: 0,
  momweldingposition4: 0,
  momweldingLeftLen: 0, // 左焊接距离
  momweldingRightLen: 0, // 右焊接距离
  momcolumnnumber: 20, // 行号或左上角顶点的x坐标
  momlinenumber: 20, // 行号或左上角顶点的y坐标
  // 存放shape图形在group中的左边，类型为number[][]
  points: [],
  action: [], // 操作列表
  copydata: [], // 复制数据
  comments: "", // 备注信息
  // 扁钢距离
  momflatsteelposition1: 0,
  momflatsteelposition2: 0,
  isGas: 0, // 气割 0 否 1 左侧 2 右侧 (气割管的属性)
  gasCode: 0, // 气割代码 1 左侧  2 右侧
  gasColor: "", // 气割管颜色
  momgascuttingflatsteel1: 0, // 气割平直钢位置1
  momgascuttingflatsteel2: 0,
  momholenumber: 0,// 挖孔数
  holeInfoList: [],// 挖孔数组 {挖孔位置 location 0|1|2,孔数numberr}
  weldingNumber: 0,// 焊缝数量
  weldingRecordList: [], // 焊接记录
  momholeassemblyno: "",// 挖孔编号
  kongLeftDistance: 0, // 左侧孔距
  kongRightDistance: 0, // 右侧孔距
  kongWidth: 0, // 孔图宽度
  kongHeight: 0, // 孔图高度
  buttweldjointcount: 0, // 对接焊口数量（孔组件）
  isAssemblyPipe: 0, // 是否装配管道 0 否 1 是 。装配管的备料信息转序字段为装配，转序数量为momrequirednumber
  isExtended: 0, // 是否接长  0 否 1 是
  material: "", //材质规格
  momgraphdata: null, // 图形数据
  yzg: "", // 异种钢
  zindex: 0, // 层级(用于数组排序)
  source: 0, // 来源
  iscommonsection: 0, // 否共用段 0 否 1 左 2 右
  isborrow: 0, // 是否借用 0 否 1 是
  hide: false, // 是否隐藏 false 否 true 是
  // 是否合并下料
  momby6: 0, // 0 否 1 是
}

/**
 * 创建一个新的数据
 * @param data 要设置的数据
 * @returns DrawItem
 */
export function createItem(data?: any) {
  const info = deepClone(drawTemp);
  if (data) {
    Object.assign(info, deepClone(data));
  }
  info.id = uuidv4();
  return info;
}
