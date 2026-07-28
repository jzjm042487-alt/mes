
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '区域管理',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momRegionCode',
        name: "{{momRegionCode_fdc94960_eus3}}",
        binding: 'momRegionCode',
        updateOn: 'blur',
        defaultI18nValue: '区域编码',
    })
    momRegionCode: FormControl;

    @NgFormControl({
        id: 'momAreaName',
        name: "{{momAreaName_5cfce48d_2min}}",
        binding: 'momAreaName',
        updateOn: 'blur',
        defaultI18nValue: '区域名称',
    })
    momAreaName: FormControl;

    @NgFormControl({
        id: 'momHead',
        name: "{{momHead_db1c550e_twie}}",
        binding: 'momHead',
        updateOn: 'blur',
        defaultI18nValue: '负责人',
    })
    momHead: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_f513a763_00og}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_f513a763_32fs}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_f513a763_2d1n}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_f513a763_y9x7}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momAssociatedPlant.momAssociatedPlant_MomPlantName',
        name: "{{momAssociatedPlant_MomAssociatedPlant_MomPlantName_6beb4038_yanv}}",
        binding: 'momAssociatedPlant.momAssociatedPlant_MomPlantName',
        updateOn: 'blur',
        defaultI18nValue: '所属厂区',
    })
    momAssociatedPlant_MomAssociatedPlant_MomPlantName: FormControl;

}