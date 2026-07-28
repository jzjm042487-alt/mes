
import { ViewModelContext,  FormControl, Form, FormControlPropMeta, BindingType  } from '@farris/mobile-devkit';
import { DateConverter } from "@farris/mobile-vue-adapter";


export class CardPageComponentkvnbForm extends Form {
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
      bindingPath: 'lineationFinshNum',
      valueChanged: 'numericBoxFieldValueChanged',
      validRules: [{"type":"NumberMaxValue", constraints:['1.7976931348623157e+308'] },{"type":"NumberMinValue", constraints:['-5e-324'] }]
    })
    lineationFinshNum: FormControl;

}