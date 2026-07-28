export declare class colConf {
  prop: string; //展示字段
  width?: string | number; //宽度，默认156px
  align?: string; //排列，默认居中
  label: string; //表头
  fixed?: boolean|string; //固定列
  slot?: string; //动态插槽
  sort?: boolean; //排序，默认false
  format?: (...arg: any[]) => string; //列模板，默认下方format函数
  header?: string; //头插槽
}
export declare class SpanMethodProps {
  row: any;
  column: any;
  rowIndex: number;
  columnIndex: number;
}
