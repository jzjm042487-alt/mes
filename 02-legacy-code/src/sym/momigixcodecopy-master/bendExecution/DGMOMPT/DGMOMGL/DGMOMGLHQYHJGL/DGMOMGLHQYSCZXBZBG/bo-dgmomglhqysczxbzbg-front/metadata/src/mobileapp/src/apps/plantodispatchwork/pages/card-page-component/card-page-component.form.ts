
import { ViewModelContext,  FormControl, Form, FormControlPropMeta, BindingType  } from '@farris/mobile-devkit';
import { DateConverter } from "@farris/mobile-vue-adapter";


export class CardPageComponentForm extends Form {
  constructor(viewModelContext: ViewModelContext) {
    super(viewModelContext);
  }
  @FormControlPropMeta({
    bindingType: BindingType.UIState,
    bindingPath: 'searchState/keyword',
  })
  searchState_keyword: FormControl;
  @FormControlPropMeta({
    bindingType: BindingType.UIState,
    bindingPath: 'listaviewState/refreshLoading',
  })
  listaviewState_refreshLoading: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_planDate',
      valueConverter: new DateConverter('yyyy-MM-dd HH:mm:ss'),
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_planDate: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_materialSpecification',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_materialSpecification: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_batchNo',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_batchNo: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingNumber',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingNumber: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingNumber',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingNumber: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_componentDrawingName',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_componentDrawingName: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processName',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processName: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processContent',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processContent: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_processSerialNumber',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_processSerialNumber: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_singleManHour',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_singleManHour: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_quasiManHour',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_quasiManHour: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_baseTotalManHour',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_baseTotalManHour: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momTotalHours',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    momTotalHours: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momCompletedQuantNo',
      valueChanged: 'cardpageviewmodelmomCompletedQuantNoFieldValueChanged21',
      
    })
    momCompletedQuantNo: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momBy9',
      
    })
    momBy9: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momClassesId.momClassesId_MomClassesName',
      
    })
    momClassesId_MomClassesId_MomClassesName: FormControl;

}