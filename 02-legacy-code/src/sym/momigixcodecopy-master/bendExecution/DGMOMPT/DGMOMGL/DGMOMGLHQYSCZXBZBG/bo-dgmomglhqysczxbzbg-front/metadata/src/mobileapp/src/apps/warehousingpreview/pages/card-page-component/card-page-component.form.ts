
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
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_jobNumber',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_jobNumber: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'productionLineInfo',
      
    })
    productionLineInfo: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'productionLineName',
      
    })
    productionLineName: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'productionLineCode',
      
    })
    productionLineCode: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momBinBarCode',
      
    })
    momBinBarCode: FormControl;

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
      bindingPath: 'executeProcess',
      
    })
    executeProcess: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_qty',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_qty: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_partsDrawingName',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_partsDrawingName: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_dispatchOrderId_projectName',
      
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_dispatchOrderId_projectName: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'reportingEquipment',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    reportingEquipment: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momCompletedQuantNo',
      
    })
    momCompletedQuantNo: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'momDispatchOrderDetail.momDispatchOrderDetail_reportQty',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    momDispatchOrderDetail_MomDispatchOrderDetail_reportQty: FormControl;

}