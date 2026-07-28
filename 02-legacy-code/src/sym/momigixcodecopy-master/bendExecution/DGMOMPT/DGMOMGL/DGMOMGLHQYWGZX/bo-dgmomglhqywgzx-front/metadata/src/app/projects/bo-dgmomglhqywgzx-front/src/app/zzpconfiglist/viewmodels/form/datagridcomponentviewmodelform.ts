
import { Injectable } from '@angular/core';
import { FormControl } from '@angular/forms';
import { Form, NgFormControl, NgChildForm, NgChildFormArray, NgValidateForm } from '@farris/devkit';
import { DateConverter, MultiLangConverter } from '@farris/kendo-binding';

@Injectable()
@NgValidateForm({
    formGroupName: '在制品配置表',
    enableValidate: false
})

@Injectable()
export class DataGridComponentViewmodelForm extends Form {
    @NgFormControl({
        id: 'momEnable',
        name: "{{momEnable_3f4b499b_niw6}}",
        binding: 'momEnable',
        updateOn: 'change',
        defaultI18nValue: '启用状态',
    })
    momEnable: FormControl;

    @NgFormControl({
        id: 'momProcessType',
        name: "{{momProcessType_3c773dd5_s7yb}}",
        binding: 'momProcessType',
        updateOn: 'change',
        defaultI18nValue: '工序类型',
    })
    momProcessType: FormControl;

    @NgFormControl({
        id: 'momZZPForm',
        name: "{{momZZPForm_ee02c1e8_tbck}}",
        binding: 'momZZPForm',
        updateOn: 'change',
        defaultI18nValue: '在制品形式',
    })
    momZZPForm: FormControl;

    @NgFormControl({
        id: 'momQualityInspectionFormId.momQualityInspectionFormId_name',
        name: "{{momQualityInspectionFormId_MomQualityInspectionFormId_name_e6f6d0b2_m4gm}}",
        binding: 'momQualityInspectionFormId.momQualityInspectionFormId_name',
        updateOn: 'blur',
        defaultI18nValue: '模板名称',
    })
    momQualityInspectionFormId_MomQualityInspectionFormId_name: FormControl;

    @NgFormControl({
        id: 'momFactoryId.momFactoryId_MomFactoryName',
        name: "{{momFactoryId_MomFactoryId_MomFactoryName_ba0262ce_23yq}}",
        binding: 'momFactoryId.momFactoryId_MomFactoryName',
        updateOn: 'blur',
        defaultI18nValue: '工厂名称',
    })
    momFactoryId_MomFactoryId_MomFactoryName: FormControl;

    @NgFormControl({
        id: 'momFactoryId.momFactoryId_MomFactoryCode',
        name: "{{momFactoryId_MomFactoryId_MomFactoryCode_76b33480_befm}}",
        binding: 'momFactoryId.momFactoryId_MomFactoryCode',
        updateOn: 'blur',
        defaultI18nValue: '工厂编码',
    })
    momFactoryId_MomFactoryId_MomFactoryCode: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdBy',
        name: "{{momCreateEdit_CreatedBy_262ac26e_5s2r}}",
        binding: 'momCreateEdit.createdBy',
        updateOn: 'blur',
        defaultI18nValue: '创建人',
    })
    momCreateEdit_CreatedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.createdOn',
        name: "{{momCreateEdit_CreatedOn_262ac26e_kjmh}}",
        binding: 'momCreateEdit.createdOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '创建时间',
    })
    momCreateEdit_CreatedOn: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedBy',
        name: "{{momCreateEdit_LastChangedBy_262ac26e_r1bd}}",
        binding: 'momCreateEdit.lastChangedBy',
        updateOn: 'blur',
        defaultI18nValue: '最后修改人',
    })
    momCreateEdit_LastChangedBy: FormControl;

    @NgFormControl({
        id: 'momCreateEdit.lastChangedOn',
        name: "{{momCreateEdit_LastChangedOn_262ac26e_x224}}",
        binding: 'momCreateEdit.lastChangedOn',
        updateOn: 'blur',
        valueConverter: new DateConverter('yyyy-MM-dd'),
        defaultI18nValue: '最后修改时间',
    })
    momCreateEdit_LastChangedOn: FormControl;

    @NgFormControl({
        id: 'momComponentCategory.momComponentCategory_MomComponentTypeName',
        name: "{{momComponentCategory_MomComponentCategory_MomComponentTypeName_71c5ba99_oe48}}",
        binding: 'momComponentCategory.momComponentCategory_MomComponentTypeName',
        updateOn: 'blur',
        defaultI18nValue: '零件类型名称',
    })
    momComponentCategory_MomComponentCategory_MomComponentTypeName: FormControl;

    @NgFormControl({
        id: 'momPartCategory.momPartCategory_MomPartType',
        name: "{{momPartCategory_MomPartCategory_MomPartType_485db6b8_vsk0}}",
        binding: 'momPartCategory.momPartCategory_MomPartType',
        updateOn: 'blur',
        defaultI18nValue: '部件类型',
    })
    momPartCategory_MomPartCategory_MomPartType: FormControl;

    @NgFormControl({
        id: 'momStandardProcessId.momStandardProcessId_MomProcessName',
        name: "{{momStandardProcessId_MomStandardProcessId_MomProcessName_b182c596_8pi4}}",
        binding: 'momStandardProcessId.momStandardProcessId_MomProcessName',
        updateOn: 'blur',
        defaultI18nValue: '工序名称',
    })
    momStandardProcessId_MomStandardProcessId_MomProcessName: FormControl;

}