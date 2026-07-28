
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '车间维护子表',
    enableValidate: false
})

@Injectable()
export class RightDataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_380643b3_0ow4}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_380643b3_98ly}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_380643b3_gvr9}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_380643b3_74r2}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'standArdWH.standArdWH_MomProcessName',
        name: "{{standArdWH_StandArdWH_MomProcessName_f7b6ccdc_c7ll}}",
        binding: 'standArdWH.standArdWH_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    standArdWH_StandArdWH_MomProcessName: FormControl;

    @NgFormControl({
        id: 'standArdWH.standArdWH_MomProcessCode',
        name: "{{standArdWH_StandArdWH_MomProcessCode_d9ac5683_gw0y}}",
        binding: 'standArdWH.standArdWH_MomProcessCode',
        updateOn: 'blur',
        defaultI18nValue: '工序编码',
    })
    standArdWH_StandArdWH_MomProcessCode: FormControl;

}