
import { ViewModelContext,  FormControl, Form, FormControlPropMeta, BindingType  } from '@farris/mobile-devkit';
import { DateConverter } from "@farris/mobile-vue-adapter";


export class CardPageComponentejzaForm extends Form {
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
      bindingPath: 'dispatchOrderId.dispatchOrderId_jobNumber',
      
    })
    dispatchOrderId_dispatchOrderId_jobNumber: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'dispatchOrderId.dispatchOrderId_partsDrawingNumber',
      
    })
    dispatchOrderId_dispatchOrderId_partsDrawingNumber: FormControl;

  @FormControlPropMeta({
      bindingType: BindingType.EntityState,
      bindingPath: 'dispatchOrderId.dispatchOrderId_componentDrawingNumber',
      
    })
    dispatchOrderId_dispatchOrderId_componentDrawingNumber: FormControl;

}