export type DrawItem = {
    id: string,
    type: 'rect' | 'kong' | 'gas' | 'gasrect' | 'tipline', // 类型 rect 次大屏  kong 孔组件 gas 气割结果  gasrect 气割管 tipline 标注线
    parent: string, // 气割管父节点id
    momcolumnnumber: number, // 行号或左上角顶点的x坐标
    momlinenumber: number, // 行号或左上角顶点的y坐标
    momdesignlength: number, // 设计长度
    momrequiredlength: number, // 实际长度
    isAssemblyPipe: number, // 是否装配管道 0 否 1 是
    marginType: number, // 余量类型 0 上下 1 左右 
    momleftmargin: number, // 左余量
    momrightmargin: number, // 右余量
    momuppermargin: number, // 上余量
    momlowermargin: number, // 下余量
    momrequirednumber: number, // 要求数量
    mombendingend:string, // 成排弯端
    momisbending: number, // 半径
    momdatumterminal: '左' | '右', // 基准端  左侧  右侧
    momoffsetdirection : string // （左/右）标注
    momspacingside: string, // 间距值标记
    momindentationdistance: number, // 缩放比例
    momslope: number, // 斜率
    momsectiondistance: number, // 节距
    momflatsteelwidth: number, // 扁钢宽度
    momweldingposition1: number, // 焊接位置1
    momweldingposition2: number, // 焊接位置2
    momweldingposition3: number, // 焊接位置3
    momweldingposition4: number, // 焊接位置4
    momflatsteelposition1: number, // 平直钢位置1
    momflatsteelposition2: number, // 平直钢位置2
    momgascuttingform?: string, // 气割形式，gasTop+gasBottom拼成
    gasTop?: number, // 气割顶部位置
    gasTopLen?: number, // 气割顶部位置
    gasBottom?: number, // 气割底部位置
    gasBottomLen?: number, // 气割底部位置
    gasCode?: number, // 气割代码（气割管取左|右 值为 1 | 2）
    copydata?: gasItem[], // 复制使用的气割数据 { momrequiredlength :0|1|2 （位置）,momlinenumber:行号,momcolumnnumber:列号, rotate:旋转类型 } 
    rotate?: number, // 是否旋转(控制的是对应气割管的旋转)
    flip?: number, // 是否翻转
    gasColor?: string, // 气割颜色
    action: string[], // 操作列表 ['copy', 'delete', 'edit', 'disband', 'rotate', 'flip']
    weldingRecordList?: any[], // 焊接记录列表
    // dataItemList?: any[], // 备料数据列表
    momgascuttingflatsteel1: number, // 气割平直钢位置1
    momgascuttingflatsteel2: number, // 气割平直钢位置2
    momsplicingscreengroup?: string, // 屏编组组号
    momsplicingscreenorder?: number | string, // 屏编组顺序号
    momtubenumber?: number, // 次大屏管子总数
    momholeassemblyno: string, // 孔组件编号
    momkzjsketchid?: string, // 附件id
    momlefttiltdirection: number, // 左侧斜率类型 0 直线 1 左倾 2 右倾
    momrighttiltdirection: number, // 右侧斜率类型
    momholenumber: number, // 挖孔数
    holeInfoList: any[], // 挖孔位置 location 0|1|2 ,根数numberr
    momremark?: string, // 备注
    points: number[][], // group中Shape的 坐标 上 右 下 左 
    offsetX?: number, // group中Shape的 坐标 偏移量 x
    offsetY?: number, // group中Shape的 坐标 偏移量 y
    active?: boolean, // 是否选中
    [x:string]: any // 扩展字段
}
export type gasItem = {
  rotate: number, // 0 否  1 旋转
  flip: number,// 0 否  1 翻转
  momrequiredlength: number, // 气割使用的哪一边
  momformationnumber: number | string, // 气割编组顺序号 对应常规数据的momsplicingscreenorder字段
  momformationcode: string, // 气割编组号 对应常规数据的momsplicingscreengroup字段
  momlinenumber: number, // 行 y
  momcolumnnumber: number, // 列 x
  [x:string]: any // 扩展字段
}
export type DrawRow = {
  id: string,
  index?: number,
  height: number, // 这一行的高度
  points: number[], // 这一行的起点坐标 上->下
  children: DrawItem[]
  [x:string]: any // 扩展字段
}
export type DrawData = {
  [x:string]: DrawItem // 扩展字段
}