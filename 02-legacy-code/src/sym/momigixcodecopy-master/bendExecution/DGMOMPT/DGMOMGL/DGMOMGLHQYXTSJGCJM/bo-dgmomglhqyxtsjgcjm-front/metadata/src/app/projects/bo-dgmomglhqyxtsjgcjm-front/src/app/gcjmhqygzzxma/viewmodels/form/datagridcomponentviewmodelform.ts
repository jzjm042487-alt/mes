
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '工作中心管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momWorkCenterCode',
        name: "{{momWorkCenterCode_7379e736_d38o}}",
        binding: 'momWorkCenterCode',
        updateOn: 'blur',
        defaultI18nValue: '工作中心编码',
    })
    momWorkCenterCode: FormControl;

    @NgFormControl({
        id: 'momWorkCenterName',
        name: "{{momWorkCenterName_96aca762_0bl0}}",
        binding: 'momWorkCenterName',
        updateOn: 'blur',
        defaultI18nValue: '工作中心名称',
    })
    momWorkCenterName: FormControl;

    @NgFormControl({
        id: 'momWorkCenterType',
        name: "{{momWorkCenterType_4089ab86_lskf}}",
        binding: 'momWorkCenterType',
        updateOn: 'change',
        defaultI18nValue: '工作中心类型',
    })
    momWorkCenterType: FormControl;

    @NgFormControl({
        id: 'momMaterialPreparationCenter',
        name: "{{momMaterialPreparationCenter_a0c62bca_j1uh}}",
        binding: 'momMaterialPreparationCenter',
        updateOn: 'change',
        defaultI18nValue: '备料中心',
    })
    momMaterialPreparationCenter: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_ac078f4f_67f5}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_ac078f4f_4vl5}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_ac078f4f_kx6c}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '更新人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_ac078f4f_4d9r}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momMomAssociatedArea.momMomAssociatedArea_MomAreaName',
        name: "{{momMomAssociatedArea_MomMomAssociatedArea_MomAreaName_7d1e44e0_k2s0}}",
        binding: 'momMomAssociatedArea.momMomAssociatedArea_MomAreaName',
        updateOn: 'blur',
        defaultI18nValue: '所属区域',
    })
    momMomAssociatedArea_MomMomAssociatedArea_MomAreaName: FormControl;

}