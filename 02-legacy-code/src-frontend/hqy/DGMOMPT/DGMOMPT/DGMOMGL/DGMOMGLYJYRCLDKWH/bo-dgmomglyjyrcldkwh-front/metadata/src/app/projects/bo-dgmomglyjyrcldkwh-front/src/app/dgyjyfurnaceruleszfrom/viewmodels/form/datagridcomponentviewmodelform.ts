
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '合炉规则',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momNode',
        name: "{{momNode_69ddedf9_ggki}}",
        binding: 'momNode',
        updateOn: 'blur',
        defaultI18nValue: '备注',
    })
    momNode: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_74ea0a7a_uu0r}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_74ea0a7a_u6wb}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momHeatNumbePage.momHeatNumbePage_MomNumberPage',
        name: "{{momHeatNumbePage_MomHeatNumbePage_MomNumberPage_a6185da0_ocqk}}",
        binding: 'momHeatNumbePage.momHeatNumbePage_MomNumberPage',
        updateOn: 'blur',
        defaultI18nValue: '热处理典卡号',
    })
    momHeatNumbePage_MomHeatNumbePage_MomNumberPage: FormControl;

    @NgFormControl({
        id: 'momHLHeatNumbePage',
        name: "{{momHLHeatNumbePage_3caadfea_g1iq}}",
        binding: 'momHLHeatNumbePage',
        updateOn: 'blur',
        defaultI18nValue: '可合炉典卡号/页数',
    })
    momHLHeatNumbePage: FormControl;

}