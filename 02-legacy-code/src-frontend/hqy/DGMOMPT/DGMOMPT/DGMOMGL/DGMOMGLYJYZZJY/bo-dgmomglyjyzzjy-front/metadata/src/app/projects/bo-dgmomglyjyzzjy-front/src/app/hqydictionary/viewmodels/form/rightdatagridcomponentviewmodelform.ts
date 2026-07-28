
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '字典数据',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'dictionaryCode',
        name: "{{dictionaryCode_1cccff18_be70}}",
        binding: 'dictionaryCode',
        updateOn: 'blur',
        defaultI18nValue: '字典编码',
    })
    dictionaryCode: FormControl;

    @NgFormControl({
        id: 'dictionaryTip',
        name: "{{dictionaryTip_a013aa1d_vzi7}}",
        binding: 'dictionaryTip',
        updateOn: 'blur',
        defaultI18nValue: '字典标签',
    })
    dictionaryTip: FormControl;

    @NgFormControl({
        id: 'dictionaryKey',
        name: "{{dictionaryKey_1b1ef5bb_7gb1}}",
        binding: 'dictionaryKey',
        updateOn: 'blur',
        defaultI18nValue: '字典键值',
    })
    dictionaryKey: FormControl;

    @NgFormControl({
        id: 'dictionarySort',
        name: "{{dictionarySort_2e32018a_ml7t}}",
        binding: 'dictionarySort',
        updateOn: 'blur',
        defaultI18nValue: '字典排序',
    })
    dictionarySort: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_1ea8badf_j8tb}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_1ea8badf_9je6}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_1ea8badf_c7ku}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_1ea8badf_ceh6}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

}