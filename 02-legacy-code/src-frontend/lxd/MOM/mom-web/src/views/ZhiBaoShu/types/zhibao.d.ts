/** 质保书表格行数据 */
export interface ZhiBaoRow {
  /** 行唯一标识 */
  key: string;
  /** 零件名称 */
  partName: string;
  /** 零件图号 */
  drawingNo: string;
  /** 牌号/规格 */
  material: string;
  /** 检验编号 */
  riNo?: string;
  /** 代用单号 */
  msfNo: string;
  /** 检验编号（接口字段） */
  inspectionNumber?: string;
  id?: string;
}

/** 质保书表单数据 */
export interface ZhiBaoFormData {
  /** 产品编号 */
  productNo: string;
  /** 产品图号 */
  drawingNo: string;
  /** 表格数据 */
  rows: ZhiBaoRow[];
}

/** 模板组件Props */
export interface TemplateComponentProps<T = Record<string, string>> {
  /** 表单数据 */
  modelValue: T;
  /** 是否禁用编辑 */
  disabled?: boolean;
}

/** 模板组件Emits */
export interface TemplateComponentEmits {
  (e: 'update:modelValue', value: Record<string, string>): void;
}

/** 导出配置 */
export interface ExportConfig {
  /** DOM元素ID */
  elementId: string;
  /** 文件名 */
  fileName: string;
}

/** 模板Tab配置 */
export interface TemplateTabConfig {
  /** Tab索引 */
  index: number;
  /** Vue组件 */
  component: any;
  /** 中文标题 */
  titleCn: string;
  /** 英文标题 */
  titleEn: string;
  /** 分页数据key */
  paginationKey: string;
  /** 查询接口路径 */
  apiPath: string;
  /** 保存接口路径 */
  savePath?: string;
  /** 类型（用于原材料区分主要和其他） */
  type?: string;
  /** 每页数量 */
  pageSize?: number;
  /** 备用接口路径 */
  fallbackApiPath?: string;
  /** 备用接口数据编码 */
  fallbackInterfaceCode?: string;
}
