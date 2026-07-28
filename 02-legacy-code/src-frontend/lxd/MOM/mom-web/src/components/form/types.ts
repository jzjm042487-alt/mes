export interface FormFieldOption {
  label: string
  value: string | number
}

export interface FormFieldConf {
  prop: string
  label: string
  slot?: string
  span?: number
  type?: 'select' | 'date'
  options?: FormFieldOption[]
}
